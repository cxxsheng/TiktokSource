package X;

import Y.AObjectS42S0110000_28;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.IExternalService;

/* renamed from: X.0knV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337380knV {
    public final Activity LIZ;
    public final Fragment LIZIZ;
    public final Music LIZJ;
    public final Aweme LIZLLL;
    public final FeedParam LJ;
    public final Bundle LJFF;
    public final int LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public final void LIZ(boolean z) {
        if (this.LIZJ == null) {
            return;
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.execute(new AObjectS42S0110000_28(this, z, 1));
    }

    public C1337380knV(Activity activity, Fragment fragment, Music music, Aweme aweme, FeedParam feedParam, String str, Bundle bundle, int i) {
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = music;
        this.LIZLLL = aweme;
        this.LJ = feedParam;
        this.LJFF = bundle;
        if (bundle != null) {
            this.LJII = bundle.getString("id");
            this.LJIIIIZZ = bundle.getString("from_group_id");
            this.LJIIIZ = bundle.getString("track_params");
        }
        if (TextUtils.isEmpty(this.LJIIIIZZ) && feedParam != null && !TextUtils.isEmpty(feedParam.getFromGroupId())) {
            this.LJIIIIZZ = feedParam.getFromGroupId();
        }
        this.LJI = i;
        this.LJIIJ = str;
    }
}
