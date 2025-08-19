package X;

import Y.ACallableS121S0200000_26;
import Y.AContinuationS685S0100000_40;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.miniapp_api.model.SideBarCaptionComponentInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.SideBarCaptionResponse;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0XYW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XYW extends BaseSideBarEntranceComponent {
    public boolean f;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIZILJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIJ() {
        if (this.f) {
            this.f = false;
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "MiniAppSideBarEntryComponent_onComponentShow");
            transmitHandler.postDelayed(new Runnable() { // from class: X.12qS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    C19922712qU c19922712qU = C19922612qT.LIZ;
                    C19922712qU c19922712qU2 = (C19922712qU) settingsManager.getValueSafely("bdp_block_caption_request", C19922712qU.class, c19922712qU);
                    if (c19922712qU2 == null) {
                        c19922712qU2 = c19922712qU;
                    }
                    if (!c19922712qU2.LIZIZ()) {
                        C19922712qU c19922712qU3 = (C19922712qU) SettingsManager.getInstance().getValueSafely("bdp_block_caption_request", C19922712qU.class, c19922712qU);
                        if (c19922712qU3 != null) {
                            c19922712qU = c19922712qU3;
                        }
                        Task<Void> taskDelay = Task.delay(Math.max(c19922712qU.LIZ() - 2000, 0));
                        Intrinsics.checkNotNullExpressionValue(taskDelay, "delay(...)");
                        Task<TContinuationResult> taskContinueWith = taskDelay.continueWith(new AContinuationS685S0100000_40(this.a, 20), Task.BACKGROUND_EXECUTOR);
                        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
                        taskContinueWith.continueWith((Continuation<TContinuationResult, TContinuationResult>) new Continuation() { // from class: X.137e
                            @Override // bolts.Continuation
                            public final Object then(Task task) {
                                final SideBarCaptionResponse sideBarCaptionResponse;
                                if (task != null && (sideBarCaptionResponse = (SideBarCaptionResponse) task.getResult()) != null) {
                                    SideBarCaptionComponentInfo component = sideBarCaptionResponse.getComponent();
                                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                    if (sideBarCaptionResponse.status_code == 0 && component != null && StringExtKt.isNotNullOrEmpty(component.getComponentId())) {
                                        String title = component.getTitle();
                                        if (title == null) {
                                            title = "";
                                        }
                                        C0XUZ c0xuz = new C0XUZ("recently_apps", title, null, component.getIconLight(), component.getIconDark(), false, component.getSchema(), false, "micro_app", null, 512);
                                        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
                                        String componentId = component.getComponentId();
                                        if (componentId == null) {
                                            componentId = "";
                                        }
                                        homeSideBarServiceProxy.tryShowEntranceCaption(componentId, c0xuz, new C0XUX() { // from class: X.0htq
                                            @Override // X.C0XUX
                                            public final void onClickClose() {
                                            }

                                            @Override // X.C0XUX
                                            public final void LIZ() {
                                                ALog.i("MiniAppSideBarEntryComponent", "onShowSuccess");
                                            }

                                            @Override // X.C0XUX
                                            public final void LIZJ(String str) {
                                                ALog.i("MiniAppSideBarEntryComponent", "onClickCaption :");
                                                booleanRef.element = true;
                                            }

                                            @Override // X.C0XUX
                                            public final void LIZIZ(CaptionDismissReason reason, String str) {
                                                Intrinsics.checkNotNullParameter(reason, "reason");
                                                ALog.i("MiniAppSideBarEntryComponent", "onDismiss :");
                                                Task.callInBackground(new ACallableS121S0200000_26(booleanRef, sideBarCaptionResponse, 17)).continueWith((Continuation) new Continuation() { // from class: X.0HEz
                                                    @Override // bolts.Continuation
                                                    public final /* bridge */ /* synthetic */ Object then(Task task2) {
                                                        return null;
                                                    }
                                                }, Task.UI_THREAD_EXECUTOR);
                                            }

                                            @Override // X.C0XUX
                                            public final void LIZLLL(CaptionShowFailedReason reason, String str) {
                                                Intrinsics.checkNotNullParameter(reason, "reason");
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("onShowFailed :");
                                                sb.append(str);
                                                sb.append("  ");
                                                sb.append(reason.getCode());
                                                ALog.i("MiniAppSideBarEntryComponent", StringBuilderCache.release(sb));
                                            }
                                        });
                                        return null;
                                    }
                                    return null;
                                }
                                return null;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                    }
                }
            }, 2000L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XYW(C849520XEd context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = true;
    }
}
