package com.bytedance.android.gamecp.base.core.service.depend;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public interface IGameCloudGameStatusListener {

    public static final class DefaultImpls {
        public static void onGameClose(IGameCloudGameStatusListener iGameCloudGameStatusListener, CloudGameCloseReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
        }

        public static void onGameHide(IGameCloudGameStatusListener iGameCloudGameStatusListener) {
        }

        public static void onGameOpenFail(IGameCloudGameStatusListener iGameCloudGameStatusListener, CloudGameCloseReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
        }

        public static void onGameOpenSuc(IGameCloudGameStatusListener iGameCloudGameStatusListener) {
        }

        public static void onGameShow(IGameCloudGameStatusListener iGameCloudGameStatusListener) {
        }
    }

    void LIZ();

    void onGameClose(CloudGameCloseReason cloudGameCloseReason);

    void onGameHide();

    void onGameOpenFail(CloudGameCloseReason cloudGameCloseReason);

    void onGameOpenSuc();

    void onGameShow();
}
