package com.bytedance.android.livelinksdk.livertc;

/* loaded from: classes8.dex */
public final class RTCChannelState {
    public ChannelState LIZ = ChannelState.CHANNEL_STATE_NONE;

    public enum ChannelState {
        CHANNEL_STATE_NONE,
        CHANNEL_STATE_JOIN_CHANNEL,
        CHANNEL_STATE_JOIN_CHANNEL_SUCCESS,
        CHANNEL_STATE_LEAVE_CHANNEL,
        CHANNEL_STATE_LEAVE_CHANNEL_SUCCESS
    }
}
