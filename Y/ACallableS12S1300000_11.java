package Y;

import X.C0IYX;
import X.C482270Iow;
import X.C482790Ipm;
import X.C483160IqN;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.util.InteractStartUpModeHelper;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppInitParam;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.event.BdpLoadFailedType;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.tt.miniapp.mmkv.KVUtil;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ACallableS12S1300000_11 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS12S1300000_11 aCallableS12S1300000_11) {
        int i;
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("root", aCallableS12S1300000_11.s0);
        if (((Ref.BooleanRef) aCallableS12S1300000_11.l1).element) {
            i = 2;
        } else {
            i = 0;
        }
        extraBuilder.kv("pkg_type", Integer.valueOf(i));
        extraBuilder.kv("meta_type", Integer.valueOf(((MiniAppFileDao) aCallableS12S1300000_11.l2).metaInfo.fromType));
        extraBuilder.kv("request_type", 0);
        extraBuilder.kv("url", ((Ref.ObjectRef) aCallableS12S1300000_11.l3).element);
        extraBuilder.kv("pkg_compress_type", 1);
        return extraBuilder.build();
    }

    public static final Object call$0(ACallableS12S1300000_11 aCallableS12S1300000_11) throws Exception {
        String strLIZIZ;
        C0IYX c0iyx = (C0IYX) aCallableS12S1300000_11.l3;
        String str = aCallableS12S1300000_11.s0;
        BdpStartUpParam bdpStartUpParam = (BdpStartUpParam) aCallableS12S1300000_11.l1;
        BdpAppStatusListener bdpAppStatusListener = (BdpAppStatusListener) aCallableS12S1300000_11.l2;
        c0iyx.getClass();
        if (!ProcessUtil.isMainProcess(BdpBaseApp.getApplication())) {
            BdpLogger.e("InteractGame", "Process error");
            int monitorStatus = ErrorCode.MAIN.SCHEME_NULL_ERROR.getMonitorStatus();
            if (bdpAppStatusListener != null) {
                bdpAppStatusListener.onLaunchFinish(monitorStatus, "schemaInfo is null", null);
            }
        } else {
            final SchemaInfo schemaInfo = SchemaInfo.parse(str);
            if (schemaInfo == null) {
                BdpLogger.e("InteractGame", "schemaInfo is null");
                int monitorStatus2 = ErrorCode.MAIN.SCHEME_NULL_ERROR.getMonitorStatus();
                if (bdpAppStatusListener != null) {
                    bdpAppStatusListener.onLaunchFinish(monitorStatus2, "schemaInfo is null", null);
                    return null;
                }
            } else if (bdpStartUpParam == null) {
                int monitorStatus3 = ErrorCode.MAIN.START_MODE_ERROR.getMonitorStatus();
                if (bdpAppStatusListener != null) {
                    bdpAppStatusListener.onLaunchFinish(monitorStatus3, "startUpParam is null", null);
                    return null;
                }
            } else {
                if (!C483160IqN.LIZ.LIZ(new MiniAppInitParam("InteractGame_open", bdpStartUpParam, schemaInfo))) {
                    BdpLogger.e("InteractGame", "minigame init failed");
                    int monitorStatus4 = ErrorCode.MAIN.SDK_INIT_ERROR.getMonitorStatus();
                    if (bdpAppStatusListener != null) {
                        bdpAppStatusListener.onLaunchFinish(monitorStatus4, "interact game init failed", null);
                    }
                    ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(bdpStartUpParam.getRouteId(), BdpLoadFailedType.OtherFailed.INSTANCE, "interact game init failed", null);
                    return null;
                }
                if (TextUtils.isEmpty(schemaInfo.getAppId())) {
                    BdpLogger.e("InteractGame", "scheme is not ok, appId is null");
                    EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_init_result", null, schemaInfo, null, C482270Iow.LIZ);
                    builder.lazyParamsProvider(new BdpAppEvent.ParamsProvider() { // from class: X.0Ipk
                        public final /* synthetic */ String LIZIZ = null;
                        public final /* synthetic */ String LIZJ = null;
                        public final /* synthetic */ String LIZLLL = null;
                        public final /* synthetic */ String LJ = null;
                        public final /* synthetic */ long LJFF = 0;
                        public final /* synthetic */ String LJI = "fail";
                        public final /* synthetic */ String LJII = "app_id is empty";

                        @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.ParamsProvider
                        public final JSONObject getParams() throws JSONException {
                            JSONObject commonParams = EcoCoreEvent.Companion.getCommonParams(null, schemaInfo, null, null);
                            try {
                                if (!TextUtils.isEmpty(this.LIZIZ)) {
                                    commonParams.put("mp_id", this.LIZIZ);
                                }
                                if (!TextUtils.isEmpty(this.LIZJ)) {
                                    commonParams.put("launch_from", this.LIZJ);
                                }
                                if (!TextUtils.isEmpty(this.LIZLLL)) {
                                    commonParams.put(Scene.SCENE_SERVICE, this.LIZLLL);
                                }
                                if (!TextUtils.isEmpty(this.LJ)) {
                                    commonParams.put("sub_scene", this.LJ);
                                }
                                commonParams.put("_param_for_special", "micro_app");
                                commonParams.put("duration", this.LJFF);
                                commonParams.put("result_type", this.LJI);
                                commonParams.put("error_msg", this.LJII);
                                commonParams.put("base_bundle_duration", MiniAppBaseBundleManager.getInitDuration());
                                return commonParams;
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.ev.InteractLaunchCoreEvent$mpInitResult$1", "gp", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return commonParams;
                            }
                        }
                    });
                    builder.flush();
                    int monitorStatus5 = ErrorCode.MAIN.SCHEME_APPID_NULL.getMonitorStatus();
                    if (bdpAppStatusListener != null) {
                        bdpAppStatusListener.onLaunchFinish(monitorStatus5, "app_id is empty", null);
                        return null;
                    }
                } else {
                    BdpBaseApp.getApplication();
                    MiniAppVersionHelper.INSTANCE.getClass();
                    MiniAppVersionHelper.LIZIZ(schemaInfo, null);
                    if (schemaInfo.getVersionType() == SchemaInfo.VersionType.current) {
                        String string = KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), "MiniAppOpenAppVersionTypeFile").getString(schemaInfo.getAppId(), "none");
                        SchemaInfo.VersionType versionType = SchemaInfo.VersionType.latest;
                        if (TextUtils.equals(string, versionType.name())) {
                            SchemaInfo.Builder builder2 = new SchemaInfo.Builder(schemaInfo);
                            builder2.versionType(versionType);
                            SchemaInfo schemaInfoBuild = builder2.build();
                            if (schemaInfoBuild != null) {
                                schemaInfo = schemaInfoBuild;
                            }
                        }
                    }
                    if (bdpStartUpParam.getAppContainer() == null) {
                        strLIZIZ = InteractStartUpModeHelper.LIZIZ(bdpStartUpParam, schemaInfo, 3);
                    } else {
                        strLIZIZ = "host";
                    }
                    bdpStartUpParam.setStartMode(strLIZIZ);
                    C482790Ipm.LIZ(schemaInfo, bdpStartUpParam, bdpAppStatusListener);
                    return null;
                }
            }
        }
        return null;
    }

    public ACallableS12S1300000_11(Object obj, String str, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l3 = obj;
        this.s0 = str;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
