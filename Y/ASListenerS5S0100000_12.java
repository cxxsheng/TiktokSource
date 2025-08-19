package Y;

import X.C528780Khl;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseActivity;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene;
import com.ss.android.ugc.aweme.widgetcompat.WrapGridLayoutManager;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ASListenerS5S0100000_12 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                break;
            case 1:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS5S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$1(ASListenerS5S0100000_12 aSListenerS5S0100000_12, RecyclerView recyclerView, int i) {
        int size;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        boolean zHasMore = ((EcAssetListScene) aSListenerS5S0100000_12.l0).LLJZIJLIL().hasMore();
        if (i == 1 && zHasMore && (recyclerView.getLayoutManager() instanceof WrapGridLayoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(linearLayoutManager);
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            CopyOnWriteArrayList<C528780Khl> copyOnWriteArrayList = ((EcAssetListScene) aSListenerS5S0100000_12.l0).LLJJJIL().LJFF;
            if (copyOnWriteArrayList != null) {
                size = copyOnWriteArrayList.size();
            } else {
                size = 0;
            }
            if (size - iFindLastVisibleItemPosition < 10) {
                ((EcAssetListScene) aSListenerS5S0100000_12.l0).loadMore();
            }
        }
    }

    public static final void onScrolled$0(ASListenerS5S0100000_12 aSListenerS5S0100000_12, RecyclerView recyclerView, int i, int i2) {
        int iFindLastVisibleItemPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        if (linearLayoutManager != null) {
            linearLayoutManager.getChildCount();
            linearLayoutManager.getItemCount();
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = 0;
        }
        if (!((ImageChooseActivity) aSListenerS5S0100000_12.l0).n.isEmpty()) {
            double d = iFindLastVisibleItemPosition;
            double size = ((ImageChooseActivity) aSListenerS5S0100000_12.l0).n.size();
            ImageChooseActivity imageChooseActivity = (ImageChooseActivity) aSListenerS5S0100000_12.l0;
            if (d > size * imageChooseActivity.f9765m && !imageChooseActivity.o && !((ImageChooseActivity) aSListenerS5S0100000_12.l0).p) {
                ImageChooseActivity imageChooseActivity2 = (ImageChooseActivity) aSListenerS5S0100000_12.l0;
                int i3 = imageChooseActivity2.l + 1;
                imageChooseActivity2.l = i3;
                imageChooseActivity2.getClass();
                Task.callInBackground(new ACallableS50S0101000_12(imageChooseActivity2, i3, 0)).continueWith(new AContinuationS663S0100000_12(imageChooseActivity2, 7), Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    public static final void onScrolled$1(ASListenerS5S0100000_12 aSListenerS5S0100000_12, RecyclerView recyclerView, int i, int i2) {
        int iFindLastVisibleItemPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        if (linearLayoutManager != null) {
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = 0;
        }
        if (!((ImageChooseUploadActivity) aSListenerS5S0100000_12.l0).o.isEmpty()) {
            double d = iFindLastVisibleItemPosition;
            double size = ((ImageChooseUploadActivity) aSListenerS5S0100000_12.l0).o.size();
            ImageChooseUploadActivity imageChooseUploadActivity = (ImageChooseUploadActivity) aSListenerS5S0100000_12.l0;
            if (d > size * imageChooseUploadActivity.f9767m && !imageChooseUploadActivity.p && !((ImageChooseUploadActivity) aSListenerS5S0100000_12.l0).q) {
                ImageChooseUploadActivity imageChooseUploadActivity2 = (ImageChooseUploadActivity) aSListenerS5S0100000_12.l0;
                int i3 = imageChooseUploadActivity2.l + 1;
                imageChooseUploadActivity2.l = i3;
                imageChooseUploadActivity2.getClass();
                Task.callInBackground(new ACallableS50S0101000_12(imageChooseUploadActivity2, i3, 1)).continueWith(new AContinuationS663S0100000_12(imageChooseUploadActivity2, 8), Task.UI_THREAD_EXECUTOR);
            }
        }
    }
}
