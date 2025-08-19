package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.merge.MergeDataContext;

/* renamed from: X.0a5Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC925730a5Y extends VHWidget implements InterfaceC925810a5g {
    public String getPreviewClientComponentKey() {
        return null;
    }

    public /* synthetic */ boolean isDefaultPreviewClientComponentOpen(MergeDataContext mergeDataContext, IRoom iRoom) {
        return IPreviewDynamicWidget.CC.$default$isDefaultPreviewClientComponentOpen(this, mergeDataContext, iRoom);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }
}
