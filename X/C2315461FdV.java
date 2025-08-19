package X;

import bytekn.foundation.io.file.ContentEncoding;
import java.io.OutputStreamWriter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315461FdV extends C2315581Fdh {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2315461FdV(C2315451FdU outputStream, ContentEncoding contentEncoding) {
        super(new OutputStreamWriter(outputStream.LIZIZ()));
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        Intrinsics.checkNotNullParameter(contentEncoding, "contentEncoding");
    }
}
