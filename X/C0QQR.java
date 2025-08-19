package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.album.flow.common.ImFlowControlUIAlbumTop;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QQR, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QQR implements IFlowControlUIAlbum {
    public int LIZ = -1;
    public MutableLiveData<Integer> LIZIZ;
    public LifecycleOwner LIZJ;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getAlbumFirstItemView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final String getUITag() {
        return "IMFlowControlUIAlbum";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean shouldShowAlbumFirstItemView() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean isAlbumHideFirstItemIfNoPermission() {
        return IFlowControlUIAlbum.DefaultImpls.isAlbumHideFirstItemIfNoPermission(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZJ = lifecycleOwner;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1041603vX(context);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumBottom getBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = this.LIZ;
        boolean z = false;
        if (((i & 1) != 0 || (i & 2) != 0) && ((i & 4) != 0 || (i & 8) != 0)) {
            z = true;
        }
        return new C042H(context, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getTopView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LifecycleOwner lifecycleOwner = this.LIZJ;
        if (lifecycleOwner == null) {
            lifecycleOwner = (LifecycleOwner) context;
        }
        return new ImFlowControlUIAlbumTop(context, lifecycleOwner, this.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
        return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
        Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
        this.LIZ = i;
        this.LIZIZ = mediaSelectCntEvent;
    }
}
