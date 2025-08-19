package com.bytedance.android.live.ai.api;

/* loaded from: classes16.dex */
public class InferResponse {
    public static final /* synthetic */ int LJ = 0;
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public InferResponse() {
        boolean z = false;
        this(z, z, 31);
    }

    public final String getRawString() {
        return this.LIZLLL;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InferResponse(boolean z, boolean z2, int i) {
        String str;
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        int i2 = (i & 8) != 0 ? -9999 : 0;
        if ((i & 16) != 0) {
            str = "infer failed";
        } else {
            str = null;
        }
        this(i2, str, z, z2);
    }

    public InferResponse(int i, String str, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = str;
    }
}
