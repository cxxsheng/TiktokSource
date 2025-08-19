package com.bytedance.android.live.base.model.multisearch;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MultiSearchParams {
    public final Bitmap LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final HashMap<String, String> LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MultiSearchParams) {
            return CheckNpe.checkEqual(((MultiSearchParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiSearchParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public MultiSearchParams(Bitmap bitmap, String pageType, String enterFrom, String openSearchPage, String enterFromSecond, String searchFrom, int i, int i2, String federationInfo, HashMap<String, String> logMap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(openSearchPage, "openSearchPage");
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        Intrinsics.checkNotNullParameter(searchFrom, "searchFrom");
        Intrinsics.checkNotNullParameter(federationInfo, "federationInfo");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        this.LIZ = bitmap;
        this.LIZIZ = pageType;
        this.LIZJ = enterFrom;
        this.LIZLLL = openSearchPage;
        this.LJ = enterFromSecond;
        this.LJFF = searchFrom;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = federationInfo;
        this.LJIIIZ = logMap;
    }
}
