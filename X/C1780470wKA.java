package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: X.0wKA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780470wKA {
    public long LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final byte[] LIZIZ() {
        byte[] bArr = new byte[16];
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(0, this.LIZ);
        System.arraycopy(byteBufferAllocate.array(), 0, bArr, 0, 8);
        byteBufferAllocate.putInt(0, this.LIZIZ);
        System.arraycopy(byteBufferAllocate.array(), 0, bArr, 8, 4);
        byteBufferAllocate.putInt(0, this.LIZJ);
        System.arraycopy(byteBufferAllocate.array(), 0, bArr, 12, 4);
        return bArr;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.LIZ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.LIZIZ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.LIZJ);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(File file) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
                if (fileOutputStream2 != null) {
                }
                throw th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            fileOutputStream.write(LIZIZ());
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.gu.ree1.fil12", "cffi", "java/io/IOException", ProfileManager.VERSION);
                AppBrandLogger.e("__Reenter__FileCfg", e2);
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gu.ree1.fil12", "cffi", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e("__Reenter__FileCfg", e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.mi.me.m.gu.ree1.fil12", "cffi", "java/io/IOException", ProfileManager.VERSION);
                    AppBrandLogger.e("__Reenter__FileCfg", e4);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                fileOutputStream2.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.mi.me.m.gu.ree1.fil12", "cffi", "java/io/IOException", ProfileManager.VERSION);
                AppBrandLogger.e("__Reenter__FileCfg", e5);
                throw th;
            }
        }
    }

    public final void LIZJ(File file) throws Throwable {
        FileInputStream fileInputStream;
        if (file.length() != 16) {
            AppBrandLogger.d("__Reenter__FileCfg", "r64091: !!!file length is not 16 !!!");
            LIZ(file);
            return;
        }
        byte[] bArr = new byte[16];
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            if (fileInputStream2 != null) {
            }
            throw th;
        }
        try {
            fileInputStream.read(bArr);
            try {
                fileInputStream.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.gu.ree1.fil12", "fil4cfg", "java/io/IOException", ProfileManager.VERSION);
                AppBrandLogger.e("__Reenter__FileCfg", e2);
            }
        } catch (IOException e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gu.ree1.fil12", "fil4cfg", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e("__Reenter__FileCfg", e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.mi.me.m.gu.ree1.fil12", "fil4cfg", "java/io/IOException", ProfileManager.VERSION);
                    AppBrandLogger.e("__Reenter__FileCfg", e4);
                }
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            byteBufferAllocate.put(bArr, 0, 8);
            byteBufferAllocate.flip();
            this.LIZ = byteBufferAllocate.getLong();
            byteBufferAllocate.rewind();
            byteBufferAllocate.put(bArr, 8, 4);
            byteBufferAllocate.flip();
            this.LIZIZ = byteBufferAllocate.getInt();
            byteBufferAllocate.rewind();
            byteBufferAllocate.put(bArr, 12, 4);
            byteBufferAllocate.flip();
            this.LIZJ = byteBufferAllocate.getInt();
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            try {
                fileInputStream2.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.mi.me.m.gu.ree1.fil12", "fil4cfg", "java/io/IOException", ProfileManager.VERSION);
                AppBrandLogger.e("__Reenter__FileCfg", e5);
                throw th;
            }
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(16);
        byteBufferAllocate2.put(bArr, 0, 8);
        byteBufferAllocate2.flip();
        this.LIZ = byteBufferAllocate2.getLong();
        byteBufferAllocate2.rewind();
        byteBufferAllocate2.put(bArr, 8, 4);
        byteBufferAllocate2.flip();
        this.LIZIZ = byteBufferAllocate2.getInt();
        byteBufferAllocate2.rewind();
        byteBufferAllocate2.put(bArr, 12, 4);
        byteBufferAllocate2.flip();
        this.LIZJ = byteBufferAllocate2.getInt();
    }
}
