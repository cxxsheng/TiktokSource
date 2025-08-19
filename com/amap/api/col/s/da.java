package com.amap.api.col.s;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public abstract class da extends br {
    public Context a;
    public bv b;
    public byte[] c;

    public abstract byte[] b();

    public String d() {
        return "2.1";
    }

    public final String j() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.b.d(), this.b.b());
    }

    public static byte[] B() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th22) {
                }
                return new byte[]{0};
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                    throw th3;
                } finally {
                    ci.a(th22, "bre", "grrd");
                }
            }
        }
    }

    @Override // com.amap.api.col.s.df
    public final Map<String, String> e() {
        String strF = bk.f(this.a);
        String strA = bn.a();
        String strA2 = bn.a(this.a, strA, "key=".concat(String.valueOf(strF)));
        HashMap map = new HashMap();
        map.put("ts", strA);
        map.put("key", strF);
        map.put("scode", strA2);
        return map;
    }

    private byte[] C() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrB = b();
            if (bArrB != null && bArrB.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byte[] bArrA = bn.a(bArrB);
                byteArrayOutputStream.write(a(bArrA));
                byteArrayOutputStream.write(bArrA);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    return byteArray;
                }
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray2 = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray2;
            } catch (Throwable th2) {
                return byteArray2;
            }
        } catch (Throwable th22) {
            try {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th222) {
                }
                return new byte[]{0};
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                    throw th3;
                } finally {
                    ci.a(th222, "bre", "gred");
                }
            }
        }
    }

    public static byte[] z() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(bw.a("PANDORA$"));
            byteArrayOutputStream.write(new byte[]{1});
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th22) {
                    return null;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                    throw th3;
                } finally {
                    ci.a(th22, "bre", "gbh");
                }
            }
        }
    }

    @Override // com.amap.api.col.s.df
    public final byte[] g() {
        byte[] bArr = this.c;
        if (bArr != null) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(z());
            byteArrayOutputStream.write(A());
            byteArrayOutputStream.write(B());
            byteArrayOutputStream.write(C());
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.c = byteArray;
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th22) {
                    return null;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                    throw th3;
                } finally {
                    ci.a(th22, "bre", "geb");
                }
            }
        }
    }

    private byte[] A() {
        boolean z;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{3});
            Context context = this.a;
            bv bvVar = this.b;
            if (bvVar != null && "navi".equals(bvVar.b())) {
                z = true;
            } else {
                z = false;
            }
            byte[] bArrA = bn.a(context, z);
            byteArrayOutputStream.write(a(bArrA));
            byteArrayOutputStream.write(bArrA);
            byte[] bArrA2 = bw.a(d());
            if (bArrA2 != null && bArrA2.length > 0) {
                byteArrayOutputStream.write(a(bArrA2));
                byteArrayOutputStream.write(bArrA2);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            byte[] bArrA3 = bw.a(j());
            if (bArrA3 != null && bArrA3.length > 0) {
                byteArrayOutputStream.write(a(bArrA3));
                byteArrayOutputStream.write(bArrA3);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                ci.a(th2, "bre", "gpd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                }
                return new byte[]{0};
            } catch (Throwable th4) {
                try {
                    byteArrayOutputStream.close();
                    throw th4;
                } finally {
                    ci.a(th3, "bre", "gred");
                }
            }
        }
    }

    public static byte[] a(byte[] bArr) {
        return bw.a(bArr.length);
    }

    public da(Context context, bv bvVar) {
        if (context != null) {
            this.a = context.getApplicationContext();
        }
        this.b = bvVar;
        q();
    }
}
