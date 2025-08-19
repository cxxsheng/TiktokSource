package X;

import com.squareup.wire.ProtoWriter;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;

/* renamed from: X.17gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21136817gp {
    public static final byte[] LIZ(AbstractC21137117gs abstractC21137117gs) {
        Intrinsics.checkNotNullParameter(abstractC21137117gs, "<this>");
        Buffer buffer = new Buffer();
        new C21136917gq(abstractC21137117gs).LIZ(new ProtoWriter(buffer));
        return buffer.readByteArray();
    }
}
