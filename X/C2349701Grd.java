package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;

/* renamed from: X.1Grd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349701Grd {
    public static final C2349701Grd LIZ = new C2349701Grd();

    static {
        new Object() { // from class: X.1Grf
        };
    }

    public static void LIZ(String str) {
        if (C2349691Grc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XAudio-");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }

    public final void LIZIZ(String str, String str2) {
        if (C2349691Grc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XAudio-");
            sb.append(str);
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("XAudio-");
        sb2.append(str);
        LLog.e(StringBuilderCache.release(sb2), str2);
    }

    public final void LIZJ(String str, String str2) {
        if (C2349691Grc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XAudio-");
            sb.append(str);
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("XAudio-");
        sb2.append(str);
        LLog.i(StringBuilderCache.release(sb2), str2);
    }

    public final void LIZLLL(String str, String str2) {
        if (C2349691Grc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XAudio-");
            sb.append(str);
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("XAudio-");
        sb2.append(str);
        LLog.w(StringBuilderCache.release(sb2), str2);
    }
}
