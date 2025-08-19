package X;

import Y.ACListenerS40S0100000_2;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.services.apm.api.EnsureManager;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.OptimizeCaptionMargin;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRiskModel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.experiment.FeedLeftBottomViewStyleExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0VrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815100VrV extends C818150VwQ {
    public static final /* synthetic */ int d = 0;
    public final int a = 7;
    public volatile long b;
    public int c;

    public final void T(int i) {
        if (isViewInitialized() && this.c != i) {
            View view = getView();
            if ((view instanceof ViewGroup) && view != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ijz);
                this.c = i;
                if (i != 0) {
                    if (i == 1) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4le_res_0x7f0ac675);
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
                        Integer numLJIILIIL = C21620319cc.LIZIZ.LIZJ().LJIILIIL();
                        if (numLJIILIIL != null && numLJIILIIL.intValue() > 0) {
                            LayoutParamsExtKt.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        }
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
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ik__res_0x7f0a3b4d);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                ViewGroup viewGroupLIZ3 = C2146908Mm.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                if (viewGroupLIZ3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLIZ3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                LayoutParamsExtKt.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                LayoutParamsExtKt.setLayoutMarginBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent() == null) {
                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                } else {
                    EnsureManager.ensureNotReachHere("warn view not removed");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c5  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void observeVM(androidx.fragment.app.Fragment r7) {
        /*
            r6 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            super.observeVM(r7)
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r1 = r6.getQContext()
            java.lang.Class<com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM> r0 = com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM.class
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r0 = r1.asyncVmOfFragment(r0, r7)
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = (com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM) r0
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.b
            if (r1 == 0) goto L22
            X.0Via r0 = new X.0Via
            r0.<init>()
            r1.observe(r7, r0)
        L22:
            boolean r0 = r6.isViewInitialized()
            if (r0 == 0) goto Lc4
            android.view.View r1 = r6.getView()
            boolean r0 = r1 instanceof android.view.ViewGroup
            r2 = 0
            if (r0 == 0) goto Lc4
            if (r1 == 0) goto Lc4
            r0 = 2131376919(0x7f0a3b17, float:1.8374028E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r3 = 2131413533(0x7f0aca1d, float:1.844829E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r3)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            if (r5 == 0) goto L57
            android.content.res.Resources r1 = r5.getResources()
            r0 = 2131099799(0x7f060097, float:1.7811961E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r5.setImageTintList(r0)
        L57:
            X.19cc r1 = X.C21620319cc.LIZIZ
            X.0ti5 r0 = r1.LIZJ()
            X.0Vrc r0 = r0.LJFF()
            if (r0 == 0) goto Ld7
            int r0 = r0.LIZJ
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L69:
            if (r5 == 0) goto La8
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r3)
            if (r4 == 0) goto La8
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            if (r3 == 0) goto La5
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
            r2 = r3
        La5:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r2)
        La8:
            X.09G4 r1 = new X.09G4
            r1.<init>(r6)
            boolean r0 = com.ss.android.ugc.aweme.experiment.ViewLeakFixV5.LIZ()
            if (r0 == 0) goto Lc5
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            if (r0 == 0) goto Lc4
            X.0cfr r0 = r0.feedItemFragment
            if (r0 == 0) goto Lc4
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            if (r0 == 0) goto Lc4
            r0.addObserver(r1)
        Lc4:
            return
        Lc5:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            if (r0 == 0) goto Lc4
            androidx.fragment.app.Fragment r0 = r0.fragment
            if (r0 == 0) goto Lc4
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            if (r0 == 0) goto Lc4
            r0.addObserver(r1)
            return
        Ld7:
            boolean r0 = com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption.LIZ()
            if (r0 == 0) goto La8
            X.0thx r0 = r1.dataService()
            X.0UOz r0 = r0.LJFF()
            int r0 = r0.LIZIZ
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C815100VrV.observeVM(androidx.fragment.app.Fragment):void");
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        super.onBindSafe(qModel);
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme == null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) getQuery().find(R.id.ijz).view();
        String eventType = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, null);
        linearLayout.setClickable(false);
        C815150Vra.LJ(linearLayout);
        if (aweme.isAd()) {
            linearLayout.setVisibility(8);
        } else if (C815160Vrb.LIZ(aweme)) {
            AwemeRiskModel awemeRiskModel = aweme.getAwemeRiskModel();
            if (awemeRiskModel != null) {
                C815150Vra.LJI(linearLayout, awemeRiskModel.getContent());
                C815150Vra.LIZ(awemeRiskModel, linearLayout);
            }
        } else if (C815160Vrb.LIZIZ(aweme)) {
            C815150Vra.LIZJ(aweme, linearLayout);
        } else {
            linearLayout.setVisibility(8);
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        }
        C815150Vra.LJFF(aweme, eventType, linearLayout, new ACListenerS40S0100000_2(this, 2119));
        InterfaceC1666610tMW interfaceC1666610tMW = this.videoItemParams.feedShareComponent;
        if (interfaceC1666610tMW != null && interfaceC1666610tMW.o3()) {
            linearLayout.setVisibility(8);
        }
        if (FeedLeftBottomViewStyleExp.LIZ() && OptimizeCaptionMargin.LIZ()) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && layoutParams != null) {
                Object tag = linearLayout.getTag(R.id.er2);
                if (C818070VwI.LIZ(this.videoItemParams)) {
                    if (tag == null) {
                        linearLayout.setTag(R.id.er2, Integer.valueOf(C1214150hak.LIZLLL(linearLayout)));
                    }
                    C1214150hak.LJIIIIZZ(linearLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else if (tag instanceof Integer) {
                    C1214150hak.LJIIIIZZ(linearLayout, ((Number) tag).intValue());
                }
            }
        }
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            if (videoItemParams.LJJJJIZL()) {
                T(0);
            } else {
                T(1);
            }
        }
    }
}
