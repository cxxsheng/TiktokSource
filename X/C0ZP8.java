package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZP8, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZP8 {
    public final boolean LIZ;
    public final View LIZIZ;
    public final LiveMode LIZJ;
    public final String LIZLLL;
    public final C902250ZKy LJ;
    public final boolean LJFF;
    public final int LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;
    public final Context LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZP8)) {
            return false;
        }
        C0ZP8 c0zp8 = (C0ZP8) obj;
        return this.LIZ == c0zp8.LIZ && Intrinsics.areEqual(this.LIZIZ, c0zp8.LIZIZ) && this.LIZJ == c0zp8.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0zp8.LIZLLL) && Intrinsics.areEqual(this.LJ, c0zp8.LJ) && this.LJFF == c0zp8.LJFF && this.LJI == c0zp8.LJI && this.LJII == c0zp8.LJII && this.LJIIIIZZ == c0zp8.LJIIIIZZ && this.LJIIIZ == c0zp8.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0zp8.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0zp8.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        C902250ZKy c902250ZKy = this.LJ;
        return ((((((((((((((iHashCode + (c902250ZKy == null ? 0 : c902250ZKy.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InRoomStreamParam{source=");
        sb.append(this.LJIIJ);
        sb.append(",liveMode=");
        sb.append(this.LIZJ);
        sb.append(",pkBarHeight=");
        sb.append(this.LJI);
        sb.append(",transForPkBar=");
        sb.append(this.LJFF);
        sb.append(",allowRotateScreen=");
        sb.append(this.LJIIIZ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        C902250ZKy c902250ZKy = this.LJ;
        if (c902250ZKy == null || c902250ZKy.LIZ == null) {
            sb.append("appDataString=null,");
        }
        C902250ZKy c902250ZKy2 = this.LJ;
        if (c902250ZKy2 == null || c902250ZKy2.LIZIZ == null) {
            sb.append("appDataJson=null,");
        }
        sb.append("seiRaw=");
        sb.append(this.LIZLLL);
        sb.append(",playerView=");
        sb.append(this.LIZIZ);
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C0ZP8(boolean z, AbsLivePlayerView playerView, LiveMode liveMode, String seiRaw, C902250ZKy c902250ZKy, boolean z2, int i, boolean z3, int i2, boolean z4, String source, Context context) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(seiRaw, "seiRaw");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = z;
        this.LIZIZ = playerView;
        this.LIZJ = liveMode;
        this.LIZLLL = seiRaw;
        this.LJ = c902250ZKy;
        this.LJFF = z2;
        this.LJI = i;
        this.LJII = z3;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = z4;
        this.LJIIJ = source;
        this.LJIIJJI = context;
    }
}
