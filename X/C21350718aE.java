package X;

import Y.ATListenerS649S0100000_44;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashGestureMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.view.BDASplashBlingRoundLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ad.splash.core.ui.delegate.SplashAdButtonTouchDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18aE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21350718aE extends AbstractC21338218Vt {
    @Override // X.AbstractC21338218Vt
    public final String LIZJ() {
        return "AwemeWaveStyleHelper";
    }

    @Override // X.AbstractC21338218Vt
    public final int LIZLLL() {
        return LivePhotoEditExperiments.DEFAULT;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.18aB, X.18aC, java.lang.Object] */
    @Override // X.AbstractC21338218Vt
    public final void LJ(final C18Y5 styleContext) {
        AwemeSplashInfo.ClickArea clickArea;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C21355518b0 c21355518b0;
        View.OnTouchListener c21351018aH;
        Object objCreateFailure;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        final C21351418aL c21351418aL = new C21351418aL(styleContext.LIZ);
        Aweme aweme = styleContext.LIZIZ;
        c21351418aL.LIZIZ = aweme;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            clickArea = splashInfo.getClickArea();
        } else {
            clickArea = null;
        }
        c21351418aL.LJ = clickArea;
        AwemeSplashMask root = styleContext.LIZ;
        Aweme aweme2 = styleContext.LIZIZ;
        final ?? r6 = new InterfaceC21350518aC() { // from class: X.18aB
            public final Map<String, String> LIZ = new LinkedHashMap();

            @Override // X.InterfaceC21350518aC
            public final void LIZ() {
                this.LIZ.put("click_area", "button_hot_area");
            }

            @Override // X.InterfaceC21351218aJ
            public final void LIZIZ(float f, float f2) {
                styleContext.LJI.LIZ().LIZ(f, f2, null, null);
                Runnable runnableLIZ = c21351418aL.LIZ();
                if (runnableLIZ != null) {
                    runnableLIZ.run();
                }
            }

            @Override // X.InterfaceC21351218aJ
            public final void LIZJ(float f, float f2, HashMap map, HashMap map2) {
                String str = "";
                C21388618gL c21388618gL = (C21388618gL) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(styleContext.LIZ, R.id.yqh);
                if (c21388618gL != null && c21388618gL.LIZ(f, f2)) {
                    str = "button";
                }
                styleContext.LJI.LIZ().LIZJ(f, f2, str, this.LIZ, null);
            }
        };
        Intrinsics.checkNotNullParameter(root, "root");
        RelativeLayout clickAreaRoot = C2234108iO.LIZ(root);
        final Rect rect = new Rect();
        Intrinsics.checkNotNullParameter(clickAreaRoot, "clickAreaRoot");
        final C21388618gL c21388618gL = new C21388618gL(clickAreaRoot.getContext());
        c21388618gL.setId(R.id.yqh);
        SceneContextHookUtil.setViewInvokePoint(c21388618gL, "com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashClickAreaUtil.addWaveBgView()");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c21388618gL, layoutParams);
        c21388618gL.setVisibility(4);
        clickAreaRoot.addView(c21388618gL);
        LayoutInflater.from(clickAreaRoot.getContext()).inflate(R.layout.__res_0x7f0d2104, clickAreaRoot);
        final BDASplashBlingRoundLayout bDASplashBlingRoundLayout = (BDASplashBlingRoundLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.bpb);
        if (bDASplashBlingRoundLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.iv5)) != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._1x2_res_0x7f0ab589);
            AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme2);
            if (awemeSplashInfoLJIILLIIL != null && awemeSplashInfoLJIILLIIL.getClickArea() != null) {
                String sensitivityInfo = awemeSplashInfoLJIILLIIL.getClickArea().getSensitivityInfo();
                if (sensitivityInfo != null && sensitivityInfo.length() != 0) {
                    try {
                        objCreateFailure = C21352118aS.LIZ(new JSONObject(sensitivityInfo));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.co.mas.h.AwemeWaveStyleHelper", "bindWaveStyle", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    c21355518b0 = (C21355518b0) objCreateFailure;
                } else {
                    c21355518b0 = null;
                }
                if (!CommonAdDataBaseUtils.LJJZZIII(aweme2)) {
                    final C21355518b0 c21355518b02 = c21355518b0;
                    c21351018aH = new SplashAdButtonTouchDelegate(bDASplashBlingRoundLayout, rect, c21355518b02) { // from class: X.18aF
                        @Override // com.ss.android.ad.splash.core.ui.delegate.SplashAdButtonTouchDelegate
                        public final void LIZIZ(float f, float f2) {
                            r6.LIZIZ(f, f2);
                        }

                        @Override // com.ss.android.ad.splash.core.ui.delegate.SplashAdButtonTouchDelegate
                        public final void LIZ(float f, float f2) {
                            if (c21388618gL.getVisibility() == 0 && c21388618gL.LIZ(f, f2)) {
                                r6.LIZ();
                            }
                            r6.LIZJ(f, f2, null, null);
                        }
                    };
                } else {
                    c21351018aH = new C21351018aH(bDASplashBlingRoundLayout, rect, c21388618gL, r6);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(root, new ATListenerS649S0100000_44(r6, 0));
                    ((AwemeSplashGestureMask) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.bi9)).setDefaultClickListener(new ALambdaS981S0100000_44((InterfaceC21350518aC) r6, 0));
                }
                c21351418aL.LIZIZ(c21388618gL, bDASplashBlingRoundLayout, clickAreaRoot, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, rect, c21351018aH);
                if (textView != null) {
                    AwemeSplashInfo.ClickArea clickArea2 = awemeSplashInfoLJIILLIIL.getClickArea();
                    String buttonText = clickArea2.getButtonText();
                    if (buttonText.length() > 10) {
                        buttonText = textView.getContext().getString(R.string.__res_0x7f118504, buttonText.substring(0, 9));
                    }
                    textView.setText(buttonText);
                    int titleSize = clickArea2.getTitleSize();
                    if (titleSize > 0) {
                        textView.setTextSize(titleSize);
                    }
                    AwemeSplashInfo.ClickArea.ClickExtraSize clickExtraSize = clickArea2.getClickExtraSize();
                    if (clickExtraSize != null) {
                        rect.set(clickExtraSize.getLeft(), clickExtraSize.getTop(), clickExtraSize.getRight(), clickExtraSize.getBottom());
                        return;
                    }
                    return;
                }
                return;
            }
            bDASplashBlingRoundLayout.setVisibility(8);
        }
    }
}
