package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.HttpUrl;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Array;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSink;
import okio.Source;

/* renamed from: X.0jcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292090jcS {
    public static final byte[] LIZ = new byte[0];
    public static final String[] LIZIZ = new String[0];
    public static final Charset LIZJ = Charset.forName("UTF-8");

    public static void LIZJ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static <T> List<T> LJI(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <T> List<T> LJII(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static void LIZLLL(Socket socket) throws IOException {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!LJIIIZ(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean LJIIIZ(AssertionError assertionError) {
        if (assertionError.getCause() != null && assertionError.getMessage() != null && assertionError.getMessage().contains("getsockname failed")) {
            return true;
        }
        return false;
    }

    public static String LJFF(HttpUrl httpUrl) {
        if (httpUrl.LJ != HttpUrl.LIZLLL(httpUrl.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(httpUrl.LIZLLL);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(httpUrl.LJ);
            return StringBuilderCache.release(sb);
        }
        return httpUrl.LIZLLL;
    }

    public static boolean LJ(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void LIZIZ(BufferedSink bufferedSink, BufferedSink bufferedSink2) throws Throwable {
        try {
            bufferedSink.close();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            bufferedSink2.close();
            if (th == null) {
                return;
            }
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if ((th instanceof IOException) || (th instanceof RuntimeException) || (th instanceof Error)) {
            throw th;
        }
        throw new AssertionError(th);
    }

    public static void LIZ(long j, long j2, long j3) {
        if ((j2 | j3) >= 0 && j2 <= j && j - j2 >= j3) {
        } else {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T[] LJIIIIZZ(Class<T> cls, T[] tArr, T[] tArr2) {
        ArrayList arrayList = new ArrayList();
        for (Object[] objArr : tArr) {
            int length = tArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    T t2 = tArr2[i];
                    if (objArr.equals(t2)) {
                        arrayList.add(t2);
                        break;
                    }
                    i++;
                }
            }
        }
        return (T[]) arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, arrayList.size()));
    }

    public static boolean LJIIJ(Source source, int i, TimeUnit timeUnit) {
        long jDeadlineNanoTime;
        long jNanoTime = System.nanoTime();
        if (source.timeout().hasDeadline()) {
            jDeadlineNanoTime = source.timeout().deadlineNanoTime() - jNanoTime;
        } else {
            jDeadlineNanoTime = Long.MAX_VALUE;
        }
        source.timeout().deadlineNanoTime(Math.min(jDeadlineNanoTime, timeUnit.toNanos(i)) + jNanoTime);
        try {
            Buffer buffer = new Buffer();
            while (source.read(buffer, 2048L) != -1) {
                buffer.clear();
            }
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
                return true;
            }
            source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            return true;
        } catch (InterruptedIOException unused) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
                return false;
            }
            source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            return false;
        } catch (Throwable th) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
                throw th;
            }
            source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            throw th;
        }
    }
}
