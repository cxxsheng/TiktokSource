package X;

import Y.AObjectS158S0100000_20;
import Y.ASListenerS11S0100000_20;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ezlist.EzListConfig;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter;
import com.ss.android.ugc.aweme.ml.video.ab.LandscapeMixSegmentExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849310XDi extends SplitListBasePresenter {
    public long k;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter
    public final void T() {
        super.T();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter
    public final C849320XDj W() {
        return (C849320XDj) ViewModelProviders.of(this.a).get(C849320XDj.class);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter
    public final C849300XDh V() {
        C849300XDh c849300XDh = new C849300XDh(new EzListConfig(new C847730X7g(1), null, null, null, null, null, null, 120), this.a);
        c849300XDh.getTypePool().getRealPool().register(LandscapeFeedItem.class, C09G1.class, null);
        c849300XDh.observeViewModel(U());
        return c849300XDh;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter
    public final void Y() {
        super.Y();
        if (LandscapeMixSegmentExperiment.LIZ()) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.addOnScrollListener(new ASListenerS11S0100000_20(this, 9));
            }
            U().d.observe(this.a, new AObjectS158S0100000_20(this, 58));
            U().n.observe(this.a, new AObjectS158S0100000_20(this, 59));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0068 A[Catch: all -> 0x00ce, LOOP:0: B:27:0x0045->B:41:0x0068, LOOP_END, TryCatch #0 {all -> 0x00ce, blocks: (B:2:0x0000, B:4:0x0005, B:5:0x0009, B:7:0x000d, B:14:0x0019, B:15:0x0021, B:17:0x0030, B:19:0x0034, B:20:0x0038, B:27:0x0045, B:29:0x0049, B:30:0x004d, B:32:0x0051, B:34:0x0055, B:36:0x005b, B:37:0x005f, B:41:0x0068, B:69:0x00ad, B:71:0x00b7, B:46:0x0072, B:48:0x0078, B:50:0x007e, B:52:0x0082, B:53:0x0086, B:55:0x008a, B:58:0x0091, B:60:0x0097, B:62:0x009b, B:63:0x009f, B:65:0x00a3, B:67:0x00a7, B:72:0x00c8), top: B:77:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0072 A[Catch: all -> 0x00ce, TryCatch #0 {all -> 0x00ce, blocks: (B:2:0x0000, B:4:0x0005, B:5:0x0009, B:7:0x000d, B:14:0x0019, B:15:0x0021, B:17:0x0030, B:19:0x0034, B:20:0x0038, B:27:0x0045, B:29:0x0049, B:30:0x004d, B:32:0x0051, B:34:0x0055, B:36:0x005b, B:37:0x005f, B:41:0x0068, B:69:0x00ad, B:71:0x00b7, B:46:0x0072, B:48:0x0078, B:50:0x007e, B:52:0x0082, B:53:0x0086, B:55:0x008a, B:58:0x0091, B:60:0x0097, B:62:0x009b, B:63:0x009f, B:65:0x00a3, B:67:0x00a7, B:72:0x00c8), top: B:77:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0097 A[Catch: all -> 0x00ce, TryCatch #0 {all -> 0x00ce, blocks: (B:2:0x0000, B:4:0x0005, B:5:0x0009, B:7:0x000d, B:14:0x0019, B:15:0x0021, B:17:0x0030, B:19:0x0034, B:20:0x0038, B:27:0x0045, B:29:0x0049, B:30:0x004d, B:32:0x0051, B:34:0x0055, B:36:0x005b, B:37:0x005f, B:41:0x0068, B:69:0x00ad, B:71:0x00b7, B:46:0x0072, B:48:0x0078, B:50:0x007e, B:52:0x0082, B:53:0x0086, B:55:0x008a, B:58:0x0091, B:60:0x0097, B:62:0x009b, B:63:0x009f, B:65:0x00a3, B:67:0x00a7, B:72:0x00c8), top: B:77:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ad A[Catch: all -> 0x00ce, PHI: r0
      0x00ad: PHI (r0v19 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r0v15 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r0v18 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r0v25 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:68:0x00ab, B:59:0x0095, B:45:0x0070] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00ce, blocks: (B:2:0x0000, B:4:0x0005, B:5:0x0009, B:7:0x000d, B:14:0x0019, B:15:0x0021, B:17:0x0030, B:19:0x0034, B:20:0x0038, B:27:0x0045, B:29:0x0049, B:30:0x004d, B:32:0x0051, B:34:0x0055, B:36:0x005b, B:37:0x005f, B:41:0x0068, B:69:0x00ad, B:71:0x00b7, B:46:0x0072, B:48:0x0078, B:50:0x007e, B:52:0x0082, B:53:0x0086, B:55:0x008a, B:58:0x0091, B:60:0x0097, B:62:0x009b, B:63:0x009f, B:65:0x00a3, B:67:0x00a7, B:72:0x00c8), top: B:77:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0070 A[EDGE_INSN: B:79:0x0070->B:45:0x0070 BREAK  A[LOOP:0: B:27:0x0045->B:41:0x0068], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a0() {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C849310XDi.a0():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C849310XDi(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.k = -1L;
    }
}
