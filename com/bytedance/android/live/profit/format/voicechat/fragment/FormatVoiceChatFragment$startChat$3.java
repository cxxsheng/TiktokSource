package com.bytedance.android.live.profit.format.voicechat.fragment;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class FormatVoiceChatFragment$startChat$3 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public FormatVoiceChatFragment$startChat$3(Object obj) {
        super(1, obj, FormatVoiceChatFragment.class, "onSendGiftFailed", "onSendGiftFailed(Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        ((FormatVoiceChatFragment) this.receiver).wV(th);
    }
}
