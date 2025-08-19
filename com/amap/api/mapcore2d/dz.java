package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.eb;
import com.amap.api.mapcore2d.ee;
import com.amap.api.mapcore2d.et;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.RandomAccessFile;

/* loaded from: classes41.dex */
public class dz implements et.a {
    public ea a;
    public da b;
    public String c;
    public RandomAccessFile d;
    public Context e;
    public et f;

    @Override // com.amap.api.mapcore2d.et.a
    public void b() {
    }

    public void a() {
        try {
            eg.b().a().submit(new a(0));
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "startDownload()");
        }
    }

    @Override // com.amap.api.mapcore2d.et.a
    public void c() {
        try {
            RandomAccessFile randomAccessFile = this.d;
            if (randomAccessFile == null) {
                return;
            }
            eh.a(randomAccessFile);
            String strB = this.a.b();
            if (eh.b(this.c, strB)) {
                a(strB);
                ff ffVar = new ff(this.e, this.b.a(), this.b.b(), "O008");
                ffVar.a("{\"param_int_first\":1}");
                fg.a(ffVar, this.e);
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.c));
            } catch (Throwable th) {
                eh.a(th, "dDownLoad", "onFinish");
            }
        } catch (Throwable th2) {
            eh.a(th2, "dDownLoad", "onFinish()");
        }
    }

    public boolean d() {
        boolean z;
        ea eaVar = this.a;
        if (eaVar != null && eaVar.d()) {
            z = true;
        } else {
            z = false;
        }
        try {
            if (db.b(this.e) || !eh.a(this.b, this.a) || !eh.a(this.a) || !eh.a(this.e, z) || eh.a(this.e, this.a, this.b) || !eh.a(this.e, this.b, this.a)) {
                return false;
            }
            eb.b(this.e, this.b.a());
            return true;
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "isNeedDownload()");
            return false;
        }
    }

    public class a implements Runnable {
        public CallbackRunnable _d_p;
        public int b;
        public dt c;
        public String d;

        @Override // java.lang.Runnable
        public void run() {
            int i = this.b;
            if (i != 0) {
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        try {
                            dz dzVar = dz.this;
                            eb.a(dzVar.e, this.c, dzVar.b, dzVar.c, this.d);
                            dz dzVar2 = dz.this;
                            eb.a(dzVar2.e, dzVar2.b);
                            return;
                        } catch (Throwable th) {
                            eh.a(th, "dDownLoad", "processDownloadedFile()");
                            return;
                        }
                    }
                    return;
                }
                try {
                    dz dzVar3 = dz.this;
                    eb.a(dzVar3.e, this.c, dzVar3.b, dzVar3.c, dzVar3.a.e);
                    dz dzVar4 = dz.this;
                    eb.a(dzVar4.e, dzVar4.b);
                    return;
                } catch (Throwable th2) {
                    eh.a(th2, "dDownLoad", "onFinish2");
                    return;
                }
            }
            try {
                if (dz.this.d()) {
                    dz dzVar5 = dz.this;
                    ff ffVar = new ff(dzVar5.e, dzVar5.b.a(), dz.this.b.b(), "O008");
                    ffVar.a("{\"param_int_first\":0}");
                    fg.a(ffVar, dz.this.e);
                    dz.this.f.a(dz.this);
                }
            } catch (Throwable th3) {
                eh.a(th3, "dDownLoad", "run()");
            }
        }

        public a(int i) {
            this.b = i;
        }

        public a(dt dtVar, int i) {
            this.b = i;
            this.c = dtVar;
        }
    }

    @Override // com.amap.api.mapcore2d.et.a
    public void a(Throwable th) {
        try {
            eh.a(this.d);
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    private void a(String str) {
        String strC = this.a.c();
        dt dtVar = new dt(this.e, ed.c());
        ea eaVar = this.a;
        ee.a aVar = new ee.a(eaVar.b, str, eaVar.c, strC, eaVar.e);
        aVar.a("copy");
        ee eeVarA = aVar.a();
        ea eaVar2 = this.a;
        eb.a.a(dtVar, eeVarA, ee.a(eaVar2.b, eaVar2.c, strC, eaVar2.e));
        a(this.e, this.a.c);
        try {
            eg.b().a().submit(new a(dtVar, 2));
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "onFinish1");
        }
    }

    @Override // com.amap.api.mapcore2d.et.a
    public void a(byte[] bArr, long j) {
        try {
            if (this.d == null) {
                File file = new File(this.c);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                this.d = new RandomAccessFile(file, "rw");
            }
            this.d.seek(j);
            this.d.write(bArr);
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "onDownload()");
        }
    }

    private void a(Context context, String str) {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, str, 0).edit();
            editorEdit.clear();
            editorEdit.commit();
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "clearMarker()");
        }
    }

    public dz(Context context, ea eaVar, da daVar) {
        try {
            this.e = context.getApplicationContext();
            this.b = daVar;
            if (eaVar == null) {
                return;
            }
            this.a = eaVar;
            this.f = new et(new ej(eaVar));
            this.c = eb.a(context, this.a.b);
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "DexDownLoad()");
        }
    }
}
