package X;

import android.view.View;
import com.bytedance.android.bst.api.click.AutoClickFrom;
import com.bytedance.android.bst.impl.click.BSTClickManager;
import com.bytedance.android.bst.impl.click.ClickCatchTask;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F29, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F29 implements InterfaceC823740WCz {
    public boolean LIZ = true;
    public final BSTClickManager LIZIZ;

    @Override // X.InterfaceC823740WCz
    public final void onItemClick() {
    }

    public C1F29(BSTClickManager bSTClickManager) {
        this.LIZIZ = bSTClickManager;
    }

    @Override // X.InterfaceC823740WCz
    public final void LIZ(View view, AutoClickFrom autoClickFrom) {
        if (SettingsManager.LJI() && SettingsManager.LJII()) {
            if (autoClickFrom == AutoClickFrom.VIEW_EVENT_TRACKER && !this.LIZ) {
                LIZIZ(view, autoClickFrom);
            } else {
                if (autoClickFrom != AutoClickFrom.LANCET || !this.LIZ) {
                    return;
                }
                LIZIZ(view, autoClickFrom);
            }
        }
    }

    public final void LIZIZ(View view, AutoClickFrom autoClickFrom) {
        Object tag;
        TransmitHandler transmitHandler = ExtKt.LIZ;
        View rootView = view.getRootView();
        if (rootView != null) {
            tag = rootView.getTag(R.id.cb3);
        } else {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, Boolean.TRUE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---onViewClick--- from:");
            sb.append(autoClickFrom);
            sb.append(' ');
            com.bytedance.android.bst.api.ext.ExtKt.bstLog("ClickCatchGlue", StringBuilderCache.release(sb));
            this.LIZIZ.LIZ(new ClickCatchTask(view, false, null));
        }
    }
}
