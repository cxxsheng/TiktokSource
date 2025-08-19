package com.bytedance.android.livesdk.chatroom.ui;

import com.bytedance.android.livesdk.event.ConfigurationChangedEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class LiveProfileManageDialogV2$onAttachedToWindow$disposable$1 extends FunctionReferenceImpl implements Function1<ConfigurationChangedEvent, Unit> {
    public LiveProfileManageDialogV2$onAttachedToWindow$disposable$1(Object obj) {
        super(1, obj, LiveProfileManageDialogV2.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/event/ConfigurationChangedEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ConfigurationChangedEvent configurationChangedEvent) {
        invoke2(configurationChangedEvent);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ConfigurationChangedEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((LiveProfileManageDialogV2) this.receiver).onEvent(p0);
    }
}
