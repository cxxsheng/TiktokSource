package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Zng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914650Zng {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ(boolean z) {
        HashMap map = new HashMap();
        map.put("enable", String.valueOf(z));
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_contour_enable", map, new C274780Aj3(), IRoom.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.lang.Long r6, java.lang.Long r7) {
        /*
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            if (r6 == 0) goto L48
            long r3 = r6.longValue()
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L3b
            java.lang.String r1 = "prop"
        L13:
            java.lang.String r0 = "trigger_type"
            r5.put(r0, r1)
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "duration"
            r5.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            X.0Aj3 r1 = new X.0Aj3
            r1.<init>()
            r0 = 0
            r2[r0] = r1
            r1 = 1
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_comment_carnival_loading_time"
            r3.sendLog(r0, r5, r2)
            return
        L3b:
            long r3 = r6.longValue()
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L48
            java.lang.String r1 = "setting"
            goto L13
        L48:
            java.lang.String r1 = ""
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C914650Zng.LIZ(java.lang.Long, java.lang.Long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(X.InterfaceC915640ZpH r8, java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            java.lang.String r0 = "carnivalType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r7 = 0
            if (r8 == 0) goto L82
            long r0 = r8.LJ()
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
            if (r6 == 0) goto L82
            long r3 = r6.longValue()
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L75
            java.lang.String r1 = "prop"
        L28:
            java.lang.String r0 = "trigger_type"
            r5.put(r0, r1)
            if (r8 == 0) goto L37
            long r0 = r8.getMessageId()
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
        L37:
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "comment_carnival_ID"
            r5.put(r0, r1)
            if (r8 == 0) goto L4b
            java.util.Map r0 = r8.LIZJ()
            if (r0 == 0) goto L4b
            r5.putAll(r0)
        L4b:
            java.lang.String r0 = "carnival_type"
            r5.put(r0, r9)
            boolean r0 = r10.isEmpty()
            r4 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L5c
            r5.putAll(r10)
        L5c:
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            X.0Aj3 r1 = new X.0Aj3
            r1.<init>()
            r0 = 0
            r2[r0] = r1
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r4] = r0
            java.lang.String r0 = "livesdk_comment_carnival_start_show"
            r3.sendLog(r0, r5, r2)
            return
        L75:
            long r3 = r6.longValue()
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L82
            java.lang.String r1 = "setting"
            goto L28
        L82:
            java.lang.String r1 = ""
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C914650Zng.LIZIZ(X.0ZpH, java.lang.String, java.util.Map):void");
    }
}
