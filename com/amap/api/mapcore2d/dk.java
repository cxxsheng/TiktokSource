package com.amap.api.mapcore2d;

/* loaded from: classes17.dex */
public class dk {
    public final int a = 37;
    public int b = 17;

    public int a() {
        return this.b;
    }

    public dk a(boolean z) {
        this.b = (this.b * this.a) + (!z ? 1 : 0);
        return this;
    }

    public dk a(byte b) {
        this.b = (this.b * this.a) + b;
        return this;
    }

    public dk a(char c) {
        this.b = (this.b * this.a) + c;
        return this;
    }

    public dk a(double[] dArr) {
        if (dArr == null) {
            this.b *= this.a;
        } else {
            for (double d : dArr) {
                a(d);
            }
        }
        return this;
    }

    public dk a(float f) {
        this.b = (this.b * this.a) + Float.floatToIntBits(f);
        return this;
    }

    public dk a(int i) {
        this.b = (this.b * this.a) + i;
        return this;
    }

    public dk a(long j) {
        this.b = (this.b * this.a) + ((int) (j ^ (j >> 32)));
        return this;
    }

    public dk a(long[] jArr) {
        if (jArr == null) {
            this.b *= this.a;
        } else {
            for (long j : jArr) {
                a(j);
            }
        }
        return this;
    }

    public dk a(Object obj) {
        if (obj == null) {
            this.b *= this.a;
            return this;
        }
        if (obj.getClass().isArray()) {
            if (obj instanceof long[]) {
                a((long[]) obj);
                return this;
            }
            if (obj instanceof int[]) {
                a((int[]) obj);
                return this;
            }
            if (obj instanceof short[]) {
                a((short[]) obj);
                return this;
            }
            if (obj instanceof char[]) {
                a((char[]) obj);
                return this;
            }
            if (obj instanceof byte[]) {
                a((byte[]) obj);
                return this;
            }
            if (obj instanceof double[]) {
                a((double[]) obj);
                return this;
            }
            if (obj instanceof float[]) {
                a((float[]) obj);
                return this;
            }
            if (obj instanceof boolean[]) {
                a((boolean[]) obj);
                return this;
            }
            a((Object[]) obj);
            return this;
        }
        this.b = (this.b * this.a) + obj.hashCode();
        return this;
    }

    public dk a(short s) {
        this.b = (this.b * this.a) + s;
        return this;
    }

    public int hashCode() {
        return a();
    }

    public dk a(double d) {
        a(Double.doubleToLongBits(d));
        return this;
    }

    public dk a(float[] fArr) {
        if (fArr == null) {
            this.b *= this.a;
        } else {
            for (float f : fArr) {
                a(f);
            }
        }
        return this;
    }

    public dk a(boolean[] zArr) {
        if (zArr == null) {
            this.b *= this.a;
        } else {
            for (boolean z : zArr) {
                a(z);
            }
        }
        return this;
    }

    public dk a(Object[] objArr) {
        if (objArr == null) {
            this.b *= this.a;
        } else {
            for (Object obj : objArr) {
                a(obj);
            }
        }
        return this;
    }

    public dk a(short[] sArr) {
        if (sArr == null) {
            this.b *= this.a;
        } else {
            for (short s : sArr) {
                a(s);
            }
        }
        return this;
    }

    public dk a(int[] iArr) {
        if (iArr == null) {
            this.b *= this.a;
        } else {
            for (int i : iArr) {
                a(i);
            }
        }
        return this;
    }

    public dk a(byte[] bArr) {
        if (bArr == null) {
            this.b *= this.a;
        } else {
            for (byte b : bArr) {
                a(b);
            }
        }
        return this;
    }

    public dk a(char[] cArr) {
        if (cArr == null) {
            this.b *= this.a;
        } else {
            for (char c : cArr) {
                a(c);
            }
        }
        return this;
    }
}
