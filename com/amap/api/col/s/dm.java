package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* loaded from: classes41.dex */
public class dm {
    public static boolean a = false;
    public static int b = 20;
    public static int c = 20;
    public static WeakReference<dh> d;
    public static int e;

    public static class a extends ee {
        public static int a = 1;
        public static int b = 2;
        public static int c = 3;
        public CallbackRunnable _d_p;
        public Context d;
        public dl f;
        public int g;
        public List<dl> h;

        @Override // com.amap.api.col.s.ee
        public final void a() {
            dl dlVar;
            ByteArrayOutputStream byteArrayOutputStream;
            int i = this.g;
            if (i == 1) {
                try {
                    if (this.d != null && this.f != null) {
                        synchronized (dm.class) {
                            if (this.d != null && (dlVar = this.f) != null) {
                                dm.a(this.d, dlVar.a());
                                return;
                            }
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    cl.c(th, "stm", "as");
                    return;
                }
            }
            if (i == 2) {
                try {
                    synchronized (dm.class) {
                        if (this.h != null && this.d != null) {
                            byte[] byteArray = new byte[0];
                            ByteArrayOutputStream byteArrayOutputStream2 = null;
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    for (dl dlVar2 : this.h) {
                                        if (dlVar2 != null) {
                                            byteArrayOutputStream.write(dlVar2.a());
                                        }
                                    }
                                    byteArray = byteArrayOutputStream.toByteArray();
                                } catch (Throwable th2) {
                                    th = th2;
                                    byteArrayOutputStream2 = byteArrayOutputStream;
                                    try {
                                        cl.c(th, "stm", "aStB");
                                        if (byteArrayOutputStream2 != null) {
                                            try {
                                                byteArrayOutputStream2.close();
                                            } catch (Throwable th3) {
                                                th = th3;
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                                dm.a(this.d, byteArray);
                                                return;
                                            }
                                        }
                                        dm.a(this.d, byteArray);
                                        return;
                                    } finally {
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th5) {
                                th = th5;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                dm.a(this.d, byteArray);
                                return;
                            }
                            dm.a(this.d, byteArray);
                            return;
                        }
                        return;
                    }
                } catch (Throwable th6) {
                    cl.c(th6, "stm", "apb");
                    return;
                }
            }
            if (i == 3) {
                try {
                    if (this.d == null) {
                        return;
                    }
                    dh dhVarA = dn.a(dm.d);
                    dn.a(this.d, dhVarA, cj.h, 1000, 307200, "2");
                    if (dhVarA.g == null) {
                        dhVarA.g = new Cdo(new ds(this.d, new dp(new dt(new dv()))));
                    }
                    dhVarA.h = 3600000;
                    if (TextUtils.isEmpty(dhVarA.i)) {
                        dhVarA.i = "cKey";
                    }
                    if (dhVarA.f == null) {
                        Context context = this.d;
                        dhVarA.f = new dz(context, dhVarA.h, dhVarA.i, new dw(dhVarA.a, new dx(context, dm.a, dm.c * 1024, dm.b * 1024, "staticUpdate", dm.e * 1024)));
                    }
                    di.a(dhVarA);
                } catch (Throwable th7) {
                    cl.c(th7, "stm", "usd");
                }
            }
        }

        public a(Context context, int i) {
            this.d = context;
            this.g = i;
        }

        public a(Context context, int i, List<dl> list) {
            this(context, i);
            this.h = list;
        }

        public a(Context context, int i, dl dlVar) {
            this(context, i);
            this.f = dlVar;
        }
    }

    public static void a(Context context) {
        ed.a().b(new a(context, a.c));
    }

    public static synchronized void a(List<dl> list, Context context) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    ed.a().b(new a(context, a.b, list));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void a(dl dlVar, Context context) {
        ed.a().b(new a(context, a.a, dlVar));
    }

    public static /* synthetic */ void a(Context context, byte[] bArr) {
        dh dhVarA = dn.a(d);
        dn.a(context, dhVarA, cj.h, 1000, 307200, "2");
        if (dhVarA.e == null) {
            dhVarA.e = new cp();
        }
        Random random = new Random();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Integer.toString(random.nextInt(100)));
        sb.append(Long.toString(System.nanoTime()));
        try {
            di.a(StringBuilderCache.release(sb), bArr, dhVarA);
        } catch (Throwable th) {
            cl.c(th, "stm", "wts");
        }
    }
}
