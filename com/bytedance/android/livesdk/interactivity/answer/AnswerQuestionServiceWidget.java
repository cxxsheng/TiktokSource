package com.bytedance.android.livesdk.interactivity.answer;

import X.AbstractC1595570rVw;
import X.C061G;
import X.C1577860r3N;
import X.C1587250rIW;
import X.C1593530rSe;
import X.C1595580rVx;
import X.C1674706aM;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1583400rCJ;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.base.model.message.IAnswerQuestionMessage;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.api.IAnswerQuestionService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonObject;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class AnswerQuestionServiceWidget extends MiddlewareRoomRecyclableWidget implements IStreamMessageListener {
    public AnswerQuestionCard a;
    public int b;
    public Disposable c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IAnswerQuestionService iAnswerQuestionService = (IAnswerQuestionService) ServiceManager.getService(IAnswerQuestionService.class);
        if (iAnswerQuestionService != null) {
            iAnswerQuestionService.setAnswerWidget(null);
        }
        Ig();
    }

    public final boolean Ig() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtWN;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Disposable disposable;
        AnswerQuestionCard answerQuestionCard = this.a;
        if (answerQuestionCard != null) {
            answerQuestionCard.dismissWindow();
            Disposable disposable2 = this.c;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.c) != null) {
                disposable.dispose();
            }
            C1593530rSe.A.getClass();
            C1593530rSe c1593530rSeLIZ = C061G.LIZ();
            if (c1593530rSeLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1593530rSeLIZ.f3476t.LIZ(c1593530rSeLIZ, C1593530rSe.B[18])) != null) {
                interfaceC1162304Zu.setValue(0);
            }
            RxBus.LIZJ().LIZ(new C1587250rIW(false, true, "AnswerQuestionCardShow"));
        }
        this.a = null;
        this.c = null;
        this.b = 0;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.dataCenter, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1162204ZtWN = interfaceC1583400rCJLIZ.wN()) != null && interfaceC1162204ZtWN.getValue().booleanValue()) {
            Kg(false);
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IAnswerQuestionService iAnswerQuestionService = (IAnswerQuestionService) ServiceManager.getService(IAnswerQuestionService.class);
        if (iAnswerQuestionService != null) {
            iAnswerQuestionService.setAnswerWidget(this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageListener
    public final void onConsumeMessage(IStreamMessage iStreamMessage) throws JSONException {
        if (iStreamMessage instanceof IAnswerQuestionMessage) {
            new JSONObject().put("data", ((IAnswerQuestionMessage) iStreamMessage).getBizData());
        }
    }

    public final void Kg(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtWN;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.dataCenter, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1162204ZtWN = interfaceC1583400rCJLIZ.wN()) != null) {
            interfaceC1162204ZtWN.setValue(Boolean.valueOf(z));
        }
        C1577860r3N c1577860r3N = new C1577860r3N();
        c1577860r3N.LIZ(AbstractC1595570rVw.class, C1595580rVx.LIZIZ, z);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_change_interactivity_component_visibility", c1577860r3N);
        }
    }

    public final boolean Jg(String schema, JsonObject initData) {
        HybridCard hybridCard;
        HybridCard hybridCard2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(initData, "initData");
        Ig();
        Uri uri = Uri.parse(schema);
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Intrinsics.checkNotNull(uri);
            hybridCard = iBaseBrowserService.getHybridCard(context, uri, null);
        } else {
            hybridCard = null;
        }
        if (hybridCard == null) {
            return false;
        }
        IHybridComponent mCurrentHybridComponent = hybridCard.getMCurrentHybridComponent();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.load(null, UtilsKt.LIZLLL(initData));
        }
        hybridCard.show();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        AnswerQuestionCard answerQuestionCard = new AnswerQuestionCard(hybridCard, dataCenter, schema);
        answerQuestionCard.show();
        this.a = answerQuestionCard;
        Kg(true);
        AnswerQuestionCard answerQuestionCard2 = this.a;
        if (answerQuestionCard2 != null && (hybridCard2 = answerQuestionCard2.f6568m) != null) {
            this.c = RxUtilKt.getOnGlobalLayoutObservable(hybridCard2, false).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, hybridCard2, 144), 256));
        }
        return true;
    }
}
