package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311510C2w {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.util.HashMap r3) {
        /*
            java.lang.String r0 = "logMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0BvV r0 = X.C311230C1u.LIZ
            if (r0 == 0) goto L2f
            boolean r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L2f
        L10:
            java.lang.String r2 = "is_from_game"
            if (r0 == 0) goto L31
            java.lang.String r0 = "linkmic_game_state"
            java.lang.Object r1 = X.C311230C1u.LIZJ(r0)
            X.0CHJ r1 = (X.C0CHJ) r1
            java.lang.String r0 = "1"
            r3.put(r2, r0)
            if (r1 == 0) goto L27
            java.lang.String r1 = r1.LIZIZ
            if (r1 != 0) goto L29
        L27:
            java.lang.String r1 = ""
        L29:
            java.lang.String r0 = "game_id"
            r3.put(r0, r1)
            return
        L2f:
            r0 = 0
            goto L10
        L31:
            java.lang.String r0 = "0"
            r3.put(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C311510C2w.LIZ(java.util.HashMap):void");
    }

    public static void LIZIZ(HashMap logMap) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null && c307980BvV.LIZIZ()) {
            C0CHJ c0chj = (C0CHJ) C311230C1u.LIZJ("linkmic_game_state");
            if (c0chj == null || (str = c0chj.LIZJ) == null) {
                str = "danmu";
            }
            logMap.put("play_mode", str);
            if (c0chj == null || (str2 = c0chj.LIZIZ) == null) {
                str2 = "";
            }
            logMap.put("game_id", str2);
        }
    }
}
