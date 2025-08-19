package com.bytedance.android.live.base.abtest;

import X.C0QEZ;
import X.C12CZ;
import java.lang.reflect.Type;

/* loaded from: classes8.dex */
public final class ClientABTestKey<T> {
    public final String LIZ;
    public final Type LIZIZ;
    public final T LIZJ;
    public final boolean LIZLLL;
    public final C0QEZ LJ;

    public ClientABTestKey(C12CZ c12cz, String str, Type type) {
        this(str, type, c12cz, false, 0);
    }

    public ClientABTestKey(String str, Type type, Object obj) {
        this(str, type, obj, true, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClientABTestKey(String str, Type type, Object obj, boolean z, int i) {
        this.LIZ = str;
        this.LIZIZ = type;
        this.LIZJ = obj;
        this.LIZLLL = z;
        this.LJ = new C0QEZ(i);
    }
}
