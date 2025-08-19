package X;

import android.app.Application;
import android.content.SharedPreferences;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.netapi.apt.meta.service.BatchMetaParams;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472530IYe {
    public static Chain<MetaInfo> LIZJ(String str) {
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(str);
        return MiniAppMetaLoader.loadStartUpMeta(HostAppInfoUtil.getHostApplication(), builder.build(), TriggerType.jump_single).map(new ICnCall() { // from class: X.0IYh
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                return obj;
            }
        });
    }

    public static Chain<List<MetaInfo>> LIZIZ(Collection<String> collection) {
        if (collection.isEmpty()) {
            return Chain.simple(new ArrayList());
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        BatchMetaParams batchMetaParams = new BatchMetaParams(SchemaInfo.VersionType.current.name(), jSONArray.toString());
        Pair<String, String> dyeRequestTagHeader = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getDyeRequestTagHeader(false);
        if (dyeRequestTagHeader != null) {
            HashMap map = new HashMap();
            batchMetaParams.headers = map;
            map.put(dyeRequestTagHeader.first, dyeRequestTagHeader.second);
        }
        return new MiniAppMetaRequester(hostApplication, TriggerType.jump_batch).requestMiniAppBatchMeta(batchMetaParams).certain((ICertainCall<List<MiniAppMetaInfo>, N>) new ICertainCall<List<MiniAppMetaInfo>, List<MetaInfo>>() { // from class: X.0IYd
            @Override // com.bytedance.bdp.appbase.chain.ICertainCall
            public final List<MetaInfo> call(List<MiniAppMetaInfo> list, Throwable th, Flow flow) {
                return new ArrayList(list);
            }
        });
    }

    public static void LIZ(final BdpAppContext bdpAppContext, final String str) {
        final boolean[] zArr = new boolean[1];
        Chain<Object> chainCreate = Chain.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        builder.group(((UserInfoManager) bdpAppContext.getService(UserInfoManager.class)).getSingleGroupId());
        chainCreate.postOnTask(builder);
        chainCreate.join(new IJoinCall() { // from class: X.0IYf
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain call(Object obj, Flow flow) {
                String str2 = str;
                boolean[] zArr2 = zArr;
                BdpAppContext bdpAppContext2 = bdpAppContext;
                if (str2 != null) {
                    zArr2[0] = true;
                    return Chain.simple(str2);
                }
                return ((UserInfoManager) bdpAppContext2.getService(UserInfoManager.class)).fetchOpenId(zArr2).map(new ICnCall() { // from class: X.0IYg
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final Object call(Object obj2, Flow flow2) {
                        return ((NetResult) obj2).data;
                    }
                });
            }
        }).map((ICnCall<N, N>) new ICnCall<String, String>() { // from class: X.0J4P
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final String call(String str2, Flow flow) throws JSONException {
                String str3 = str2;
                C0J4R c0j4r = new C0J4R(bdpAppContext);
                SharedPreferencesC490270J4k sharedPreferencesC490270J4k = C0J4R.LIZIZ;
                String string = "";
                if (sharedPreferencesC490270J4k != null) {
                    string = sharedPreferencesC490270J4k.getString("mg_guide_data", "");
                }
                C0J4N c0j4nLIZLLL = C0J4N.LIZLLL(bdpAppContext, string);
                C0J4N.LIZJ(new C0J4N(), c0j4nLIZLLL, -2);
                if (!zArr[0]) {
                    SharedPreferences.Editor editorLIZIZ = c0j4r.LIZIZ();
                    if (editorLIZIZ != null) {
                        editorLIZIZ.putBoolean("mg_guide_visited", true);
                    }
                    c0j4r.LJFF(str3);
                    c0j4r.LIZJ(c0j4nLIZLLL.toString());
                    c0j4r.LIZ();
                    AppBrandLogger.d("_MG_Req", "removeGuideData Update Visitor Visited");
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("index", 1);
                    jSONObject.put("open_id", str3);
                    jSONObject.put("mp_id", bdpAppContext.getAppInfo().getAppId());
                    jSONObject.put("aid", HostAppInfoUtil.getInstance().getAppId());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.com.MGRequestUtil$6", "cal", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (new C477550IhK(BdpNetworkManager.with(HostAppInfoUtil.getHostApplication()).postJson(bdpAppContext, "https://minigame.zijieapi.com/mgplatform/api/apps/reddot", BdpFromSource.merge, jSONObject).stringBody()).LIZ().optInt("error") != 0) {
                    AppBrandLogger.w("_MG_Req", "removeGuideData Post Guide Data Failed");
                }
                c0j4r.LJFF(str3);
                c0j4r.LIZJ(c0j4nLIZLLL.toString());
                c0j4r.LIZ();
                AppBrandLogger.d("_MG_Req", "removeGuideData Update Cache");
                return str3;
            }
        }).start();
    }
}
