package X;

import com.ss.android.ugc.gamora.recorder.aigc.AIGCUploadMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695860RBd {
    public static final boolean LIZ(String str) {
        if (!Intrinsics.areEqual(str, AIGCUploadMethod.ALBUM.getValue()) && !Intrinsics.areEqual(str, AIGCUploadMethod.FAST_ALBUM.getValue())) {
            return false;
        }
        return true;
    }
}
