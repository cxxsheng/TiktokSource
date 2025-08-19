package com.bytedance.android.livesdk.interactivity.api;

import X.C1583860rD3;
import X.C1583930rDA;
import X.C1583940rDB;
import X.C1583960rDD;
import X.C1583980rDF;
import X.C1584010rDI;
import X.C1584020rDJ;
import X.C1584090rDQ;
import X.C1585110rF4;
import X.C1603670rj0;
import X.InterfaceC1581650r9U;
import X.InterfaceC1584070rDO;
import Y.ASListenerS21S0100000_32;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.GradientEditText;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.interactivity.api.expression.MentionSpan;
import com.bytedance.android.livesdk.mention.MentionEditText;
import com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes27.dex */
public class ExpressionService implements IExpressionService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IExpressionService
    public GradientEditText createEmojiEditText(Context context, int i) {
        C1603670rj0 c1603670rj0 = new C1603670rj0(context);
        c1603670rj0.setTextEmojiSize(i);
        return c1603670rj0;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IExpressionService
    public View createExpressionPanelV3(Context context, C1583980rDF c1583980rDF) {
        C1583930rDA c1583930rDA = new C1583930rDA(context, c1583980rDF);
        c1583930rDA.setOnCommentSendDelegate(c1583980rDF.LJ);
        return c1583930rDA;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IExpressionService
    public GradientEditText createEmojiEditText(Context context, int i, C1584020rDJ c1584020rDJ) {
        MentionEditText mentionEditText = new MentionEditText(context);
        mentionEditText.setTextEmojiSize(i);
        if (c1584020rDJ != null) {
            String str = c1584020rDJ.LIZLLL;
            String str2 = c1584020rDJ.LIZJ;
            String str3 = c1584020rDJ.LIZIZ;
            int selectionStart = mentionEditText.getSelectionStart();
            Editable text = mentionEditText.getText();
            if (text != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@");
                sb.append(str3);
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new MentionSpan(new C1584090rDQ(c1584020rDJ.LIZ, spannableString.toString(), str2, str, c1584020rDJ.LJ, false)), 0, spannableString.length(), 33);
                if (mentionEditText.getMentionTextTypeface() != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(mentionEditText.getMentionTextTypeface()), 0, spannableString.length(), 33);
                }
                if (TextUtils.isEmpty(text)) {
                    text.insert(0, spannableString);
                    text.append((CharSequence) " ");
                } else {
                    int length = text.length();
                    if (selectionStart >= 0 && selectionStart <= length) {
                        if (selectionStart > 0) {
                            int i2 = selectionStart - 1;
                            if (TextUtils.equals(text.subSequence(i2, selectionStart), "@")) {
                                text.delete(i2, selectionStart);
                                length--;
                                selectionStart = i2;
                            }
                        }
                        int iMin = Math.min(length, Math.max(0, selectionStart));
                        text.insert(iMin, spannableString);
                        if (text.length() > iMin && text.length() < spannableString.length() + iMin) {
                            return mentionEditText;
                        }
                        text.insert(Math.min(iMin + spannableString.length(), text.length()), " ");
                        return mentionEditText;
                    }
                }
            }
        }
        return mentionEditText;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IExpressionService
    public View createEmojiSelectPanel(Context context, boolean z, int i, InterfaceC1584070rDO interfaceC1584070rDO) throws Resources.NotFoundException {
        int i2;
        int i3;
        List<BaseEmoji> arrayList;
        int i4;
        int i5;
        final C1584010rDI c1584010rDI = new C1584010rDI(context);
        c1584010rDI.setOnEmojiSelectListener(interfaceC1584070rDO);
        if (z) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        c1584010rDI.h = i2;
        if (z) {
            i3 = 6;
        } else {
            i3 = 12;
        }
        c1584010rDI.i = i3;
        c1584010rDI.j = i2 * i3;
        c1584010rDI.k = i;
        c1584010rDI.a = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1584010rDI, R.id.list);
        c1584010rDI.c = (RtlViewPagerShower) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1584010rDI, R.id.szm);
        C1583860rD3 c1583860rD3 = new C1583860rD3(c1584010rDI.getContext(), c1584010rDI.h, c1584010rDI.i, c1584010rDI.k);
        c1584010rDI.b = c1583860rD3;
        c1583860rD3.i = c1584010rDI;
        c1584010rDI.a.setAdapter(c1583860rD3);
        int i6 = 0;
        c1584010rDI.a.setLayoutManager(new SSGridLayoutManager(c1584010rDI.getContext(), c1584010rDI.h, 0));
        c1584010rDI.a.setHasFixedSize(true);
        c1584010rDI.a.setItemViewCacheSize(36);
        GridPagerSnapHelper gridPagerSnapHelper = new GridPagerSnapHelper() { // from class: X.0rDK
            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
                View viewFindSnapView = super.findSnapView(layoutManager);
                if (viewFindSnapView == null) {
                    return null;
                }
                c1584010rDI.f = layoutManager.getPosition(viewFindSnapView);
                C1584010rDI c1584010rDI2 = c1584010rDI;
                c1584010rDI2.D1(c1584010rDI2.f);
                return viewFindSnapView;
            }

            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i7, int i8) {
                c1584010rDI.f = super.findTargetSnapPosition(layoutManager, i7, i8);
                C1584010rDI c1584010rDI2 = c1584010rDI;
                c1584010rDI2.D1(c1584010rDI2.f);
                return c1584010rDI.f;
            }
        };
        gridPagerSnapHelper.setRow(c1584010rDI.h);
        gridPagerSnapHelper.setColumn(c1584010rDI.i);
        gridPagerSnapHelper.attachToRecyclerView(c1584010rDI.a);
        c1584010rDI.a.addOnScrollListener(new ASListenerS21S0100000_32(c1584010rDI, 7));
        c1584010rDI.c.setMargin((int) c1584010rDI.getContext().getResources().getDimension(R.dimen.__res_0x7f070cc4));
        RtlViewPagerShower rtlViewPagerShower = c1584010rDI.c;
        Drawable drawable = c1584010rDI.getContext().getResources().getDrawable(R.drawable.__res_0x7f08677b);
        Drawable drawable2 = c1584010rDI.getContext().getResources().getDrawable(R.drawable.__res_0x7f08677c);
        rtlViewPagerShower.c = drawable;
        rtlViewPagerShower.d = drawable2;
        C1585110rF4.LIZ().LIZ.getClass();
        IMiddleWareHostEmoji iMiddleWareHostEmoji = (IMiddleWareHostEmoji) ServiceManager.getService(IMiddleWareHostEmoji.class);
        if (iMiddleWareHostEmoji != null) {
            arrayList = iMiddleWareHostEmoji.loadAllBaseEmoji();
        } else {
            arrayList = new ArrayList<>();
        }
        if (!Lists.isEmpty(arrayList)) {
            C1583860rD3 c1583860rD32 = c1584010rDI.b;
            c1583860rD32.getClass();
            if (Lists.isEmpty(arrayList)) {
                i5 = 0;
            } else {
                int size = arrayList.size() / (c1583860rD32.f - 1);
                if (arrayList.size() % (c1583860rD32.f - 1) > 0) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                i5 = size + i4;
            }
            int i7 = c1583860rD32.f * i5;
            for (int i8 = 1; i8 <= i5; i8++) {
                int i9 = (c1583860rD32.f * i8) - 1;
                if (i9 < arrayList.size()) {
                    final boolean z2 = c1583860rD32.h;
                    arrayList.add(i9, new BaseEmoji(z2) { // from class: X.0rD2
                        {
                            setType(BaseEmoji.Type.DeleteEmoji);
                            if (z2) {
                                setIconId(R.drawable.__res_0x7f08677f);
                            } else {
                                setIconId(R.drawable.__res_0x7f086779);
                            }
                        }
                    });
                }
            }
            BaseEmoji[] baseEmojiArr = new BaseEmoji[i7];
            for (int i10 = 0; i10 < i7; i10++) {
                baseEmojiArr[i10] = new BaseEmoji() { // from class: X.0rD4
                    {
                        setType(BaseEmoji.Type.DummyEmoji);
                    }
                };
            }
            for (BaseEmoji baseEmoji : arrayList) {
                int i11 = c1583860rD32.d;
                int i12 = c1583860rD32.e;
                int i13 = c1583860rD32.f;
                int i14 = i6 % i13;
                int i15 = ((i14 / i12) + 1) - 1;
                int i16 = (i11 * (i14 - (i12 * i15))) + i15 + ((i6 / i13) * i13);
                i6++;
                if (i16 < i7) {
                    baseEmojiArr[i16] = baseEmoji;
                }
            }
            final boolean z3 = c1583860rD32.h;
            baseEmojiArr[i7 - 1] = new BaseEmoji(z3) { // from class: X.0rD2
                {
                    setType(BaseEmoji.Type.DeleteEmoji);
                    if (z3) {
                        setIconId(R.drawable.__res_0x7f08677f);
                    } else {
                        setIconId(R.drawable.__res_0x7f086779);
                    }
                }
            };
            List listAsList = Arrays.asList(baseEmojiArr);
            ((ArrayList) c1583860rD32.c).clear();
            if (listAsList != null) {
                ((ArrayList) c1583860rD32.c).addAll(listAsList);
            }
            c1584010rDI.b.notifyDataSetChanged();
            int size2 = (arrayList.size() / c1584010rDI.j) + 1;
            c1584010rDI.g = size2;
            c1584010rDI.c.LIZ(size2, c1584010rDI.e);
        }
        return c1584010rDI;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IExpressionService
    public View createNewEmojiSelectPanel(Context context, boolean z, int i, C1583960rDD c1583960rDD, InterfaceC1581650r9U interfaceC1581650r9U) {
        C1583940rDB c1583940rDB = new C1583940rDB(context, i, z, c1583960rDD);
        c1583940rDB.setOnCommentSendDelegate(interfaceC1581650r9U);
        return c1583940rDB;
    }
}
