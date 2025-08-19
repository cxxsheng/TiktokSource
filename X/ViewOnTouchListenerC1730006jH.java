package X;

import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.replay.view.ReplayGestureDetectLayout;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06jH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class ViewOnTouchListenerC1730006jH extends LiveRecyclableWidget implements View.OnTouchListener {
    public ReplayGestureDetectLayout a;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40df;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ReplayGestureDetectLayout replayGestureDetectLayout = this.a;
        if (replayGestureDetectLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGestureView");
            replayGestureDetectLayout = null;
        }
        if (((ArrayList) replayGestureDetectLayout.b).contains(this)) {
            ((ArrayList) replayGestureDetectLayout.b).remove(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jx4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ReplayGestureDetectLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        ReplayGestureDetectLayout replayGestureDetectLayout = this.a;
        if (replayGestureDetectLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGestureView");
            replayGestureDetectLayout = null;
        }
        ((ArrayList) replayGestureDetectLayout.b).add(this);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        if (view == null || motionEvent == null) {
            return false;
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C1730606jN c1730606jNLIZ = C1730506jM.LIZ(dataCenter);
        Iterator it = ((ArrayList) c1730606jNLIZ.b).iterator();
        while (true) {
            z = true;
            if (it.hasNext()) {
                if (((AbstractC1730806jP) it.next()).LIZ.onTouch(view, motionEvent)) {
                    break;
                }
            } else {
                Iterator<View.OnTouchListener> it2 = c1730606jNLIZ.a.iterator();
                loop1: while (true) {
                    z = false;
                    while (it2.hasNext()) {
                        if (it2.next().onTouch(view, motionEvent) || z) {
                            z = true;
                        }
                    }
                }
            }
        }
        return z;
    }
}
