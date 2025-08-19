package com.bytedance.android.livesdk.chatroom.end.vs;

import X.C0B9R;
import X.C1634230sWI;
import X.C1706406fT;
import X.C18424073j;
import X.C18481075o;
import X.C2283921ELb;
import X.InterfaceC1418980mv7;
import X.InterfaceC1766506pA;
import X.InterfaceC918970Zue;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.chatroom.end.vs.VSEndTraceHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class EndContainerWidgetForVs extends LiveRecyclableWidget implements InterfaceC1766506pA {
    public ViewGroup a;
    public final C2283921ELb b = new C2283921ELb();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43b1;
    }

    public final void onEvent(C0B9R c0b9r) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.end.vs.EndContainerWidgetForVs$onInit$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass1(Object obj) {
            super(0, obj, EndContainerWidgetForVs.class, "onLoadStart", "onLoadStart()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.receiver.getClass();
        }
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.end.vs.EndContainerWidgetForVs$onInit$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, EndContainerWidgetForVs.class, "onHybridViewPageFinished", "onHybridViewPageFinished()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ViewGroup viewGroup;
            EndContainerWidgetForVs endContainerWidgetForVs = (EndContainerWidgetForVs) this.receiver;
            if (endContainerWidgetForVs.isViewValid() && (viewGroup = endContainerWidgetForVs.a) != null) {
                viewGroup.setVisibility(0);
            }
        }
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.end.vs.EndContainerWidgetForVs$onInit$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass3(Object obj) {
            super(0, obj, EndContainerWidgetForVs.class, "error", "error()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.receiver.getClass();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C2283921ELb c2283921ELb = this.b;
        HybridCard hybridCard = c2283921ELb.LIZIZ;
        if (hybridCard != null) {
            hybridCard.release();
        }
        c2283921ELb.LIZIZ = null;
        ViewGroup viewGroup = c2283921ELb.LIZJ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    public final void Ig(final C18481075o func) {
        Intrinsics.checkNotNullParameter(func, "func");
        C2283921ELb c2283921ELb = this.b;
        c2283921ELb.getClass();
        HybridCard hybridCard = c2283921ELb.LIZIZ;
        if (hybridCard != null) {
            hybridCard.setJSBridgeListener(new InterfaceC1418980mv7() { // from class: X.06pD
                public final /* synthetic */ String a = "vsOpenLiveRoom";

                @Override // X.InterfaceC1418980mv7
                public final void onJSBridgeCreated(IJSBridgeManager manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    manager.registerMethod(this.a, func);
                }
            });
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (ViewGroup) findViewById(R.id.kwq);
        C2283921ELb c2283921ELb = this.b;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(this);
        c2283921ELb.LJ = anonymousClass2;
        c2283921ELb.LJFF = anonymousClass3;
        c2283921ELb.LIZLLL = anonymousClass1;
        c2283921ELb.LJI = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        final String str;
        ViewGroup viewGroup;
        Object obj = null;
        if (objArr != null) {
            obj = objArr[0];
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        if (objArr != null && objArr.length > 1) {
            this.b.LIZ = (IRoom) objArr[1];
        }
        if (str.length() > 0 && (viewGroup = this.a) != null) {
            final C2283921ELb c2283921ELb = this.b;
            c2283921ELb.getClass();
            if (c2283921ELb.LIZIZ != null && !Intrinsics.areEqual(str, str)) {
                c2283921ELb.LIZ(str);
            } else {
                Uri uri = Uri.parse(str);
                Context context = viewGroup.getContext();
                if (context != null) {
                    C18424073j c18424073jLIZ = C1706406fT.LIZ();
                    Intrinsics.checkNotNull(uri);
                    HybridCard hybridCard = c18424073jLIZ.getHybridCard(context, uri, new CommonLifecycle() { // from class: X.1ELa
                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onLoadSuccess(View view) {
                            IHybridComponent.HybridType hybridType;
                            String str2;
                            super.onLoadSuccess(view);
                            if (view != null) {
                                C2283921ELb c2283921ELb2 = c2283921ELb;
                                HybridCard hybridCard2 = c2283921ELb2.LIZIZ;
                                if (hybridCard2 != null) {
                                    hybridType = hybridCard2.hybridType();
                                } else {
                                    hybridType = null;
                                }
                                if (hybridType == IHybridComponent.HybridType.LYNX) {
                                    str2 = "lynx";
                                } else {
                                    str2 = "webView";
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str2);
                                sb.append("-onRuntimeReady");
                                ALogger.i("HybridManagerForVsEnd", StringBuilderCache.release(sb));
                                Function0<Unit> function0 = c2283921ELb2.LJ;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            }
                        }

                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final boolean onFallback(int i, String errorMessage) {
                            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                            C2283921ELb c2283921ELb2 = c2283921ELb;
                            c2283921ELb2.LIZIZ = null;
                            ALogger.i("HybridManagerForVsEnd", "lynx-onFallback");
                            Function0<Unit> function0 = c2283921ELb2.LJI;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(i);
                            sb.append(' ');
                            sb.append(errorMessage);
                            C929630aBq.LIZ(3, StringBuilderCache.release(sb));
                            return super.onFallback(i, errorMessage);
                        }

                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onContainerError(View view, int i, String errorMessage) {
                            long id;
                            String anchorId;
                            IHybridComponent.HybridType hybridType;
                            String str2;
                            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(i);
                            sb.append(' ');
                            sb.append(errorMessage);
                            C929630aBq.LIZ(2, StringBuilderCache.release(sb));
                            super.onContainerError(view, i, errorMessage);
                            if (view != null) {
                                C2283921ELb c2283921ELb2 = c2283921ELb;
                                HybridCard hybridCard2 = c2283921ELb2.LIZIZ;
                                if (hybridCard2 != null) {
                                    hybridType = hybridCard2.hybridType();
                                } else {
                                    hybridType = null;
                                }
                                if (hybridType == IHybridComponent.HybridType.LYNX) {
                                    str2 = "lynx";
                                } else {
                                    str2 = "webView";
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str2);
                                sb2.append("-onReceiveError");
                                ALogger.i("HybridManagerForVsEnd", StringBuilderCache.release(sb2));
                                Function0<Unit> function0 = c2283921ELb2.LJFF;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            }
                            VSEndTraceHelper.EventType eventType = VSEndTraceHelper.EventType.CREATE_CONTAINER_ERROR;
                            IRoom iRoom = c2283921ELb.LIZ;
                            if (iRoom != null) {
                                id = iRoom.getId();
                            } else {
                                id = 0;
                            }
                            IRoom iRoom2 = c2283921ELb.LIZ;
                            if (iRoom2 == null || (anchorId = iRoom2.getAnchorId()) == null) {
                                anchorId = "";
                            }
                            VSEndTraceHelper.LIZ(eventType, errorMessage, id, anchorId, C1696306dq.LIZ().getCurrentUserId());
                        }

                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onLoadFail(View view, String str2, String str3) {
                            String str4;
                            long id;
                            String anchorId;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append(' ');
                            sb.append(str3);
                            C929630aBq.LIZ(3, StringBuilderCache.release(sb));
                            VSEndTraceHelper.EventType eventType = VSEndTraceHelper.EventType.LOAD_URL_ERROR;
                            if (str3 == null) {
                                str4 = "";
                            } else {
                                str4 = str3;
                            }
                            IRoom iRoom = c2283921ELb.LIZ;
                            if (iRoom != null) {
                                id = iRoom.getId();
                            } else {
                                id = 0;
                            }
                            IRoom iRoom2 = c2283921ELb.LIZ;
                            if (iRoom2 == null || (anchorId = iRoom2.getAnchorId()) == null) {
                                anchorId = "";
                            }
                            VSEndTraceHelper.LIZ(eventType, str4, id, anchorId, C1696306dq.LIZ().getCurrentUserId());
                            super.onLoadFail(view, str2, str3);
                        }
                    });
                    if (hybridCard != 0) {
                        c2283921ELb.LIZIZ = hybridCard;
                        if (hybridCard instanceof WebView) {
                            ((WebView) hybridCard).setBackgroundColor(0);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard, new FrameLayout.LayoutParams(-1, -1));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                        viewGroup.addView(hybridCard, 0);
                        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.1ELc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c2283921ELb.LIZ(str);
                            }
                        });
                        c2283921ELb.LIZJ = viewGroup;
                    }
                }
            }
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C0B9R.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 108), 47));
    }

    @Override // X.InterfaceC1766506pA
    public final void updateScreenMetrics(int i, int i2) {
        C2283921ELb c2283921ELb = this.b;
        c2283921ELb.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateScreenMetrics widthPixels:");
        sb.append(i);
        sb.append("; heightPixels:");
        sb.append(i2);
        ALogger.i("HybridManagerForVsEnd", StringBuilderCache.release(sb));
        HybridCard hybridCard = c2283921ELb.LIZIZ;
        if (hybridCard != null) {
            hybridCard.updateScreenMetrics(i, i2);
        }
    }
}
