package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.android.common.sonic.SonicJsonParser;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.EOFException;
import java.io.Reader;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0jaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290770jaK extends JsonReader {
    public static final C1290800jaN o = new Reader() { // from class: X.0jaN
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    };
    public final JsonToken[] a;
    public byte[] b;
    public long[] c;
    public double[] d;
    public String[][] e;
    public int[] f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public String f3133m;
    public final AtomicBoolean n;

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.google.gson.stream.JsonReader
    public final String getPath() {
        return "";
    }

    @Override // com.google.gson.stream.JsonReader
    public final String nextName() {
        LIZIZ();
        return nextString();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0jaN] */
    static {
        JsonReaderInternalAccess.INSTANCE = new JsonReaderInternalAccess() { // from class: X.0jaL
            public final JsonReaderInternalAccess LIZ = JsonReaderInternalAccess.INSTANCE;

            @Override // com.google.gson.internal.JsonReaderInternalAccess
            public final void promoteNameToValue(JsonReader jsonReader) {
                if (jsonReader instanceof C1290770jaK) {
                    C1290770jaK c1290770jaK = (C1290770jaK) jsonReader;
                    c1290770jaK.LIZIZ();
                    try {
                        c1290770jaK.b[c1290770jaK.g] = 5;
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.com.son4.JsonSIMDReader", "changeToStringToken", "java/lang/Throwable", ProfileManager.VERSION);
                        throw new IllegalStateException(O.C("json: [", c1290770jaK.f3133m, "]"), th);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_promoteNameToValue(this.LIZ, jsonReader);
            }
        };
    }

    @Override // com.google.gson.stream.JsonReader
    public final void beginArray() {
        LIZIZ();
        LIZ(JsonToken.BEGIN_ARRAY);
        this.g++;
    }

    @Override // com.google.gson.stream.JsonReader
    public final void beginObject() {
        LIZIZ();
        LIZ(JsonToken.BEGIN_OBJECT);
        this.g++;
    }

    @Override // com.google.gson.stream.JsonReader
    public final void endArray() {
        LIZIZ();
        LIZ(JsonToken.END_ARRAY);
        this.g++;
    }

    @Override // com.google.gson.stream.JsonReader
    public final void endObject() {
        LIZIZ();
        LIZ(JsonToken.END_OBJECT);
        this.g++;
    }

    @Override // com.google.gson.stream.JsonReader
    public final void nextNull() {
        LIZIZ();
        this.g++;
    }

    @Override // com.google.gson.stream.JsonReader
    public final boolean hasNext() {
        LIZIZ();
        try {
            byte b = this.b[this.g];
            if (b != 1 && b != 3) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.com.son4.JsonSIMDReader", "hasNext", "java/lang/Throwable", ProfileManager.VERSION);
            throw new IllegalStateException(O.C("json: [", this.f3133m, "]"), th);
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public final JsonToken peek() {
        LIZIZ();
        try {
            if (!this.k) {
                return this.a[this.b[this.g]];
            }
            throw new EOFException();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.com.son4.JsonSIMDReader", "pee", "java/lang/Throwable", ProfileManager.VERSION);
            throw new IllegalStateException(O.C("json: [", this.f3133m, "]"), th);
        }
    }

    public final void LIZIZ() {
        boolean z = false;
        if (this.n.compareAndSet(false, true)) {
            int i = this.l;
            if (i == 1) {
                try {
                    Object[] objArrProcessTokens = SonicJsonParser.processTokens(this.f3133m);
                    byte[] bArr = (byte[]) objArrProcessTokens[0];
                    this.b = bArr;
                    this.c = (long[]) objArrProcessTokens[1];
                    this.d = (double[]) objArrProcessTokens[2];
                    this.e = (String[][]) objArrProcessTokens[3];
                    this.f = (int[]) objArrProcessTokens[4];
                    this.g = 0;
                    this.h = 0;
                    this.i = 0;
                    this.j = 0;
                    if (bArr.length == 1 && bArr[0] == 11) {
                        z = true;
                    }
                    this.k = z;
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.com.son4.JsonSIMDReader", "ensureInitSonicTokens", "java/lang/Throwable", ProfileManager.VERSION);
                    throw new IllegalStateException(O.C("json: [", this.f3133m, "]"), th);
                }
            }
            if (i == 2) {
                throw null;
            }
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public final double nextDouble() {
        LIZIZ();
        byte[] bArr = this.b;
        int i = this.g;
        this.g = i + 1;
        byte b = bArr[i];
        if (b == 7) {
            double[] dArr = this.d;
            int i2 = this.i;
            this.i = i2 + 1;
            return dArr[i2];
        }
        if (b == 6) {
            long[] jArr = this.c;
            this.h = this.h + 1;
            return jArr[r1];
        }
        if (b != 5 && b != 4) {
            if (b == 8) {
                throw new IllegalStateException("Expected a double but was true");
            }
            throw new IllegalStateException("Expected a double but was false");
        }
        int[] iArr = this.f;
        int i3 = this.j;
        this.j = i3 + 1;
        return Double.parseDouble(LIZJ(iArr[i3]));
    }

    @Override // com.google.gson.stream.JsonReader
    public final void skipValue() {
        LIZIZ();
        int i = 0;
        do {
            try {
                byte[] bArr = this.b;
                int i2 = this.g;
                this.g = i2 + 1;
                byte b = bArr[i2];
                if (b != 0 && b != 2) {
                    if (b != 1 && b != 3) {
                        if (b != 4 && b != 5) {
                            if (b == 6) {
                                this.h++;
                            } else if (b == 7) {
                                this.i++;
                            }
                        } else {
                            this.j++;
                        }
                    } else {
                        i--;
                    }
                } else {
                    i++;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.com.son4.JsonSIMDReader", "skipValue", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("json: [");
                sb.append(this.f3133m);
                sb.append("]");
                throw new IllegalStateException(StringBuilderCache.release(sb), th);
            }
        } while (i > 0);
    }

    @Override // com.google.gson.stream.JsonReader
    public final boolean nextBoolean() {
        LIZIZ();
        LIZ(JsonToken.BOOLEAN);
        try {
            byte[] bArr = this.b;
            int i = this.g;
            this.g = i + 1;
            byte b = bArr[i];
            if (b == 8) {
                return true;
            }
            if (b == 9) {
                return false;
            }
            if (b == 6) {
                long[] jArr = this.c;
                int i2 = this.h;
                this.h = i2 + 1;
                if (jArr[i2] != 0) {
                    return true;
                }
                return false;
            }
            if (b != 4 && b != 5) {
                if (b != 7) {
                    return false;
                }
                double[] dArr = this.d;
                int i3 = this.i;
                this.i = i3 + 1;
                if (dArr[i3] != 0.0d) {
                    return true;
                }
                return false;
            }
            int[] iArr = this.f;
            int i4 = this.j;
            this.j = i4 + 1;
            return LIZJ(iArr[i4]).toLowerCase().equals("true");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.com.son4.JsonSIMDReader", "nextBoolean", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("json: [");
            sb.append(this.f3133m);
            sb.append("]");
            throw new IllegalStateException(StringBuilderCache.release(sb), th);
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public final int nextInt() {
        LIZIZ();
        byte[] bArr = this.b;
        int i = this.g;
        this.g = i + 1;
        byte b = bArr[i];
        if (b == 6) {
            long[] jArr = this.c;
            int i2 = this.h;
            this.h = i2 + 1;
            long j = jArr[i2];
            int i3 = (int) j;
            if (i3 == j) {
                return i3;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected an int but was ");
            sb.append(j);
            throw new NumberFormatException(StringBuilderCache.release(sb));
        }
        if (b != 5 && b != 4) {
            if (b == 7) {
                double[] dArr = this.d;
                int i4 = this.i;
                this.i = i4 + 1;
                double d = dArr[i4];
                int i5 = (int) d;
                if (i5 == d) {
                    return i5;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Expected an int but was ");
                sb2.append(d);
                throw new NumberFormatException(StringBuilderCache.release(sb2));
            }
            if (b == 8) {
                throw new IllegalStateException("Expected an int but was true");
            }
            throw new IllegalStateException("Expected an int but was false");
        }
        int[] iArr = this.f;
        int i6 = this.j;
        this.j = i6 + 1;
        String strLIZJ = LIZJ(iArr[i6]);
        try {
            return Integer.parseInt(strLIZJ);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.com.son4.JsonSIMDReader", "nextInt", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Expected an int but was ");
            sb3.append(strLIZJ);
            throw new NumberFormatException(StringBuilderCache.release(sb3));
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public final long nextLong() {
        LIZIZ();
        byte[] bArr = this.b;
        int i = this.g;
        this.g = i + 1;
        byte b = bArr[i];
        if (b == 6) {
            long[] jArr = this.c;
            int i2 = this.h;
            this.h = i2 + 1;
            return jArr[i2];
        }
        if (b != 5 && b != 4) {
            if (b == 7) {
                double[] dArr = this.d;
                int i3 = this.i;
                this.i = i3 + 1;
                double d = dArr[i3];
                long j = (long) d;
                if (j == d) {
                    return j;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expected a long but was ");
                sb.append(d);
                throw new NumberFormatException(StringBuilderCache.release(sb));
            }
            if (b == 8) {
                throw new IllegalStateException("Expected an long but was true");
            }
            throw new IllegalStateException("Expected an long but was false");
        }
        int[] iArr = this.f;
        int i4 = this.j;
        this.j = i4 + 1;
        String strLIZJ = LIZJ(iArr[i4]);
        try {
            return Long.parseLong(strLIZJ);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.com.son4.JsonSIMDReader", "nextLong", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Expected a long but was ");
            sb2.append(strLIZJ);
            throw new NumberFormatException(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public final String nextString() {
        LIZIZ();
        try {
            byte[] bArr = this.b;
            int i = this.g;
            this.g = i + 1;
            byte b = bArr[i];
            if (b != 4 && b != 5) {
                if (b == 6) {
                    long[] jArr = this.c;
                    int i2 = this.h;
                    this.h = i2 + 1;
                    return Long.toString(jArr[i2]);
                }
                if (b == 7) {
                    double[] dArr = this.d;
                    int i3 = this.i;
                    this.i = i3 + 1;
                    return Double.toString(dArr[i3]);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expected a string but was ");
                sb.append(this.a[this.b[this.g]]);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            int[] iArr = this.f;
            int i4 = this.j;
            this.j = i4 + 1;
            return LIZJ(iArr[i4]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.com.son4.JsonSIMDReader", "nextString", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("json: [");
            sb2.append(this.f3133m);
            sb2.append("]");
            throw new IllegalStateException(StringBuilderCache.release(sb2), th);
        }
    }

    public final void LIZ(JsonToken jsonToken) {
        if (jsonToken == this.a[this.b[this.g]]) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type can not match ");
        sb.append(jsonToken);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final String LIZJ(int i) {
        try {
            return this.e[32 - Integer.numberOfLeadingZeros(i)][i ^ Integer.highestOneBit(i)];
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.com.son4.JsonSIMDReader", "fetchFromStringList", "java/lang/Throwable", ProfileManager.VERSION);
            throw new IllegalStateException(O.C("json: [", this.f3133m, "]"), th);
        }
    }

    public C1290770jaK(String str) {
        super(o);
        JsonToken jsonToken = JsonToken.NUMBER;
        JsonToken jsonToken2 = JsonToken.BOOLEAN;
        this.a = new JsonToken[]{JsonToken.BEGIN_ARRAY, JsonToken.END_ARRAY, JsonToken.BEGIN_OBJECT, JsonToken.END_OBJECT, JsonToken.NAME, JsonToken.STRING, jsonToken, jsonToken, jsonToken2, jsonToken2, JsonToken.NULL, JsonToken.END_DOCUMENT};
        this.n = new AtomicBoolean(false);
        this.f3133m = str;
        this.l = 1;
    }
}
