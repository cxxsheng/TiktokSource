package Y;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.PhotoViewDialogFragment;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class ASListenerS1S0300000_7 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (1 - this.$t != 0) {
            super.onScrollStateChanged(recyclerView, i);
        } else {
            onScrollStateChanged$0(this, recyclerView, i);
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
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS1S0300000_7 aSListenerS1S0300000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((PhotoViewDialogFragment) aSListenerS1S0300000_7.l1).dispatchScrollStateChanged(recyclerView, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS1S0300000_7(CommentPagePhotoViewerDialog commentPagePhotoViewerDialog, CommentPagePhotoViewerDialog commentPagePhotoViewerDialog2, Ref.ObjectRef<LinearLayoutManager> objectRef) {
        this.$t = objectRef;
        this.l1 = commentPagePhotoViewerDialog;
        this.l2 = commentPagePhotoViewerDialog2;
        this.l0 = OrientationHelper.createOrientationHelper(commentPagePhotoViewerDialog.getPager().getLayoutManager(), 0);
    }

    public ASListenerS1S0300000_7(PhotoViewerDialog photoViewerDialog, LinearLayoutManager linearLayoutManager, int i) {
        this.$t = i;
        this.l1 = photoViewerDialog;
        this.l2 = linearLayoutManager;
        this.l0 = OrientationHelper.createOrientationHelper(photoViewerDialog.getPager().getLayoutManager(), 0);
    }

    public ASListenerS1S0300000_7(PhotoViewDialogFragment photoViewDialogFragment, LinearLayoutManager linearLayoutManager, int i) {
        this.$t = i;
        this.l1 = photoViewDialogFragment;
        this.l2 = linearLayoutManager;
        this.l0 = OrientationHelper.createOrientationHelper(photoViewDialogFragment.getPager().getLayoutManager(), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrolled$0(ASListenerS1S0300000_7 aSListenerS1S0300000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView pager = ((CommentPagePhotoViewerDialog) aSListenerS1S0300000_7.l1).getPager();
        OrientationHelper orientationHelper = (OrientationHelper) aSListenerS1S0300000_7.l0;
        Intrinsics.checkNotNullExpressionValue(orientationHelper, "orientationHelper");
        View viewFindCenterView$default = ExtensionsKt.findCenterView$default(pager, orientationHelper, null, 2, null);
        if (viewFindCenterView$default != null) {
            ((CommentPagePhotoViewerDialog) aSListenerS1S0300000_7.l1).setCurrentPosInternal(((RecyclerView.LayoutManager) ((Ref.ObjectRef) aSListenerS1S0300000_7.l2).element).getPosition(viewFindCenterView$default));
        }
    }

    public static final void onScrolled$1(ASListenerS1S0300000_7 aSListenerS1S0300000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView pager = ((PhotoViewDialogFragment) aSListenerS1S0300000_7.l1).getPager();
        OrientationHelper orientationHelper = (OrientationHelper) aSListenerS1S0300000_7.l0;
        Intrinsics.checkNotNullExpressionValue(orientationHelper, "orientationHelper");
        View viewFindCenterView$default = ExtensionsKt.findCenterView$default(pager, orientationHelper, null, 2, null);
        if (viewFindCenterView$default != null) {
            ((PhotoViewDialogFragment) aSListenerS1S0300000_7.l1).setCurrentPosInternal(((LinearLayoutManager) aSListenerS1S0300000_7.l2).getPosition(viewFindCenterView$default));
        }
        ((PhotoViewDialogFragment) aSListenerS1S0300000_7.l1).dispatchScroll(recyclerView);
    }

    public static final void onScrolled$2(ASListenerS1S0300000_7 aSListenerS1S0300000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView pager = ((PhotoViewerDialog) aSListenerS1S0300000_7.l1).getPager();
        OrientationHelper orientationHelper = (OrientationHelper) aSListenerS1S0300000_7.l0;
        Intrinsics.checkNotNullExpressionValue(orientationHelper, "orientationHelper");
        View viewFindCenterView$default = ExtensionsKt.findCenterView$default(pager, orientationHelper, null, 2, null);
        if (viewFindCenterView$default != null) {
            ((PhotoViewerDialog) aSListenerS1S0300000_7.l1).setCurrentPosInternal(((LinearLayoutManager) aSListenerS1S0300000_7.l2).getPosition(viewFindCenterView$default));
        }
    }
}
