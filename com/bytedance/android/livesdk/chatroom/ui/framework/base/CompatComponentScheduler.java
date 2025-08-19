package com.bytedance.android.livesdk.chatroom.ui.framework.base;

import X.C069X;
import X.C0ZNJ;
import X.C1532305sU;
import X.C1539305tc;
import X.C1543905uM;
import X.C1544105uO;
import X.C1548405v5;
import X.C1556405wN;
import X.C1567305y8;
import X.C1571205yl;
import X.C1572105yu;
import X.C1574305zG;
import X.C1633706Lc;
import X.C1756906nc;
import X.C1883907Ji;
import X.InterfaceC1144304Sw;
import X.InterfaceC1546605un;
import X.InterfaceC1546805up;
import X.InterfaceC1546905uq;
import X.InterfaceC1561705xE;
import X.InterfaceC1570705yg;
import X.InterfaceC1754706nG;
import Y.AActionS406S0200000_3;
import Y.AObjectS143S0100000_3;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widgetdescriptor.DescriptorList;
import com.bytedance.android.livesdk.widgetdescriptor.showstrategy.LiveComponentShowDelegate;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CompatComponentScheduler implements IComponentScheduler {
    public final IComponentScheduler.LoadMode LIZ;
    public final IComponentScheduler.SchedulerType LIZIZ;
    public final boolean LIZJ;
    public InterfaceC1546605un LIZLLL;
    public InterfaceC1561705xE LJ;
    public RecyclableWidgetManager LJFF;
    public C1567305y8 LJI;
    public DataCenter LJII;
    public RoomContext LJIIIIZZ;
    public LifecycleOwner LJIIIZ;
    public boolean LJIIJ;
    public long LJIIJJI;
    public InterfaceC1546805up LJIIL;
    public InterfaceC1546905uq LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final CompositeDisposable LJIILLIIL;
    public C1574305zG LJIIZILJ;

    public final class StrategyHelperLoader implements InterfaceC1546805up, C069X {
        public final AbsLiveWidgetLoadTaskScheduler a;
        public final C1544105uO b;

        @Override // X.InterfaceC1546805up
        public final InterfaceC1570705yg LIZ() {
            return this.b.LIZ;
        }

        @Override // X.InterfaceC1546805up
        public final void LIZJ() {
            this.a.onContinueShow();
        }

        @Override // X.InterfaceC1546805up
        public final void LJFF() {
            this.a.onAllWidgetLoaded();
        }

        @Override // X.InterfaceC1546805up
        public final void LJI() {
            this.a.onPartShow();
        }

        @Override // X.InterfaceC1546805up
        public final void LJII() {
            this.a.onDirectCompleteShow();
        }

        @Override // X.InterfaceC1546805up
        public final void LJIIIIZZ() {
            this.a.onP0WidgetLoaded();
        }

        @Override // X.InterfaceC1546805up
        public final void LJIIIZ() {
            this.a.onP1WidgetLoaded();
        }

        @Override // X.InterfaceC1546805up
        public final void LJIIJ() {
            this.a.onP2WidgetLoaded();
        }

        @Override // X.C069X
        public final boolean checkCanLoad() {
            return CompatComponentScheduler.this.LJIIJ(IComponentScheduler.LoadBatch.P0);
        }

        @Override // X.InterfaceC1546805up
        public final void stop() {
            this.a.onDestroy();
            this.b.LIZIZ.onDestroy();
        }

        @Override // X.C069X
        public final void loadImmediatelyP1Widget(IRoom room) {
            Intrinsics.checkNotNullParameter(room, "room");
            C1572105yu.LIZIZ("load child immediately p1 widget start");
            CompatComponentScheduler.this.LJIJI();
        }

        @Override // X.C069X
        public final void onRoomEnterSuccess(IRoom room) {
            Intrinsics.checkNotNullParameter(room, "room");
            C1572105yu.LIZIZ("onRoomEnterSuccess");
        }

        @Override // X.C069X
        public final void updateP0Widget(IRoom room) {
            Intrinsics.checkNotNullParameter(room, "room");
            C1572105yu.LIZIZ("update p0 Wigdet");
        }

        @Override // X.C069X
        public final void loadOtherWidget(IRoom room) {
            Intrinsics.checkNotNullParameter(room, "room");
            C1572105yu.LIZIZ("load child other widget start");
            InterfaceC1546905uq interfaceC1546905uq = CompatComponentScheduler.this.LJIILIIL;
            if (interfaceC1546905uq != null) {
                interfaceC1546905uq.LIZ(IComponentScheduler.LoadBatch.POTHER, null);
            }
            CompatComponentScheduler.this.LJIJ();
            C1544105uO c1544105uO = this.b;
            final CompatComponentScheduler compatComponentScheduler = CompatComponentScheduler.this;
            c1544105uO.LIZ(new Runnable() { // from class: X.05uS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    compatComponentScheduler.LJIILJJIL();
                    compatComponentScheduler.LJIJJ(false);
                    InterfaceC1546905uq interfaceC1546905uq2 = compatComponentScheduler.LJIILIIL;
                    if (interfaceC1546905uq2 != null) {
                        interfaceC1546905uq2.LIZIZ(IComponentScheduler.LoadBatch.POTHER);
                    }
                    C1572105yu.LIZIZ("load other widget end all");
                }
            });
        }

        @Override // X.C069X
        public final void loadP1Widget(IRoom room) {
            Intrinsics.checkNotNullParameter(room, "room");
            C1572105yu.LIZIZ("load child p1 widget start");
            InterfaceC1546905uq interfaceC1546905uq = CompatComponentScheduler.this.LJIILIIL;
            if (interfaceC1546905uq != null) {
                interfaceC1546905uq.LIZ(IComponentScheduler.LoadBatch.P1, null);
            }
            CompatComponentScheduler.this.LJIILLIIL();
            C1544105uO c1544105uO = this.b;
            final CompatComponentScheduler compatComponentScheduler = CompatComponentScheduler.this;
            c1544105uO.LIZJ(new Runnable() { // from class: X.05uQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    compatComponentScheduler.LJIIL();
                    RecyclableWidgetManager recyclableWidgetManager = compatComponentScheduler.LJFF;
                    if (recyclableWidgetManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                        recyclableWidgetManager = null;
                    }
                    recyclableWidgetManager.load(R.id.hqn, new C1539005tZ());
                    InterfaceC1546905uq interfaceC1546905uq2 = compatComponentScheduler.LJIILIIL;
                    if (interfaceC1546905uq2 != null) {
                        interfaceC1546905uq2.LIZIZ(IComponentScheduler.LoadBatch.P1);
                    }
                    C1572105yu.LIZIZ("load p1 widget end all");
                }
            });
        }

        @Override // X.C069X
        public final void loadP2Widget(IRoom room) {
            Intrinsics.checkNotNullParameter(room, "room");
            C1572105yu.LIZIZ("load child p2 widget start");
            InterfaceC1546905uq interfaceC1546905uq = CompatComponentScheduler.this.LJIILIIL;
            if (interfaceC1546905uq != null) {
                interfaceC1546905uq.LIZ(IComponentScheduler.LoadBatch.P2, null);
            }
            CompatComponentScheduler.this.LJIIZILJ();
            C1544105uO c1544105uO = this.b;
            final CompatComponentScheduler compatComponentScheduler = CompatComponentScheduler.this;
            c1544105uO.LIZLLL(new Runnable() { // from class: X.05uR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    compatComponentScheduler.LJIILIIL();
                    RecyclableWidgetManager recyclableWidgetManager = compatComponentScheduler.LJFF;
                    if (recyclableWidgetManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                        recyclableWidgetManager = null;
                    }
                    recyclableWidgetManager.load(R.id.hqn, new C1539205tb());
                    InterfaceC1546905uq interfaceC1546905uq2 = compatComponentScheduler.LJIILIIL;
                    if (interfaceC1546905uq2 != null) {
                        interfaceC1546905uq2.LIZIZ(IComponentScheduler.LoadBatch.P2);
                    }
                    C1572105yu.LIZIZ("load p2 widget end all");
                }
            });
        }

        public StrategyHelperLoader() {
            Lifecycle lifecycle;
            InterfaceC1546605un interfaceC1546605un = CompatComponentScheduler.this.LIZLLL;
            RoomContext roomContext = null;
            if (interfaceC1546605un == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
                interfaceC1546605un = null;
            }
            DescriptorList descriptorListLJIIL = interfaceC1546605un.LJIIL();
            DataCenter dataCenter = CompatComponentScheduler.this.LJII;
            if (dataCenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter = null;
            }
            C1567305y8 c1567305y8 = CompatComponentScheduler.this.LJI;
            if (c1567305y8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentContext");
                c1567305y8 = null;
            }
            C1532305sU c1532305sU = new C1532305sU(descriptorListLJIIL, dataCenter, c1567305y8);
            InterfaceC1561705xE componentManager = CompatComponentScheduler.this.LJ;
            if (componentManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentManager");
                componentManager = null;
            }
            Intrinsics.checkNotNullParameter(componentManager, "componentManager");
            C1544105uO c1544105uO = new C1544105uO(c1532305sU.LIZIZ, componentManager, c1532305sU.LJ);
            AbsLiveWidgetLoadTaskScheduler absLiveWidgetLoadTaskSchedulerLIZ = c1532305sU.LIZ(this, new InterfaceC1144304Sw() { // from class: X.05uN
                @Override // X.InterfaceC1144304Sw
                public final Object get() {
                    RoomContext roomContext2 = compatComponentScheduler.LJIIIIZZ;
                    RoomContext roomContext3 = null;
                    if (roomContext2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roomContext");
                        roomContext2 = null;
                    }
                    Room value = roomContext2.getRoom().getValue();
                    RoomContext roomContext4 = compatComponentScheduler.LJIIIIZZ;
                    if (roomContext4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roomContext");
                    } else {
                        roomContext3 = roomContext4;
                    }
                    return new C1544805uV(value, ((Boolean) ((InterfaceC1162304Zu) roomContext3.c.LIZ(roomContext3, CommonRoomContext.h[1])).getValue()).booleanValue());
                }
            });
            DataCenter dataCenter2 = CompatComponentScheduler.this.LJII;
            if (dataCenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter2 = null;
            }
            absLiveWidgetLoadTaskSchedulerLIZ.LJIIIIZZ = dataCenter2;
            C1567305y8 layerContext = CompatComponentScheduler.this.LJI;
            if (layerContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentContext");
                layerContext = null;
            }
            DataCenter dataCenter3 = CompatComponentScheduler.this.LJII;
            if (dataCenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter3 = null;
            }
            LifecycleOwner lifecycleOwner = CompatComponentScheduler.this.LJIIIZ;
            if (lifecycleOwner == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                lifecycleOwner = null;
            }
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            LiveComponentShowDelegate liveComponentShowDelegate = new LiveComponentShowDelegate(c1532305sU.LIZLLL, layerContext, dataCenter3);
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(liveComponentShowDelegate);
            }
            RoomContext roomContext2 = CompatComponentScheduler.this.LJIIIIZZ;
            if (roomContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roomContext");
            } else {
                roomContext = roomContext2;
            }
            roomContext.qn1().LIZ(new ALambdaS887S0100000_3(absLiveWidgetLoadTaskSchedulerLIZ, 464));
            this.a = absLiveWidgetLoadTaskSchedulerLIZ;
            this.b = c1544105uO;
        }

        @Override // X.C069X
        public final void loadP0Widget(IRoom room, boolean z) {
            Intrinsics.checkNotNullParameter(room, "room");
            C1572105yu.LIZIZ("load child p0 widget start");
            InterfaceC1546905uq interfaceC1546905uq = CompatComponentScheduler.this.LJIILIIL;
            if (interfaceC1546905uq != null) {
                interfaceC1546905uq.LIZ(IComponentScheduler.LoadBatch.P0, null);
            }
            CompatComponentScheduler.this.LJIILL();
            C1544105uO c1544105uO = this.b;
            final CompatComponentScheduler compatComponentScheduler = CompatComponentScheduler.this;
            c1544105uO.LIZIZ(new Runnable() { // from class: X.05uP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    compatComponentScheduler.LJIIJJI();
                    RecyclableWidgetManager recyclableWidgetManager = compatComponentScheduler.LJFF;
                    if (recyclableWidgetManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                        recyclableWidgetManager = null;
                    }
                    recyclableWidgetManager.load(R.id.hqn, (Widget) new C1539105ta(), false);
                    InterfaceC1546905uq interfaceC1546905uq2 = compatComponentScheduler.LJIILIIL;
                    if (interfaceC1546905uq2 != null) {
                        interfaceC1546905uq2.LIZIZ(IComponentScheduler.LoadBatch.P0);
                    }
                    C1572105yu.LIZIZ("load p0 widget end all");
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler
    public final InterfaceC1570705yg LIZ() {
        InterfaceC1546805up interfaceC1546805up = this.LJIIL;
        if (interfaceC1546805up == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realScheduler");
            interfaceC1546805up = null;
        }
        return interfaceC1546805up.LIZ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler
    public final void LIZJ() {
        RecyclableWidgetManager recyclableWidgetManager = this.LJFF;
        if (recyclableWidgetManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            recyclableWidgetManager = null;
        }
        recyclableWidgetManager.unload(this.LJIIZILJ);
    }

    public final void LJIILIIL() {
        InterfaceC1546605un interfaceC1546605un = this.LIZLLL;
        if (interfaceC1546605un == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
            interfaceC1546605un = null;
        }
        interfaceC1546605un.LJIIJJI();
    }

    public final void LJIIZILJ() {
        InterfaceC1546605un interfaceC1546605un = this.LIZLLL;
        if (interfaceC1546605un == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
            interfaceC1546605un = null;
        }
        interfaceC1546605un.LJ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler
    public final void LJIIIIZZ() {
        C1633706Lc.LIZIZ("stopLoadComponents");
        this.LJIILL = true;
        InterfaceC1546805up interfaceC1546805up = this.LJIIL;
        if (interfaceC1546805up != null) {
            interfaceC1546805up.stop();
        }
        this.LJIILLIIL.dispose();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler
    public final void release() {
        C1633706Lc.LIZIZ(BuildConfig.BUILD_TYPE);
        this.LJIILL = true;
        InterfaceC1546805up interfaceC1546805up = this.LJIIL;
        if (interfaceC1546805up != null) {
            interfaceC1546805up.stop();
        }
        this.LJIILLIIL.dispose();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler
    public final void LJIIIZ() {
        C1633706Lc.LIZIZ("continueLoadBatchComponents");
        if (this.LIZ == IComponentScheduler.LoadMode.PREVIEW) {
            if (this.LJIIL != null) {
                C1633706Lc.LIZIZ("load batched, call loadContinue");
                InterfaceC1546805up interfaceC1546805up = this.LJIIL;
                if (interfaceC1546805up == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realScheduler");
                    interfaceC1546805up = null;
                }
                interfaceC1546805up.LIZJ();
                return;
            }
            C1633706Lc.LIZIZ("load batched, call loadContinue but realScheduler not init");
            this.LJIILJJIL = true;
        }
    }

    public final void LJIIJJI() {
        InterfaceC1546605un interfaceC1546605un = this.LIZLLL;
        InterfaceC1561705xE interfaceC1561705xE = null;
        if (interfaceC1546605un == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
            interfaceC1546605un = null;
        }
        LayerDescriptorList layerDescriptorListLJIIIZ = interfaceC1546605un.LJIIIZ();
        if (layerDescriptorListLJIIIZ != null && !layerDescriptorListLJIIIZ.isEmpty()) {
            InterfaceC1561705xE interfaceC1561705xE2 = this.LJ;
            if (interfaceC1561705xE2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentManager");
            } else {
                interfaceC1561705xE = interfaceC1561705xE2;
            }
            interfaceC1561705xE.D4(layerDescriptorListLJIIIZ, true, true, false);
        }
    }

    public final void LJIIL() {
        InterfaceC1546605un interfaceC1546605un = this.LIZLLL;
        InterfaceC1561705xE interfaceC1561705xE = null;
        if (interfaceC1546605un == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
            interfaceC1546605un = null;
        }
        LayerDescriptorList layerDescriptorListLJIIJ = interfaceC1546605un.LJIIJ();
        if (layerDescriptorListLJIIJ != null && !layerDescriptorListLJIIJ.isEmpty()) {
            InterfaceC1561705xE interfaceC1561705xE2 = this.LJ;
            if (interfaceC1561705xE2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentManager");
            } else {
                interfaceC1561705xE = interfaceC1561705xE2;
            }
            interfaceC1561705xE.D4(layerDescriptorListLJIIJ, true, true, false);
        }
    }

    public final void LJIILJJIL() {
        InterfaceC1546605un interfaceC1546605un = this.LIZLLL;
        InterfaceC1561705xE interfaceC1561705xE = null;
        if (interfaceC1546605un == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
            interfaceC1546605un = null;
        }
        LayerDescriptorList layerDescriptorListLIZIZ = interfaceC1546605un.LIZIZ();
        if (layerDescriptorListLIZIZ != null && !layerDescriptorListLIZIZ.isEmpty()) {
            InterfaceC1561705xE interfaceC1561705xE2 = this.LJ;
            if (interfaceC1561705xE2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentManager");
            } else {
                interfaceC1561705xE = interfaceC1561705xE2;
            }
            interfaceC1561705xE.D4(layerDescriptorListLIZIZ, true, true, false);
        }
    }

    public final void LJIILL() {
        InterfaceC1546605un interfaceC1546605un = this.LIZLLL;
        InterfaceC1561705xE interfaceC1561705xE = null;
        if (interfaceC1546605un == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
            interfaceC1546605un = null;
        }
        LayerDescriptorList layerDescriptorListLJI = interfaceC1546605un.LJI();
        if (layerDescriptorListLJI != null && !layerDescriptorListLJI.isEmpty()) {
            InterfaceC1561705xE interfaceC1561705xE2 = this.LJ;
            if (interfaceC1561705xE2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentManager");
            } else {
                interfaceC1561705xE = interfaceC1561705xE2;
            }
            interfaceC1561705xE.D4(layerDescriptorListLJI, true, true, false);
        }
    }

    public final void LJIILLIIL() {
        InterfaceC1546605un interfaceC1546605un = this.LIZLLL;
        InterfaceC1561705xE interfaceC1561705xE = null;
        if (interfaceC1546605un == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
            interfaceC1546605un = null;
        }
        LayerDescriptorList layerDescriptorListLJFF = interfaceC1546605un.LJFF();
        if (layerDescriptorListLJFF != null && !layerDescriptorListLJFF.isEmpty()) {
            InterfaceC1561705xE interfaceC1561705xE2 = this.LJ;
            if (interfaceC1561705xE2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentManager");
            } else {
                interfaceC1561705xE = interfaceC1561705xE2;
            }
            interfaceC1561705xE.D4(layerDescriptorListLJFF, true, true, false);
        }
    }

    public final void LJIJ() {
        InterfaceC1546605un interfaceC1546605un = this.LIZLLL;
        InterfaceC1561705xE interfaceC1561705xE = null;
        if (interfaceC1546605un == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
            interfaceC1546605un = null;
        }
        LayerDescriptorList layerDescriptorListLJIIIIZZ = interfaceC1546605un.LJIIIIZZ();
        if (layerDescriptorListLJIIIIZZ != null && !layerDescriptorListLJIIIIZZ.isEmpty()) {
            InterfaceC1561705xE interfaceC1561705xE2 = this.LJ;
            if (interfaceC1561705xE2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentManager");
            } else {
                interfaceC1561705xE = interfaceC1561705xE2;
            }
            interfaceC1561705xE.D4(layerDescriptorListLJIIIIZZ, true, true, false);
        }
    }

    public final void LJIJI() {
        InterfaceC1546605un interfaceC1546605un = this.LIZLLL;
        InterfaceC1561705xE interfaceC1561705xE = null;
        if (interfaceC1546605un == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
            interfaceC1546605un = null;
        }
        LayerDescriptorList layerDescriptorListLIZJ = interfaceC1546605un.LIZJ();
        if (layerDescriptorListLIZJ != null && !layerDescriptorListLIZJ.isEmpty()) {
            InterfaceC1561705xE interfaceC1561705xE2 = this.LJ;
            if (interfaceC1561705xE2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentManager");
            } else {
                interfaceC1561705xE = interfaceC1561705xE2;
            }
            interfaceC1561705xE.D4(layerDescriptorListLIZJ, true, true, false);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler
    public final void LJFF() {
        Integer numValueOf;
        C1633706Lc.LIZIZ("startLoadBaseComponents");
        IComponentScheduler.LoadBatch loadBatch = IComponentScheduler.LoadBatch.BASE;
        if (LJIIJ(loadBatch)) {
            InterfaceC1546605un interfaceC1546605un = this.LIZLLL;
            InterfaceC1561705xE interfaceC1561705xE = null;
            if (interfaceC1546605un == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
                interfaceC1546605un = null;
            }
            LayerDescriptorList layerDescriptorListLIZ = interfaceC1546605un.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load base components, size is ");
            if (layerDescriptorListLIZ != null) {
                numValueOf = Integer.valueOf(layerDescriptorListLIZ.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            C1633706Lc.LIZIZ(StringBuilderCache.release(sb));
            InterfaceC1546905uq interfaceC1546905uq = this.LJIILIIL;
            if (interfaceC1546905uq != null) {
                interfaceC1546905uq.LIZ(loadBatch, layerDescriptorListLIZ);
            }
            if (layerDescriptorListLIZ != null && !layerDescriptorListLIZ.isEmpty()) {
                InterfaceC1561705xE interfaceC1561705xE2 = this.LJ;
                if (interfaceC1561705xE2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("componentManager");
                } else {
                    interfaceC1561705xE = interfaceC1561705xE2;
                }
                interfaceC1561705xE.D4(layerDescriptorListLIZ, false, false, false);
            }
            InterfaceC1546905uq interfaceC1546905uq2 = this.LJIILIIL;
            if (interfaceC1546905uq2 != null) {
                interfaceC1546905uq2.LIZIZ(loadBatch);
            }
            InterfaceC1546905uq interfaceC1546905uq3 = this.LJIILIIL;
            if (interfaceC1546905uq3 != null) {
                interfaceC1546905uq3.LIZJ(loadBatch);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler
    public final void LJI() {
        Integer numValueOf;
        C1633706Lc.LIZIZ("startLoadFirstScreenComponents");
        IComponentScheduler.LoadBatch loadBatch = IComponentScheduler.LoadBatch.FIRST_SCREEN;
        if (LJIIJ(loadBatch)) {
            InterfaceC1546605un interfaceC1546605un = this.LIZLLL;
            DataCenter dataCenter = null;
            if (interfaceC1546605un == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descriptorList");
                interfaceC1546605un = null;
            }
            LayerDescriptorList layerDescriptorListLIZLLL = interfaceC1546605un.LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load first screen components, size is ");
            if (layerDescriptorListLIZLLL != null) {
                numValueOf = Integer.valueOf(layerDescriptorListLIZLLL.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            C1633706Lc.LIZIZ(StringBuilderCache.release(sb));
            InterfaceC1546905uq interfaceC1546905uq = this.LJIILIIL;
            if (interfaceC1546905uq != null) {
                interfaceC1546905uq.LIZ(loadBatch, layerDescriptorListLIZLLL);
            }
            if (layerDescriptorListLIZLLL != null && !layerDescriptorListLIZLLL.isEmpty()) {
                AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(this, 89);
                DataCenter dataCenter2 = this.LJII;
                if (dataCenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter2 = null;
                }
                dataCenter2.observeForever("cmd_fs_widget_loaded", aObjectS143S0100000_3);
                this.LJIILLIIL.add(Disposables.LIZ(new AActionS406S0200000_3(this, aObjectS143S0100000_3, 4)));
                InterfaceC1561705xE interfaceC1561705xE = this.LJ;
                if (interfaceC1561705xE == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("componentManager");
                    interfaceC1561705xE = null;
                }
                interfaceC1561705xE.D4(layerDescriptorListLIZLLL, true, true, false);
                RecyclableWidgetManager recyclableWidgetManager = this.LJFF;
                if (recyclableWidgetManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                    recyclableWidgetManager = null;
                }
                DataCenter dataCenter3 = this.LJII;
                if (dataCenter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                } else {
                    dataCenter = dataCenter3;
                }
                recyclableWidgetManager.load(new C1539305tc(C1883907Ji.LJ(dataCenter).getId(), this.LJIIJJI));
                InterfaceC1546905uq interfaceC1546905uq2 = this.LJIILIIL;
                if (interfaceC1546905uq2 != null) {
                    interfaceC1546905uq2.LIZIZ(loadBatch);
                    return;
                }
                return;
            }
            InterfaceC1546905uq interfaceC1546905uq3 = this.LJIILIIL;
            if (interfaceC1546905uq3 != null) {
                interfaceC1546905uq3.LIZIZ(loadBatch);
            }
            InterfaceC1546905uq interfaceC1546905uq4 = this.LJIILIIL;
            if (interfaceC1546905uq4 == null) {
                return;
            }
            interfaceC1546905uq4.LIZJ(loadBatch);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler
    public final void LJ() {
        InterfaceC1546805up strategyHelperLoader;
        MutableLiveData<Boolean> mutableLiveData;
        C1633706Lc.LIZIZ("startLoadBatchComponents");
        if (LJIIJ(IComponentScheduler.LoadBatch.P0)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load batched components, schedulerType is ");
            sb.append(this.LIZIZ);
            sb.append(", loadMode is ");
            sb.append(this.LIZ);
            C1633706Lc.LIZIZ(StringBuilderCache.release(sb));
            if (this.LIZIZ == IComponentScheduler.SchedulerType.COMPONENT_X_SCHEDULER) {
                strategyHelperLoader = new C1543905uM(this);
            } else {
                strategyHelperLoader = new StrategyHelperLoader();
            }
            this.LJIIL = strategyHelperLoader;
            AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(this, 88);
            DataCenter dataCenter = this.LJII;
            InterfaceC1546805up interfaceC1546805up = null;
            InterfaceC1546805up interfaceC1546805up2 = null;
            LifecycleOwner lifecycleOwner = null;
            if (dataCenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter = null;
            }
            dataCenter.observeForever("cmd_p0_widget_loaded", aObjectS143S0100000_3);
            DataCenter dataCenter2 = this.LJII;
            if (dataCenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter2 = null;
            }
            dataCenter2.observeForever("cmd_p1_widget_loaded", aObjectS143S0100000_3);
            DataCenter dataCenter3 = this.LJII;
            if (dataCenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter3 = null;
            }
            dataCenter3.observeForever("cmd_p2_widget_loaded", aObjectS143S0100000_3);
            DataCenter dataCenter4 = this.LJII;
            if (dataCenter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter4 = null;
            }
            dataCenter4.observeForever("cmd_widget_loaded", aObjectS143S0100000_3);
            this.LJIILLIIL.add(Disposables.LIZ(new AActionS406S0200000_3(this, aObjectS143S0100000_3, 3)));
            int i = C1548405v5.LIZ[this.LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    C1633706Lc.LIZIZ("load batched, call loadPartly");
                    InterfaceC1546805up interfaceC1546805up3 = this.LJIIL;
                    if (interfaceC1546805up3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("realScheduler");
                        interfaceC1546805up3 = null;
                    }
                    interfaceC1546805up3.LJI();
                    if (this.LJIILJJIL) {
                        InterfaceC1546805up interfaceC1546805up4 = this.LJIIL;
                        if (interfaceC1546805up4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("realScheduler");
                        } else {
                            interfaceC1546805up2 = interfaceC1546805up4;
                        }
                        interfaceC1546805up2.LIZJ();
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (this.LIZJ) {
                C1633706Lc.LIZIZ("load batched, call loadPartly");
                InterfaceC1546805up interfaceC1546805up5 = this.LJIIL;
                if (interfaceC1546805up5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realScheduler");
                    interfaceC1546805up5 = null;
                }
                interfaceC1546805up5.LJI();
                DataCenter dataCenter5 = this.LJII;
                if (dataCenter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter5 = null;
                }
                C0ZNJ c0znj = (C0ZNJ) dataCenter5.get("zygote_event_hub", (String) null);
                if (c0znj == null || (mutableLiveData = c0znj.LJIIJJI) == null) {
                    return;
                }
                LifecycleOwner lifecycleOwner2 = this.LJIIIZ;
                if (lifecycleOwner2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                } else {
                    lifecycleOwner = lifecycleOwner2;
                }
                mutableLiveData.observe(lifecycleOwner, new C1571205yl(new ALambdaS887S0100000_3(this, 465)));
                return;
            }
            C1633706Lc.LIZIZ("load batched, call loadDirectly");
            InterfaceC1546805up interfaceC1546805up6 = this.LJIIL;
            if (interfaceC1546805up6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realScheduler");
            } else {
                interfaceC1546805up = interfaceC1546805up6;
            }
            interfaceC1546805up.LJII();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler
    public final void LJII(InteractionComponentManager callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIILIIL = callback;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler
    public final void LIZLLL(boolean z) {
        C1574305zG c1574305zG = new C1574305zG();
        this.LJIIZILJ = c1574305zG;
        c1574305zG.a = z;
        RecyclableWidgetManager recyclableWidgetManager = null;
        if (WidgetFrameworkOptHelper.LIZLLL()) {
            RecyclableWidgetManager recyclableWidgetManager2 = this.LJFF;
            if (recyclableWidgetManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            } else {
                recyclableWidgetManager = recyclableWidgetManager2;
            }
            recyclableWidgetManager.e.LIZIZ = new Runnable() { // from class: X.05uo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclableWidgetManager recyclableWidgetManager3 = this.a.LJFF;
                    if (recyclableWidgetManager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                        recyclableWidgetManager3 = null;
                    }
                    recyclableWidgetManager3.load(R.id.hqn, this.a.LJIIZILJ);
                }
            };
            return;
        }
        RecyclableWidgetManager recyclableWidgetManager3 = this.LJFF;
        if (recyclableWidgetManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
        } else {
            recyclableWidgetManager = recyclableWidgetManager3;
        }
        recyclableWidgetManager.load(R.id.hqn, this.LJIIZILJ);
    }

    public final boolean LJIIJ(IComponentScheduler.LoadBatch loadBatch) {
        if (this.LJIILL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadBatch[");
            sb.append(loadBatch);
            sb.append("] checkCanLoad failed, reason is hasStoped.");
            C1633706Lc.LIZIZ(StringBuilderCache.release(sb));
            return false;
        }
        RoomContext roomContext = this.LJIIIIZZ;
        if (roomContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roomContext");
            roomContext = null;
        }
        if (roomContext.isCleared()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadBatch[");
            sb2.append(loadBatch);
            sb2.append("] checkCanLoad failed, reason is roomContext.isCleared.");
            C1633706Lc.LIZIZ(StringBuilderCache.release(sb2));
            return false;
        }
        return true;
    }

    public final void LJIJJ(boolean z) {
        InterfaceC1754706nG interfaceC1754706nGLJIILJJIL;
        DataCenter dataCenter = null;
        if (this.LJIIJ && (interfaceC1754706nGLJIILJJIL = C1756906nc.LJIILJJIL()) != null) {
            interfaceC1754706nGLJIILJJIL.LIZ();
            MultiTabManagerImpl multiTabManagerImpl = MultiTabManagerImpl.LIZ;
            DataCenter dataCenter2 = this.LJII;
            if (dataCenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter2 = null;
            }
            if (multiTabManagerImpl.LJI(dataCenter2)) {
                DataCenter dataCenter3 = this.LJII;
                if (dataCenter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter3 = null;
                }
                Boolean bool = Boolean.FALSE;
                if (Intrinsics.areEqual(dataCenter3.get("match_tab_all_loaded", (String) bool), bool)) {
                    AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(this, 87);
                    DataCenter dataCenter4 = this.LJII;
                    if (dataCenter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    } else {
                        dataCenter = dataCenter4;
                    }
                    dataCenter.observe("match_tab_all_loaded", aObjectS143S0100000_3);
                    this.LJIILLIIL.add(Disposables.LIZ(new AActionS406S0200000_3(this, aObjectS143S0100000_3, 2)));
                    return;
                }
            }
        }
        LIZLLL(z);
    }

    public CompatComponentScheduler(IComponentScheduler.LoadMode loadMode, IComponentScheduler.SchedulerType schedulerType, boolean z) {
        Intrinsics.checkNotNullParameter(loadMode, "loadMode");
        Intrinsics.checkNotNullParameter(schedulerType, "schedulerType");
        this.LIZ = loadMode;
        this.LIZIZ = schedulerType;
        this.LIZJ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompatComponentScheduler init, LoadMode is 【");
        sb.append(loadMode);
        sb.append("】, schedulerType is 【");
        sb.append(schedulerType);
        sb.append((char) 12305);
        C1633706Lc.LIZIZ(StringBuilderCache.release(sb));
        this.LJIIJJI = -1L;
        this.LJIILLIIL = new CompositeDisposable();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler
    public final void LIZIZ(C1556405wN context, InterfaceC1546605un descriptorList, RecyclableWidgetManager widgetManager, InterfaceC1561705xE componentManager) {
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        Intrinsics.checkNotNullParameter(componentManager, "componentManager");
        C1567305y8 c1567305y8 = context.LJFF;
        if (c1567305y8 != null) {
            this.LJI = c1567305y8;
            DataCenter dataCenterLIZIZ = context.LIZIZ();
            if (dataCenterLIZIZ != null) {
                this.LJII = dataCenterLIZIZ;
                RoomContext roomContextLIZLLL = context.LIZLLL();
                if (roomContextLIZLLL != null) {
                    this.LJIIIIZZ = roomContextLIZLLL;
                    Fragment fragment = context.LIZ;
                    if (fragment != null) {
                        this.LJIIIZ = fragment;
                        this.LJIIJ = context.LIZJ;
                        Bundle bundleLIZ = context.LIZ();
                        if (bundleLIZ != null) {
                            j = bundleLIZ.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME");
                        } else {
                            j = -1;
                        }
                        this.LJIIJJI = j;
                        this.LIZLLL = descriptorList;
                        this.LJ = componentManager;
                        this.LJFF = widgetManager;
                        return;
                    }
                    throw new RuntimeException("CompatComponentScheduler params is null!!!!");
                }
                throw new RuntimeException("CompatComponentScheduler params is null!!!!");
            }
            throw new RuntimeException("CompatComponentScheduler params is null!!!!");
        }
        throw new RuntimeException("CompatComponentScheduler params is null!!!!");
    }
}
