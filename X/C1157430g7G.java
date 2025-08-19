package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.forest.interceptor.ForestMonitor;
import com.bytedance.forest.interceptor.GlobalInterceptor;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0g7G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157430g7G {
    public static final AtomicInteger LIZ = new AtomicInteger(10);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final AtomicInteger LIZLLL = new AtomicInteger(0);

    static {
        C1160410gC4.LIZJ("SlardarAscribeManager", "init");
        C1160410gC4.LIZJ("SlardarAscribeManager", "registerSourceListener invoke");
        C1529820pnt c1529820pnt = C1529820pnt.LIZ;
        InterfaceC1529840pnv interfaceC1529840pnv = new InterfaceC1529840pnv() { // from class: X.0g7H
            @Override // X.InterfaceC1529840pnv
            public final void LIZJ(ResourceInfo resourceInfo, TaskConfig taskConfig) {
            }

            @Override // X.InterfaceC1529840pnv
            public final void LIZLLL(ResourceInfo resourceInfo, TaskConfig taskConfig, Throwable th) {
            }

            @Override // X.InterfaceC1529840pnv
            public final Uri LIZIZ(String str, TaskConfig taskConfig) {
                return Uri.parse(str);
            }

            @Override // X.InterfaceC1529840pnv
            public final void LIZ(ResourceInfo resourceInfo, TaskConfig taskConfig) {
                AtomicInteger atomicInteger = C1157430g7G.LIZ;
                C1157430g7G.LIZIZ(resourceInfo.getSrcUri().toString());
            }
        };
        c1529820pnt.getClass();
        ((ArrayList) C1529820pnt.LIZJ).add(interfaceC1529840pnv);
        GlobalInterceptor.INSTANCE.registerMonitor(new ForestMonitor() { // from class: X.0g7J
            @Override // com.bytedance.forest.interceptor.ForestMonitor
            public final void onLoadFinished(Response response) {
            }

            @Override // com.bytedance.forest.interceptor.ForestMonitor
            public final void onLoadStart(String str, RequestParams requestParams) {
                C1157430g7G.LIZIZ(str);
            }
        });
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
        C1155510g4A c1155510g4A = luckyCatSettingsManger.LIZ;
        c1155510g4A.LIZ();
        JSONObject jSONObject = c1155510g4A.c;
        if (jSONObject != null) {
            LIZ(jSONObject);
        }
        C0WCG c0wcg = new C0WCG() { // from class: X.0g7I
            @Override // X.C0WCG
            public final void LIZ(JSONObject jSONObject2) {
                if (jSONObject2 != null) {
                    C1157430g7G.LIZ(jSONObject2);
                }
            }
        };
        C1155510g4A c1155510g4A2 = luckyCatSettingsManger.LIZ;
        synchronized (c1155510g4A2.a) {
            ((CopyOnWriteArrayList) c1155510g4A2.a).add(c0wcg);
        }
    }

    public static void LIZIZ(String str) {
        if (LIZJ.get() && str != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/ugflow-resource/", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "-ugflow/", false, 2, (Object) null)) {
                AtomicInteger atomicInteger = LIZLLL;
                if (atomicInteger.get() >= LIZ.get()) {
                    atomicInteger.set(1);
                } else {
                    atomicInteger.set(atomicInteger.get() + 1);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("polaris_last_resource_load_");
                sb.append(atomicInteger.get());
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add resourceTag:");
                sb2.append(strRelease);
                sb2.append(',');
                sb2.append(str);
                C1160410gC4.LIZ("SlardarAscribeManager", StringBuilderCache.release(sb2));
                Npth.addTag(strRelease, str);
            }
        }
    }

    public static void LIZ(JSONObject jSONObject) {
        C1160410gC4.LIZJ("SlardarAscribeManager", "updateSetting invoke");
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("common");
            if (jSONObjectOptJSONObject != null) {
                if (jSONObjectOptJSONObject.has("enable_slardar_tag_proxy")) {
                    boolean z = JSONObjectProtectorUtils.getBoolean(jSONObjectOptJSONObject, "enable_slardar_tag_proxy");
                    LIZIZ.set(z);
                    C1160410gC4.LIZJ("SlardarAscribeManager", "set proxy open:" + z);
                }
                if (jSONObjectOptJSONObject.has("enable_slardar_tag_resource")) {
                    boolean z2 = JSONObjectProtectorUtils.getBoolean(jSONObjectOptJSONObject, "enable_slardar_tag_resource");
                    LIZJ.set(z2);
                    C1160410gC4.LIZJ("SlardarAscribeManager", "set resource open:" + z2);
                }
                if (jSONObjectOptJSONObject.has("max_slardar_tag_resource")) {
                    int i = JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "max_slardar_tag_resource");
                    if (i > 0) {
                        LIZ.set(i);
                    }
                    C1160410gC4.LIZJ("SlardarAscribeManager", "set max resource count:" + i);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mon.SlardarAscribeManager", "onAppSettingChange", "java/lang/Exception", ProfileManager.VERSION);
            C1160410gC4.LIZJ("SlardarAscribeManager", "updateSetting error:" + e.getLocalizedMessage());
        }
    }
}
