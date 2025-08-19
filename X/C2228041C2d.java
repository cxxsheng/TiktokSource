package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228041C2d extends C1C39 {
    @Override // X.C1C39
    public final String LIZLLL(Map<String, ? extends Object> map) {
        return LJFF("getSystemInfoSync");
    }

    public C2228041C2d(C1C36 c1c36) {
        super(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"getSystemInfo", "getSystemInfoSync"}), c1c36);
    }

    @Override // X.C1C39
    public final String LIZ(String str) {
        if (TextUtils.equals(str, "getSystemInfoSync")) {
            return SyncSampleEntry.TYPE;
        }
        return "async";
    }

    public final String LJFF(String str) throws JSONException {
        Context contextLIZ = this.LIZIZ.LIZ();
        int screenWidth = (int) (DevicesUtil.getScreenWidth(contextLIZ) / DevicesUtil.getPixelRadio(contextLIZ));
        int screenHeight = (DevicesUtil.getScreenHeight(contextLIZ) * screenWidth) / DevicesUtil.getScreenWidth(contextLIZ);
        IBdpService service = BdpManager.getInst().getService(BdpInfoService.class);
        Intrinsics.checkExpressionValueIsNotNull(service, "BdpManager.getInst().get…pInfoService::class.java)");
        BdpHostInfo hostInfo = ((BdpInfoService) service).getHostInfo();
        Intrinsics.checkExpressionValueIsNotNull(hostInfo, "BdpManager.getInst().get…ice::class.java).hostInfo");
        String appName = hostInfo.getAppName();
        JSONObject jSONObject = new JSONObject();
        String system = DevicesUtil.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "DevicesUtil.getSystem()");
        jSONObject.put("system", StringsKt__StringsKt.trim((CharSequence) system).toString());
        jSONObject.put("platform", DevicesUtil.getPlatform());
        jSONObject.put(Constants.PHONE_BRAND, DevicesUtil.getBrand());
        jSONObject.put("model", DevicesUtil.getModel());
        jSONObject.put("version", DevicesUtil.getVersion(contextLIZ));
        jSONObject.put("appName", appName);
        jSONObject.put("screenWidth", screenWidth);
        jSONObject.put("screenHeight", screenHeight);
        jSONObject.put("windowWidth", screenWidth);
        jSONObject.put("windowHeight", screenHeight);
        jSONObject.put("pixelRatio", Float.valueOf(DevicesUtil.getPixelRadio(contextLIZ)));
        C1C39.LJ(str, jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "result.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // X.C1C39
    public final void LIZJ(Map<String, ? extends Object> map, final InterfaceC1809530x52 interfaceC1809530x52) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.1C2e
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strLJFF = this.a.LJFF("getSystemInfo");
                InterfaceC1809530x52 interfaceC1809530x522 = interfaceC1809530x52;
                if (interfaceC1809530x522 != null) {
                    interfaceC1809530x522.invoke(strLJFF);
                }
            }
        });
    }
}
