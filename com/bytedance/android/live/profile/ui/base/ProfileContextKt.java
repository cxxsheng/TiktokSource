package com.bytedance.android.live.profile.ui.base;

import X.C0PBC;
import X.C0UXU;
import X.C1621630sBy;
import X.C954080apH;
import X.C955810as4;
import X.InterfaceC954850aqW;
import X.InterfaceC954870aqY;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileBusinessArea;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileOpenArea;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.model.LifecycleStateType;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes16.dex */
public final class ProfileContextKt {
    public static final boolean LJIIJ(InterfaceC954850aqW interfaceC954850aqW) {
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        return interfaceC954850aqW.Qi().LJFF;
    }

    public static final boolean LJIIJJI(InterfaceC954850aqW interfaceC954850aqW) {
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        return interfaceC954850aqW.Qi().LJ;
    }

    public static final boolean LJIIL(InterfaceC954850aqW interfaceC954850aqW) {
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        return interfaceC954850aqW.Qi().LIZLLL;
    }

    public static final InterfaceC954870aqY LJIILIIL(InterfaceC954850aqW interfaceC954850aqW) {
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        if (interfaceC954850aqW instanceof InterfaceC954870aqY) {
            return (InterfaceC954870aqY) interfaceC954850aqW;
        }
        return null;
    }

    public static final boolean LJ(InterfaceC954850aqW interfaceC954850aqW) {
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        NewProfileUser newProfileUserTn = interfaceC954850aqW.tn();
        if (newProfileUserTn == null || newProfileUserTn.getBusinessAreaVersion() == interfaceC954850aqW.I().getBusinessAreaVersion()) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(InterfaceC954850aqW interfaceC954850aqW) {
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        if (interfaceC954850aqW.lb() != ProfileMode.NONE) {
            return true;
        }
        return false;
    }

    public static final int LIZJ(InterfaceC954850aqW interfaceC954850aqW) {
        List<HonorWallElement> list;
        ProfileBusinessArea profileBusinessArea;
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        int iLIZLLL = LIZLLL(interfaceC954850aqW);
        ProfileOpenArea profileOpenArea = interfaceC954850aqW.I().openArea;
        if (profileOpenArea != null && (profileBusinessArea = profileOpenArea.businessAreaV3) != null) {
            list = profileBusinessArea.bottomElementList;
        } else {
            list = null;
        }
        return iLIZLLL + C954080apH.LIZ(list, interfaceC954850aqW.LLIIIL());
    }

    public static final int LIZLLL(InterfaceC954850aqW interfaceC954850aqW) {
        int i;
        List<HonorWallElement> list;
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        ProfileOpenArea profileOpenArea = interfaceC954850aqW.I().openArea;
        ProfileBusinessArea profileBusinessArea = null;
        if (profileOpenArea != null && (profileBusinessArea = profileOpenArea.businessAreaV3) != null && (list = profileBusinessArea.topElementList) != null && !list.isEmpty()) {
            i = 0;
        } else {
            i = 1;
        }
        int i2 = i ^ 1;
        if (profileBusinessArea != null && profileBusinessArea.exhibitionBanner != null) {
            return i2 + 1;
        }
        return i2;
    }

    public static final boolean LJFF(InterfaceC954850aqW interfaceC954850aqW) {
        String str;
        ProfileCustomSkin profileCustomSkin;
        ProfileCustomSkin profileCustomSkin2;
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        NewProfileUser newProfileUserTn = interfaceC954850aqW.tn();
        if (newProfileUserTn == null) {
            return false;
        }
        ProfileSkin profileSkin = newProfileUserTn.mProfileSkin;
        String str2 = null;
        if (profileSkin != null && (profileCustomSkin2 = profileSkin.skin) != null) {
            str = profileCustomSkin2.dressId;
        } else {
            str = null;
        }
        ProfileSkin profileSkin2 = interfaceC954850aqW.I().mProfileSkin;
        if (profileSkin2 != null && (profileCustomSkin = profileSkin2.skin) != null) {
            str2 = profileCustomSkin.dressId;
        }
        if (Intrinsics.areEqual(str, str2)) {
            return false;
        }
        return true;
    }

    public static final int LIZ(InterfaceC954850aqW interfaceC954850aqW) {
        double dCoerceAtLeast;
        double d;
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        if (interfaceC954850aqW.LLIIIL()) {
            if (LIZJ(interfaceC954850aqW) <= 2) {
                dCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(C1621630sBy.LJIL(), C1621630sBy.LJJI());
                d = 0.62d;
            } else {
                dCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(C1621630sBy.LJIL(), C1621630sBy.LJJI());
                d = 0.65d;
            }
            return (int) (dCoerceAtLeast * d);
        }
        return RangesKt___RangesKt.coerceAtMost(C1621630sBy.LJJI(), C1621630sBy.LJIL()) - UtilityKotlinExtentionsKt.LJIIJ(12);
    }

    public static final void LIZIZ(InterfaceC954850aqW interfaceC954850aqW, Observable<Object> wait) {
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        Intrinsics.checkNotNullParameter(wait, "wait");
        if (interfaceC954850aqW.ao0().getValue().LIZ == EnterExitStateType.INIT) {
            interfaceC954850aqW.Eu0(wait);
        } else {
            wait.subscribe();
        }
    }

    public static final Disposable LJIIIZ(InterfaceC954850aqW interfaceC954850aqW, Function1<? super NewProfileUser, Unit> action) {
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Object objLIZ = C0PBC.LIZ(interfaceC954850aqW.Em());
        if (objLIZ != 0) {
            action.invoke(objLIZ);
            return null;
        }
        return interfaceC954850aqW.Em().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(action, (Function1<? super String, Unit>) 110), 27));
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, io.reactivex.disposables.Disposable] */
    public static final Disposable LJII(InterfaceC954850aqW interfaceC954850aqW, EnterExitStateType wannaRunState, Function1<? super C955810as4, Unit> action) {
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        Intrinsics.checkNotNullParameter(wannaRunState, "wannaRunState");
        Intrinsics.checkNotNullParameter(action, "action");
        C955810as4 value = interfaceC954850aqW.ao0().getValue();
        if (value.LIZ.ordinal() >= wannaRunState.ordinal()) {
            action.invoke(value);
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Subscribe = interfaceC954850aqW.ao0().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS245S0300000_22(wannaRunState, (EnterExitStateType) action, (Function1<? super C955810as4, Unit>) objectRef, (Ref.ObjectRef<Disposable>) 9), 27));
        objectRef.element = Subscribe;
        return Subscribe;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, io.reactivex.disposables.Disposable] */
    public static final Disposable LJIIIIZZ(NewProfileInfoViewModel newProfileInfoViewModel, LifecycleStateType wannaRunState, Function1 action) {
        Intrinsics.checkNotNullParameter(newProfileInfoViewModel, "<this>");
        Intrinsics.checkNotNullParameter(wannaRunState, "wannaRunState");
        Intrinsics.checkNotNullParameter(action, "action");
        C0UXU c0uxu = newProfileInfoViewModel.C.c;
        if (c0uxu.LIZ.ordinal() >= wannaRunState.ordinal()) {
            action.invoke(c0uxu);
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Subscribe = newProfileInfoViewModel.C.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS242S0300000_19(wannaRunState, (LifecycleStateType) action, (Function1<? super C0UXU, Unit>) objectRef, (Ref.ObjectRef<Disposable>) 2), 27));
        objectRef.element = Subscribe;
        return Subscribe;
    }
}
