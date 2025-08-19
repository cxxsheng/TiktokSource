package X;

import android.graphics.Bitmap;
import com.bytedance.lighten.core.CircleOptions;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746200vQt {
    public final UrlModel LIZ;
    public final String LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public final Bitmap.Config LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final String LJII;
    public final Postprocessor LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;
    public CircleOptions LJIIJJI;
    public final String LJIIL;

    public final String toString() {
        return "PreLoadPicData(urlModel=" + this.LIZ + ", picType=" + this.LIZIZ + ", width=" + this.LIZJ + ", height=" + this.LIZLLL + ", config=" + this.LJ + ", usePrivate=" + this.LJFF + ", useEncrypt=" + this.LJI + ", tag=" + this.LJII + ", postProcessor=" + this.LJIIIIZZ + ", isLoadEmoji=" + this.LJIIIZ + ", callerId=" + this.LJIIJ + ", circleOptions=" + this.LJIIJJI + ", frescoMimyType=" + this.LJIIL + ')';
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1746200vQt)) {
            return false;
        }
        C1746200vQt c1746200vQt = (C1746200vQt) obj;
        if (!Intrinsics.areEqual(this.LIZ, c1746200vQt.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c1746200vQt.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c1746200vQt.LIZJ) || !Intrinsics.areEqual(this.LIZLLL, c1746200vQt.LIZLLL)) {
            return false;
        }
        return true;
    }

    public C1746200vQt(UrlModel urlModel, String str, Integer num, Integer num2, Bitmap.Config config, boolean z, boolean z2, String str2, C1776510wDm c1776510wDm, boolean z3, String str3, String str4, int i) {
        String str5 = str3;
        String str6 = str4;
        str = (i & 2) != 0 ? "jpeg" : str;
        num = (i & 4) != 0 ? null : num;
        num2 = (i & 8) != 0 ? null : num2;
        config = (i & 16) != 0 ? Bitmap.Config.RGB_565 : config;
        z = (i & 32) != 0 ? false : z;
        z2 = (i & 64) != 0 ? false : z2;
        str2 = (i & 128) != 0 ? "" : str2;
        c1776510wDm = (i & 256) != 0 ? null : c1776510wDm;
        boolean z4 = (i & 512) == 0 ? z3 : false;
        str5 = (i & 1024) != 0 ? null : str5;
        str6 = (i & 4096) != 0 ? null : str6;
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.LIZ = urlModel;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = config;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = str2;
        this.LJIIIIZZ = c1776510wDm;
        this.LJIIIZ = z4;
        this.LJIIJ = str5;
        this.LJIIJJI = null;
        this.LJIIL = str6;
    }
}
