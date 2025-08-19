package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.AIRobotReplyScene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0uSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709040uSx {
    public static final boolean LJIILJJIL(Message message) {
        AIRobotReplyScene aIRobotReplySceneLIZIZ;
        if (message != null) {
            aIRobotReplySceneLIZIZ = LIZIZ(message);
        } else {
            aIRobotReplySceneLIZIZ = null;
        }
        if (aIRobotReplySceneLIZIZ == AIRobotReplyScene.FORMAT_SINGLE) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> ext = message.getExt();
        String str = C1717240ugB.LIZ;
        return Intrinsics.areEqual(ext.get("a:is_ai_fake_msg"), ProfileManager.VERSION);
    }

    public static final boolean LIZLLL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getExt().get("a:is_from_robot") != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIIZZ(Message message) {
        if (message == null || !LIZLLL(message) || LIZIZ(message) != AIRobotReplyScene.GROUP_ASSISTANT_AI) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIZ(Message message) {
        if (message == null) {
            return false;
        }
        boolean z = C01N7.LIZ;
        if (!C01N7.LIZ) {
            return false;
        }
        return Intrinsics.areEqual(message.getExt().get("a:robot_query_scene"), ProfileManager.VERSION);
    }

    public static final boolean LJIIJJI(Message message) {
        if (message == null || !LIZLLL(message) || !LJIILIIL(message)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getLocalExt().get("a:aidouble_uid");
        if (str == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILIIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getExt().get("a:aidouble_uid");
        if (str == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILL(Message message) {
        if (message == null) {
            return false;
        }
        boolean z = C01N7.LIZ;
        if (!C01N7.LIZ || LIZIZ(message) != AIRobotReplyScene.PET_SINGLE_AI) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(Message message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!LIZLLL(message) && !LJIILIIL(message)) {
            Map<String, String> ext = message.getExt();
            if (ext != null) {
                str = ext.get("a:ai_can_reply");
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final boolean LJFF(Message message) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getExt().get("a:bot_resp_uids");
        if (str != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            listSplit$default = null;
        }
        if (listSplit$default == null || !listSplit$default.contains(C0FQE.LIZ())) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (C20456814uR.LIZIZ(message)) {
            if (LIZLLL(message) && Intrinsics.areEqual(message.getExt().get("a:ai_double_msg"), ProfileManager.VERSION)) {
                return true;
            }
            return false;
        }
        if (LIZLLL(message) && message.getExt().get("a:aidouble_uid") != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJII(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (LIZLLL(message) && Intrinsics.areEqual(message.getExt().get("a:ai_double_msg"), ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (LJIILIIL(message)) {
            return true;
        }
        String str = message.getExt().get("a:avatar_stream_status");
        if (Intrinsics.areEqual(str, "2") || Intrinsics.areEqual(str, "3") || Intrinsics.areEqual(str, "4")) {
            return true;
        }
        return false;
    }

    public static final String LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        String uuid = message.getUuid();
        if (C20456814uR.LIZIZ(message)) {
            if (LIZLLL(message) && message.getExt().get("a:ai_double_owner") != null) {
                uuid = message.getExt().get("a:ai_double_owner");
            }
        } else if (LIZLLL(message) && message.getExt().get("a:aidouble_uid") != null) {
            uuid = message.getExt().get("a:aidouble_uid");
        }
        Intrinsics.checkNotNull(uuid);
        return uuid;
    }

    public static final AIRobotReplyScene LIZIZ(Message message) {
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (LIZLLL(message)) {
            String str = message.getExt().get("a:robot_reply_scene");
            if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = -1;
            }
            C1709050uSy c1709050uSy = AIRobotReplyScene.Companion;
            Integer numValueOf = Integer.valueOf(iIntValue);
            c1709050uSy.getClass();
            AIRobotReplyScene aIRobotReplyScene = AIRobotReplyScene.FORMAT_SINGLE;
            int value = aIRobotReplyScene.getValue();
            if (numValueOf != null && numValueOf.intValue() == value) {
                return aIRobotReplyScene;
            }
            AIRobotReplyScene aIRobotReplyScene2 = AIRobotReplyScene.PRIVATE_USE_FORMAT;
            int value2 = aIRobotReplyScene2.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                return aIRobotReplyScene2;
            }
            AIRobotReplyScene aIRobotReplyScene3 = AIRobotReplyScene.FORMAT_GROUP;
            int value3 = aIRobotReplyScene3.getValue();
            if (numValueOf != null && numValueOf.intValue() == value3) {
                return aIRobotReplyScene3;
            }
            AIRobotReplyScene aIRobotReplyScene4 = AIRobotReplyScene.AI_ROLE_SINGLE;
            int value4 = aIRobotReplyScene4.getValue();
            if (numValueOf != null && numValueOf.intValue() == value4) {
                return aIRobotReplyScene4;
            }
            AIRobotReplyScene aIRobotReplyScene5 = AIRobotReplyScene.AI_ROLE_GROUP;
            int value5 = aIRobotReplyScene5.getValue();
            if (numValueOf != null && numValueOf.intValue() == value5) {
                return aIRobotReplyScene5;
            }
            AIRobotReplyScene aIRobotReplyScene6 = AIRobotReplyScene.AI_ROLE_XIAOHE;
            int value6 = aIRobotReplyScene6.getValue();
            if (numValueOf != null && numValueOf.intValue() == value6) {
                return aIRobotReplyScene6;
            }
            AIRobotReplyScene aIRobotReplyScene7 = AIRobotReplyScene.PET_SINGLE_AI;
            int value7 = aIRobotReplyScene7.getValue();
            if (numValueOf != null && numValueOf.intValue() == value7) {
                return aIRobotReplyScene7;
            }
            AIRobotReplyScene aIRobotReplyScene8 = AIRobotReplyScene.GROUP_ASSISTANT_AI;
            int value8 = aIRobotReplyScene8.getValue();
            if (numValueOf != null && numValueOf.intValue() == value8) {
                return aIRobotReplyScene8;
            }
            return AIRobotReplyScene.UNKNOWN;
        }
        return AIRobotReplyScene.UNKNOWN;
    }
}
