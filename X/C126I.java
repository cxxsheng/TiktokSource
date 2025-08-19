package X;

import android.view.View;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.gamecp.cloudgame_impl.helper.ViewContainerType;
import com.bytedance.gamecp.cloudgame_impl.view.GameViewContainer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.126I, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C126I extends AbstractC197420125v implements C12BW {
    public final /* synthetic */ C0X5B c;
    public final RenamedArrayMap<ViewContainerType, GameViewContainer> d;
    public View e;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.c.autoDispose(disposable);
    }

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        this.d.clear();
    }

    public final void LJIIJ() {
        if (this.e != null) {
            GameViewContainer gameViewContainerLJIIJJI = LJIIJJI(ViewContainerType.GAME_PLAYER);
            if (gameViewContainerLJIIJJI != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(gameViewContainerLJIIJJI, this.e);
            }
            this.e = null;
        }
    }

    public final GameViewContainer LJIIJJI(ViewContainerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.d.get(type);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C126I(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new C0X5B();
        this.d = new RenamedArrayMap<>();
    }
}
