package com.amap.api.mapcore2d;

import com.amap.api.maps2d.AMapException;
import com.amap.api.maps2d.MapsInitializer;

/* loaded from: classes41.dex */
public abstract class bj<T, V> extends ew {
    public boolean a;
    public T b;
    public int f;
    public int g;

    public abstract V a(byte[] bArr);

    public V d() {
        return null;
    }

    public bj() {
        this.f = 1;
        this.g = 2;
    }

    public V a() {
        if (this.b != null) {
            return e();
        }
        return null;
    }

    private V e() throws AMapException {
        try {
            return b(b());
        } catch (AMapException e) {
            d();
            throw new AMapException(e.getErrorMessage());
        } catch (Throwable th) {
            cm.a(th, "ProtocalHandler", "GetDataMayThrow");
            return null;
        }
    }

    public byte[] b() throws InterruptedException, AMapException {
        int i = 0;
        while (i < this.f) {
            try {
                return c();
            } catch (cp e) {
                i++;
                if (i < this.f) {
                    try {
                        Thread.sleep(this.g * 1000);
                        cm.a(e, "ProtocalHandler", "getData");
                    } catch (InterruptedException unused) {
                        throw new AMapException(e.getMessage());
                    }
                } else {
                    throw new AMapException(e.a());
                }
            }
        }
        return null;
    }

    public byte[] c() {
        int protocol = MapsInitializer.getProtocol();
        ev evVarA = ev.a(false);
        if (protocol == 1) {
            if (this.a) {
                return evVarA.b(this);
            }
            return evVarA.d(this);
        }
        if (protocol == 2) {
            if (this.a) {
                return evVarA.a(this);
            }
            return evVarA.e(this);
        }
        return null;
    }

    public bj(T t2) {
        this();
        this.b = t2;
    }

    private V b(byte[] bArr) {
        return a(bArr);
    }
}
