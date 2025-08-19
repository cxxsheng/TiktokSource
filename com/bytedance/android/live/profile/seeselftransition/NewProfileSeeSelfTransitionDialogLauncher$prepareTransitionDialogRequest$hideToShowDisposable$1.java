package com.bytedance.android.live.profile.seeselftransition;

import X.InterfaceC2244641CmZ;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final /* synthetic */ class NewProfileSeeSelfTransitionDialogLauncher$prepareTransitionDialogRequest$hideToShowDisposable$1 extends FunctionReferenceImpl implements Function3<ProfileMode, InterfaceC2244641CmZ, FragmentManager, Unit> {
    public NewProfileSeeSelfTransitionDialogLauncher$prepareTransitionDialogRequest$hideToShowDisposable$1(Object obj) {
        super(3, obj, NewProfileSeeSelfTransitionDialogLauncher.class, "onDelegateDialogShow", "onDelegateDialogShow(Lcom/bytedance/android/live/profile/enum/ProfileMode;Lcom/bytedance/android/live/profile/seeselftransition/ITransitionDialogFragment;Landroidx/fragment/app/FragmentManager;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ProfileMode p0, InterfaceC2244641CmZ interfaceC2244641CmZ, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((NewProfileSeeSelfTransitionDialogLauncher) this.receiver).LIZIZ(p0, interfaceC2244641CmZ, fragmentManager);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ProfileMode profileMode, InterfaceC2244641CmZ interfaceC2244641CmZ, FragmentManager fragmentManager) {
        invoke2(profileMode, interfaceC2244641CmZ, fragmentManager);
        return Unit.INSTANCE;
    }
}
