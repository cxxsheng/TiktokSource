package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;

/* renamed from: X.11HF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11HF {
    public static final String LIZ(int i) {
        String str;
        if (i != 1001) {
            switch (i) {
                case 0:
                    str = "RESERVED";
                    break;
                case 1:
                    str = "NameSampleConfig";
                    break;
                case 2:
                    str = "TopKFriends";
                    break;
                case 3:
                    str = "InnerPush";
                    break;
                case 4:
                    str = "Ws";
                    break;
                case 5:
                    str = "IMCoreInit";
                    break;
                case 6:
                    str = "IMVideoStoryCache";
                    break;
                case 7:
                    str = "UserActiveStatus";
                    break;
                case 8:
                    str = "GroupActivityInit";
                    break;
                case 9:
                    str = "OnlineListMonitor";
                    break;
                case 10:
                    str = "InnerPushMob";
                    break;
                case 11:
                    str = "EmojiPreload";
                    break;
                case 12:
                    str = "FrescoCacheCheck";
                    break;
                case 13:
                    str = "AudioMsgDownloadCacheCleaner";
                    break;
                case 14:
                    str = "VideoCacheClean";
                    break;
                case 15:
                    str = "SessionCacheClean";
                    break;
                case 16:
                    str = "MessageConfig";
                    break;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    str = "GroupChatConfigRequest";
                    break;
                case 18:
                    str = "InitWidget";
                    break;
                case 19:
                    str = "InitStreakPetWidget";
                    break;
                case 20:
                    str = "PetAIInit";
                    break;
                case 21:
                    str = "EnterpriseModeInit";
                    break;
                case MotionEventCompat.AXIS_GAS /* 22 */:
                    str = "ServiceContainerModeInit";
                    break;
                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                    str = "IMConfigFetchDelay";
                    break;
                case 24:
                    str = "RecResponseData";
                    break;
                case MotionEventCompat.AXIS_TILT /* 25 */:
                    str = "ImCommunicationMiscColdLaunch";
                    break;
                case 26:
                    str = "InitExceptionMonitor";
                    break;
                case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                    str = "InnerPushNativePull";
                    break;
                case 28:
                    str = "SceneLightActionUserHandle";
                    break;
                case 29:
                    str = "ShareVideoTaskClean";
                    break;
                case 30:
                    str = "HLG";
                    break;
                default:
                    switch (i) {
                        case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                            str = "HiddenMsgHandler";
                            break;
                        case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                            str = "IMTestConversation";
                            break;
                        case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                            str = "RelationBusiness";
                            break;
                        case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                            str = "FloatingBarTemplate";
                            break;
                        case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                            str = "DelayFetchRelation";
                            break;
                        case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                            str = "PushRefreshInit";
                            break;
                        case 40:
                            str = "FamiliarListFetch";
                            break;
                        case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                            str = "PreAsyncConversation";
                            break;
                        case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                            str = "CountUnreadCount";
                            break;
                        case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                            str = "ImCommunicationMiscBootFinish";
                            break;
                        case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                            str = "IMMessageGlobalObserverRegister";
                            break;
                        default:
                            str = "INDEX_UNKNOWN";
                            break;
                    }
            }
        } else {
            str = "StrategyConfig";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('(');
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
