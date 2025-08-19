package X;

import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MIB, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MIB {
    public final String LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final MixStruct LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final float LJIILIIL;
    public final String LJIILJJIL;
    public final boolean LJIILL;
    public final String LJIILLIIL;
    public final Map<String, String> LJIIZILJ;

    public C0MIB() {
        this(null, null, null, null, null, 262143);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MIB)) {
            return false;
        }
        C0MIB c0mib = (C0MIB) obj;
        return Intrinsics.areEqual(this.LIZ, c0mib.LIZ) && this.LIZIZ == c0mib.LIZIZ && this.LIZJ == c0mib.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0mib.LIZLLL) && Intrinsics.areEqual(this.LJ, c0mib.LJ) && Intrinsics.areEqual(this.LJFF, c0mib.LJFF) && Intrinsics.areEqual(this.LJI, c0mib.LJI) && this.LJII == c0mib.LJII && this.LJIIIIZZ == c0mib.LJIIIIZZ && this.LJIIIZ == c0mib.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0mib.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0mib.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0mib.LJIIL) && Float.compare(this.LJIILIIL, c0mib.LJIILIIL) == 0 && Intrinsics.areEqual(this.LJIILJJIL, c0mib.LJIILJJIL) && this.LJIILL == c0mib.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c0mib.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c0mib.LJIIZILJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        MixStruct mixStruct = this.LIZLLL;
        int iHashCode2 = (i + (mixStruct == null ? 0 : mixStruct.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode5 = (((((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode()) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIL;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Float.floatToIntBits(this.LJIILIIL)) * 31;
        String str7 = this.LJIILJJIL;
        int iHashCode8 = (((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.LJIILL ? 1231 : 1237)) * 31;
        String str8 = this.LJIILLIIL;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, String> map = this.LJIIZILJ;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "CompilationPlayParam(previousPage=" + this.LIZ + ", enterEpisode=" + this.LIZIZ + ", popDialog=" + this.LIZJ + ", mixInfo=" + this.LIZLLL + ", enterAid=" + this.LJ + ", recommendFeedAid=" + this.LJFF + ", recommendFeedAuthorId=" + this.LJI + ", continuouslyPlay=" + this.LJII + ", fromFeedMixBar=" + this.LJIIIIZZ + ", flowStartPositionInGeneralSearch=" + this.LJIIIZ + ", structureEnterMethod=" + this.LJIIJ + ", enterMethod=" + this.LJIIJJI + ", compilationEnterMethod=" + this.LJIIL + ", XTabPageVideoProgress=" + this.LJIILIIL + ", enterSource=" + this.LJIILJJIL + ", isXTabPage=" + this.LJIILL + ", trackParams=" + this.LJIILLIIL + ", logExtraMap=" + this.LJIIZILJ + ')';
    }

    public C0MIB(String str, String str2, String str3, String str4, Map map, int i) {
        long j;
        boolean z;
        String structureEnterMethod;
        String str5;
        float f;
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            j = 1;
        } else {
            j = 0;
        }
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        str2 = (i & 32) != 0 ? null : str2;
        str3 = (i & 64) != 0 ? null : str3;
        if ((i & 1024) != 0) {
            structureEnterMethod = "default";
        } else {
            structureEnterMethod = null;
        }
        if ((i & 2048) != 0) {
            str5 = "default";
        } else {
            str5 = null;
        }
        str4 = (i & 4096) != 0 ? "default" : str4;
        if ((i & 8192) != 0) {
            f = -1.0f;
        } else {
            f = 0.0f;
        }
        map = (i & 131072) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(structureEnterMethod, "structureEnterMethod");
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = false;
        this.LJIIIIZZ = false;
        this.LJIIIZ = 0;
        this.LJIIJ = structureEnterMethod;
        this.LJIIJJI = str5;
        this.LJIIL = str4;
        this.LJIILIIL = f;
        this.LJIILJJIL = null;
        this.LJIILL = false;
        this.LJIILLIIL = null;
        this.LJIIZILJ = map;
    }
}
