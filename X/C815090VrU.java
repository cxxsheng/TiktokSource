package X;

import Y.ACListenerS40S0100000_2;
import Y.ACallableS406S0100000_19;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.services.apm.api.EnsureManager;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.OptimizeCaptionMargin;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRiskModel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.experiment.FeedLeftBottomViewStyleExp;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0VrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815090VrU extends AbstractC792020UvN {
    public final C791740Uuv c;
    public final int d;
    public volatile long e;
    public int f;

    @Override // X.AbstractC792020UvN, X.InterfaceC792060UvR
    public final void LLILZIL() {
        this.e = 0L;
    }

    @Override // X.AbstractC792020UvN, X.InterfaceC792060UvR
    public final void LLLILZ() {
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0V3s
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C815090VrU c815090VrU = this.a;
                c815090VrU.getClass();
                Task.call(new ACallableS406S0100000_19(c815090VrU, 1), MobClickHelper.getExecutorService());
            }
        });
    }

    @Override // X.AbstractC792020UvN, X.InterfaceC792060UvR
    public final void A() {
        Aweme aweme;
        View view;
        LinearLayout linearLayout;
        VideoItemParams videoItemParamsLIZ = C791350UuI.LIZ(this.c);
        if (videoItemParamsLIZ != null && (aweme = videoItemParamsLIZ.getAweme()) != null) {
            InterfaceC818090VwK interfaceC818090VwK = this.a;
            if (interfaceC818090VwK != null) {
                view = interfaceC818090VwK.getView();
            } else {
                view = null;
            }
            if ((view instanceof LinearLayout) && (linearLayout = (LinearLayout) view) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, null);
                linearLayout.setClickable(false);
                C815150Vra.LJ(linearLayout);
                if (C815160Vrb.LIZ(aweme)) {
                    AwemeRiskModel awemeRiskModel = aweme.getAwemeRiskModel();
                    if (awemeRiskModel != null) {
                        C815150Vra.LJI(linearLayout, awemeRiskModel.getContent());
                        C815150Vra.LIZ(awemeRiskModel, linearLayout);
                    }
                } else if (C815160Vrb.LIZIZ(aweme)) {
                    C815150Vra.LIZJ(aweme, linearLayout);
                }
                C815150Vra.LJFF(aweme, videoItemParamsLIZ.getEventType(), linearLayout, new ACListenerS40S0100000_2(this, 19));
                if (FeedLeftBottomViewStyleExp.LIZ() && OptimizeCaptionMargin.LIZ()) {
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && layoutParams != null) {
                        Object tag = linearLayout.getTag(R.id.er2);
                        if (C818070VwI.LIZ(videoItemParamsLIZ)) {
                            if (tag == null) {
                                linearLayout.setTag(R.id.er2, Integer.valueOf(C1214150hak.LIZLLL(linearLayout)));
                            }
                            C1214150hak.LJIIIIZZ(linearLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        } else if (tag instanceof Integer) {
                            C1214150hak.LJIIIIZZ(linearLayout, ((Number) tag).intValue());
                        }
                    }
                }
                if (videoItemParamsLIZ.LJJJJIZL()) {
                    LIZ(0);
                } else {
                    LIZ(1);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC792020UvN, X.InterfaceC792060UvR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLILZLLLI() {
        /*
            r6 = this;
            X.0VwK r0 = r6.a
            if (r0 == 0) goto L97
            android.view.View r3 = r0.getView()
            if (r3 == 0) goto L97
            r2 = 2131413533(0x7f0aca1d, float:1.844829E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r2)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            if (r4 == 0) goto L27
            android.content.res.Resources r1 = r4.getResources()
            r0 = 2131099799(0x7f060097, float:1.7811961E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r4.setImageTintList(r0)
        L27:
            X.19cc r1 = X.C21620319cc.LIZIZ
            X.0ti5 r0 = r1.LIZJ()
            X.0Vrc r0 = r0.LJFF()
            if (r0 == 0) goto Lab
            int r0 = r0.LIZJ
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L39:
            if (r5 == 0) goto L75
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r2)
            if (r4 == 0) goto L75
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            float r1 = r5.floatValue()
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            r2 = 1
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r3.height = r0
            float r1 = r5.floatValue()
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r3.width = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r3)
        L75:
            boolean r0 = com.ss.android.ugc.aweme.experiment.ViewLeakFixV3.LIZ()
            if (r0 == 0) goto L98
            X.0Uuv r0 = r6.c
            X.0UuS r0 = r0.b
            if (r0 == 0) goto L97
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LIZ
            if (r0 == 0) goto L97
            X.0cfr r0 = r0.feedItemFragment
            if (r0 == 0) goto L97
            androidx.lifecycle.Lifecycle r1 = r0.getLifecycle()
        L8d:
            if (r1 == 0) goto L97
            X.0VrW r0 = new X.0VrW
            r0.<init>(r6)
            r1.addObserver(r0)
        L97:
            return
        L98:
            X.0Uuv r0 = r6.c
            X.0UuS r0 = r0.b
            if (r0 == 0) goto L97
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LIZ
            if (r0 == 0) goto L97
            androidx.fragment.app.Fragment r0 = r0.fragment
            if (r0 == 0) goto L97
            androidx.lifecycle.Lifecycle r1 = r0.getLifecycle()
            goto L8d
        Lab:
            boolean r0 = com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption.LIZ()
            if (r0 == 0) goto L75
            X.0thx r0 = r1.dataService()
            X.0UOz r0 = r0.LJFF()
            int r0 = r0.LIZIZ
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C815090VrU.LLLILZLLLI():void");
    }

    public C815090VrU(C791740Uuv bizParams) {
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        this.c = bizParams;
        this.d = 7;
    }

    public final void LIZ(int i) {
        C791750Uuw c791750Uuw;
        ViewGroup viewGroup;
        if (this.f != i && (c791750Uuw = this.c.a) != null && (viewGroup = c791750Uuw.LIZIZ) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ijz);
            this.f = i;
            if (i != 0) {
                if (i == 1) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4le_res_0x7f0ac675);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    ViewGroup viewGroupLIZ = C2146908Mm.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    if (viewGroupLIZ == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    ViewGroup viewGroupLIZ2 = C2146908Mm.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    if (viewGroupLIZ2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLIZ2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                    LayoutParamsExtKt.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    LayoutParamsExtKt.setLayoutMarginBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent() == null) {
                        viewGroupLIZ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewGroupLIZ.indexOfChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2));
                        return;
                    } else {
                        EnsureManager.ensureNotReachHere("warn view not removed");
                        return;
                    }
                }
                return;
            }
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ik__res_0x7f0a3b4d);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ViewGroup viewGroupLIZ3 = C2146908Mm.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            if (viewGroupLIZ3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLIZ3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            LayoutParamsExtKt.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            LayoutParamsExtKt.setLayoutMarginBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent() == null) {
                viewGroup2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                EnsureManager.ensureNotReachHere("warn view not removed");
            }
        }
    }
}
