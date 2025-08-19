package com.bytedance.android.ec.adapter.impl.converter;

import X.AbstractC2271081Do7;
import X.C2271141DoD;
import X.InterfaceC1447630nfK;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController;
import com.bytedance.android.ec.adapter.api.controller.IECLiveRoomControllerProvider;
import com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController;
import com.bytedance.android.ec.adapter.api.handler.IECExternalMessageListener;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomMessageHandler;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.adapter.impl.adapters.reverse.LiveRoomFunctionHandlerAdapter;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LiveRoomControllerProviderImpl implements ILiveMergeRoomControllerProvider {
    public final IECLiveRoomControllerProvider source;

    public final IECLiveRoomControllerProvider getSource() {
        return this.source;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public String businessType() {
        return this.source.businessType();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public InterfaceC1447630nfK getStartLivePreviewController() {
        IECStartLivePreviewController startLivePreviewController = this.source.getStartLivePreviewController();
        Intrinsics.checkNotNullParameter(startLivePreviewController, "<this>");
        return C2271141DoD.LIZIZ.LIZ(startLivePreviewController);
    }

    public LiveRoomControllerProviderImpl(IECLiveRoomControllerProvider source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public void substituteClearLiveRoomController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        substituteClearLiveRoomController(roomId, uniqueKey, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public ILiveRoomController getController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        return getController(roomId, uniqueKey, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public void substituteClearLiveRoomController(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource sourcePage) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        this.source.substituteClearLiveRoomController(roomId, uniqueKey);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public ILiveRoomController getController(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource sourcePage) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        IECLiveRoomController controller = this.source.getController(roomId, uniqueKey, sourcePage.name());
        Intrinsics.checkNotNullParameter(controller, "<this>");
        return new AbstractC2271081Do7<IECLiveRoomController, ILiveRoomController>() { // from class: X.1DoM
            @Override // X.AbstractC2271081Do7
            public final ILiveRoomController LIZJ(IECLiveRoomController iECLiveRoomController) {
                final IECLiveRoomController source = iECLiveRoomController;
                Intrinsics.checkNotNullParameter(source, "source");
                return new ILiveMergeRoomController(source) { // from class: X.1Gia
                    public final IECLiveRoomController a;

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onP0WidgetLoadFinished() {
                        ILiveMergeRoomController.DefaultImpls.onP0WidgetLoadFinished(this);
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final String businessType() {
                        return this.a.businessType();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
                    public final void onPause() {
                        this.a.onPause();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
                    public final void onResume() {
                        this.a.onResume();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onActivityCreated() {
                        ILiveMergeRoomController.DefaultImpls.onActivityCreated(this);
                        this.a.onActivityCreated();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onCreate() {
                        ILiveMergeRoomController.DefaultImpls.onCreate(this);
                        this.a.onCreate();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onDestroy() {
                        ILiveMergeRoomController.DefaultImpls.onDestroy(this);
                        this.a.onDestroy();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onDestroyView() {
                        ILiveMergeRoomController.DefaultImpls.onDestroyView(this);
                        this.a.onDestroyView();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onEnterRoomPrepared() {
                        ILiveMergeRoomController.DefaultImpls.onEnterRoomPrepared(this);
                        this.a.onEnterRoomPrepared();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onExitRoom() {
                        ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
                        this.a.onExitRoom();
                        C2271111DoA.LIZ();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onStart() {
                        ILiveMergeRoomController.DefaultImpls.onStart(this);
                        this.a.onStart();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onStop() {
                        ILiveMergeRoomController.DefaultImpls.onStop(this);
                        this.a.onStop();
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onWidgetLoadFinished() {
                        ILiveMergeRoomController.DefaultImpls.onWidgetLoadFinished(this);
                        this.a.onWidgetLoadFinished();
                    }

                    {
                        Intrinsics.checkNotNullParameter(source, "realController");
                        this.a = source;
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onSpecificViewAttached(String viewClassName) {
                        Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
                        ILiveMergeRoomController.DefaultImpls.onSpecificViewAttached(this, viewClassName);
                        this.a.onSpecificViewAttached(viewClassName);
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onSpecificWidgetLoadFinished(String widgetClassName) {
                        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
                        ILiveMergeRoomController.DefaultImpls.onSpecificWidgetLoadFinished(this, widgetClassName);
                        this.a.onSpecificWidgetLoadFinished(widgetClassName);
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void LIZ(IRoomEventHub eventHub) {
                        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
                        ILiveMergeRoomController.DefaultImpls.onRoomEventHubAttached(this, eventHub);
                        this.a.onRoomEventHubAttached(C0ZVX.LIZIZ.LIZ(eventHub));
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void LIZIZ(InterfaceC2344361Gj1 handler) {
                        Intrinsics.checkNotNullParameter(handler, "handler");
                        this.a.onViewHandlerAttached(C2344061GiX.LIZIZ.LIZ(handler));
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void LIZJ(InterfaceC19703311wC messageHandler) {
                        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
                        this.a.onMessageHandlerAttached(new AbstractC2271081Do7<InterfaceC19703311wC, IECLiveRoomMessageHandler>() { // from class: X.1GiW
                            @Override // X.AbstractC2271081Do7
                            public final IECLiveRoomMessageHandler LIZJ(InterfaceC19703311wC interfaceC19703311wC) {
                                InterfaceC19703311wC source2 = interfaceC19703311wC;
                                Intrinsics.checkNotNullParameter(source2, "source");
                                return new IECLiveRoomMessageHandler(source2) { // from class: X.1GiV
                                    public final InterfaceC19703311wC LIZ;

                                    {
                                        Intrinsics.checkNotNullParameter(source2, "realHandler");
                                        this.LIZ = source2;
                                    }

                                    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomMessageHandler
                                    public final void removeListener(IECExternalMessageListener listener) {
                                        Intrinsics.checkNotNullParameter(listener, "listener");
                                        this.LIZ.LIZIZ(C2271191DoI.LIZIZ.LIZIZ(listener));
                                    }

                                    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomMessageHandler
                                    public final void addListener(int i, IECExternalMessageListener listener) {
                                        Intrinsics.checkNotNullParameter(listener, "listener");
                                        this.LIZ.LIZ(i, C2271191DoI.LIZIZ.LIZ(listener));
                                    }
                                };
                            }
                        }.LIZ(messageHandler));
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void LIZLLL(IBaseLiveRoomFunctionHandler functionHandler) {
                        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
                        this.a.onFunctionHandlerAttached(new AbstractC2271081Do7<IBaseLiveRoomFunctionHandler, IECLiveRoomFunctionHandler>() { // from class: X.1GiY
                            @Override // X.AbstractC2271081Do7
                            public final IECLiveRoomFunctionHandler LIZJ(IBaseLiveRoomFunctionHandler iBaseLiveRoomFunctionHandler) {
                                IBaseLiveRoomFunctionHandler source2 = iBaseLiveRoomFunctionHandler;
                                Intrinsics.checkNotNullParameter(source2, "source");
                                return new LiveRoomFunctionHandlerAdapter(source2);
                            }
                        }.LIZ(functionHandler));
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void LJFF(IRoomState state) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        IECLiveRoomController iECLiveRoomController2 = this.a;
                        ECRoomState eCRoomStateLIZ = C2344131Gie.LIZ(state);
                        if (eCRoomStateLIZ == null) {
                            return;
                        }
                        iECLiveRoomController2.onRoomStatusChanged(eCRoomStateLIZ);
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onContextAttached(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a.onContextAttached(context);
                        if (C2269151Dl0.LIZ == null && (context.getApplicationContext() instanceof Application)) {
                            C2269151Dl0.LIZ = Integer.valueOf(context.hashCode());
                            Context applicationContext = context.getApplicationContext();
                            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                            ((Application) applicationContext).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.1Dkz
                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityCreated(Activity activity, Bundle bundle) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityPaused(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityResumed(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    Intrinsics.checkNotNullParameter(outState, "outState");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityStarted(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityStopped(Activity activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityDestroyed(Activity activity) {
                                    Application application;
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    int iHashCode = activity.hashCode();
                                    Integer num = C2269151Dl0.LIZ;
                                    if (num != null && iHashCode == num.intValue()) {
                                        C2269151Dl0.LIZ = null;
                                        C2271111DoA.LIZ();
                                        Context applicationContext2 = activity.getApplicationContext();
                                        if ((applicationContext2 instanceof Application) && (application = (Application) applicationContext2) != null) {
                                            application.unregisterActivityLifecycleCallbacks(this);
                                        }
                                    }
                                }
                            });
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void LJII(Context context, IRoomState iRoomState) {
                        this.a.onLiveFinished(context, C2344131Gie.LIZ(iRoomState));
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void LJ(String behaviorClassName, boolean z, boolean z2) {
                        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
                        this.a.onSpecificBehaviorLoad(behaviorClassName, z, z2, "");
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) {
                        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
                        this.a.onSpecificBehaviorUnload(behaviorClassName, z, z2);
                    }

                    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                    public final void onSpecificBehaviorLoad(String behaviorClassName, boolean z, boolean z2, String extraData) {
                        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
                        Intrinsics.checkNotNullParameter(extraData, "extraData");
                        this.a.onSpecificBehaviorLoad(behaviorClassName, z, z2, extraData);
                    }
                };
            }
        }.LIZ(controller);
    }
}
