package com.bytedance.android.live.broadcast.viewmodel;

import com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* loaded from: classes25.dex */
public /* synthetic */ class PreInitFragmentContext$preInitDataMap$5 extends AdaptedFunctionReference implements Function1<Boolean, Unit> {
    public PreInitFragmentContext$preInitDataMap$5(Object obj) {
        super(1, obj, PreInitFragmentContext.class, "fetchPreviewPreRoomCreateInfoInternal", "fetchPreviewPreRoomCreateInfoInternal(ZLcom/bytedance/android/live/broadcast/api/model/PreviewSourceParam;)V", 0);
    }

    public final void invoke(boolean z) {
        PreInitFragmentContext preInitFragmentContext = (PreInitFragmentContext) this.receiver;
        PreInitFragmentContext.Companion companion = PreInitFragmentContext.r;
        preInitFragmentContext.gl1(null, z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
