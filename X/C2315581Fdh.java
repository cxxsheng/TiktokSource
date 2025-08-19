package X;

import java.io.IOException;
import java.io.Writer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fdh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2315581Fdh implements InterfaceC2316301Fer {
    public final Writer LIZ;

    public final void LIZ() throws IOException {
        this.LIZ.flush();
    }

    @Override // X.InterfaceC2316301Fer
    public final void close() throws IOException {
        this.LIZ.close();
    }

    public C2315581Fdh(Writer writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.LIZ = writer;
    }

    public final void LIZIZ(String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "str");
        this.LIZ.write(str);
    }
}
