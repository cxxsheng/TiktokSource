package com.bytedance.android.live.effect.sticker.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes23.dex */
public /* synthetic */ class LiveStickerDialog$updateLinkageShareView$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public LiveStickerDialog$updateLinkageShareView$1$2(Object obj) {
        super(0, obj, LiveStickerDialog.class, "showLinkageShareGuideView", "showLinkageShareGuideView()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((LiveStickerDialog) this.receiver).showLinkageShareGuideView();
    }
}
