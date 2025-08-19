package X;

import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.livetrace.TraceMetaWrapper;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.monitor.LivePreviewTraceData;
import com.ss.android.ugc.aweme.feed.monitor.PreviewTraceEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Cb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237541Cb7 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(PreviewTraceEvent event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZIZ(LIZ(event, null, 6), jSONObject, null, null);
    }

    public static void LIZJ(PreviewTraceEvent event, Aweme aweme, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        TraceMetaWrapper traceMetaWrapperLIZ = LIZ(event, aweme, 4);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C01Z0.LIZ(LivePreviewTraceData.LIZIZ(aweme), jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        C01Z0.LIZ(LivePreviewTraceData.LIZ(aweme), jSONObject2);
        LIZIZ(traceMetaWrapperLIZ, jSONObject, null, jSONObject2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[PHI: r5
      0x0025: PHI (r5v4 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:12:0x0023, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031 A[PHI: r5
      0x0031: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String), (r5v4 java.lang.String) binds: [B:12:0x0023, B:14:0x0029, B:16:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034 A[PHI: r4 r5
      0x0034: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:18:0x0032, B:16:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:18:0x0032, B:16:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.livetrace.TraceMetaWrapper LIZ(com.ss.android.ugc.aweme.feed.monitor.PreviewTraceEvent r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, int r10) {
        /*
            r0 = r10 & 2
            if (r0 == 0) goto L5
            r9 = 0
        L5:
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r6 = ""
            if (r9 == 0) goto L22
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r9)
            if (r0 == 0) goto L22
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r5 = r0.toString()
            if (r5 != 0) goto L25
        L22:
            r5 = r6
            if (r9 == 0) goto L31
        L25:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r9)
            if (r0 == 0) goto L31
            java.lang.String r4 = r0.getOwnerUserIdString()
            if (r4 != 0) goto L34
        L31:
            r4 = r6
            if (r9 == 0) goto L3b
        L34:
            java.lang.String r0 = r9.getRequestId()
            if (r0 == 0) goto L3b
            r6 = r0
        L3b:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            if (r0 == 0) goto L47
            java.lang.String r7 = r0.getCurUserId()
            if (r7 != 0) goto L49
        L47:
            java.lang.String r7 = "0"
        L49:
            java.lang.String r1 = com.ss.android.deviceregister.DeviceRegisterManager.getDeviceId()
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r7)
            r0 = 45
            r2.append(r0)
            r2.append(r1)
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.bytedance.android.livesdkapi.livetrace.TraceMetaWrapper$Companion r2 = com.bytedance.android.livesdkapi.livetrace.TraceMetaWrapper.Companion
            java.lang.String r1 = r8.getType()
            java.lang.String r0 = "preview"
            com.bytedance.android.livesdkapi.livetrace.TraceMetaWrapper$Builder r1 = r2.builder(r1, r0)
            java.lang.String r0 = "webcast_client_preview"
            r1.productId(r0)
            r1.traceId(r3)
            r1.userId(r7)
            r1.roomId(r5)
            r1.LJII = r4
            r1.logId(r6)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.index(r0)
            com.bytedance.android.livesdkapi.livetrace.TraceMetaWrapper r0 = r1.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2237541Cb7.LIZ(com.ss.android.ugc.aweme.feed.monitor.PreviewTraceEvent, com.ss.android.ugc.aweme.feed.model.Aweme, int):com.bytedance.android.livesdkapi.livetrace.TraceMetaWrapper");
    }

    @JvmStatic
    public static final void LIZIZ(TraceMetaWrapper traceMetaWrapper, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        C1289970jZ2 c1289970jZ2;
        if (traceMetaWrapper == null) {
            return;
        }
        String str = traceMetaWrapper.LIZ;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            c1289970jZ2 = (C1289970jZ2) liveService.getLiveSettingValue("live_preview_enable_live_trace", new C1289970jZ2());
        } else {
            c1289970jZ2 = null;
        }
        if (c1289970jZ2 != null) {
            if (c1289970jZ2.LIZIZ()) {
                ArrayList<String> arrayListLIZ = c1289970jZ2.LIZ();
                if (arrayListLIZ != null && !arrayListLIZ.contains(str)) {
                    return;
                }
            } else {
                return;
            }
        }
        ILiveService liveService2 = TTLiveService.getLiveService();
        if (liveService2 != null && liveService2.getPreviewTraceMonitor() != null && new SSettingKey<C1289970jZ2>() { // from class: X.1Cb8
            {
                new C1289970jZ2();
                new C1289970jZ2();
            }
        }.getValue().LIZIZ()) {
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ(traceMetaWrapper.LIZ, traceMetaWrapper.LIZIZ);
            c929660aBtLIZ.LJIIIIZZ = traceMetaWrapper.LJIIIIZZ;
            c929660aBtLIZ.LJII = traceMetaWrapper.LJII;
            c929660aBtLIZ.LIZJ = traceMetaWrapper.LIZJ;
            c929660aBtLIZ.LJI = traceMetaWrapper.LJI;
            Map<String, Object> linkedHashMap = traceMetaWrapper.LJIIJJI;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            c929660aBtLIZ.LJIIJJI = linkedHashMap;
            c929660aBtLIZ.LIZLLL = traceMetaWrapper.LIZLLL;
            c929660aBtLIZ.LJFF = traceMetaWrapper.LJFF;
            c929660aBtLIZ.LJ = traceMetaWrapper.LJ;
            c929660aBtLIZ.LJIIIZ = traceMetaWrapper.LJIIIZ;
            c929660aBtLIZ.LJIIJ = traceMetaWrapper.LJIIJ;
            C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
            TraceMonitorConfig traceMonitorConfig = C914880Zo3.LIZ;
            Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
            TraceMonitor.LJI(traceMeta, jSONObject, jSONObject2, jSONObject3);
        }
    }
}
