package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312780C7t {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown(");
                    sb.append(i);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }
                return "emoji_category_quick_thanks_gift";
            }
            return "emoji_category_avatar";
        }
        return "emoji_category_emoji";
    }

    public static String LIZIZ(int i) {
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown(");
                sb.append(i);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
            return "emoji_type_interact";
        }
        return "emoji_type_self";
    }

    public static String LIZJ(int i) {
        if (i != 0) {
            if (i != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown(");
                sb.append(i);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
            return "shake";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    public static String LJ(int i) {
        if (i != 4) {
            if (i != 5) {
                if (i != 8) {
                    if (i != 9) {
                        if (i != 12) {
                            if (i != 16) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("unknown(");
                                sb.append(i);
                                sb.append(')');
                                return StringBuilderCache.release(sb);
                            }
                            return "link_room";
                        }
                        return "video_equal_room";
                    }
                    return "audio_ktv";
                }
                return "video_chat_room";
            }
            return "audio_chat_room";
        }
        return "audience_link";
    }

    public static String LJI(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown(");
                    sb.append(i);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }
                return "digit_avatar";
            }
            return "audio";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static String LJII(int i) {
        if (i == LinkmicPositionItem.LinkmicPositionStatus.NORMAL.ordinal()) {
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        if (i == LinkmicPositionItem.LinkmicPositionStatus.LOCKED.ordinal()) {
            return "locked";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown(");
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static String LJIIIIZZ(int i) {
        if (i == ReplyType.Agree.ordinal()) {
            return "agree";
        }
        if (i == ReplyType.Reject.ordinal()) {
            return "reject";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown(");
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(LinkApplyType applyType) {
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        switch (C0C89.LIZ[applyType.ordinal()]) {
            case 1:
                return LiveAudienceAvatarConfig.DEFAULT;
            case 2:
                return "song";
            case 3:
                return "match";
            case 4:
                return "city";
            case 5:
                return "city_song";
            case 6:
                return "strong_reach";
            case 7:
                return "prepare_apply";
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown(");
                sb.append(applyType.getValue());
                sb.append(')');
                return StringBuilderCache.release(sb);
        }
    }

    public static String LJFF(int i) {
        if (i != 9) {
            if (i != 51) {
                if (i != 61) {
                    if (i != 21) {
                        if (i != 22) {
                            switch (i) {
                                case 0:
                                    return "none";
                                case 1:
                                    return "video_anchor_1v6";
                                case 2:
                                    return "video_dynamic_equal";
                                case 3:
                                    return "video_equal_left_1v8";
                                case 4:
                                    return "video_equal_top_1v8";
                                case 5:
                                    return "video_equal_3x3";
                                case 6:
                                    return "video_guest_1v6";
                                case 7:
                                    return "video_dynamic_anchor_1v6";
                                default:
                                    switch (i) {
                                        case 24:
                                            return "audio_dynamic_island";
                                        case MotionEventCompat.AXIS_TILT /* 25 */:
                                            return "audio_dynamic_1v6";
                                        case 26:
                                            return "audio_top_2v4v4";
                                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                            return "audio_top_1v8_new";
                                        default:
                                            switch (i) {
                                                case 56:
                                                    return "video_1x6";
                                                case 57:
                                                    return "video_6x1";
                                                case 58:
                                                    return "video_1x1";
                                                default:
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("unknown(");
                                                    sb.append(i);
                                                    sb.append(')');
                                                    return StringBuilderCache.release(sb);
                                            }
                                    }
                            }
                        }
                        return "audio_equal_3x3";
                    }
                    return "audio_top_1v8";
                }
                return "real_time_chorus";
            }
            return "video_6x6";
        }
        return "ktv_singe_challenge";
    }
}
