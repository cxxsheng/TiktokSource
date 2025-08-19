package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16TI, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16TI extends ICubeListener.Base {
    public final InterfaceC20812616Pp a;
    public final boolean b;
    public boolean c;

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLoadSuccess(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ("onLoadSuccess", LIZ(context, MapsKt__MapsKt.emptyMap()));
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onRuntimeReady(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ("onRuntimeReady", LIZ(context, MapsKt__MapsKt.emptyMap()));
    }

    public C16TI(InterfaceC20812616Pp provider, boolean z) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
        this.b = z;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onFirstLoadPerfReady(CubeContext context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ("onFirstLoadPerfReady", LIZ(context, MapsKt__MapsKt.emptyMap()));
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onTimingSetup(CubeContext context, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ("onTimingSetup", LIZ(context, MapsKt__MapsKt.emptyMap()));
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InterfaceC20812616Pp interfaceC20812616Pp = this.a;
            HashMap map = new HashMap();
            map.put(PushMessageHelper.ERROR_MESSAGE, FormatExtensionKtKt.toJSONString(cubeLynxError));
            interfaceC20812616Pp.LJFF("onReceivedError", FormatExtensionKtKt.toJSONString(cubeLynxError), LIZ(context, map));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.op.goo36", "orec3er", "java/lang/Throwable", ProfileManager.VERSION);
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
        if (cubeInternalSchemaModelLIZJ != null && (schema = cubeInternalSchemaModelLIZJ.getSchema()) != null && C041T.LIZ(schema)) {
            map2.put("schema", schema);
            String strLIZ = AnonymousClass0221.LIZ(schema);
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

    public final void LIZJ(String str, Map<String, String> map) {
        try {
            ALog.w("priority_loader_event ".concat(str), map.toString());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.op.goo36", "senl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (!this.b) {
            return;
        }
        InterfaceC20812616Pp interfaceC20812616Pp = this.a;
        HashMap map2 = new HashMap();
        map2.put("eventName", str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            if (value != null) {
                map2.put(entry.getKey(), value);
            }
        }
        interfaceC20812616Pp.LIZIZ("priority_loader_event", map2);
    }
}
