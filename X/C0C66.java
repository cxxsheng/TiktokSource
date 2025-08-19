package X;

import androidx.lifecycle.Observer;
import com.bytedance.android.live.liveinteract.voicechat.toolbar.ToolbarAudioInteractBehavior;
import com.bytedance.ies.sdk.widgets.KVData;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C66, reason: invalid class name */
/* loaded from: classes52.dex */
public final /* synthetic */ class C0C66 implements Observer, FunctionAdapter {
    public final /* synthetic */ ToolbarAudioInteractBehavior a;

    public C0C66(ToolbarAudioInteractBehavior toolbarAudioInteractBehavior) {
        this.a = toolbarAudioInteractBehavior;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, ToolbarAudioInteractBehavior.class, "onChanged", "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.a.onChanged((KVData) obj);
    }
}
