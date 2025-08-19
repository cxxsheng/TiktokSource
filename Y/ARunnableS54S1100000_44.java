package Y;

import X.C0W45;
import X.C1571770qtY;
import X.C18WZ;
import X.C18XL;
import X.C18XO;
import X.C18Y0;
import X.C21348318Zq;
import X.C21367518cw;
import X.C21377918ec;
import X.C21378118ee;
import X.C21481418vJ;
import X.C21481518vK;
import X.C21506318zK;
import X.C21600919Yu;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ARunnableS54S1100000_44 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    public static final void run$4(ARunnableS54S1100000_44 aRunnableS54S1100000_44) {
        ExcitingSdkMonitorUtils.monitorSDKCallbackError(aRunnableS54S1100000_44.s0, (BaseAd) aRunnableS54S1100000_44.l1);
    }

    public static final void run$6(ARunnableS54S1100000_44 aRunnableS54S1100000_44) {
        RewardLogUtils.aLogError(aRunnableS54S1100000_44.s0, (Throwable) aRunnableS54S1100000_44.l1);
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException, JSONException, IOException, SecurityException, IllegalArgumentException {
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
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS54S1100000_44 aRunnableS54S1100000_44) {
        C18Y0 it = (C18Y0) aRunnableS54S1100000_44.l1;
        String str = aRunnableS54S1100000_44.s0;
        Intrinsics.checkNotNullParameter(it, "$it");
        it.erase(str);
    }

    public static final void run$8(ARunnableS54S1100000_44 aRunnableS54S1100000_44) {
        String str = aRunnableS54S1100000_44.s0;
        Map map = (Map) aRunnableS54S1100000_44.l1;
        IAdEventDepend iAdEventDepend = (IAdEventDepend) C1571770qtY.a.getService(IAdEventDepend.class);
        if (iAdEventDepend != null) {
            iAdEventDepend.onEventV3(str, new JSONObject(map));
        }
    }

    public static final void run$10(ARunnableS54S1100000_44 aRunnableS54S1100000_44) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        C21377918ec this$0 = (C21377918ec) aRunnableS54S1100000_44.l1;
        String videoUrl = aRunnableS54S1100000_44.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(videoUrl, "$videoUrl");
        C21378118ee c21378118ee = this$0.b;
        c21378118ee.getClass();
        c21378118ee.LIZIZ.setDataSource(videoUrl);
        c21378118ee.LIZ = 1;
        c21378118ee.LIZIZ.setVideoScalingMode(2);
        C21378118ee c21378118ee2 = this$0.b;
        c21378118ee2.LIZ = 3;
        c21378118ee2.LIZIZ.prepareAsync();
    }

    public static final void run$2(ARunnableS54S1100000_44 aRunnableS54S1100000_44) throws JSONException {
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS54S1100000_44.l1;
        String componentId = aRunnableS54S1100000_44.s0;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(componentId, "$componentId");
        JSONObject jSONObjectPut = new JSONObject().put("target_views", new JSONArray(new String[]{componentId})).put("animation", "right_in");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(TARGET_….put(ANIMATION, RIGHT_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
    }

    public static final void run$5(ARunnableS54S1100000_44 aRunnableS54S1100000_44) throws JSONException {
        C21481518vK this$0 = (C21481518vK) aRunnableS54S1100000_44.l1;
        String viewStatus = aRunnableS54S1100000_44.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(viewStatus, "$viewStatus");
        C21481418vJ c21481418vJ = this$0.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewStatus", viewStatus);
        c21481418vJ.getClass();
        IJsBridge iJsBridge = c21481418vJ.LIZIZ;
        if (iJsBridge != null) {
            iJsBridge.sendJsEvent("sendPreloadEvent", jSONObject);
        }
    }

    public static final void run$0(ARunnableS54S1100000_44 aRunnableS54S1100000_44) {
        C21367518cw this$0 = (C21367518cw) aRunnableS54S1100000_44.l1;
        String str = aRunnableS54S1100000_44.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b = C21348318Zq.LIZJ(str, this$0.getMeasuredWidth(), this$0.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        this$0.c = new RectF(0.0f, 0.0f, this$0.getMeasuredWidth(), this$0.getMeasuredHeight());
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, 0.0f, this$0.getMeasuredWidth(), this$0.getMeasuredHeight()), this$0.getRadius(), this$0.getRadius(), Path.Direction.CW);
        this$0.d = path;
        this$0.invalidate();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void run$3(ARunnableS54S1100000_44 aRunnableS54S1100000_44) {
        View view;
        C21600919Yu c21600919Yu = (C21600919Yu) aRunnableS54S1100000_44.l1;
        String str = aRunnableS54S1100000_44.s0;
        c21600919Yu.getClass();
        str.getClass();
        switch (str.hashCode()) {
            case -213371911:
                if (!str.equals("video_open_comment_dialog") || (view = c21600919Yu.u) == null) {
                    return;
                }
                view.callOnClick();
                return;
            case 281945252:
                if (!str.equals("show_festival_activity_icon")) {
                    return;
                }
                break;
            case 350216171:
                if (!str.equals("on_page_selected")) {
                    return;
                }
                break;
            default:
                return;
        }
        HashMap map = new HashMap();
        if (str.equals("show_festival_activity_icon")) {
            map.put("isInActivityState", Boolean.valueOf(C0W45.LIZLLL()));
        }
        c21600919Yu.LJIJI(map);
    }

    public static final void run$7(ARunnableS54S1100000_44 aRunnableS54S1100000_44) {
        C18XL c18xl = (C18XL) aRunnableS54S1100000_44.l1;
        String str = aRunnableS54S1100000_44.s0;
        c18xl.getClass();
        try {
            HashMap<String, Object> map = new HashMap<>(1);
            HashMap<String, Object> map2 = new HashMap<>(1);
            if (!TextUtils.isEmpty(str)) {
                map.put("log_extra", str);
            }
            map2.put("action", Long.valueOf(c18xl.p));
            C18XO.LIZ().LIZLLL(null, 84378473382L, "udp_stop", map, map2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.spl3", "lam58buf5", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static final void run$9(ARunnableS54S1100000_44 aRunnableS54S1100000_44) {
        HashMap params = (HashMap) aRunnableS54S1100000_44.l1;
        String eventName = aRunnableS54S1100000_44.s0;
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(eventName, "$eventName");
        IAdEventDepend iAdEventDepend = (IAdEventDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAdEventDepend.class, null, 2, null);
        if (iAdEventDepend != null) {
            params.put("params_for_special", "unify_ad_sdk");
            String str = C18WZ.LIZ;
            params.put("sdk_version", "3.1.34-rc.2");
            String strLIZIZ = C18WZ.LIZ().LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            params.put(Constants.APP_ID, strLIZIZ);
            iAdEventDepend.onEventV3(eventName, new JSONObject(params));
        }
    }

    public ARunnableS54S1100000_44(C21481518vK c21481518vK, int i) {
        this.$t = i;
        this.l1 = c21481518vK;
        this.s0 = "click";
    }

    public ARunnableS54S1100000_44(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
