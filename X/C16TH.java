package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.i.ICubeListener;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.api.model.CubeLynxError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16TH, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16TH extends ICubeListener.Base {
    public final InterfaceC20812516Po a;
    public final boolean b;
    public boolean c;

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onRuntimeReady(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ("onRuntimeReady", LIZ(context, MapsKt__MapsKt.emptyMap()));
    }

    public C16TH(InterfaceC20812516Po provider, boolean z) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
        this.b = z;
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onFirstLoadPerfReady(CubeContext context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ("onFirstLoadPerfReady", LIZ(context, MapsKt__MapsKt.emptyMap()));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onTimingSetup(CubeContext context, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ("onTimingSetup", LIZ(context, MapsKt__MapsKt.emptyMap()));
    }

    public final void LIZJ(String str, Map<String, String> map) {
        if (!this.b) {
            return;
        }
        InterfaceC20812516Po interfaceC20812516Po = this.a;
        HashMap map2 = new HashMap();
        map2.put("eventName", str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            if (value != null) {
                map2.put(entry.getKey(), value);
            }
        }
        interfaceC20812516Po.LIZIZ("priority_loader_event", map2);
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InterfaceC20812516Po interfaceC20812516Po = this.a;
            HashMap map = new HashMap();
            map.put(PushMessageHelper.ERROR_MESSAGE, C02A7.LIZIZ(cubeLynxError));
            interfaceC20812516Po.LJFF("onReceivedError", C02A7.LIZIZ(cubeLynxError), LIZ(context, map));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.pd.op.goo36", "orec3er", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Map<String, String> LIZ(CubeContext cubeContext, Map<String, String> map) {
        String str;
        String str2;
        String schema;
        if (cubeContext == null) {
            return new HashMap();
        }
        HashMap map2 = new HashMap();
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = cubeContext.LIZJ();
        if (cubeInternalSchemaModelLIZJ != null && (schema = cubeInternalSchemaModelLIZJ.getSchema()) != null && C028N.LIZ(schema)) {
            map2.put("schema", schema);
            String strLIZ = AnonymousClass0220.LIZ(schema);
            if (strLIZ != null) {
                map2.put("bundle", strLIZ);
            }
        }
        if (this.c) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("has_load_from_cache", str);
        ResourceInfo resourceInfo = cubeContext.LJIILLIIL;
        if (resourceInfo != null) {
            map2.put("channel", resourceInfo.getChannel());
            map2.put("res_from", resourceInfo.getStatisticFrom());
            map2.put("version", String.valueOf(resourceInfo.getVersion()));
            if (resourceInfo.isFromMemory()) {
                str2 = "memory";
            } else if (resourceInfo.isCache()) {
                str2 = "disk";
            } else {
                str2 = "remote";
            }
            map2.put("type", str2);
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }
}
