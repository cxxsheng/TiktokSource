package com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework;

import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes27.dex */
public final /* synthetic */ class IconServiceImpl$startCountDown$disposableObserver$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public IconServiceImpl$startCountDown$disposableObserver$1(Object obj) {
        super(0, obj, PublishSubject.class, "onComplete", "onComplete()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((PublishSubject) this.receiver).onComplete();
    }
}
