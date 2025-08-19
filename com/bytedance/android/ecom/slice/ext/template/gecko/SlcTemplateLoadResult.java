package com.bytedance.android.ecom.slice.ext.template.gecko;

import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class SlcTemplateLoadResult {
    public final SlcElement LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    private Object[] getObjects() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlcTemplateLoadResult) {
            return CheckNpe.checkEqual(((SlcTemplateLoadResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(getObjects());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlcTemplateLoadResult:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getGeckoErrorCode() {
        return this.LIZLLL;
    }

    public final String getGeckoErrorMsg() {
        return this.LJ;
    }

    public final long getGeckoVersion() {
        return this.LIZJ;
    }

    public final String getLoadFrom() {
        return this.LJFF;
    }

    public final String getLoadSeq() {
        return this.LJI;
    }

    public final SlcElement getRootElement() {
        return this.LIZ;
    }

    public final String getTemplateJsonStr() {
        return this.LJII;
    }

    public final boolean isHitCache() {
        return this.LIZIZ;
    }

    public static SlcTemplateLoadResult LIZ(SlcTemplateLoadResult slcTemplateLoadResult) {
        SlcElement slcElement = slcTemplateLoadResult.LIZ;
        long j = slcTemplateLoadResult.LIZJ;
        int i = slcTemplateLoadResult.LIZLLL;
        String str = slcTemplateLoadResult.LJ;
        String str2 = slcTemplateLoadResult.LJFF;
        String str3 = slcTemplateLoadResult.LJI;
        String str4 = slcTemplateLoadResult.LJII;
        slcTemplateLoadResult.getClass();
        return new SlcTemplateLoadResult(slcElement, true, j, i, str, str2, str3, str4);
    }

    public SlcTemplateLoadResult(SlcElement slcElement, boolean z, long j, int i, String str, String str2, String str3, String str4) {
        this.LIZ = slcElement;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
    }

    public /* synthetic */ SlcTemplateLoadResult(SlcElement slcElement, long j, int i, String str, String str2, String str3, String str4, int i2) {
        this(slcElement, false, (i2 & 4) != 0 ? 0L : j, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? null : str, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : str3, (i2 & 128) == 0 ? str4 : null);
    }
}
