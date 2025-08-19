package X;

import android.app.Activity;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20675315oa extends AbstractC1082920eB5 {
    public final String LJII = "live";
    public final int LJIIIIZZ;
    public String LJIIIZ;

    @Override // X.AbstractC1082920eB5
    public final String LJ() {
        return this.LJII;
    }

    @Override // X.AbstractC1082920eB5
    public final String LJFF() {
        return this.LJIIIZ;
    }

    @Override // X.AbstractC1082920eB5
    public final int LJI() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC1082920eB5
    public final void LJII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIZ = str;
    }

    public C20675315oa(ShareParams shareParams, Activity activity, LiveSharePackage liveSharePackage) {
        this.LJIIIIZZ = LiveSharePackage.Companion.LIZLLL(shareParams);
        this.LJIIIZ = LiveSharePackage.Companion.LIZJ(shareParams, activity, liveSharePackage, true);
    }
}
