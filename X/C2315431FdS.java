package X;

import bytekn.foundation.io.file.FileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315431FdS implements InterfaceC2316301Fer {
    public final C2315371FdM[] LIZ;
    public final C2315491FdY[] LIZIZ;

    @Override // X.InterfaceC2316301Fer
    public final void close() {
        C2315491FdY[] c2315491FdYArr = this.LIZIZ;
        int length = c2315491FdYArr.length;
        int i = 0;
        while (i < length) {
            C2315491FdY c2315491FdY = c2315491FdYArr[i];
            i++;
            if (c2315491FdY != null) {
                FileManager.LIZ.getClass();
                FileManager.LIZIZ(c2315491FdY);
            }
        }
    }

    public C2315431FdS(C2315251FdA this$0, String key, C2315371FdM[] cleanFiles, C2315491FdY[] ins, long[] lengths) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cleanFiles, "cleanFiles");
        Intrinsics.checkNotNullParameter(ins, "ins");
        Intrinsics.checkNotNullParameter(lengths, "lengths");
        this.LIZ = cleanFiles;
        this.LIZIZ = ins;
    }
}
