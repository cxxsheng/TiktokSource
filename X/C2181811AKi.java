package X;

import Y.ARunnableS382S0100000_46;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import t.TimonTransmit;

/* renamed from: X.1AKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2181811AKi extends RecyclerView.OnScrollListener {
    public boolean a;
    public final /* synthetic */ VideoEditView b;

    public C2181811AKi(VideoEditView videoEditView) {
        this.b = videoEditView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (i == 0) {
            if (this.a) {
                this.b.g.l.setValue(null);
                this.a = false;
            }
            TimonTransmit.android_view_View_postDelayed(recyclerView, new ARunnableS382S0100000_46(this, 17), 100L);
        } else {
            this.b.w = true;
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (i == 0) {
            return;
        }
        this.a = true;
        VideoEditView videoEditView = this.b;
        int i3 = videoEditView.R;
        if (C1378570lrw.LIZ(recyclerView.getContext())) {
            i = -i;
        }
        videoEditView.R = i3 + i;
        this.b.LJJIL();
        this.b.LJIILIIL();
        this.b.LJIIJ();
        this.b.g.k.setValue(null);
    }
}
