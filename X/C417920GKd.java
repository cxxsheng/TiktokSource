package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.apple.AppleWaveBox;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GKd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417920GKd {
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C416440GEl.LIZIZ, "challenge", msg);
    }

    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C416440GEl.LIZIZ, "cover", msg);
    }

    public static final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C416440GEl.LIZIZ, "draft", msg);
    }

    public static final void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C416440GEl.LIZIZ, "multiMode", msg);
    }

    public static final void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C416440GEl.LIZIZ, "navigation", msg);
    }

    public static final void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C416440GEl.LIZIZ, "savelocal", msg);
    }

    public static final void LJII(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C416440GEl.LIZIZ, AppleWaveBox.TYPE, msg);
    }

    public static void LJI(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C416440GEl c416440GEl = C416440GEl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[aigc_ugc_fusion] tag:");
        sb.append(tag);
        sb.append(' ');
        sb.append(msg);
        C1G59.LJIILIIL(c416440GEl, StringBuilderCache.release(sb));
    }
}
