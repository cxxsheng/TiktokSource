package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0Zr4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916750Zr4 extends VHWidget {
    public ViewGroup o;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewOtherFeedDetailAdTipsWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.plg;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        ViewGroup viewGroup = this.containerView;
        if (!(viewGroup instanceof ViewGroup)) {
            viewGroup = null;
        }
        this.o = viewGroup;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        ICommercializeFeedService iCommercializeFeedServiceLJJJJZI = CommercializeFeedServiceImpl.LJJJJZI();
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        iCommercializeFeedServiceLJJJJZI.LJJJJJ(aweme, this.o, this.context, Eh().j);
    }
}
