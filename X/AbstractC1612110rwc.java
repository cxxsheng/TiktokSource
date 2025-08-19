package X;

import Y.AConsumerS268S0200000_2;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rwc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1612110rwc implements InterfaceC1612240rwp, InterfaceC1429805bx {
    public final InterfaceC1612240rwp a;
    public final String b;
    public final LifecycleRegistry c;

    @Override // X.InterfaceC1612240rwp
    public final InterfaceC1612480rxD LIZ() {
        return this.a.LIZ();
    }

    @Override // X.InterfaceC1612240rwp
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1612240rwp
    public final LifecycleOwner LIZLLL() {
        return this.a.LIZLLL();
    }

    public void LJ() {
    }

    @Override // X.InterfaceC1612240rwp
    public final IImageModel getAvatarThumb() {
        return null;
    }

    @Override // X.InterfaceC1612240rwp
    public final Context getContext() {
        return this.a.getContext();
    }

    @Override // X.InterfaceC1612240rwp
    public final DataCenter getDataCenter() {
        return this.a.getDataCenter();
    }

    @Override // X.InterfaceC1612240rwp
    public final Fragment getFragment() {
        return this.a.getFragment();
    }

    @Override // X.InterfaceC1612240rwp
    public final String getName() {
        return "";
    }

    @Override // X.InterfaceC1612240rwp
    public final IRoom getRoom() {
        return this.a.getRoom();
    }

    @Override // X.InterfaceC1612240rwp
    public final C1627510sLS getRoomContext() {
        return this.a.getRoomContext();
    }

    @Override // X.InterfaceC1612240rwp
    public final boolean isAnchor() {
        return this.a.isAnchor();
    }

    @Override // X.InterfaceC1612240rwp
    public final boolean isPortrait() {
        return this.a.isPortrait();
    }

    @Override // X.InterfaceC1612240rwp
    public final boolean isViewValid() {
        return this.a.isViewValid();
    }

    public String LJFF() {
        return this.b;
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.c;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    public void LJI() {
        ALogger.d(LJFF(), "WIDGET onInit");
    }

    public void LJII() {
        ALogger.d(LJFF(), "WIDGET onLoad");
    }

    public void LJIIIIZZ() {
        ALogger.d(LJFF(), "WIDGET onUnload");
    }

    public void LJIIIZ() {
        ALogger.d(LJFF(), "WIDGET onWidgetPrepareViewOnLoad");
    }

    public void LJIIJ(IRoom iRoom) {
        ALogger.d(LJFF(), "WIDGET onWidgetRoomEntered");
    }

    public AbstractC1612110rwc(C1612020rwT userInfoAbility) {
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        this.a = userInfoAbility;
        this.b = "Element";
        this.c = new LifecycleRegistry(this);
    }

    public final void LJIIJJI(Observable observable, Function1 onNext) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        C1631380sRh c1631380sRhLJFF = C1634230sWI.LJFF(this.a.LIZLLL());
        Intrinsics.checkNotNullExpressionValue(c1631380sRhLJFF, "bind(...)");
        Object objAs = observable.as(c1631380sRhLJFF);
        Intrinsics.checkNotNullExpressionValue(objAs, "as(...)");
        Intrinsics.checkNotNullExpressionValue(((InterfaceC918970Zue) objAs).LIZJ(new AConsumerS268S0200000_2(onNext, this, 20), new AConsumerS268S0200000_2(this, 21)), "subscribe(...)");
    }
}
