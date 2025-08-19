package com.android.dx.dex.code;

import X.C2372961Ho3;

/* loaded from: classes49.dex */
public final class LocalList extends C2372961Ho3 {
    public static final LocalList c = new LocalList(0);

    public enum Disposition {
        START,
        END_SIMPLY,
        END_REPLACED,
        END_MOVED,
        END_CLOBBERED_BY_PREV,
        END_CLOBBERED_BY_NEXT
    }

    public LocalList(int i) {
        super(i);
    }
}
