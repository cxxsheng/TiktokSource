package Y;

import X.C1542440q8F;
import X.C1544500qBZ;
import X.C1548490qI0;
import X.C1561140qcP;
import X.C1564390qhe;
import X.C19567211aF;
import X.C959360axn;
import android.app.Activity;
import com.bytedance.android.ad.data.base.model.extra.CommonExtraParamsBundle;
import com.bytedance.android.ad.sdk.api.applog.IAppLogDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.sif.container.SifContainerActivity;
import com.bytedance.android.sif.container.xscreen.SifXScreenDialogFragment;
import com.bytedance.android.sif.handler.SifPassBackWebInfoHandler;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ARunnableS367S0100000_31 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$2(ARunnableS367S0100000_31 aRunnableS367S0100000_31) {
        SifXScreenDialogFragment.onLoadSuccess$lambda$4((SifXScreenDialogFragment) aRunnableS367S0100000_31.l0);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, UnsupportedEncodingException {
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$6(ARunnableS367S0100000_31 aRunnableS367S0100000_31) {
        IKitViewService kitView = ((BulletContainerView) aRunnableS367S0100000_31.l0).getKitView();
        if (kitView != null) {
            kitView.onShow();
        }
    }

    public static final void run$3(ARunnableS367S0100000_31 aRunnableS367S0100000_31) {
        if (IAdLandPageService.CC.get().showAdLightWebPageView((Activity) aRunnableS367S0100000_31.l0, null, null)) {
            EventBusWrapper.post(new C959360axn());
        }
    }

    public static final void run$4(ARunnableS367S0100000_31 aRunnableS367S0100000_31) {
        IAdLandPageService.CC.get().releaseAdLightWebPage((Activity) aRunnableS367S0100000_31.l0, Integer.valueOf(R.id._0d_res_0x7f0a0474));
    }

    public static final void run$5(ARunnableS367S0100000_31 aRunnableS367S0100000_31) {
        C1564390qhe this$0 = (C1564390qhe) aRunnableS367S0100000_31.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZ.execute(new ARunnableS158S0000000_31(4));
    }

    public static final void run$8(ARunnableS367S0100000_31 aRunnableS367S0100000_31) {
        C1561140qcP this$0 = (C1561140qcP) aRunnableS367S0100000_31.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZIZ.invoke(this$0.LIZLLL);
        this$0.LIZLLL.clear();
    }

    public static final void run$0(ARunnableS367S0100000_31 aRunnableS367S0100000_31) {
        IAppLogDepend iAppLogDepend;
        SifContainerActivity this$0 = (SifContainerActivity) aRunnableS367S0100000_31.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null && c1542440q8F.LIZIZ() && (iAppLogDepend = (IAppLogDepend) BDASdkServiceManager.Companion.getService(IAppLogDepend.class, null)) != null) {
            iAppLogDepend.onResume(this$0);
        }
    }

    public static final void run$1(ARunnableS367S0100000_31 aRunnableS367S0100000_31) {
        IAppLogDepend iAppLogDepend;
        SifContainerActivity this$0 = (SifContainerActivity) aRunnableS367S0100000_31.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null && c1542440q8F.LIZIZ() && (iAppLogDepend = (IAppLogDepend) BDASdkServiceManager.Companion.getService(IAppLogDepend.class, null)) != null) {
            iAppLogDepend.onPause(this$0);
        }
    }

    public static final void run$7(ARunnableS367S0100000_31 aRunnableS367S0100000_31) throws JSONException, UnsupportedEncodingException {
        long jLongValue;
        CommonExtraParamsBundle commonExtraParamsBundle = (CommonExtraParamsBundle) aRunnableS367S0100000_31.l0;
        JSONObject jSONObject = new JSONObject();
        try {
            Long value = ((C1548490qI0) commonExtraParamsBundle).LIZLLL().getValue();
            if (value != null) {
                jLongValue = value.longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject.put("cid", jLongValue);
            JSONArray jSONArray = new JSONArray();
            SifPassBackWebInfoHandler.LIZ.getClass();
            for (String str : ((Map) SifPassBackWebInfoHandler.LIZLLL.getValue()).keySet()) {
                SifPassBackWebInfoHandler.LIZ.getClass();
                String strDecode = URLDecoder.decode(str, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strDecode, "decode(str, \"UTF-8\")");
                jSONArray.put(strDecode);
            }
            jSONObject.put("url_array", jSONArray);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sif.ha.SifPassBackWebInfoHandler", "monitorUrlEmpty$lambda$3", "java/lang/Exception", ProfileManager.VERSION);
            String TAG = SifPassBackWebInfoHandler.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            SifLogger.e(TAG, "monitorUrlEmpty failed", e);
        }
        IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
        if (iMonitorDepend != null) {
            iMonitorDepend.monitorCommonLog("sif_pass_back_web_info_url_empty", jSONObject);
        }
    }

    public ARunnableS367S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
