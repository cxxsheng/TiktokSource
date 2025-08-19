package com.bytedance.alligator.tools.now.camera.shoot;

import X.C1769710w2o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public /* synthetic */ class NowShootViewModel$initCamera$cameraConfig$1 extends FunctionReferenceImpl implements Function1<C1769710w2o, Unit> {
    public NowShootViewModel$initCamera$cameraConfig$1(Object obj) {
        super(1, obj, NowShootViewModel.class, "dealCameraZoomCallback", "dealCameraZoomCallback(Lcom/bytedance/alligator/tools/now/camera/recorder/internal/SingleNowCameraDeviceInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1769710w2o c1769710w2o) {
        invoke2(c1769710w2o);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1769710w2o p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((NowShootViewModel) this.receiver).al1(p0);
    }
}
