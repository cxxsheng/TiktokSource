package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.063b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15868063b extends C068O implements C062Z {
    public C068T b;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43a0;
    }

    @Override // X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.C062Z
    public final void Jb() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        C063P.LIZLLL(getComponentContext(), C062Z.class);
        C068T c068t = this.b;
        if (c068t != null) {
            MainThreadPostUtils.LIZLLL(c068t.LIZLLL);
        }
        this.b = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        this.b = new C068T(containerView, "live_take_detail", new InterfaceC1635106Lq() { // from class: X.0631
            @Override // X.InterfaceC1635106Lq
            public final void LIZ(float f) {
                C062K currentRatioEntry = (C062K) this.LIZ.dataCenter.get("cmd_anchor_broadcast_start_zoom", (String) new C062K());
                Intrinsics.checkNotNull(currentRatioEntry);
                Intrinsics.checkNotNullParameter(currentRatioEntry, "currentRatioEntry");
                if (C068X.LJ()) {
                    currentRatioEntry.LIZ = f;
                } else {
                    currentRatioEntry.LIZIZ = f;
                }
                currentRatioEntry.LIZJ = f;
                this.LIZ.dataCenter.lambda$put$1("cmd_anchor_broadcast_start_zoom", currentRatioEntry);
            }
        });
        if (C063P.LIZIZ(getComponentContext())) {
            C063P.LIZJ(getComponentContext(), C062Z.class, this);
        }
    }

    @Override // X.C062Z
    public final void wZ(float f) {
        C068T c068t = this.b;
        if (c068t != null) {
            c068t.LIZIZ(f);
        }
    }

    @Override // X.C062Z
    public final void UU0(float f) {
        C068T c068t = this.b;
        if (c068t != null) {
            if (C15870063d.LIZ.getValue().booleanValue() && !c068t.LJ) {
                return;
            }
            InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
            if (interfaceC312150C5i != null && interfaceC312150C5i.isConnected()) {
                return;
            }
            c068t.LJIIIIZZ = f;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateText:");
            sb.append(f);
            ALogger.i("ZoomHelper", StringBuilderCache.release(sb));
        }
    }
}
