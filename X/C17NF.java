package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.widget.GameHonorEffectWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17NF, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NF implements Disposable {
    public final ViewGroup a;
    public C17MI b;
    public final /* synthetic */ GameHonorEffectWidget c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.b == null) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
        UtilityKotlinExtentionsKt.LJJIFFI(this.a, false);
        this.b = null;
    }

    public C17NF(GameHonorEffectWidget gameHonorEffectWidget, ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.c = gameHonorEffectWidget;
        this.a = container;
    }
}
