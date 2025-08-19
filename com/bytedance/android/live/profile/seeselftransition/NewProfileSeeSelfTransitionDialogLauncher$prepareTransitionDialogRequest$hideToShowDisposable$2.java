package com.bytedance.android.live.profile.seeselftransition;

import com.bytedance.android.live.profile.p008enum.ProfileMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final /* synthetic */ class NewProfileSeeSelfTransitionDialogLauncher$prepareTransitionDialogRequest$hideToShowDisposable$2 extends FunctionReferenceImpl implements Function1<ProfileMode, Unit> {
    public NewProfileSeeSelfTransitionDialogLauncher$prepareTransitionDialogRequest$hideToShowDisposable$2(Object obj) {
        super(1, obj, NewProfileSeeSelfTransitionDialogLauncher.class, "onRequestError", "onRequestError(Lcom/bytedance/android/live/profile/enum/ProfileMode;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ProfileMode profileMode) {
        invoke2(profileMode);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ProfileMode p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((NewProfileSeeSelfTransitionDialogLauncher) this.receiver).LIZJ(p0);
    }
}
