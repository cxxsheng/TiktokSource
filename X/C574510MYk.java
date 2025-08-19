package X;

import Y.AComparatorS67S0000000_13;
import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.LineHeightSpan;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.0MYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574510MYk {
    public static void LIZ(TextView textView, CommonLinkCardContent commonLinkCardContent, final InterfaceC574540MYn interfaceC574540MYn, final boolean z, int i) {
        if (commonLinkCardContent == null) {
            IMLog.LIZJ("CommonLinkCardHelper display linkContent null");
            return;
        }
        String strReplace = commonLinkCardContent.content;
        if (strReplace == null) {
            strReplace = "";
        }
        Map<String, CommonLinkCardContent.LinkItem> map = commonLinkCardContent.actions;
        if (map != null && !map.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            TreeMap treeMap = new TreeMap(new AComparatorS67S0000000_13(10));
            for (String str : map.keySet()) {
                treeMap.put(Integer.valueOf(strReplace.indexOf(str)), str);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int length = 0;
            for (String str2 : treeMap.values()) {
                CommonLinkCardContent.LinkItem linkItem = map.get(str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{{");
                sb.append(str2);
                sb.append("}}");
                String strRelease = StringBuilderCache.release(sb);
                int iIndexOf = strReplace.indexOf(strRelease);
                if (iIndexOf != -1 && linkItem != null) {
                    arrayList.add(new Pair(Integer.valueOf(iIndexOf), linkItem));
                    strReplace = strReplace.replace(strRelease, linkItem.name);
                    if (iIndexOf > length) {
                        spannableStringBuilder.append((CharSequence) C20848916bU.LJIIJ(textView, strReplace.substring(length, iIndexOf), "", i, z));
                    }
                    spannableStringBuilder.append((CharSequence) linkItem.name);
                    length = linkItem.name.length() + iIndexOf;
                }
            }
            if (length < strReplace.length()) {
                spannableStringBuilder.append((CharSequence) C20848916bU.LJIIJ(textView, strReplace.substring(length), "", i, z));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final Context context = textView.getContext();
                final CommonLinkCardContent.LinkItem linkItem2 = (CommonLinkCardContent.LinkItem) pair.second;
                final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), i);
                spannableStringBuilder.setSpan(new ClickableSpan(context, linkItem2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, z, interfaceC574540MYn) { // from class: X.0MYm
                    public final CommonLinkCardContent.LinkItem a;
                    public final boolean b;
                    public final int c;
                    public final Context d;
                    public final InterfaceC574540MYn e;

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(this.b);
                        textPaint.setColor(this.c);
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View view) {
                        try {
                            InterfaceC574540MYn interfaceC574540MYn2 = this.e;
                            if (interfaceC574540MYn2 != null && interfaceC574540MYn2.LIZ(this.a.name)) {
                                return;
                            }
                            CommonLinkCardContent.LinkItem linkItem3 = this.a;
                            if (linkItem3.actionType != 1) {
                                C1745020vOz.LJFF(this.d, R.string.__res_0x7f114cac);
                            } else {
                                C1726060uuP.LIZJ(linkItem3.value, "common_link_schema", "smart_router");
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.lin14", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                            if (th.getMessage() != null) {
                                IMLog.LIZJ(th.getMessage());
                            }
                            C559630LqQ.LJ(th);
                        }
                    }

                    {
                        this.a = linkItem2;
                        this.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                        this.b = z;
                        this.d = context;
                        this.e = interfaceC574540MYn;
                    }
                }, ((Integer) pair.first).intValue(), ((Integer) pair.first).intValue() + ((CommonLinkCardContent.LinkItem) pair.second).name.length(), 33);
                final int iDip2Px = (int) UIUtils.dip2Px(textView.getContext(), 12.0f);
                final int iIntValue = ((Integer) pair.first).intValue();
                ((Integer) pair.first).intValue();
                ((CommonLinkCardContent.LinkItem) pair.second).name.length();
                spannableStringBuilder.setSpan(new LineHeightSpan(iDip2Px, iIntValue) { // from class: X.0MaA
                    public final int a;
                    public int b;
                    public int c;
                    public final int d;

                    {
                        this.a = iDip2Px;
                        this.d = iIntValue;
                    }

                    @Override // android.text.style.LineHeightSpan
                    public final void chooseHeight(CharSequence charSequence, int i2, int i3, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
                        if (this.b == 0 && this.c == 0) {
                            int i6 = fontMetricsInt.ascent;
                            this.b = i6;
                            this.c = i6 - this.a;
                        }
                        if (i2 == this.d) {
                            fontMetricsInt.ascent = this.c;
                        } else {
                            fontMetricsInt.ascent = this.b;
                        }
                    }
                }, ((Integer) pair.first).intValue(), ((Integer) pair.first).intValue() + ((CommonLinkCardContent.LinkItem) pair.second).name.length(), 33);
            }
            C574520MYl.LIZ(textView, spannableStringBuilder);
            return;
        }
        C574520MYl.LIZ(textView, strReplace);
    }
}
