package Y;

import X.C18WZ;
import X.C21380918f6;
import X.C21383418fV;
import X.C21502818yl;
import X.C21505818zF;
import X.C21506318zK;
import X.InterfaceC21381318fA;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TimingHandler;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.excitingvideo.sdk.ExcitingVideoNativeFragmentV2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ARunnableS44S1200000_44 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS44S1200000_44 aRunnableS44S1200000_44) {
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aRunnableS44S1200000_44.l1;
        View this_setSafeArea = (View) aRunnableS44S1200000_44.l2;
        String marginDirection = aRunnableS44S1200000_44.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_setSafeArea, "$this_setSafeArea");
        Intrinsics.checkNotNullParameter(marginDirection, "$marginDirection");
        if (((Number) this$0.f.getValue()).intValue() > 0) {
            ViewGroup.LayoutParams layoutParams = this_setSafeArea.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (Intrinsics.areEqual(marginDirection, "SAFE_AREA_TOP")) {
                layoutParams2.topMargin = ((Number) this$0.f.getValue()).intValue();
            } else if (Intrinsics.areEqual(marginDirection, "SAFE_AREA_BOTTOM")) {
                layoutParams2.bottomMargin = ((Number) this$0.f.getValue()).intValue();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this_setSafeArea, layoutParams2);
        }
    }

    public static final void run$1(ARunnableS44S1200000_44 aRunnableS44S1200000_44) throws JSONException {
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS44S1200000_44.l1;
        String componentId = aRunnableS44S1200000_44.s0;
        C21505818zF mannorContextHolder = (C21505818zF) aRunnableS44S1200000_44.l2;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(componentId, "$componentId");
        Intrinsics.checkNotNullParameter(mannorContextHolder, "$mannorContextHolder");
        JSONObject jSONObjectPut = new JSONObject().put("target_views", new JSONArray(new String[]{C21502818yl.LIZLLL(mannorContextHolder, componentId)})).put("animation", "up_in");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(TARGET_…   .put(ANIMATION, UP_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
    }

    public static final void run$2(ARunnableS44S1200000_44 aRunnableS44S1200000_44) throws JSONException {
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS44S1200000_44.l1;
        String componentId = aRunnableS44S1200000_44.s0;
        C21505818zF mannorContextHolder = (C21505818zF) aRunnableS44S1200000_44.l2;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(componentId, "$componentId");
        Intrinsics.checkNotNullParameter(mannorContextHolder, "$mannorContextHolder");
        JSONObject jSONObjectPut = new JSONObject().put("target_views", new JSONArray(new String[]{C21502818yl.LIZLLL(mannorContextHolder, componentId)})).put("animation", "down_in");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(TARGET_… .put(ANIMATION, DOWN_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
    }

    public static final void run$3(ARunnableS44S1200000_44 aRunnableS44S1200000_44) {
        Map<String, Object> map;
        Object objCreateFailure;
        int i;
        C21380918f6 this$0 = (C21380918f6) aRunnableS44S1200000_44.l1;
        byte[] bArr = (byte[]) aRunnableS44S1200000_44.l2;
        String templateUrl = aRunnableS44S1200000_44.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(templateUrl, "$templateUrl");
        C21383418fV c21383418fV = this$0.LIZLLL;
        if (c21383418fV == null || (map = c21383418fV.LJII()) == null) {
            map = new HashMap<>();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject(this$0.LIZ.LIZJ);
            Map<String, Object> map2 = this$0.LJFF;
            if (map2 != null) {
                ExtensionsKt.putAll(jSONObject2, map2);
            }
            TimingHandler.ExtraTimingInfo extraTimingInfo = this$0.LIZIZ;
            if (extraTimingInfo != null) {
                jSONObject2.put("containerInitTime", extraTimingInfo.mContainerInitStart);
            }
            jSONObject.put("feed_creative_data", jSONObject2);
            map.put("lynx_raw_data", jSONObject);
            if (C18WZ.LJIJ == 0) {
                i = 1;
            } else {
                i = 0;
            }
            map.put("is_hot_launch", Integer.valueOf(i));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.inn27.SplashLynxManager", "getGlobalProps", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generate global info failed, ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            SplashAdLogger.aLogE$default(splashAdLogger, "SplashCreative", StringBuilderCache.release(sb), 0L, 4, null);
        }
        Map map3 = new HashMap();
        LynxView lynxView = this$0.LIZJ;
        if (lynxView != null) {
            lynxView.updateGlobalProps(map);
            lynxView.renderTemplateWithBaseUrl(bArr, map3, templateUrl);
            lynxView.setExtraTiming(this$0.LIZIZ);
            InterfaceC21381318fA interfaceC21381318fA = this$0.LJ;
            if (interfaceC21381318fA != null) {
                interfaceC21381318fA.LIZIZ(lynxView);
            }
        }
    }

    public ARunnableS44S1200000_44(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
