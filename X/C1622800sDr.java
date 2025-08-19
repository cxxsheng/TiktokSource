package X;

import com.bytedance.android.livesdk.arch.intercept.InterceptType;
import com.bytedance.android.livesdk.arch.strategy.TbDoubleCheckManager;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622800sDr implements InterfaceC1622790sDq {
    public final AbstractC1622330sD6 LIZ;
    public final InterceptType LIZIZ;
    public final int LIZJ;
    public final /* synthetic */ TbDoubleCheckManager LIZLLL;

    @Override // X.InterfaceC1622790sDq
    public final void onIntercept() {
    }

    @Override // X.InterfaceC1622790sDq
    public final InterceptType getIdentity() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1622790sDq
    public final Observable<AbstractC1622940sE5> LIZ() {
        final ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = this.LIZ.LIZLLL();
        if (toolbarMatchInterfaceLIZLLL == null) {
            return null;
        }
        final TbDoubleCheckManager tbDoubleCheckManager = this.LIZLLL;
        return Observable.create(new ObservableOnSubscribe() { // from class: X.0sE4
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<AbstractC1622940sE5> emmit) {
                Intrinsics.checkNotNullParameter(emmit, "emmit");
                ToolbarComponentCheckInterface toolbarComponentCheckInterface = tbDoubleCheckManager.LIZLLL.get(this.LIZJ);
                if (toolbarComponentCheckInterface != null) {
                    TbDoubleCheckManager tbDoubleCheckManager2 = tbDoubleCheckManager;
                    ToolbarMatchInterface toolbarMatchInterface = toolbarMatchInterfaceLIZLLL;
                    tbDoubleCheckManager2.getClass();
                    if (!toolbarComponentCheckInterface.LIZ(toolbarMatchInterface, new ALambdaS557S0200000_32((ObservableEmitter) emmit, (ObservableEmitter<AbstractC1622940sE5>) toolbarMatchInterface, (ToolbarMatchInterface) 10), new ALambdaS505S0200000_32((ObservableEmitter) emmit, (ObservableEmitter<AbstractC1622940sE5>) toolbarMatchInterface, (ToolbarMatchInterface) 37))) {
                        emmit.onNext(C1622980sE9.LIZIZ);
                        emmit.onComplete();
                        return;
                    }
                    return;
                }
                TbDoubleCheckManager tbDoubleCheckManager3 = tbDoubleCheckManager;
                C1622800sDr c1622800sDr = this;
                Emitter emitter = (Emitter) ((HashMap) tbDoubleCheckManager3.LJ).get(c1622800sDr.LIZ);
                if (emitter != null) {
                    emitter.onNext(new C1622920sE3("new comp show, refresh", 2));
                    emitter.onComplete();
                }
                ((HashMap) tbDoubleCheckManager3.LJ).put(c1622800sDr.LIZ, emmit);
            }
        });
    }

    @Override // X.InterfaceC1622790sDq
    public final boolean LIZIZ(AbstractC1622330sD6 toolbar) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        return this.LIZLLL.LJI(this.LIZ);
    }

    public C1622800sDr(AbstractC1622330sD6 tbComp, TbDoubleCheckManager tbDoubleCheckManager) {
        int componentId;
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        this.LIZLLL = tbDoubleCheckManager;
        this.LIZ = tbComp;
        this.LIZIZ = InterceptType.BizCheck;
        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = tbComp.LIZLLL();
        if (toolbarMatchInterfaceLIZLLL != null) {
            componentId = toolbarMatchInterfaceLIZLLL.getComponentId();
        } else {
            componentId = -1;
        }
        this.LIZJ = componentId;
    }
}
