package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L4K, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L4K {
    public String LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public String LJFF;
    public int LJI;
    public final String LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;
    public C08IY LJIIJ;

    public C0L4K() {
        this(null, null, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L4K)) {
            return false;
        }
        C0L4K c0l4k = (C0L4K) obj;
        return Intrinsics.areEqual(this.LIZ, c0l4k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0l4k.LIZIZ) && this.LIZJ == c0l4k.LIZJ && this.LIZLLL == c0l4k.LIZLLL && this.LJ == c0l4k.LJ && Intrinsics.areEqual(this.LJFF, c0l4k.LJFF) && this.LJI == c0l4k.LJI && Intrinsics.areEqual(this.LJII, c0l4k.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0l4k.LJIIIIZZ) && this.LJIIIZ == c0l4k.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0l4k.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        return ((((((((((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "NodeData(name=" + this.LIZ + ", type=" + this.LIZIZ + ", startTime=" + this.LIZJ + ", endTime=" + this.LIZLLL + ", status=" + this.LJ + ", errorMsg=" + this.LJFF + ", count=" + this.LJI + ", templateId=" + this.LJII + ", scene=" + this.LJIIIIZZ + ", hitCache=" + this.LJIIIZ + ", mediaInfo=" + this.LJIIJ + ')';
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIIZZ = str;
    }

    public C0L4K(String name, String scene, int i) {
        String type;
        int i2;
        String templateId;
        C08IY mediaInfo;
        name = (i & 1) != 0 ? "" : name;
        if ((i & 2) != 0) {
            type = "";
        } else {
            type = null;
        }
        int i3 = 0;
        if ((i & 16) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        if ((i & 128) != 0) {
            templateId = "";
        } else {
            templateId = null;
        }
        scene = (i & 256) != 0 ? "" : scene;
        if ((i & 1024) != 0) {
            mediaInfo = new C08IY(i3);
        } else {
            mediaInfo = null;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
        this.LIZ = name;
        this.LIZIZ = type;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = i2;
        this.LJFF = null;
        this.LJI = 0;
        this.LJII = templateId;
        this.LJIIIIZZ = scene;
        this.LJIIIZ = 0;
        this.LJIIJ = mediaInfo;
    }
}
