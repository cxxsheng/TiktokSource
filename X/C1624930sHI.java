package X;

import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.messagewindow.builder.card.CardMountingsBuilder;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sHI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624930sHI implements C06NX {
    public C1624920sHH LIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0sHG] */
    public final C1624910sHG LIZIZ() {
        final C1624920sHH c1624920sHH = this.LIZ;
        if (c1624920sHH == null) {
            IllegalStateException illegalStateException = new IllegalStateException("you must call assemble() method before build()");
            InterfaceC1623900sFd interfaceC1623900sFdCardMonitor = ((IMiddlewareMsgWindowService) ServiceManager.LJIIJ(IMiddlewareMsgWindowService.class)).cardMonitor();
            if (interfaceC1623900sFdCardMonitor != null) {
                CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                cardAlogParamsBuilder.LIZ = illegalStateException;
                interfaceC1623900sFdCardMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
                throw illegalStateException;
            }
            throw illegalStateException;
        }
        return new AbstractC1625090sHY(c1624920sHH) { // from class: X.0sHG

            /* renamed from: m, reason: collision with root package name */
            public final CardMountingsBuilder.ContainerBuilder f3510m;
            public final C1624890sHE n;
            public final C1624940sHJ o;
            public final C903430ZPm p;
            public final MsgWindowPosition q;
            public CardConstraint r;

            @Override // X.AbstractC1625090sHY
            public final CardConstraint LJJ() {
                return this.r;
            }

            @Override // X.AbstractC1625090sHY
            public final C903430ZPm LJJII() {
                return this.p;
            }

            @Override // X.AbstractC1625090sHY, com.bytedance.android.livesdkapi.interact.IAbsCardWindow
            public final void dismissWindow() {
                dismiss();
            }

            @Override // X.AbstractC1625090sHY, X.InterfaceC1625070sHW
            public final MsgWindowPosition getPosition() {
                return this.q;
            }

            @Override // X.AbstractC1625090sHY, com.bytedance.android.livesdkapi.interact.IAbsCardWindow
            public final void showWindow() {
                show();
            }

            @Override // X.AbstractC1625090sHY, com.bytedance.android.livesdkapi.interact.IAbsCardWindow
            public final boolean isShowingWindow() {
                return isShowing();
            }

            @Override // X.AbstractC1625090sHY
            public final void LJJIJIIJI() {
                ALogger.d("MountingsCard", "onStart");
                this.n.getClass();
            }

            @Override // X.AbstractC1625090sHY
            public final void LJJIIZ() {
                super.LJJIIZ();
                ALogger.d("MountingsCard", "onDestroy");
                Function0<Unit> function0 = this.n.LJ;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.AbstractC1625090sHY
            public final void LJJIIZI() {
                ALogger.d("MountingsCard", "onHide");
                Function0<Unit> function0 = this.n.LIZLLL;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.AbstractC1625090sHY
            public final void LJJIJ() {
                ALogger.d("MountingsCard", "onShow");
                Function0<Unit> function0 = this.n.LIZJ;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.InterfaceC1625070sHW
            public final InterfaceC1624110sFy<?, ?> content() {
                ALogger.d("MountingsCard", "getContent");
                return this.f3510m.LIZ.invoke();
            }

            @Override // X.AbstractC1625090sHY
            public final void LJJIIJZLJL() {
                ALogger.d("MountingsCard", "onCreate");
                Function0<Unit> function0 = this.n.LIZIZ;
                if (function0 != null) {
                    function0.invoke();
                }
                ArrayList arrayList = (ArrayList) this.o.LIZIZ;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        LJIILJJIL((InterfaceC1625680sIV) it.next());
                    }
                }
                this.o.getClass();
            }

            @Override // X.AbstractC1625090sHY
            public final void LJJIJIL(CardConstraint cardConstraint) {
                Intrinsics.checkNotNullParameter(cardConstraint, "<set-?>");
                this.r = cardConstraint;
            }

            @Override // X.AbstractC1625090sHY
            public final void LJJIJIIJIL(View container) {
                Intrinsics.checkNotNullParameter(container, "container");
                ALogger.d("MountingsCard", "onViewCreated");
                this.f3510m.getClass();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(c1624920sHH.LIZ, c1624920sHH.LIZIZ, c1624920sHH.LIZJ);
                Intrinsics.checkNotNullParameter(c1624920sHH, "mountings");
                CardMountingsBuilder.ContainerBuilder containerBuilder = new CardMountingsBuilder.ContainerBuilder();
                c1624920sHH.LJFF.invoke(containerBuilder);
                this.f3510m = containerBuilder;
                C1624890sHE c1624890sHE = new C1624890sHE(this);
                c1624920sHH.LJI.invoke(c1624890sHE);
                this.n = c1624890sHE;
                C1624940sHJ c1624940sHJ = new C1624940sHJ();
                c1624920sHH.LJII.invoke(c1624940sHJ);
                this.o = c1624940sHJ;
                c1624920sHH.LJIIIIZZ.invoke(new Object() { // from class: X.0sHK
                });
                this.p = new C903430ZPm();
                this.q = c1624920sHH.LJ;
                this.r = containerBuilder.LIZIZ;
            }
        };
    }

    @Override // X.C06NX
    public final C1624930sHI LIZ(Function1 init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CardMountingsBuilder cardMountingsBuilder = new CardMountingsBuilder();
        init.invoke(cardMountingsBuilder);
        if (Intrinsics.areEqual(cardMountingsBuilder.LIZJ, C1624960sHL.LIZ) || cardMountingsBuilder.LIZLLL == Integer.MIN_VALUE) {
            ALogger.e("ICardBuildCheck", new IllegalArgumentException("the identity or priority must be not null, you can call initCard() method to init"));
        }
        this.LIZ = new C1624920sHH(cardMountingsBuilder.LIZ, cardMountingsBuilder.LIZJ, cardMountingsBuilder.LIZLLL, cardMountingsBuilder.LIZIZ, cardMountingsBuilder.LJ, cardMountingsBuilder.LJFF, cardMountingsBuilder.LJI, cardMountingsBuilder.LJII, cardMountingsBuilder.LJIIIIZZ);
        return this;
    }
}
