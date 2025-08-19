package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04S7, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04S7 {
    public static final List<Long> LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{6L, 2L});
    public C04S6 LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public String LJ;

    public final void LIZ(DataCenter dataCenter) {
        if (this.LIZIZ || this.LIZJ) {
            this.LIZIZ = false;
            this.LIZJ = false;
            C04S6 c04s6 = this.LIZ;
            if (c04s6 != null) {
                c04s6.detach();
            }
        }
        if (dataCenter != null) {
            dataCenter.lambda$put$1("DATA_MULTI_REVENUE_PRELOAD_INFO", null);
        }
    }

    public static long LIZJ(int i, String str) {
        int length = str.length();
        long jCharAt = 0;
        if (i < 0) {
            return 0L;
        }
        while (i < length && !Character.isDigit(str.charAt(i))) {
            i++;
        }
        while (i < length && Character.isDigit(str.charAt(i))) {
            jCharAt = (jCharAt * 10) + (str.charAt(i) - '0');
            i++;
        }
        return jCharAt;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e0 A[PHI: r0 r6
      0x00e0: PHI (r0v25 long) = (r0v21 long), (r0v26 long) binds: [B:54:0x00de, B:52:0x00db] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r6v4 java.lang.String) = (r6v1 java.lang.String), (r6v5 java.lang.String) binds: [B:54:0x00de, B:52:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0 A[PHI: r0 r6
      0x00f0: PHI (r0v22 long) = (r0v21 long), (r0v25 long), (r0v25 long), (r0v25 long) binds: [B:54:0x00de, B:56:0x00e2, B:58:0x00e8, B:60:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String) binds: [B:54:0x00de, B:56:0x00e2, B:58:0x00e8, B:60:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.content.Context r28, com.bytedance.ies.sdk.widgets.DataCenter r29, java.lang.String r30, com.bytedance.android.livesdk.chatroom.room.RoomSession r31) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C04S7.LIZLLL(android.content.Context, com.bytedance.ies.sdk.widgets.DataCenter, java.lang.String, com.bytedance.android.livesdk.chatroom.room.RoomSession):void");
    }

    public final void LIZIZ(Context context, DataCenter dataCenter, RoomSession roomSession, C902200ZKt seiHelper, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(seiHelper, "seiHelper");
        if (dataCenter != null) {
            str2 = (String) dataCenter.get("feed_live_enter_room_sei", "");
        } else {
            str2 = null;
        }
        seiHelper.getClass();
        if (C902200ZKt.LIZ(str2)) {
            str = str2;
        }
        if (str != null && str.length() != 0) {
            LIZLLL(context, dataCenter, str, roomSession);
        }
    }
}
