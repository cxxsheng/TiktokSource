package com.bytedance.android.livehostapi.business.castscreen.interfaces;

import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public interface ILiveCastSourceUIPlayerListener {

    /* renamed from: com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener$-CC, reason: invalid class name */
    /* loaded from: classes34.dex */
    public final /* synthetic */ class CC {
        public static void $default$onComplete(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener) {
        }

        public static void $default$onLoading(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener) {
        }

        public static void $default$onPaused(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener) {
        }

        public static void $default$onPlay(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener) {
        }

        public static void $default$onPositionUpdate(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener, long j, long j2) {
        }

        public static void $default$onResolutionChanged(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener, LiveCastResolutionInfo liveCastResolutionInfo) {
        }

        public static void $default$onStopPlay(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener) {
        }

        public static void $default$onSwitchDecodeTypeResult(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener, int i) {
        }

        public static void $default$onVideoSwitched(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener, String videoId, String resolution, boolean z, int i) {
            Intrinsics.checkNotNullParameter(videoId, "videoId");
            Intrinsics.checkNotNullParameter(resolution, "resolution");
        }
    }

    void onComplete();

    void onLoading();

    void onPaused();

    void onPlay();

    void onPlayError(int i, int i2, String str);

    void onPlayerDeviceChanged(ILiveCastSourceUIDevice iLiveCastSourceUIDevice);

    void onPositionUpdate(long j, long j2);

    void onResolutionChanged(LiveCastResolutionInfo liveCastResolutionInfo);

    void onStopPlay();

    void onSwitchDecodeTypeResult(int i);

    void onVideoSwitched(String str, String str2, boolean z, int i);

    public static final class DefaultImpls {
        public static void onResolutionChanged(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener, LiveCastResolutionInfo liveCastResolutionInfo) {
            iLiveCastSourceUIPlayerListener.onResolutionChanged(liveCastResolutionInfo);
        }

        public static void onSwitchDecodeTypeResult(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener, int i) {
            iLiveCastSourceUIPlayerListener.onSwitchDecodeTypeResult(i);
        }

        public static void onPlayerDeviceChanged(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener, ILiveCastSourceUIDevice changedDevice) {
            Intrinsics.checkNotNullParameter(changedDevice, "changedDevice");
            iLiveCastSourceUIPlayerListener.onPlayerDeviceChanged(changedDevice);
        }

        public static void onVideoSwitched(ILiveCastSourceUIPlayerListener iLiveCastSourceUIPlayerListener, String videoId, String resolution, boolean z, int i) {
            Intrinsics.checkNotNullParameter(videoId, "videoId");
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            iLiveCastSourceUIPlayerListener.onVideoSwitched(videoId, resolution, z, i);
        }
    }
}
