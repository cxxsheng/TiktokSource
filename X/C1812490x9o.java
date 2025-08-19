package X;

import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xr.business.effect.panel.XRStickerPanel;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812490x9o extends XRStickerPanel {
    public final AppCompatActivity L;
    public final FrameLayout M;

    @Override // com.bytedance.android.xr.business.effect.panel.XRStickerPanel, X.AbstractC1818680xJn, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1812490x9o(XrAvCallActivity appActivity, FrameLayout mRootView, String panel, C1813090xAm config, XrRoomInfo xrRoomInfo) {
        super(appActivity, mRootView, panel, config, xrRoomInfo);
        Intrinsics.checkNotNullParameter(appActivity, "appActivity");
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(config, "config");
        this.L = appActivity;
        this.M = mRootView;
    }
}
