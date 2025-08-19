package X;

import com.bytedance.ies.android.loki_component.resource.ResourceFrom;
import com.bytedance.ies.android.loki_component.resource.ResourceType;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561200qcV {
    public final File LIZ;
    public final InputStream LIZIZ;
    public final String LIZJ;
    public final ResourceFrom LIZLLL;
    public final Throwable LJ;

    public final boolean LIZ() {
        if (this.LIZ == null && this.LIZIZ == null) {
            return false;
        }
        return true;
    }

    public final InputStream LIZIZ() {
        InputStream inputStream = this.LIZIZ;
        if (inputStream != null) {
            return inputStream;
        }
        File file = this.LIZ;
        if (file == null || !file.exists() || this.LIZ.isDirectory()) {
            return null;
        }
        return new FileInputStream(this.LIZ);
    }

    public C1561200qcV(File file, InputStream inputStream, String str, ResourceType type, ResourceFrom from, Throwable th) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = file;
        this.LIZIZ = inputStream;
        this.LIZJ = str;
        this.LIZLLL = from;
        this.LJ = th;
    }
}
