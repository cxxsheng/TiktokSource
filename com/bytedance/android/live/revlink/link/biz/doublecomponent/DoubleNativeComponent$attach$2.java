package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleNativeComponent$attach$2 extends FunctionReferenceImpl implements Function1<PlayMode, Unit> {
    public DoubleNativeComponent$attach$2(Object obj) {
        super(1, obj, DoubleNativeComponent.class, "onTeamModeChange", "onTeamModeChange(Lcom/bytedance/android/live/revlink/impl/multianchor/constants/PlayMode;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PlayMode playMode) {
        invoke2(playMode);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PlayMode playMode) {
        DoubleNativeComponent doubleNativeComponent = (DoubleNativeComponent) this.receiver;
        if (playMode != null) {
            doubleNativeComponent.getClass();
        } else {
            doubleNativeComponent.LIZ();
        }
    }
}
