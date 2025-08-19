package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566270qkg {
    public final Fragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final C1566190qkY LJFF;
    public final AdLynxContainerModel LJI;
    public final InterfaceC1573350qw6 LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final AwemeRawAd LJIIJ;
    public final Function0<Integer> LJIIJJI;

    public final String toString() {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdLynxCardModelV2(fragment=");
        sb.append(this.LIZ);
        sb.append(", aid='");
        sb.append(this.LIZIZ);
        sb.append("', uid='");
        sb.append(this.LIZJ);
        sb.append("', awemeRawAd=");
        AwemeRawAd awemeRawAd = this.LJIIJ;
        if (awemeRawAd != null) {
            iHashCode = awemeRawAd.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(", calculateNativeAreaHeight=");
        sb.append(this.LJIIJJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1566270qkg(Fragment fragment, String aid, String uid, int i, int i2, C1566190qkY logModel, C1566280qkh traceModel, AdLynxContainerModel adLynxContainerModel, InterfaceC1573350qw6 interfaceC1573350qw6, boolean z, int i3, AwemeRawAd awemeRawAd, Function0<Integer> function0) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        Intrinsics.checkNotNullParameter(traceModel, "traceModel");
        this.LIZ = fragment;
        this.LIZIZ = aid;
        this.LIZJ = uid;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = logModel;
        this.LJI = adLynxContainerModel;
        this.LJII = interfaceC1573350qw6;
        this.LJIIIIZZ = z;
        this.LJIIIZ = i3;
        this.LJIIJ = awemeRawAd;
        this.LJIIJJI = function0;
    }
}
