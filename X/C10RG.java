package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.annie.api.card.HybridCard;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10RG, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10RG implements InterfaceC19287310Qy, ByteXGenericLifecycleObserver {
    public final HybridCard a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC19287310Qy
    public final View getSelf() {
        return this.a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        HybridCard hybridCard = this.a;
        if (hybridCard != null) {
            hybridCard.release();
        }
    }

    @Override // X.InterfaceC19287310Qy
    public final void LIZ(String str) {
        HybridCard hybridCard = this.a;
        if (hybridCard != null) {
            hybridCard.load(str, null);
        }
    }

    public C10RG(FragmentActivity context, BasePandaFragment lifecycleOwner, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(url, "url");
        C14O7 c14o7LLF = LiveOuterService.LLLLLLIL().LLF();
        this.a = c14o7LLF != null ? c14o7LLF.LIZIZ(context, c14o7LLF.LIZ(url), null) : null;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
