package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0ZUR, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZUR extends LivePlayerWidget {
    public C06OY v2;

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final boolean subscribeDirect() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        Zh();
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        this.v2 = (C06OY) Nh(C06OY.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        ui("onViewHolderSelect");
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C06OY c06oy = this.v2;
        if (c06oy != null && (interfaceC1162204ZtZk1 = c06oy.Zk1()) != null) {
            Boolean boolValueOf = Boolean.valueOf(interfaceC1162204ZtZk1.getValue().booleanValue());
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                super.Yh();
            }
        }
    }
}
