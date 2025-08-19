package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086970eHc {
    public final Activity LIZ;
    public final SharePackage LIZIZ;
    public final Aweme LIZJ;
    public final InterfaceC2238708j8<C21629419e5> LIZLLL;
    public final Bundle LJ;
    public final Fragment LJFF;

    public final boolean LIZIZ() {
        if (this.LJ.getInt("screen_orientation", 0) != 1) {
            return false;
        }
        return true;
    }

    public final String LIZ() {
        if (LIZIZ()) {
            return SharePanelScene.LANDSCAPE_SHARE_PANEL.getScene();
        }
        if (this.LIZJ.isAd()) {
            return SharePanelScene.FEED_AD_SHARE_PANEL.getScene();
        }
        if (C1085700eFZ.LIZ(this.LIZJ)) {
            return SharePanelScene.LONG_ARTICLE.getScene();
        }
        return SharePanelScene.FEED_SHARE_PANEL.getScene();
    }

    public C1086970eHc(Activity activity, AwemeSharePackage sharePackage, Aweme aweme, InterfaceC2238708j8 eventListener, Bundle extras, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ = activity;
        this.LIZIZ = sharePackage;
        this.LIZJ = aweme;
        this.LIZLLL = eventListener;
        this.LJ = extras;
        this.LJFF = fragment;
    }
}
