package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.et;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;

/* loaded from: classes41.dex */
public class cz extends TransmitThread implements et.a {
    public static boolean g = false;
    public static String i = "sodownload";
    public static String j = "sofail";
    public CallbackRunnable _d_p;
    public a a;
    public RandomAccessFile b;
    public String c;
    public String d;
    public String e;
    public Context f;
    public et h;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            com_amap_api_mapcore2d_cz_fork_by_async_run();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public static class a extends ew {
        public String a;

        @Override // com.amap.api.mapcore2d.ew
        public Map<String, String> f() {
            return null;
        }

        @Override // com.amap.api.mapcore2d.ew
        public Map<String, String> g() {
            return null;
        }

        @Override // com.amap.api.mapcore2d.ew
        public String h() {
            return this.a;
        }

        public a(String str) {
            this.a = str;
        }
    }

    @Override // com.amap.api.mapcore2d.et.a
    public void b() {
        d();
    }

    public void d() {
        File file = new File(this.c);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public void com_amap_api_mapcore2d_cz_fork_by_async_run() {
        try {
            File file = new File(b(this.f, "tempfile"));
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            this.h.a(this);
        } catch (Throwable th) {
            Cdo.c(th, "sdl", "run");
            d();
        }
    }

    @Override // com.amap.api.mapcore2d.et.a
    public void c() {
        try {
            RandomAccessFile randomAccessFile = this.b;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            String strA = cx.a(this.c);
            if (strA != null && strA.equalsIgnoreCase(this.e)) {
                if (new File(this.d).exists()) {
                    d();
                    return;
                } else {
                    new File(this.c).renameTo(new File(this.d));
                    return;
                }
            }
            d();
        } catch (Throwable th) {
            d();
            File file = new File(this.d);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            Cdo.c(th, "sdl", "ofs");
        }
    }

    public void a() {
        a aVar = this.a;
        if (aVar == null || TextUtils.isEmpty(aVar.h()) || !this.a.h().contains("libJni_wgs2gcj.so") || !this.a.h().contains(db.a(this.f)) || new File(this.d).exists()) {
            return;
        }
        ThreadMethodProxy.start(this);
    }

    @Override // com.amap.api.mapcore2d.et.a
    public void a(Throwable th) {
        try {
            RandomAccessFile randomAccessFile = this.b;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            d();
            File file = new File(b(this.f, "tempfile"));
            if (!file.exists()) {
                try {
                    File parentFile = file.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdir();
                    }
                    file.createNewFile();
                } catch (Throwable th2) {
                    Cdo.c(th2, "sdl", "oe");
                }
            }
        } catch (Throwable th3) {
            Cdo.c(th3, "sdl", "oe");
        }
    }

    public static String b(Context context, String str) {
        return a(context, str);
    }

    @Override // com.amap.api.mapcore2d.et.a
    public void a(byte[] bArr, long j2) {
        try {
            if (this.b == null) {
                File file = new File(this.c);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                try {
                    this.b = new RandomAccessFile(file, "rw");
                } catch (FileNotFoundException e) {
                    Cdo.c(e, "sdl", "oDd");
                    d();
                }
            }
            RandomAccessFile randomAccessFile = this.b;
            if (randomAccessFile == null) {
                return;
            }
            try {
                randomAccessFile.seek(j2);
                this.b.write(bArr);
            } catch (IOException e2) {
                d();
                Cdo.c(e2, "sdl", "oDd");
            }
        } catch (Throwable th) {
            d();
            Cdo.c(th, "sdl", "oDd");
        }
    }

    public static String a(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("libso");
        sb.append(str2);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public cz(Context context, String str, String str2, String str3) {
        this.f = context;
        this.e = str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("temp.so");
        this.c = a(context, StringBuilderCache.release(sb));
        this.d = a(context, "libwgs2gcj.so");
        a aVar = new a(str2);
        this.a = aVar;
        this.h = new et(aVar);
    }
}
