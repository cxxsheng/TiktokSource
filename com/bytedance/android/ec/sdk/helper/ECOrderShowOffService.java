package com.bytedance.android.ec.sdk.helper;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.host.api.order.IOrderShowOffService;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ECOrderShowOffService implements IOrderShowOffService {
    public static final ECOrderShowOffService INSTANCE = new ECOrderShowOffService();

    private final IOrderShowOffService getService() {
        Object iOrderShowOffService = ECBaseHostService.INSTANCE.getIOrderShowOffService();
        if (iOrderShowOffService == null) {
            iOrderShowOffService = ECServiceManager.INSTANCE.getService(IOrderShowOffService.class);
        }
        return (IOrderShowOffService) iOrderShowOffService;
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public Object downloadResource(String str, Continuation<? super String> continuation) {
        return getService().downloadResource(str, continuation);
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public void startComposerEditorV2(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        getService().startComposerEditorV2(context, bundle);
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public void startComposerEditor(Context context, Bundle editConfigParams, boolean z) {
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        getService().startComposerEditor(context, editConfigParams, z);
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public void startUGEditActivity(Context context, Bundle editConfigParams, int i) {
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        getService().startUGEditActivity(context, editConfigParams, i);
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public void getVideoPublishModelBySilent(Context context, Bundle editConfigParams, Function1<Object, Unit> callBack) {
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        getService().getVideoPublishModelBySilent(context, editConfigParams, callBack);
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public Function0<Unit> getSynthesizedOrderShowOffVideo(Context context, List<String> images, String video, Function2<? super String, ? super String, Unit> synthesizeFinishCallback) {
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(synthesizeFinishCallback, "synthesizeFinishCallback");
        return getService().getSynthesizedOrderShowOffVideo(context, images, video, synthesizeFinishCallback);
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public void publishVideo(Context context, Bundle publishExtra, Object obj, Function2<? super Boolean, ? super String, Unit> callBack) {
        Intrinsics.checkNotNullParameter(publishExtra, "publishExtra");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        getService().publishVideo(context, publishExtra, obj, callBack);
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public void startVideoEditActivity(Context context, Bundle editConfigParams, int i, Function2<? super Integer, Object, Unit> callBack) {
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        getService().startVideoEditActivity(context, editConfigParams, i, callBack);
    }
}
