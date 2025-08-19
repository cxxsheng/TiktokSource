package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ePM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091770ePM {
    public final Activity LIZ;
    public final SharePackage LIZIZ;
    public final C1087030eHi LIZJ;
    public final String LIZLLL;
    public int LJ;
    public final String LJFF;
    public Function1<? super C1086920eHX, ? extends SharePanelModel> LJI;
    public int LJII;
    public final List<ShareChannelModel> LJIIIIZZ;
    public final List<ShareChannelModel> LJIIIZ;

    public final void LIZ(ShareChannelModel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        ((ArrayList) this.LJIIIIZZ).add(channel);
    }

    public C1091770ePM(Activity activity, SharePackage sharePackage, C1087030eHi newConfigBuilder) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(newConfigBuilder, "newConfigBuilder");
        this.LIZ = activity;
        this.LIZIZ = sharePackage;
        this.LIZJ = newConfigBuilder;
        this.LIZLLL = "default";
        this.LJ = -1;
        this.LJFF = "";
        this.LJII = R.style.__res_0x7f120ae8;
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
    }
}
