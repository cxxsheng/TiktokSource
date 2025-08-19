package com.amap.api.col.s;

import android.content.Context;
import com.GlobalProxyLancet;
import com.amap.api.col.s.ae;
import com.amap.api.col.s.df;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import java.util.Map;

/* loaded from: classes41.dex */
public abstract class a<T, V> extends br {
    public T b;
    public Context e;
    public boolean a = true;
    public int c = 1;
    public String d = "";
    public int k = 1;
    public String f = "";

    public abstract V a(String str);

    public abstract String a_();

    @Override // com.amap.api.col.s.df
    public final String c() {
        return "sea";
    }

    public ae.b d() {
        return null;
    }

    @Override // com.amap.api.col.s.df
    public Map<String, String> e() {
        return null;
    }

    @Override // com.amap.api.col.s.df
    public Map<String, String> f() {
        return null;
    }

    private String j() {
        return this.f;
    }

    public final V b() throws AMapException {
        if (this.b != null) {
            try {
                return A();
            } catch (AMapException e) {
                an.a(z(), j(), e);
                throw e;
            }
        }
        return null;
    }

    private String z() {
        String strA = a();
        if (strA != null) {
            try {
                int iIndexOf = strA.indexOf(".com/");
                int iIndexOf2 = strA.indexOf("?");
                if (iIndexOf2 == -1) {
                    return strA.substring(iIndexOf + 5);
                }
                return strA.substring(iIndexOf + 5, iIndexOf2);
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V A() throws AMapException {
        V v;
        ae aeVarA;
        ae.c cVarA;
        Object obj;
        try {
            ae.b bVarD = d();
            boolean zB = ae.a().b(bVarD);
            boolean z = false;
            int i = 0;
            boolean z2 = false;
            V vB = null;
            while (i < this.c) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        try {
                            int protocol = ServiceSettings.getInstance().getProtocol();
                            bq.a().a(this.e);
                            de deVarB = de.b();
                            if (zB && (cVarA = ae.a().a(bVarD)) != null && (obj = cVarA.a) != 0) {
                                try {
                                    an.a(this.e, bVarD.a, cVarA.b);
                                    z2 = true;
                                    vB = obj;
                                } catch (bj e) {
                                    e = e;
                                    z2 = true;
                                    vB = obj;
                                    an.a(this.e, z(), System.currentTimeMillis() - jCurrentTimeMillis, z);
                                    i++;
                                    if (i < this.c) {
                                        try {
                                            Thread.sleep(this.k * 1000);
                                            if (zB && !z2) {
                                                ae.a().a(bVarD, vB);
                                            }
                                            z = false;
                                        } catch (InterruptedException unused) {
                                            if (!"http连接失败 - ConnectionException".equals(e.getMessage()) && !"socket 连接异常 - SocketException".equals(e.getMessage()) && !"服务器连接失败 - UnknownServiceException".equals(e.getMessage())) {
                                                throw new AMapException(e.a(), 1, e.c());
                                            }
                                            throw new AMapException("http或socket连接失败 - ConnectionException", 1, e.c());
                                        }
                                    } else {
                                        if (!"http连接失败 - ConnectionException".equals(e.getMessage()) && !"socket 连接异常 - SocketException".equals(e.getMessage()) && !"未知的错误".equals(e.a()) && !"服务器连接失败 - UnknownServiceException".equals(e.getMessage())) {
                                            throw new AMapException(e.a(), 1, e.c());
                                        }
                                        throw new AMapException("http或socket连接失败 - ConnectionException", 1, e.c());
                                    }
                                } catch (AMapException e2) {
                                    e = e2;
                                    z2 = true;
                                    vB = obj;
                                    an.a(this.e, z(), System.currentTimeMillis() - jCurrentTimeMillis, z);
                                    i++;
                                    if (i < this.c) {
                                        if (zB && !z2) {
                                            aeVarA = ae.a();
                                            aeVarA.a(bVarD, vB);
                                        } else {
                                            z = false;
                                        }
                                    } else {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = true;
                                    v = obj;
                                    if (zB && !z2) {
                                        ae.a().a(bVarD, v);
                                    }
                                    throw th;
                                }
                            }
                            if (vB == null) {
                                byte[] bArrA = a(protocol, deVarB, this);
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                vB = b(bArrA);
                                an.a(this.e, z(), jCurrentTimeMillis2 - jCurrentTimeMillis, true);
                            }
                            i = this.c;
                        } catch (Throwable th2) {
                            th = th2;
                            v = vB;
                        }
                    } catch (bj e3) {
                        e = e3;
                    } catch (AMapException e4) {
                        e = e4;
                    }
                    if (zB && !z2) {
                        aeVarA = ae.a();
                        aeVarA.a(bVarD, vB);
                    } else {
                        z = false;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    v = null;
                }
            }
            return vB;
        } catch (AMapException e5) {
            throw e5;
        } catch (Throwable th4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
            throw new AMapException("未知错误");
        }
    }

    private V b(byte[] bArr) {
        return a(bArr);
    }

    public V a(byte[] bArr) throws AMapException {
        String str;
        try {
            str = new String(bArr, "utf-8");
        } catch (Exception e) {
            i.a(e, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        i.b(str);
        return a(str);
    }

    public a(Context context, T t2) {
        a(context, t2);
    }

    private void a(Context context, T t2) {
        this.e = context;
        this.b = t2;
        this.c = 1;
        b(ServiceSettings.getInstance().getSoTimeOut());
        a(ServiceSettings.getInstance().getConnectionTimeOut());
    }

    private byte[] a(int i, de deVar, br brVar) {
        df.c cVar;
        dg dgVarE;
        if (i == 1) {
            cVar = df.c.HTTP;
        } else {
            cVar = df.c.HTTPS;
        }
        a(cVar);
        if (this.a) {
            dgVarE = cz.a(brVar);
        } else {
            dgVarE = de.e(brVar);
        }
        if (dgVarE != null) {
            byte[] bArr = dgVarE.a;
            this.f = dgVarE.d;
            return bArr;
        }
        return null;
    }
}
