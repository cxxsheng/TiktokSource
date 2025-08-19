package X;

import com.bytedance.android.live.profit.miniplay.SupportLiveMode;
import com.bytedance.android.live.profit.miniplay.SupportLiveScene;

/* renamed from: X.0oek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485710oek {
    public static final int LIZ(int i, int i2) {
        if (i == SupportLiveMode.VIDEO.getValue()) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 4) {
                            if (i2 != 12) {
                                if (i2 != 7) {
                                    if (i2 != 8) {
                                        if (i2 != 16) {
                                            if (i2 != 17) {
                                                return SupportLiveScene.VIDEO_SINGLE_BROADCAST.getValue();
                                            }
                                            return SupportLiveScene.VIDEO_MEDIA_MULTI_ANCHOR.getValue();
                                        }
                                        return SupportLiveScene.VIDEO_LINK_ROOM.getValue();
                                    }
                                    return SupportLiveScene.VIDEO_CHAT_ROOM.getValue();
                                }
                                return SupportLiveScene.VIDEO_MULTI_ANCHOR_LINK.getValue();
                            }
                            return SupportLiveScene.VIDEO_EQUAL_CHAT_ROOM.getValue();
                        }
                        return SupportLiveScene.VIDEO_AUDIENCE_LINK.getValue();
                    }
                    return SupportLiveScene.VIDEO_DOUBLE_PLAYERS_PK.getValue();
                }
                return SupportLiveScene.VIDEO_DOUBLE_PLAYERS_PK.getValue();
            }
            return SupportLiveScene.VIDEO_SINGLE_BROADCAST.getValue();
        }
        if (i == SupportLiveMode.OBS.getValue()) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                if (i2 != 7) {
                                    if (i2 != 8) {
                                        if (i2 != 9) {
                                            if (i2 != 12) {
                                                if (i2 != 16) {
                                                    if (i2 != 17) {
                                                        return SupportLiveScene.OBS_BROADCAST.getValue();
                                                    }
                                                    return SupportLiveScene.OBS_MEDIA_MULTI_ANCHOR.getValue();
                                                }
                                                return SupportLiveScene.OBS_LINK_ROOM.getValue();
                                            }
                                            return SupportLiveScene.OBS_EQUAL_CHAT_ROOM.getValue();
                                        }
                                        return SupportLiveScene.OBS_KTV_ROOM.getValue();
                                    }
                                    return SupportLiveScene.OBS_AUDIO_CHAT_ROOM.getValue();
                                }
                                return SupportLiveScene.OBS_MULTI_ANCHOR_LINK.getValue();
                            }
                            return SupportLiveScene.OBS_VIDEO_CHAT_ROOM.getValue();
                        }
                        return SupportLiveScene.OBS_AUDIENCE_LINK.getValue();
                    }
                    return SupportLiveScene.OBS_DOUBLE_PLAYERS_PK.getValue();
                }
                return SupportLiveScene.OBS_DOUBLE_PLAYERS_PK.getValue();
            }
            return SupportLiveScene.OBS_BROADCAST.getValue();
        }
        if (i == SupportLiveMode.AUDIO.getValue()) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 5) {
                            if (i2 != 9) {
                                if (i2 != 16) {
                                    return SupportLiveScene.AUDIO_SINGLE_BROADCAST.getValue();
                                }
                                return SupportLiveScene.AUDIO_LINK_ROOM.getValue();
                            }
                            return SupportLiveScene.AUDIO_KTV_ROOM.getValue();
                        }
                        return SupportLiveScene.AUDIO_CHAT_ROOM.getValue();
                    }
                    return SupportLiveScene.AUDIO_DOUBLE_PLAYERS_PK.getValue();
                }
                return SupportLiveScene.AUDIO_DOUBLE_PLAYERS_PK.getValue();
            }
            return SupportLiveScene.AUDIO_SINGLE_BROADCAST.getValue();
        }
        if (i == SupportLiveMode.SCREEN_RECORD.getValue()) {
            if (i2 != 0) {
                if (i2 != 1 && i2 != 2 && i2 != 4 && i2 != 5 && i2 != 7 && i2 != 8 && i2 != 9) {
                    if (i2 != 14) {
                        return SupportLiveScene.SCREEN_RECORD.getValue();
                    }
                    return SupportLiveScene.SCREEN_RECORD_LINK.getValue();
                }
                return SupportLiveScene.UNKNOWN_SCENE.getValue();
            }
            return SupportLiveScene.SCREEN_RECORD.getValue();
        }
        if (i == SupportLiveMode.MEDIA.getValue()) {
            if (i2 != 0) {
                if (i2 != 1 && i2 != 2 && i2 != 4 && i2 != 5 && i2 != 7 && i2 != 8 && i2 != 9) {
                    if (i2 != 17) {
                        return SupportLiveScene.MEDIA_BROADCAST.getValue();
                    }
                    return SupportLiveScene.MEDIA_MULTI_ANCHOR.getValue();
                }
                return SupportLiveScene.UNKNOWN_SCENE.getValue();
            }
            return SupportLiveScene.MEDIA_BROADCAST.getValue();
        }
        return SupportLiveScene.UNKNOWN_SCENE.getValue();
    }
}
