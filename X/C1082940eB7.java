package X;

import android.app.Dialog;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eB7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082940eB7 extends AbstractC1082920eB5 {
    public final String LJII;
    public final int LJIIIIZZ;
    public Dialog LJIIIZ;

    @Override // X.AbstractC1069060doj
    public final Dialog LIZ() {
        return this.LJIIIZ;
    }

    @Override // X.AbstractC1082920eB5
    public final String LJ() {
        return this.LJII;
    }

    @Override // X.AbstractC1082920eB5
    public final int LJI() {
        return this.LJIIIIZZ;
    }

    public final Aweme LJIIIIZZ() {
        Aweme aweme;
        Object obj = this.LJ.get("aweme");
        if (!(obj instanceof Aweme) || (aweme = (Aweme) obj) == null) {
            return new Aweme();
        }
        return aweme;
    }

    @Override // X.AbstractC1069060doj
    public final void LIZLLL(Dialog dialog) {
        this.LJIIIZ = dialog;
    }

    public C1082940eB7(Aweme aweme, SharePackage sharePackage, InterfaceC2238708j8<C21629419e5> listener, C1084170eD6 c1084170eD6) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII = UGCMonitor.TYPE_VIDEO;
        SceneType sceneType = SceneType.all;
        this.LJIIIIZZ = 1;
        HashMap<String, Object> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("aweme", aweme), TuplesKt.to("listener", listener));
        Intrinsics.checkNotNullParameter(mapHashMapOf, "<set-?>");
        this.LJ = mapHashMapOf;
        if (ShareExperimentImpl.LJIILIIL().LJIIJJI()) {
            this.LJI = c1084170eD6;
        }
        this.LIZIZ = sharePackage;
    }
}
