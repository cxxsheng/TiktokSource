package com.bytedance.android.livesdk.chatroom.replay.widget;

import X.AnonymousClass0701;
import X.C06JU;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C1706406fT;
import X.C1708006fj;
import X.C1712206gP;
import X.C1739306km;
import X.C18424073j;
import X.InterfaceC1419010mvA;
import X.InterfaceC1711906gM;
import X.InterfaceC1725306iW;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdk.chatroom.replay.cache.ui.ReplayCacheDialog;
import com.bytedance.android.livesdk.chatroom.replay.widget.ReplayBottomPanelManagerWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayAdaptiveDialogUIState;
import com.bytedance.android.livesdk.vs.model.message.VSMessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ReplayBottomPanelManagerWidget extends LiveWidget implements OnMessageListener {
    public HybridDialog a;
    public IMessageManager b;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.replay.widget.ReplayBottomPanelManagerWidget$onCreate$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, ReplayBottomPanelManagerWidget.class, "showCachePanel", "showCachePanel()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int contentViewHeight;
            Widget widget = (Widget) this.receiver;
            widget.getClass();
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            ReplayAdaptiveDialogUIState replayAdaptiveDialogUIState = (ReplayAdaptiveDialogUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class);
            WidgetInfo widgetInfo = widget.getWidgetInfo(C06JU.class);
            if (widgetInfo != null) {
                contentViewHeight = widgetInfo.getContentViewHeight();
            } else {
                contentViewHeight = 0;
            }
            int iLIZJ = C1621630sBy.LIZJ(replayAdaptiveDialogUIState.LJIILLIIL(Integer.valueOf(contentViewHeight)));
            InterfaceC1725306iW interfaceC1725306iWLIZ = C1739306km.LIZ();
            if (interfaceC1725306iWLIZ != null) {
                Context context = widget.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DataCenter dataCenter = widget.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                ReplayCacheDialog replayCacheDialogLIZJ = interfaceC1725306iWLIZ.LIZJ(context, dataCenter, Integer.valueOf(iLIZJ));
                if (replayCacheDialogLIZJ != null) {
                    Context context2 = widget.context;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentManager supportFragmentManager = ((FragmentActivity) context2).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    replayCacheDialogLIZJ.show(supportFragmentManager, "VSCache");
                }
            }
        }
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.replay.widget.ReplayBottomPanelManagerWidget$onCreate$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Integer> {
        public AnonymousClass3(Object obj) {
            super(0, obj, ReplayBottomPanelManagerWidget.class, "getShadowPlayerBottomHeight", "getShadowPlayerBottomHeight()I", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int contentViewHeight;
            Widget widget = (Widget) this.receiver;
            widget.getClass();
            WidgetInfo widgetInfo = widget.getWidgetInfo(C06JU.class);
            if (widgetInfo != null) {
                contentViewHeight = widgetInfo.getContentViewHeight();
            } else {
                contentViewHeight = 0;
            }
            return Integer.valueOf(contentViewHeight);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        AnonymousClass0701.LJJI().LJIIIZ(this, new AnonymousClass1(this));
        AnonymousClass0701.LJJI().LIZ(this, new AnonymousClass2(this));
        ALogger.i("VsBottomPanelManagerWidget", "onCreate");
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ReplayAdaptiveDialogUIState replayAdaptiveDialogUIState = (ReplayAdaptiveDialogUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(this);
        replayAdaptiveDialogUIState.getClass();
        replayAdaptiveDialogUIState.LIZJ = anonymousClass3;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Integer numValueOf;
        boolean z;
        HybridDialog hybridDialog;
        Dialog dialog;
        Dialog dialog2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessage-");
        if (iMessage != null) {
            numValueOf = Integer.valueOf(iMessage.getIntType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",show=");
        HybridDialog hybridDialog2 = this.a;
        if (hybridDialog2 != null && (dialog2 = hybridDialog2.getDialog()) != null && dialog2.isShowing()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.i("VsBottomPanelManagerWidget", StringBuilderCache.release(sb));
        if (iMessage != null && (hybridDialog = this.a) != null && (dialog = hybridDialog.getDialog()) != null && dialog.isShowing() && (iMessage instanceof InterfaceC1711906gM)) {
            ((InterfaceC1419010mvA) Single.just(((InterfaceC1711906gM) iMessage).getExtra()).observeOn(Schedulers.io()).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(219), 16)).map(new AFunctionS439S0100000_3(new Function1<String, JSONObject>() { // from class: com.bytedance.android.livesdk.chatroom.replay.widget.ReplayBottomPanelManagerWidget$onVsPanelMessage$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ JSONObject invoke(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", "refresh");
                    jSONObject.put("data", str);
                    return jSONObject;
                }
            }, 16)).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 389), 202));
        }
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.replay.widget.ReplayBottomPanelManagerWidget$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<Uri, Integer, DialogInterface.OnDismissListener, Unit> {
        public AnonymousClass1(Object obj) {
            super(3, obj, ReplayBottomPanelManagerWidget.class, "showVsPanel", "showVsPanel(Landroid/net/Uri;ILandroid/content/DialogInterface$OnDismissListener;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Uri uri, Integer num, DialogInterface.OnDismissListener onDismissListener) {
            invoke(uri, num.intValue(), onDismissListener);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v24, types: [T, android.net.Uri, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v42, types: [T, android.net.Uri, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v49, types: [T, android.net.Uri, java.lang.Object] */
        public final void invoke(Uri p0, int i, DialogInterface.OnDismissListener onDismissListener) {
            int contentViewHeight;
            String string;
            T tCreateH5SchemeByUrl;
            Intrinsics.checkNotNullParameter(p0, "p0");
            final ReplayBottomPanelManagerWidget replayBottomPanelManagerWidget = (ReplayBottomPanelManagerWidget) this.receiver;
            replayBottomPanelManagerWidget.getClass();
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            ReplayAdaptiveDialogUIState replayAdaptiveDialogUIState = (ReplayAdaptiveDialogUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class);
            WidgetInfo widgetInfo = replayBottomPanelManagerWidget.getWidgetInfo(C06JU.class);
            if (widgetInfo != null) {
                contentViewHeight = widgetInfo.getContentViewHeight();
            } else {
                contentViewHeight = 0;
            }
            int iLJIILLIIL = replayAdaptiveDialogUIState.LJIILLIIL(Integer.valueOf(contentViewHeight));
            String queryParameter = p0.getQueryParameter("url");
            if (queryParameter != null) {
                Uri uriLIZ = C1708006fj.LIZ(Uri.parse(queryParameter), replayBottomPanelManagerWidget.dataCenter);
                if (uriLIZ == null || (string = uriLIZ.toString()) == null) {
                    string = "";
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (i == 1) {
                    tCreateH5SchemeByUrl = AnnieHelper.createLynxSchemeByUrl(string);
                } else {
                    tCreateH5SchemeByUrl = AnnieHelper.createH5SchemeByUrl(string);
                }
                objectRef.element = tCreateH5SchemeByUrl;
                for (String str : p0.getQueryParameterNames()) {
                    ?? Build = Uri.parse(((Uri) objectRef.element).toString()).buildUpon().appendQueryParameter(str, p0.getQueryParameter(str)).build();
                    Intrinsics.checkNotNullExpressionValue(Build, "build(...)");
                    objectRef.element = Build;
                }
                ?? Build2 = Uri.parse(((Uri) objectRef.element).toString()).buildUpon().appendQueryParameter("type", "popup").appendQueryParameter("gravity", "bottom").build();
                Intrinsics.checkNotNullExpressionValue(Build2, "build(...)");
                objectRef.element = Build2;
                if (TextUtils.isEmpty(Build2.getQueryParameter("height"))) {
                    ?? Build3 = Uri.parse(((Uri) objectRef.element).toString()).buildUpon().appendQueryParameter("height", String.valueOf(iLJIILLIIL)).build();
                    Intrinsics.checkNotNullExpressionValue(Build3, "build(...)");
                    objectRef.element = Build3;
                }
                C18424073j c18424073jLIZ = C1706406fT.LIZ();
                Context context = replayBottomPanelManagerWidget.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                HybridDialog hybridDialogShowHybridDialog = c18424073jLIZ.showHybridDialog(context, (Uri) objectRef.element, new CommonLifecycle() { // from class: X.06gN
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onRelease() {
                        ReplayBottomPanelManagerWidget replayBottomPanelManagerWidget2 = replayBottomPanelManagerWidget;
                        replayBottomPanelManagerWidget2.getClass();
                        ALogger.i("VsBottomPanelManagerWidget", "unregisterMessageListener");
                        IMessageManager iMessageManager = replayBottomPanelManagerWidget2.b;
                        if (iMessageManager != null) {
                            iMessageManager.removeMessageListener(replayBottomPanelManagerWidget2);
                        }
                        replayBottomPanelManagerWidget2.a = null;
                    }
                }, null, onDismissListener);
                if (hybridDialogShowHybridDialog != null) {
                    replayBottomPanelManagerWidget.a = hybridDialogShowHybridDialog;
                    if (C1295704vQ.LIZIZ(replayBottomPanelManagerWidget.context) != null) {
                        ALogger.i("VsBottomPanelManagerWidget", "registerMessageListener");
                        IMessageManager iMessageManager = (IMessageManager) replayBottomPanelManagerWidget.dataCenter.get("data_message_manager");
                        replayBottomPanelManagerWidget.b = iMessageManager;
                        if (iMessageManager != null) {
                            iMessageManager.addMessageListener(C1712206gP.LIZ(VSMessageType.INSTANCE.getVS_PANEL_MESSAGE()), replayBottomPanelManagerWidget);
                        }
                    }
                }
            }
        }
    }
}
