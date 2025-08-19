package com.bytedance.android.live.broadcast.widget;

import X.C1430530nDk;
import X.C1430550nDm;
import X.C1435400nLb;
import X.C410470FwQ;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.InteractToolsRetrofitApi;
import com.bytedance.android.live.broadcast.api.interacttools.InteractTool;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class InteractToolInfoUploadServiceWidget extends LiveRecyclableWidget {
    public InteractTool c;
    public long f;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 255));
    public final Map<String, InteractTool> b = new LinkedHashMap();
    public final CompositeDisposable d = new CompositeDisposable();
    public long e = 5000;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.d.clear();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLLLJ((C1430530nDk) this.a.getValue());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C410470FwQ.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 335), 175)), this.d);
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLJJIJIIJIL((C1430530nDk) this.a.getValue());
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1430550nDm.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 334), 175)), this.d);
    }

    public final void Ig(InteractTool interactTool, String str, JSONObject jSONObject) {
        String strLIZIZ = interactTool.LIZIZ();
        boolean z = true;
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            try {
                z = JSONObjectProtectorUtils.getBoolean(jSONObject, "discardable");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.int53", "deawupre", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (z) {
                if (System.currentTimeMillis() - this.f < this.e) {
                    ALogger.e("InteractToolInfoUploadServiceWidget", "upload too frequently");
                    return;
                }
                this.f = System.currentTimeMillis();
                InteractToolsRetrofitApi interactToolsRetrofitApi = (InteractToolsRetrofitApi) LiveBroadcastBaseClient.LIZ(InteractToolsRetrofitApi.class);
                String strLIZIZ2 = interactTool.LIZIZ();
                Intrinsics.checkNotNull(strLIZIZ2);
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                RxUtilKt.LIZIZ(interactToolsRetrofitApi.uploadInteractToolData(strLIZIZ2, DataCenterExtensionsKt.room(dataCenter).getRoomId(), str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 330), 175), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 331), 175)), this.d);
                return;
            }
            InteractToolsRetrofitApi interactToolsRetrofitApi2 = (InteractToolsRetrofitApi) LiveBroadcastBaseClient.LIZ(InteractToolsRetrofitApi.class);
            String strLIZIZ3 = interactTool.LIZIZ();
            Intrinsics.checkNotNull(strLIZIZ3);
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            RxUtilKt.LIZIZ(interactToolsRetrofitApi2.uploadInteractToolInstruction(strLIZIZ3, DataCenterExtensionsKt.room(dataCenter2).getRoomId(), str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 332), 175), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 333), 175)), this.d);
        }
    }
}
