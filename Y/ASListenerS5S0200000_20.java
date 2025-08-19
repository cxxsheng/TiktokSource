package Y;

import X.C830960Wbz;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.live.photoviewer.game.PhotoViewerDialogActivity;
import com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener;
import com.bytedance.live.photoviewer.transition.PhotoViewerDialog;

/* loaded from: classes14.dex */
public class ASListenerS5S0200000_20 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public ASListenerS5S0200000_20(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrollStateChanged$0(ASListenerS5S0200000_20 aSListenerS5S0200000_20, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            PhotoViewerDialogActivity photoViewerDialogActivity = (PhotoViewerDialogActivity) aSListenerS5S0200000_20.l0;
            int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) aSListenerS5S0200000_20.l1).findFirstCompletelyVisibleItemPosition();
            C830960Wbz c830960Wbz = photoViewerDialogActivity.i;
            if (c830960Wbz != null) {
                c830960Wbz.LIZ(iFindFirstCompletelyVisibleItemPosition);
            }
            PhotoViewerListener photoViewerListener = photoViewerDialogActivity.l;
            if (photoViewerListener != null) {
                photoViewerListener.onPageSelected(iFindFirstCompletelyVisibleItemPosition);
            }
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS5S0200000_20 aSListenerS5S0200000_20, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((PhotoViewerDialog) aSListenerS5S0200000_20.l0).onPageSelected(((LinearLayoutManager) aSListenerS5S0200000_20.l1).findFirstCompletelyVisibleItemPosition());
        }
    }
}
