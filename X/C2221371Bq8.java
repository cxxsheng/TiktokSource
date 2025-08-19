package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gkfs.UtilsKt$traceTime$1$1;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221371Bq8 implements Closeable {
    public final InputStream a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final ConcurrentHashMap<Integer, C2221531BqO> c = new ConcurrentHashMap<>();
    public volatile int d = -1;
    public long e;
    public final byte[] f;
    public final int g;
    public final C1561060qcH h;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b.compareAndSet(false, true)) {
            try {
                this.a.close();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.gkfs.io.GkFSChunkMetaDecoder", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final C2221531BqO LIZ() throws IOException {
        if (!this.b.get()) {
            this.d++;
            C2221531BqO c2221531BqO = this.c.get(Integer.valueOf(this.d));
            if (c2221531BqO == null) {
                UtilsKt$traceTime$1$1 utilsKt$traceTime$1$1 = new UtilsKt$traceTime$1$1(System.currentTimeMillis());
                InputStream inputStream = this.a;
                StringBuilder sb = new StringBuilder(40);
                int i = 0;
                do {
                    sb.append((char) inputStream.read());
                    i++;
                } while (i < 40);
                String string = sb.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
                C2221271Bpy c2221271Bpy = new C2221271Bpy(string);
                InputStream inputStream2 = this.a;
                byte b = (byte) inputStream2.read();
                UByte.m1884constructorimpl(b);
                int i2 = b & 255;
                UInt.m1961constructorimpl(i2);
                int i3 = i2 << 24;
                UInt.m1961constructorimpl(i3);
                byte b2 = (byte) inputStream2.read();
                UByte.m1884constructorimpl(b2);
                int i4 = b2 & 255;
                UInt.m1961constructorimpl(i4);
                int i5 = i4 << 16;
                UInt.m1961constructorimpl(i5);
                int i6 = i3 + i5;
                UInt.m1961constructorimpl(i6);
                byte b3 = (byte) inputStream2.read();
                UByte.m1884constructorimpl(b3);
                int i7 = b3 & 255;
                UInt.m1961constructorimpl(i7);
                int i8 = i7 << 8;
                UInt.m1961constructorimpl(i8);
                int i9 = i6 + i8;
                UInt.m1961constructorimpl(i9);
                byte b4 = (byte) inputStream2.read();
                UByte.m1884constructorimpl(b4);
                int i10 = b4 & 255;
                UInt.m1961constructorimpl(i10);
                int i11 = i9 + i10;
                UInt.m1961constructorimpl(i11);
                this.e += ((Number) utilsKt$traceTime$1$1.invoke()).longValue();
                C2221531BqO c2221531BqO2 = new C2221531BqO(c2221271Bpy, i11 & 4294967295L);
                this.c.put(Integer.valueOf(this.d), c2221531BqO2);
                return c2221531BqO2;
            }
            return c2221531BqO;
        }
        throw new IOException("decoder has been closed!");
    }

    public C2221371Bq8(byte[] bArr, int i, C1561060qcH c1561060qcH) {
        this.f = bArr;
        this.g = i;
        this.h = c1561060qcH;
        this.a = new ByteArrayInputStream(bArr);
    }
}
