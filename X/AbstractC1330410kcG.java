package X;

import android.view.View;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;

/* renamed from: X.0kcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1330410kcG extends C1330400kcF implements Observer<C09BC> {
    public AbstractC550510Lbi h;

    public abstract AbstractC550510Lbi LJIJJLI(View view);

    @Override // X.AbstractC1330370kcC
    public final void onDestroy() {
        super.onDestroy();
        AbstractC550510Lbi abstractC550510Lbi = this.h;
        if (abstractC550510Lbi != null) {
            abstractC550510Lbi.LJIIIZ();
        }
    }

    @Override // X.AbstractC1330370kcC
    public final void onStop() {
        super.onStop();
        AbstractC550510Lbi abstractC550510Lbi = this.h;
        if (abstractC550510Lbi != null) {
            abstractC550510Lbi.LJIIL();
        }
    }

    @Override // X.AbstractC1330370kcC
    public final void onCreate() {
        super.onCreate();
        C1318760kJT c1318760kJT = this.d;
        c1318760kJT.al1("video_params", this, false);
        c1318760kJT.al1("on_viewpager_page_selected", this, false);
    }

    @Override // X.C1330400kcF, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C09BC) obj);
    }

    @Override // X.AbstractC1330370kcC
    public final void LJIJ(View view) {
        AbstractC550510Lbi abstractC550510LbiLJIJJLI = LJIJJLI(view);
        this.h = abstractC550510LbiLJIJJLI;
        C1318760kJT c1318760kJT = this.d;
        if (c1318760kJT == null) {
            abstractC550510LbiLJIJJLI.getClass();
        } else {
            abstractC550510LbiLJIJJLI.c = c1318760kJT;
            abstractC550510LbiLJIJJLI.LJIIIIZZ(c1318760kJT);
        }
        VideoItemParams videoItemParams = (VideoItemParams) this.d.get("video_params");
        if (videoItemParams != null) {
            this.h.LJFF(videoItemParams);
        }
    }

    @Override // X.C1330400kcF
    /* renamed from: LJIJI */
    public final void onChanged(C09BC c09bc) {
        if (c09bc != null) {
            String str = c09bc.LIZ;
            str.getClass();
            if (!str.equals("on_viewpager_page_selected")) {
                if (str.equals("video_params")) {
                    Object obj = c09bc.LIZIZ;
                    if (obj == null) {
                        obj = null;
                    }
                    VideoItemParams videoItemParams = (VideoItemParams) obj;
                    AbstractC550510Lbi abstractC550510Lbi = this.h;
                    if (abstractC550510Lbi != null) {
                        abstractC550510Lbi.LJFF(videoItemParams);
                        return;
                    }
                    return;
                }
                return;
            }
            AbstractC550510Lbi abstractC550510Lbi2 = this.h;
            if (abstractC550510Lbi2 == null) {
                return;
            }
            abstractC550510Lbi2.LJIIJJI();
        }
    }
}
