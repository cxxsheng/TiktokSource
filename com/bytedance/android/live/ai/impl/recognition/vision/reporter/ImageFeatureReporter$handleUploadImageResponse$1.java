package com.bytedance.android.live.ai.impl.recognition.vision.reporter;

import X.C910250Zga;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final /* synthetic */ class ImageFeatureReporter$handleUploadImageResponse$1 extends FunctionReferenceImpl implements Function1<C910250Zga, Unit> {
    public ImageFeatureReporter$handleUploadImageResponse$1(Object obj) {
        super(1, obj, ImageFeatureReporter.class, "handleUploadImageFeatureResponse", "handleUploadImageFeatureResponse(Lcom/bytedance/android/live/ai/impl/recognition/vision/reporter/model/ImageFeatureResponse;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C910250Zga c910250Zga) throws UploadImageFeatureException {
        invoke2(c910250Zga);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C910250Zga p0) throws UploadImageFeatureException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        if (p0.LIZLLL()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report image failed, server message: ");
        sb.append(p0.LIZIZ());
        throw new UploadImageFeatureException(StringBuilderCache.release(sb), p0.LIZ());
    }
}
