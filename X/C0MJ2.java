package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0MJ2, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0MJ2<T extends SplitDataEx<? extends BaseContent>> extends BasicViewHolder<T> {
    public final AbstractC1714740uc9 M4;
    public final AdapterController<Message> N4;
    public final C572130MPg O4;
    public final C1722340uoP P4;
    public ImageView Q4;
    public TextView R4;
    public VectorDrawableCompat S4;

    public abstract AbstractC558080Lnv p4();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return !C539450Kyy.LIZJ(Z2());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C1702090uHk O2() {
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null) {
            sessionInfo.isGroupChat();
        }
        return new C0MO0();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        if (super.K2() && !C1729600v07.LJJIIZI(Z2(), this.C1)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C571770MNw O3() {
        /*
            r5 = this;
            X.0MNw r4 = new X.0MNw
            com.bytedance.im.core.model.Message r0 = r5.Z2()
            r3 = 0
            if (r0 == 0) goto L18
            boolean r0 = r0.isSelf()
            r2 = 1
            if (r0 != r2) goto L18
        L10:
            r1 = 4
            r0 = 2131369085(0x7f0a1c7d, float:1.8358138E38)
            r4.<init>(r0, r2, r3, r1)
            return r4
        L18:
            r2 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MJ2.O3():X.0MNw");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o4() {
        /*
            r4 = this;
            com.bytedance.im.core.model.Message r0 = r4.Z2()
            boolean r3 = X.C539450Kyy.LIZJ(r0)
            boolean r2 = X.C1865790yXm.LJIILJJIL()
            boolean r0 = r4.u2
            android.widget.ImageView r1 = r4.Q4
            if (r1 == 0) goto L1e
            if (r0 != 0) goto L23
            if (r3 == 0) goto L1f
            if (r2 != 0) goto L23
            r0 = 2131246053(0x7f083be5, float:1.81086E38)
        L1b:
            r1.setImageResource(r0)
        L1e:
            return
        L1f:
            r0 = 2131246052(0x7f083be4, float:1.8108598E38)
            goto L1b
        L23:
            r0 = 2131246054(0x7f083be6, float:1.8108602E38)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MJ2.o4():void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.Q4 = (ImageView) H2(R.id.icon);
        this.R4 = (TextView) H2(R.id.yfk);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 304));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MJ2(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.M4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(context, "message_model");
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.N4 = (AdapterController) InjectionViewModelKt.LIZIZ(context2, "DelegateAdapter");
        this.O4 = (C572130MPg) InjectionViewModelKt.LIZJ(this, "text_once_view_manager");
        this.P4 = new C1722340uoP((RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view"), itemView, this.R4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        if (!IMChatThemeEntranceSettings.LIZ()) {
            C1722340uoP c1722340uoP = this.P4;
            if (c1722340uoP != null && this.u2) {
                ContentViewContainer contentViewContainer = this.x;
                if (contentViewContainer != null) {
                    Intrinsics.checkNotNull(c1722340uoP);
                    contentViewContainer.LIZ(c1722340uoP);
                }
            } else {
                ContentViewContainer contentViewContainer2 = this.x;
                if (contentViewContainer2 != null) {
                    contentViewContainer2.LIZIZ(c0mysLIZ.LIZ);
                }
            }
        }
        TextView textView = this.R4;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LIZLLL));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void U3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPadding(0, 0, 0, 0);
        TextView textView = this.R4;
        if (textView != null) {
            IMViewExtKt.LJIIIIZZ(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        ImageView imageView = this.Q4;
        if (imageView != null) {
            IMViewExtKt.LIZJ(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        IMViewExtKt.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dq0), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 43, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        o4();
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        C1722340uoP c1722340uoP = this.P4;
        if (c1722340uoP != null && this.u2) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                Intrinsics.checkNotNull(c1722340uoP);
                contentViewContainer.LIZ(c1722340uoP);
            }
        } else {
            ContentViewContainer contentViewContainer2 = this.x;
            if (contentViewContainer2 != null) {
                contentViewContainer2.LIZIZ(c0mysLIZ.LIZ);
            }
        }
        TextView textView2 = this.R4;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LIZLLL));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void k4(int i) {
        int i2;
        super.k4(i);
        ContentViewContainer contentViewContainer = this.x;
        int i3 = 0;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(0);
        }
        View view = this.v;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        TextView textView = this.R4;
        if (textView != null) {
            textView.setTextColor(i);
        }
        TextView textView2 = this.R4;
        if (textView2 != null) {
            IMViewExtKt.LJIIIIZZ(textView2, 0);
        }
        ImageView imageView = this.Q4;
        if (imageView != null) {
            IMViewExtKt.LIZJ(imageView, 0);
        }
        Keva keva = C1748120vTz.LIZ;
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        String strLJII = ChatBubbleHelper.LJII(Z2());
        if (strLJII == null) {
            strLJII = "";
        }
        Rect rectLIZ = C1748120vTz.LIZ(strLJII, Z2().isSelf());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dq0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 43, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (rectLIZ != null) {
                i2 = rectLIZ.top;
            } else {
                i2 = 0;
            }
            int i4 = iRoundToInt2 + i2;
            if (rectLIZ != null) {
                i3 = rectLIZ.bottom;
            }
            IMViewExtKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Math.max(iRoundToInt, i4 + i3));
        }
        ImageView imageView2 = this.Q4;
        if (imageView2 != null) {
            if (this.S4 == null) {
                this.S4 = VectorDrawableCompat.create(this.itemView.getContext().getResources(), R.drawable.im_ic_chat_once_see_svg, this.itemView.getContext().getTheme());
            }
            VectorDrawableCompat vectorDrawableCompat = this.S4;
            if (vectorDrawableCompat != null) {
                vectorDrawableCompat.setTint(i);
            }
            imageView2.setImageDrawable(this.S4);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MJ3
            public final /* synthetic */ Message LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (super.LJIL() && !C539450Kyy.LIZJ(this.LJIIIZ)) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                this.LJIIIZ = message;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // X.AbstractC577610MeK
    public final void i2(InterfaceC1702790uIs item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.i2(item, i, payloads);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(T item, int i, List<Object> payloads) {
        int i2;
        NinePatchDrawable ninePatchDrawableLIZJ;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        boolean zLIZJ = C539450Kyy.LIZJ(Z2());
        C1865790yXm.LJIILJJIL();
        if (zLIZJ) {
            C572130MPg c572130MPg = this.O4;
            if (c572130MPg != null) {
                c572130MPg.c.add(Long.valueOf(Z2().getMsgId()));
            }
            TextOnceViewHelper.LJI(Z2());
            TextView textView = this.R4;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f1145b2);
            }
            TextView textView2 = this.R4;
            if (textView2 != null) {
                textView2.setAlpha(0.6f);
            }
            ImageView imageView = this.Q4;
            if (imageView != null) {
                imageView.setAlpha(0.6f);
            }
        } else {
            TextView textView3 = this.R4;
            if (textView3 != null) {
                if (Intrinsics.areEqual(p4(), C558070Lnu.LIZ)) {
                    i2 = R.string.__res_0x7f1145bc;
                } else {
                    i2 = R.string.__res_0x7f1145b9;
                }
                textView3.setText(i2);
            }
            TextView textView4 = this.R4;
            if (textView4 != null) {
                textView4.setAlpha(1.0f);
            }
            ImageView imageView2 = this.Q4;
            if (imageView2 != null) {
                imageView2.setAlpha(1.0f);
            }
        }
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        Integer numLJI = ChatBubbleHelper.LJI(Z2());
        String strLJII = ChatBubbleHelper.LJII(Z2());
        if (strLJII != null) {
            LruCache<String, NinePatchDrawable> lruCache2 = C1748160vU3.LIZ;
            ninePatchDrawableLIZJ = C1748160vU3.LIZJ(strLJII, Z2().isSelf());
        } else {
            ninePatchDrawableLIZJ = null;
        }
        if (numLJI != null && ninePatchDrawableLIZJ != null) {
            k4(numLJI.intValue());
        } else {
            o4();
        }
        T t2 = this.v2;
        if (t2 != null && !t2.LIZIZ() && C20456814uR.LIZIZ(Z2())) {
            Lazy lazy = IMOnceViewMsgHelper.LIZ;
            IMOnceViewMsgHelper.LIZIZ(Z2(), null);
        }
        if (C539450Kyy.LIZJ(Z2())) {
            Set<String> set = C559610LqO.LIZ;
            C559610LqO.LIZJ(Z2());
        }
    }
}
