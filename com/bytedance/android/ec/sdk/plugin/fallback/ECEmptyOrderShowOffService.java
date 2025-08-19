package com.bytedance.android.ec.sdk.plugin.fallback;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ec.host.api.order.IOrderShowOffService;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ECEmptyOrderShowOffService implements IOrderShowOffService {
    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final Object downloadResource(String str, Continuation<? super String> continuation) {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void getVideoPublishModelBySilent(Context context, Bundle editConfigParams, Function1<Object, Unit> callBack) {
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void publishVideo(Context context, Bundle publishExtra, Object obj, Function2<? super Boolean, ? super String, Unit> callBack) {
        Intrinsics.checkNotNullParameter(publishExtra, "publishExtra");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void startComposerEditor(Context context, Bundle editConfigParams, boolean z) {
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void startComposerEditorV2(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void startUGEditActivity(Context context, Bundle editConfigParams, int i) {
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final void startVideoEditActivity(Context context, Bundle editConfigParams, int i, Function2<? super Integer, Object, Unit> callBack) {
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
    }

    @Override // com.bytedance.android.ec.host.api.order.IOrderShowOffService
    public final Function0<Unit> getSynthesizedOrderShowOffVideo(Context context, List<String> images, String video, Function2<? super String, ? super String, Unit> synthesizeFinishCallback) {
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(synthesizeFinishCallback, "synthesizeFinishCallback");
        synthesizeFinishCallback.invoke(null, null);
        return AFLambdaS309S0000000_12.get$arr$(2);
    }
}
