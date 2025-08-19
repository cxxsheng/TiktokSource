package com.amap.api.mapcore2d;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public abstract class es extends ew {
    public Context a;
    public da b;

    public abstract byte[] b();

    public abstract byte[] c();

    public String d() {
        return "2.1";
    }

    public boolean e() {
        return true;
    }

    public boolean k() {
        return false;
    }

    public String j() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.b.c(), this.b.a());
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> g() {
        String strF = cq.f(this.a);
        String strA = ct.a();
        Context context = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key=");
        sb.append(strF);
        String strA2 = ct.a(context, strA, StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        map.put("ts", strA);
        map.put("key", strF);
        map.put("scode", strA2);
        return map;
    }

    private byte[] q() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(db.a("PANDORA$"));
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
                    dl.a(th22, "bre", "gbh");
                }
            }
        }
    }

    private byte[] r() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrB = b();
            if (bArrB != null && bArrB.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byteArrayOutputStream.write(a(bArrB));
                byteArrayOutputStream.write(bArrB);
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
                    dl.a(th222, "bre", "grrd");
                }
            }
        }
    }

    private byte[] s() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrC = c();
            if (bArrC != null && bArrC.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byte[] bArrA = ct.a(this.a, bArrC);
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
                    dl.a(th222, "bre", "gred");
                }
            }
        }
    }

    @Override // com.amap.api.mapcore2d.ew
    public final byte[] a_() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(q());
            byteArrayOutputStream.write(i());
            byteArrayOutputStream.write(r());
            byteArrayOutputStream.write(s());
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
                    dl.a(th22, "bre", "geb");
                }
            }
        }
    }

    public byte[] i() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{3});
            if (e()) {
                byte[] bArrA = ct.a(this.a, k());
                byteArrayOutputStream.write(a(bArrA));
                byteArrayOutputStream.write(bArrA);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            byte[] bArrA2 = db.a(d());
            if (bArrA2 != null && bArrA2.length > 0) {
                byteArrayOutputStream.write(a(bArrA2));
                byteArrayOutputStream.write(bArrA2);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            byte[] bArrA3 = db.a(j());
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
                dl.a(th2, "bre", "gpd");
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
                    dl.a(th3, "bre", "gred");
                }
            }
        }
    }

    public byte[] a(byte[] bArr) {
        int length = bArr.length;
        return new byte[]{(byte) (length / 256), (byte) (length % 256)};
    }

    public es(Context context, da daVar) {
        if (context != null) {
            this.a = context.getApplicationContext();
        }
        this.b = daVar;
    }
}
