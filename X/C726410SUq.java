package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726410SUq {
    public final Function1<? super ViewGroup, ? extends View> LIZ;
    public final Function1<? super ViewGroup, ? extends View> LIZIZ;
    public final Function1<? super ViewGroup, ? extends Pair<? extends View, ? extends View>> LIZJ;
    public final C726470SUw LIZLLL;
    public final C726500SUz LJ;
    public final C726490SUy LJFF;
    public final C0SV1 LJI;
    public final C0SV2 LJII;
    public final C0SV3 LJIIIIZZ;

    public C726410SUq() {
        this(null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C726410SUq)) {
            return false;
        }
        C726410SUq c726410SUq = (C726410SUq) obj;
        return Intrinsics.areEqual(this.LIZ, c726410SUq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c726410SUq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c726410SUq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c726410SUq.LIZLLL) && Intrinsics.areEqual(this.LJ, c726410SUq.LJ) && Intrinsics.areEqual(this.LJFF, c726410SUq.LJFF) && Intrinsics.areEqual(this.LJI, c726410SUq.LJI) && Intrinsics.areEqual(this.LJII, c726410SUq.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c726410SUq.LJIIIIZZ);
    }

    public final int hashCode() {
        Function1<? super ViewGroup, ? extends View> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<? super ViewGroup, ? extends View> function12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<? super ViewGroup, ? extends Pair<? extends View, ? extends View>> function13 = this.LIZJ;
        return ((((((((((((iHashCode2 + (function13 != null ? function13.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceListViewConfig(loadingView=");
        sb.append(this.LIZ);
        sb.append(", emptyView=");
        sb.append(this.LIZIZ);
        sb.append(", errorRetryView=");
        sb.append(this.LIZJ);
        sb.append(", downloadIconConfig=");
        sb.append(this.LIZLLL);
        sb.append(", resourceImageConfig=");
        sb.append(this.LJ);
        sb.append(", resourceTextConfig=");
        sb.append(this.LJFF);
        sb.append(", itemSelectorConfig=");
        sb.append(this.LJI);
        sb.append(", firstNullItemConfig=");
        sb.append(this.LJII);
        sb.append(", customItemConfig=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C726410SUq(C726470SUw c726470SUw, C726500SUz c726500SUz, C0SV1 c0sv1, int i) {
        C726490SUy resourceTextConfig;
        C0SV2 firstNullItemConfig;
        C0SV3 customItemConfig;
        C0SV1 itemSelectorConfig = c0sv1;
        C726500SUz resourceImageConfig = c726500SUz;
        C726470SUw downloadIconConfig = c726470SUw;
        downloadIconConfig = (i & 8) != 0 ? new C726470SUw(0, 0, 0, null, NitaOptAB.OPEN_ALL) : downloadIconConfig;
        resourceImageConfig = (i & 16) != 0 ? new C726500SUz(0, 0, 0, 255) : resourceImageConfig;
        if ((i & 32) != 0) {
            resourceTextConfig = new C726490SUy(0, 0, null, 0, 0, NitaOptAB.OPEN_ALL);
        } else {
            resourceTextConfig = null;
        }
        itemSelectorConfig = (i & 64) != 0 ? new C0SV1(0, 0, 0, false, 255) : itemSelectorConfig;
        if ((i & 128) != 0) {
            firstNullItemConfig = new C0SV2(0, 0, false, 63);
        } else {
            firstNullItemConfig = null;
        }
        if ((i & 256) != 0) {
            customItemConfig = new C0SV3(null);
        } else {
            customItemConfig = null;
        }
        Intrinsics.checkNotNullParameter(downloadIconConfig, "downloadIconConfig");
        Intrinsics.checkNotNullParameter(resourceImageConfig, "resourceImageConfig");
        Intrinsics.checkNotNullParameter(resourceTextConfig, "resourceTextConfig");
        Intrinsics.checkNotNullParameter(itemSelectorConfig, "itemSelectorConfig");
        Intrinsics.checkNotNullParameter(firstNullItemConfig, "firstNullItemConfig");
        Intrinsics.checkNotNullParameter(customItemConfig, "customItemConfig");
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = downloadIconConfig;
        this.LJ = resourceImageConfig;
        this.LJFF = resourceTextConfig;
        this.LJI = itemSelectorConfig;
        this.LJII = firstNullItemConfig;
        this.LJIIIIZZ = customItemConfig;
    }
}
