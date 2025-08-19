package X;

import com.ss.android.ttve.nativePort.TEImageInterface;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SDS, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SDS {
    public static int[] LIZ(String srcPath, String localPath, int i, int i2, boolean z, int i3) {
        if ((i3 & 16) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        return TEImageInterface.decodeBufferToLocalPathStatic(srcPath, localPath, i, i2, z, false);
    }
}
