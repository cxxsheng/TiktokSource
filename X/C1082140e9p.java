package X;

import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0e9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082140e9p extends AbstractC1081750e9C {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c4  */
    @Override // X.AbstractC1081750e9C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(com.ss.android.ugc.aweme.im.service.model.IMContact r5) {
        /*
            r4 = this;
            java.lang.String r0 = "contact"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.i2(r5)
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.share.sharelist.contacts.IMShareFakeMoreContact
            if (r0 != 0) goto Ld
            return
        Ld:
            android.view.View r0 = r4.itemView
            r2 = 2131400556(0x7f0a976c, float:1.842197E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            android.widget.TextView r3 = (android.widget.TextView) r3
            android.view.View r0 = r4.itemView
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131838125(0x7f1144ad, float:1.9309464E38)
            java.lang.String r0 = r1.getString(r0)
            r3.setText(r0)
            X.0eMT r0 = com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp.LIZ
            X.0eAC r0 = r4.a
            boolean r1 = r0.LJJI
            java.lang.String r0 = r0.LJIIL
            boolean r0 = com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp.LIZJ(r0, r1)
            if (r0 != 0) goto L51
            X.0e8c r0 = com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelMoreBtnExp.LIZ()
            java.lang.Boolean r1 = r0.LIZJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L51
            X.0e8c r0 = com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelMoreBtnExp.LIZ()
            java.lang.String r0 = r0.LIZ()
            r3.setText(r0)
        L51:
            X.0eAC r1 = r4.a
            boolean r0 = r1.LJIILLIIL
            if (r0 == 0) goto L8f
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMSharePanelMoreBtnStyleExp.LIZ()
            if (r0 != 0) goto L88
            X.0eAC r0 = r4.a
            boolean r1 = r0.LJJI
            java.lang.String r0 = r0.LJIIL
            boolean r0 = com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp.LIZJ(r0, r1)
            if (r0 != 0) goto L88
            r0 = 2131253650(0x7f085992, float:1.8124008E38)
            r4.j2(r5, r0)
        L6f:
            android.view.View r0 = r4.itemView
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            android.view.View r0 = r4.itemView
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131103945(0x7f0610c9, float:1.782037E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            r2.setTextColor(r0)
            return
        L88:
            r0 = 2131253653(0x7f085995, float:1.8124014E38)
            r4.j2(r5, r0)
            goto L6f
        L8f:
            boolean r0 = r1.LJIIZILJ
            if (r0 == 0) goto Lcb
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMSharePanelMoreBtnStyleExp.LIZ()
            if (r0 != 0) goto Lc4
            X.0eAC r0 = r4.a
            boolean r1 = r0.LJJI
            java.lang.String r0 = r0.LJIIL
            boolean r0 = com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp.LIZJ(r0, r1)
            if (r0 != 0) goto Lc4
            r0 = 2131253651(0x7f085993, float:1.812401E38)
            r4.j2(r5, r0)
        Lab:
            android.view.View r0 = r4.itemView
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            android.view.View r0 = r4.itemView
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131103951(0x7f0610cf, float:1.7820383E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            r2.setTextColor(r0)
            return
        Lc4:
            r0 = 2131253654(0x7f085996, float:1.8124016E38)
            r4.j2(r5, r0)
            goto Lab
        Lcb:
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMSharePanelMoreBtnStyleExp.LIZ()
            if (r0 != 0) goto Le4
            X.0eAC r0 = r4.a
            boolean r1 = r0.LJJI
            java.lang.String r0 = r0.LJIIL
            boolean r0 = com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp.LIZJ(r0, r1)
            if (r0 != 0) goto Le4
            r0 = 2131253649(0x7f085991, float:1.8124006E38)
            r4.j2(r5, r0)
            return
        Le4:
            r0 = 2131253652(0x7f085994, float:1.8124012E38)
            r4.j2(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1082140e9p.i2(com.ss.android.ugc.aweme.im.service.model.IMContact):void");
    }

    public final void j2(IMContact iMContact, int i) {
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.icon);
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageResource(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS37S0200000_24(iMContact, this, 53));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1082140e9p(View itemView, C1034450cuu c1034450cuu, C1082370eAC config, C970203k1 c970203k1) {
        boolean z;
        super(itemView, config, c1034450cuu, c970203k1);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1082370eAC c1082370eAC = this.a;
        if (c1082370eAC.LJI) {
            C1089980eMT c1089980eMT = IMAbSharePanelVerticalExp.LIZ;
            if (!IMAbSharePanelVerticalExp.LIZJ(c1082370eAC.LJIIL, c1082370eAC.LJJI)) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!ZoomUtils.LJIIIZ(context)) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.icon);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_desc);
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (platformAbility.getShare().enableElderMode()) {
                        View itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        C1856690yJ6.LIZJ(itemView2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 123, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                        if (textView != null) {
                            C1856690yJ6.LIZIZ(textView, Float.valueOf(18.0f));
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            C1856690yJ6.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                        }
                        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        return;
                    }
                    float bigFontScale = platformAbility.getShare().getBigFontScale();
                    if (bigFontScale == platformAbility.getFont().LIZLLL()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (this.a.LJIJ) {
                            View view = this.itemView;
                            if (view != null) {
                                C1856690yJ6.LIZJ(view, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 11);
                            }
                        } else {
                            View view2 = this.itemView;
                            if (view2 != null) {
                                C1856690yJ6.LIZJ(view2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 109, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                C1856690yJ6.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                            }
                            MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        if (textView == null) {
                            return;
                        }
                        C1856690yJ6.LIZIZ(textView, Float.valueOf(14.0f));
                        return;
                    }
                    if (bigFontScale != platformAbility.getFont().LJ()) {
                        return;
                    }
                    if (this.a.LJIJ) {
                        View view3 = this.itemView;
                        if (view3 != null) {
                            C1856690yJ6.LIZJ(view3, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 11);
                        }
                        if (textView == null) {
                            return;
                        }
                        C1856690yJ6.LIZIZ(textView, Float.valueOf(14.0f));
                        return;
                    }
                    if (textView != null) {
                        C1856690yJ6.LIZIZ(textView, Float.valueOf(15.0f));
                    }
                    View itemView3 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                    C1856690yJ6.LIZJ(itemView3, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 111, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        C1856690yJ6.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                    }
                    MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
        }
    }
}
