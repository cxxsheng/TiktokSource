package com.bytedance.android.ecom.arch.slice.render;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class SlcTemplateInfo {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public long LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public SlcTemplateInfo() {
        String str = null;
        this(str, str, str, str, str, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlcTemplateInfo) {
            return CheckNpe.checkEqual(((SlcTemplateInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlcTemplateInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ SlcTemplateInfo(String str, String str2, String str3, String str4, String str5, int i) {
        this(0L, (i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 16) != 0 ? null : str4, null, (i & 64) != 0 ? null : str5);
    }

    public SlcTemplateInfo(long j, String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
