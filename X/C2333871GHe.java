package X;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;

/* renamed from: X.1GHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333871GHe {
    public static final Options LJI;
    public static final ByteString LJII;
    public final BufferedSource LIZ;
    public final InterfaceC1197350h9e LIZIZ;
    public String LIZJ;
    public volatile boolean LIZLLL;
    public volatile int LJ;
    public final Buffer LJFF;

    static {
        Options.Companion companion = Options.Companion;
        ByteString.Companion companion2 = ByteString.Companion;
        LJI = companion.of(companion2.encodeUtf8("\r\n"), companion2.encodeUtf8("\r"), companion2.encodeUtf8("\n"), companion2.encodeUtf8("data: "), companion2.encodeUtf8("data:"), companion2.encodeUtf8("data\r\n"), companion2.encodeUtf8("data\r"), companion2.encodeUtf8("data\n"), companion2.encodeUtf8("id: "), companion2.encodeUtf8("id:"), companion2.encodeUtf8("id\r\n"), companion2.encodeUtf8("id\r"), companion2.encodeUtf8("id\n"), companion2.encodeUtf8("event: "), companion2.encodeUtf8("event:"), companion2.encodeUtf8("event\r\n"), companion2.encodeUtf8("event\r"), companion2.encodeUtf8("event\n"), companion2.encodeUtf8("retry: "), companion2.encodeUtf8("retry:"));
        LJII = companion2.encodeUtf8("\r\n");
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00be, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0155, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x015d, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0023, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ() throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2333871GHe.LIZIZ():boolean");
    }

    public C2333871GHe(BufferedSource source, InterfaceC1197350h9e callback) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = source;
        this.LIZIZ = callback;
        this.LJFF = new Buffer();
    }

    public final void LIZ(String str, String str2, Buffer buffer) throws EOFException {
        if (buffer.size() != 0) {
            this.LIZJ = str;
            this.LJ++;
            buffer.skip(1L);
            this.LIZIZ.onEvent(str, str2, buffer.readUtf8());
        }
    }
}
