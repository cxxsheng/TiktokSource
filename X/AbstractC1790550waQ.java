package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0waQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1790550waQ {
    public static void LIZLLL(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public abstract String LJFF();

    public final String LJ(String str) {
        boolean z;
        if (LJFF().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Pizza");
            sb.append('-');
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        if (str.length() == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Pizza");
            sb2.append('-');
            sb2.append(LJFF());
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Pizza");
        sb3.append('-');
        sb3.append(LJFF());
        sb3.append('-');
        sb3.append(str);
        return StringBuilderCache.release(sb3);
    }

    public final void LIZ(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.isInitSuccess();
        ALog.e(LJ(scene), msg);
    }

    public final void LIZJ(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.isInitSuccess();
        ALog.i(LJ(scene), msg);
    }

    public final void LJI(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.isInitSuccess();
        ALog.w(LJ(scene), msg);
    }

    public final void LIZIZ(String scene, String msg, Throwable throwable) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ALog.isInitSuccess();
        ALog.e(LJ(scene), msg, throwable);
    }
}
