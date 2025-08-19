package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;

/* renamed from: X.0Lbi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC550510Lbi {
    public Aweme a;
    public String b;
    public C1318760kJT c;
    public final Context d;
    public final View e;
    public Fragment f;
    public Aweme g;
    public final Object h;

    public abstract void LJII(View view);

    public abstract void LJIIIIZZ(C1318760kJT c1318760kJT);

    public abstract void LJIIIZ();

    public void LJIIJ() {
    }

    public void LJIIJJI() {
    }

    public void LJIIL() {
    }

    public void LJFF(VideoItemParams videoItemParams) {
        LJI(videoItemParams);
    }

    public void LJI(VideoItemParams videoItemParams) {
        if (videoItemParams == null) {
            return;
        }
        this.a = videoItemParams.getAweme();
        this.b = videoItemParams.getEventType();
        this.f = videoItemParams.fragment;
        this.g = videoItemParams.LJJJJI();
    }

    public AbstractC550510Lbi(View view, Object obj) {
        this.h = obj;
        this.d = view.getContext();
        this.e = view;
        LJII(view);
    }
}
