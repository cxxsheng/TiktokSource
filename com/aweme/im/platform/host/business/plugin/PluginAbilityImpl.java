package com.aweme.im.platform.host.business.plugin;

import X.InterfaceC1325990kV8;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class PluginAbilityImpl implements InterfaceC1325990kV8 {
    public static final PluginAbilityImpl LIZ = new PluginAbilityImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(1));

    @Override // X.InterfaceC1325990kV8
    public final void LIZIZ() {
        ImTask.callInBackground("IMBizServiceUtils_checkInstallPlugin", new Callable() { // from class: X.0l1Z
            @Override // java.util.concurrent.Callable
            public final Object call() {
                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                Intrinsics.checkNotNullExpressionValue(iPluginServiceCreateIPluginServicebyMonsterPlugin, "getService(...)");
                if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("com.ss.android.ugc.aweme.im.biz.plugin")) {
                    if (iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.im.biz.plugin")) {
                        iPluginServiceCreateIPluginServicebyMonsterPlugin.load("com.ss.android.ugc.aweme.im.biz.plugin");
                        IMLog.i("checkPluginInstalled load");
                    } else {
                        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
                        c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.im.biz.plugin";
                        c2219431Bn0.LIZJ = true;
                        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.0Uqm
                            @Override // X.InterfaceC789150Uqk
                            public final /* synthetic */ void onFailed(String str, boolean z, int i) {
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
                                C789140Uqj.LIZ(this, str, z, i);
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
                                C789140Uqj.LIZIZ(this, str, z);
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final void onFailed(String str, boolean z) throws JSONException {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("packageName=");
                                sb.append(str);
                                sb.append(" onFailed");
                                IMLog.i(StringBuilderCache.release(sb));
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("is_success", -1);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("im_biz_plugin_install", jSONObject, "com.ss.android.ugc.aweme.im.utils.IMBizServiceUtils", "com.ss.android.ugc.aweme.im.utils.IMBizServiceUtils", "pluginInstallPoint", "(I)V", "0");
                            }

                            @Override // X.InterfaceC789150Uqk
                            public final void onSuccess(String str, boolean z) throws JSONException {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("packageName=");
                                sb.append(str);
                                sb.append(" onSuccess");
                                IMLog.i(StringBuilderCache.release(sb));
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("is_success", 0);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("im_biz_plugin_install", jSONObject, "com.ss.android.ugc.aweme.im.utils.IMBizServiceUtils", "com.ss.android.ugc.aweme.im.utils.IMBizServiceUtils", "pluginInstallPoint", "(I)V", "0");
                            }
                        };
                        iPluginServiceCreateIPluginServicebyMonsterPlugin.install(c2219431Bn0.LIZ());
                        IMLog.i("install");
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1325990kV8
    public final void preload() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
            iPluginServiceCreateIPluginServicebyMonsterPlugin.preload("com.ss.android.ugc.aweme.minigamelite");
        }
    }

    @Override // X.InterfaceC1325990kV8
    public final <T> String LIZ(Class<T> service) {
        Intrinsics.checkNotNullParameter(service, "service");
        return MiraPluginInternalServiceImpl.LJIIL().LIZ(service);
    }

    @Override // X.InterfaceC1325990kV8
    public final boolean checkPluginLoaded(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginLoaded(packageName);
    }

    @Override // X.InterfaceC1325990kV8
    public final <T> void LIZJ(Class<T> clz, String track, Function2<? super T, ? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Hive.INSTANCE.loadServiceByUser(clz, track, onSuccess);
    }
}
