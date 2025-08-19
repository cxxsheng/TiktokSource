package com.bytedance.android.livesdk.chatroom.vs_host.business;

import X.C06HH;
import X.C07VH;
import X.C1628906Jg;
import X.C1629006Jh;
import X.C1640706Nu;
import X.C1641006Nx;
import X.C1768306pS;
import X.C1778706r8;
import X.InterfaceC1162204Zt;
import X.InterfaceC1715206gt;
import X.InterfaceC1715406gv;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.IHostMultiDeviceResume;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastOptionResolutionStrategyInfo;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.castscreenapi.IDevice;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes34.dex */
public final class VSCastScreenService implements C07VH, InterfaceC1715206gt {
    @Override // X.InterfaceC1715206gt
    public final void LJJI() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1715206gt
    public final void pause() {
    }

    @Override // X.InterfaceC1715206gt
    public final Class<? extends ViewModel> LJIILLIIL() {
        return C1641006Nx.class;
    }

    @Override // X.InterfaceC1715206gt
    public final C1640706Nu LIZ() {
        return new C1640706Nu();
    }

    @Override // X.InterfaceC1715206gt
    public final boolean LJFF() {
        return LiveByteCastUIManager.LJIILJJIL();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06pS] */
    @Override // X.InterfaceC1715206gt
    public final C1768306pS LJIILL() {
        return new InterfaceC1715406gv() { // from class: X.06pS
            public final C1768106pQ LIZ;

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<C1715306gu> LIZIZ() {
                return this.LIZ.Zk1();
            }

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<Boolean> LIZJ() {
                return this.LIZ.dl1();
            }

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<Boolean> LIZLLL() {
                return this.LIZ.cl1();
            }

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<Long> getCurrentTime() {
                return this.LIZ.al1();
            }

            {
                String str = LiveByteCastUIManager.LIZ;
                this.LIZ = LiveByteCastUIManager.LJI;
            }

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<Long> E() {
                C1768106pQ c1768106pQ = this.LIZ;
                return (InterfaceC1162204Zt) c1768106pQ.h.LIZ(c1768106pQ, C1768106pQ.f1224m[1]);
            }

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<Long> LIZ() {
                C1768106pQ c1768106pQ = this.LIZ;
                return (InterfaceC1162204Zt) c1768106pQ.i.LIZ(c1768106pQ, C1768106pQ.f1224m[2]);
            }
        };
    }

    @Override // X.InterfaceC1715206gt
    public final boolean LJIJ() {
        return LiveByteCastManager.LIZ();
    }

    @Override // X.InterfaceC1715206gt
    public final LiveCastOptionResolutionStrategyInfo liveClarityStrategy() {
        return LiveByteCastUIManager.LJIIJJI();
    }

    @Override // X.InterfaceC1715206gt
    public final void LJIILJJIL() {
        ILiveCastSourceImpl castSourceImpl;
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null && (castSourceImpl = iHostLiveByteCastLJIIIIZZ.getCastSourceImpl()) != null) {
            castSourceImpl.pause();
        }
    }

    @Override // X.InterfaceC1715206gt
    public final void LJIIZILJ() {
        ILiveCastSourceImpl castSourceImpl;
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null && (castSourceImpl = iHostLiveByteCastLJIIIIZZ.getCastSourceImpl()) != null) {
            castSourceImpl.resume();
        }
    }

    @Override // X.InterfaceC1715206gt
    public final boolean liveIconOpt() {
        IHostMultiDeviceResume iHostMultiDeviceResume = (IHostMultiDeviceResume) LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(247)).getValue();
        if (iHostMultiDeviceResume != null) {
            return iHostMultiDeviceResume.liveIconOpt();
        }
        return false;
    }

    @Override // X.InterfaceC1715206gt
    public final boolean isByteMatchCasting(DataCenter dataCenter) {
        LiveByteCastUIManager.LJIIIZ(dataCenter);
        return false;
    }

    @Override // X.InterfaceC1715206gt
    public final NextLiveData<Boolean> LJII(DataCenter dataCenter) {
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null) {
            return c1641006NxLIZIZ.e;
        }
        return null;
    }

    @Override // X.InterfaceC1715206gt
    public final boolean LJIIIIZZ(DataCenter dataCenter) {
        C1641006Nx.h.getClass();
        if (C06HH.LIZIZ(dataCenter) != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.06r8] */
    @Override // X.InterfaceC1715206gt
    public final C1778706r8 LJIIIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new ViewModelProvider.Factory(dataCenter) { // from class: X.06r8
            public final DataCenter a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                this.a = dataCenter;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(C1641006Nx.class)) {
                    return new C1641006Nx(this.a);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown model ");
                sb.append(modelClass.getName());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        };
    }

    @Override // X.InterfaceC1715206gt
    public final void LJIJI(boolean z) {
        if (z) {
            String str = LiveByteCastUIManager.LIZ;
            LiveByteCastUIManager.LIZ = "linking";
        } else {
            String str2 = LiveByteCastUIManager.LIZ;
            LiveByteCastUIManager.LIZ = "not_in_casting";
        }
    }

    @Override // X.InterfaceC1715206gt
    public final InterfaceC1162204Zt<Boolean> LIZIZ(DataCenter dataCenter) {
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null) {
            return (InterfaceC1162204Zt) c1641006NxLIZIZ.f.LIZ(c1641006NxLIZIZ, C1641006Nx.i[3]);
        }
        return null;
    }

    @Override // X.InterfaceC1715206gt
    public final void LIZLLL(long j) {
        ILiveCastSourceImpl castSourceImpl;
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null && (castSourceImpl = iHostLiveByteCastLJIIIIZZ.getCastSourceImpl()) != null) {
            castSourceImpl.seekTo(j, true);
        }
    }

    @Override // X.InterfaceC1715206gt
    public final InterfaceC1162204Zt<Boolean> LJIIJ(DataCenter dataCenter) {
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null) {
            return c1641006NxLIZIZ.cl1();
        }
        return null;
    }

    @Override // X.InterfaceC1715206gt
    public final InterfaceC1162204Zt<Boolean> LJIIJJI(DataCenter dataCenter) {
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null) {
            return c1641006NxLIZIZ.bl1();
        }
        return null;
    }

    @Override // X.InterfaceC1715206gt
    public final InterfaceC1162204Zt<String> LJIL(DataCenter dataCenter) {
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null) {
            return c1641006NxLIZIZ.al1();
        }
        return null;
    }

    @Override // X.InterfaceC1715206gt
    public final Boolean LJJIFFI(DataCenter dataCenter) {
        C1640706Nu.c.getClass();
        C1640706Nu c1640706NuLIZ = C1629006Jh.LIZ(dataCenter);
        if (c1640706NuLIZ != null) {
            return Boolean.valueOf(c1640706NuLIZ.al1(dataCenter));
        }
        return null;
    }

    @Override // X.InterfaceC1715206gt
    public final InterfaceC1162204Zt<Boolean> castScreenMode(DataCenter dataCenter) {
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null) {
            return c1641006NxLIZIZ.Zk1();
        }
        return null;
    }

    @Override // X.InterfaceC1715206gt
    public final Boolean LJIILIIL(DataCenter dataCenter) {
        Boolean boolValueOf;
        String str = LiveByteCastUIManager.LIZ;
        if (!C1628906Jg.LIZ.getValue().booleanValue()) {
            return Boolean.FALSE;
        }
        C1640706Nu.c.getClass();
        C1640706Nu c1640706NuLIZ = C1629006Jh.LIZ(dataCenter);
        if (c1640706NuLIZ != null) {
            boolValueOf = Boolean.valueOf(c1640706NuLIZ.al1(dataCenter));
        } else {
            boolValueOf = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
    }

    @Override // X.InterfaceC1715206gt
    public final Boolean LIZJ(DataCenter dataCenter) {
        C1641006Nx c1641006NxLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C1640706Nu.c.getClass();
        C1640706Nu c1640706NuLIZ = C1629006Jh.LIZ(dataCenter);
        if (c1640706NuLIZ != null) {
            boolean z = true;
            if (C1641006Nx.h == null || (c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter)) == null || (interfaceC1162204ZtZk1 = c1641006NxLIZIZ.Zk1()) == null || !interfaceC1162204ZtZk1.getValue().booleanValue() || !c1640706NuLIZ.Zk1().getValue().booleanValue()) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    @Override // X.InterfaceC1715206gt
    public final void LJIJJ(DataCenter dataCenter, KVData kVData) {
        Object data;
        if (dataCenter != null) {
            Object obj = null;
            if (kVData != null) {
                data = kVData.getData();
            } else {
                data = null;
            }
            if (data instanceof IDevice) {
                obj = data;
            }
            dataCenter.lambda$put$1("action_show_device", obj);
        }
    }

    @Override // X.InterfaceC1715206gt
    public final void LJJ(DataCenter dataCenter, boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C1640706Nu.c.getClass();
        C1640706Nu c1640706NuLIZ = C1629006Jh.LIZ(dataCenter);
        if (c1640706NuLIZ != null && (interfaceC1162204ZtZk1 = c1640706NuLIZ.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.valueOf(z));
        }
    }
}
