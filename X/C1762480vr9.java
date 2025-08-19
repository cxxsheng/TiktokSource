package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762480vr9 {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final float LJ;
    public final String LJFF;

    public C1762480vr9() {
        this.LIZ = 1;
        this.LIZIZ = -1;
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJFF = "";
        this.LIZ = 3;
        this.LIZJ = "";
        this.LIZIZ = 20000;
    }

    public C1762480vr9(String path, String extra) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = 1;
        this.LIZIZ = -1;
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJFF = "";
        this.LIZ = 1;
        this.LIZJ = path;
        this.LIZIZ = 20000;
        this.LJFF = extra;
    }

    public C1762480vr9(String path, String featureTag, float f) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(featureTag, "featureTag");
        this.LIZ = 1;
        this.LIZIZ = -1;
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJFF = "";
        this.LIZ = 4;
        this.LIZJ = path;
        this.LIZLLL = featureTag;
        this.LJ = f;
    }

    public C1762480vr9(int i, String path, String featureTag, float f) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(featureTag, "featureTag");
        this.LIZ = 1;
        this.LIZIZ = -1;
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJFF = "";
        this.LIZIZ = i;
        this.LIZ = 4;
        this.LIZJ = path;
        this.LIZLLL = featureTag;
        this.LJ = f;
    }
}
