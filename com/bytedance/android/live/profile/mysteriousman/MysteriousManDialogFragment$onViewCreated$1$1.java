package com.bytedance.android.live.profile.mysteriousman;

import androidx.fragment.app.DialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class MysteriousManDialogFragment$onViewCreated$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public MysteriousManDialogFragment$onViewCreated$1$1(Object obj) {
        super(0, obj, MysteriousManDialogFragment.class, "dismiss", "dismiss()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((DialogFragment) this.receiver).dismiss();
    }
}
