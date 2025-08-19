package com.bytedance.android.ec.adapter.api.controller;

import android.content.Context;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomMessageHandler;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import com.bytedance.android.ec.adapter.api.handler.IECVideoEventHub;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public interface IECLiveRoomController {

    public static final class DefaultImpls {
        public static void onActivityCreated(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onCreate(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onDestroy(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onDestroyView(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onEnterRoomPrepared(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onExitRoom(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onFirstFrame(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onLiveFinished(IECLiveRoomController iECLiveRoomController, Context context, ECRoomState eCRoomState) {
        }

        public static void onP0WidgetLoadFinished(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onPause(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onResume(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onRoomEventHubAttached(IECLiveRoomController iECLiveRoomController, IECRoomEventHub eventHub) {
            Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        }

        public static void onRoomStatusChanged(IECLiveRoomController iECLiveRoomController, ECRoomState state) {
            Intrinsics.checkNotNullParameter(state, "state");
        }

        public static void onSpecificBehaviorLoad(IECLiveRoomController iECLiveRoomController, String behaviorClassName, boolean z, boolean z2, String extraData) {
            Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
            Intrinsics.checkNotNullParameter(extraData, "extraData");
        }

        public static void onSpecificBehaviorUnload(IECLiveRoomController iECLiveRoomController, String behaviorClassName, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        }

        public static void onSpecificViewAttached(IECLiveRoomController iECLiveRoomController, String viewClassName) {
            Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
        }

        public static void onSpecificWidgetLoadFinished(IECLiveRoomController iECLiveRoomController, String widgetClassName) {
            Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        }

        public static void onStart(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onStop(IECLiveRoomController iECLiveRoomController) {
        }

        public static void onVideoEventHubAttached(IECLiveRoomController iECLiveRoomController, IECVideoEventHub eventHub) {
            Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        }

        public static void onWidgetLoadFinished(IECLiveRoomController iECLiveRoomController) {
        }
    }

    String businessType();

    void onActivityCreated();

    void onContextAttached(Context context);

    void onCreate();

    void onDestroy();

    void onDestroyView();

    void onEnterRoomPrepared();

    void onExitRoom();

    void onFirstFrame();

    void onFunctionHandlerAttached(IECLiveRoomFunctionHandler iECLiveRoomFunctionHandler);

    void onLiveFinished(Context context, ECRoomState eCRoomState);

    void onMessageHandlerAttached(IECLiveRoomMessageHandler iECLiveRoomMessageHandler);

    void onP0WidgetLoadFinished();

    void onPause();

    void onResume();

    void onRoomEventHubAttached(IECRoomEventHub iECRoomEventHub);

    void onRoomStatusChanged(ECRoomState eCRoomState);

    void onSpecificBehaviorLoad(String str, boolean z, boolean z2, String str2);

    void onSpecificBehaviorUnload(String str, boolean z, boolean z2);

    void onSpecificViewAttached(String str);

    void onSpecificWidgetLoadFinished(String str);

    void onStart();

    void onStop();

    void onVideoEventHubAttached(IECVideoEventHub iECVideoEventHub);

    void onViewHandlerAttached(IECLiveRoomViewHandler iECLiveRoomViewHandler);

    void onWidgetLoadFinished();
}
