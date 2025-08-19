package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ac2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187151Ac2 {
    public static C2187251AcC LIZ(int i) {
        return LIZJ(0, i, 66690, "");
    }

    public static C2187251AcC LJ(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZJ(1, i, 66667, key);
    }

    public static C2187251AcC LJFF(int i, String key, boolean z) {
        int i2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (z) {
            i2 = 100;
        } else {
            i2 = 0;
        }
        return LIZJ(i2, i, 66667, key);
    }

    public static C2187251AcC LIZIZ(int i, int i2, int i3) {
        String strRelease;
        if (i2 != -1 && i3 != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append(',');
            sb.append(i3);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        return LIZJ(i, 1, 66691, strRelease);
    }

    public static C2187251AcC LIZLLL(int i, Effect effect, boolean z) {
        int i2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(effect.getName());
        sb.append(':');
        sb.append(effect.getUnzipPath());
        return LIZJ(i2, i, 66666, StringBuilderCache.release(sb));
    }

    public static C2187251AcC LIZJ(int i, int i2, int i3, String str) {
        C2187251AcC c2187251AcC = new C2187251AcC();
        c2187251AcC.LIZ = i3;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c2187251AcC.LIZIZ = str;
        c2187251AcC.LIZJ = i;
        c2187251AcC.LIZLLL = i2;
        return c2187251AcC;
    }
}
