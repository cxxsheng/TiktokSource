package X;

import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;

/* renamed from: X.1GHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333841GHb {
    public static final Options LJFF;
    public static final ByteString LJI;
    public final BufferedSource LIZ;
    public final InterfaceC1184030goA LIZIZ;
    public String LIZJ;
    public final Buffer LIZLLL;
    public volatile boolean LJ;

    static {
        Options.Companion companion = Options.Companion;
        ByteString.Companion companion2 = ByteString.Companion;
        LJFF = companion.of(companion2.encodeUtf8("\r\n"), companion2.encodeUtf8("\r"), companion2.encodeUtf8("\n"), companion2.encodeUtf8("data: "), companion2.encodeUtf8("data:"), companion2.encodeUtf8("data\r\n"), companion2.encodeUtf8("data\r"), companion2.encodeUtf8("data\n"), companion2.encodeUtf8("id: "), companion2.encodeUtf8("id:"), companion2.encodeUtf8("id\r\n"), companion2.encodeUtf8("id\r"), companion2.encodeUtf8("id\n"), companion2.encodeUtf8("event: "), companion2.encodeUtf8("event:"), companion2.encodeUtf8("event\r\n"), companion2.encodeUtf8("event\r"), companion2.encodeUtf8("event\n"), companion2.encodeUtf8("retry: "), companion2.encodeUtf8("retry:"), companion2.encodeUtf8("{\n\t"), companion2.encodeUtf8("{\t"), companion2.encodeUtf8("{\n"));
        LJI = companion2.encodeUtf8("\r\n");
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x011a, code lost:
    
        throw new java.lang.AssertionError();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2333841GHb.LIZ():boolean");
    }

    public C2333841GHb(BufferedSource source, C1183930go0 callback) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = source;
        this.LIZIZ = callback;
        this.LIZLLL = new Buffer();
    }
}
