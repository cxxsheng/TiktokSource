package X;

import X.C1866710yZG;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ayo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201271Ayo {
    public static final CopyOnWriteArrayList<Long> LIZ = new CopyOnWriteArrayList<>();

    public static void LIZ(String fromUserId, String chatType, String relationTag, String conversationId) {
        String uid;
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(relationTag, "relationTag");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = fromUserId;
        c0ff8.LIZ.LJ = "facial_result";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "message");
        if (iMUserLJJ != null) {
            uid = iMUserLJJ.getUid();
        } else {
            uid = null;
        }
        linkedHashMap.put("from_user_id", String.valueOf(uid));
        linkedHashMap.put("chat_type", chatType);
        linkedHashMap.put("relation_tag", relationTag);
        linkedHashMap.put("return_channel", "");
        linkedHashMap.put("conversation_id", conversationId);
        C1866710yZG.LJFF("facial_features_challenge_invitation_click", linkedHashMap);
    }

    public static void LIZIZ(long j, String fromUserId, String chatType, String relationTag, String conversationId) {
        String uid;
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(relationTag, "relationTag");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = LIZ;
        if (copyOnWriteArrayList.contains(Long.valueOf(j))) {
            return;
        }
        copyOnWriteArrayList.add(Long.valueOf(j));
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = fromUserId;
        c0ff8.LIZ.LJ = "facial_result";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "message");
        if (iMUserLJJ != null) {
            uid = iMUserLJJ.getUid();
        } else {
            uid = null;
        }
        linkedHashMap.put("from_user_id", String.valueOf(uid));
        linkedHashMap.put("chat_type", chatType);
        linkedHashMap.put("relation_tag", relationTag);
        linkedHashMap.put("return_channel", "");
        linkedHashMap.put("conversation_id", conversationId);
        C1866710yZG.LJFF("facial_features_challenge_invitation_show", linkedHashMap);
    }

    public static void LIZJ(final String actionType, final String stage, final String state, String str, Integer num, Long l, int i) {
        final Integer num2 = num;
        final String str2 = str;
        final Long l2 = null;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) == 0) {
            l2 = l;
        }
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(state, "state");
        NoticeSessionUtilsKt.LIZJ("facial_guess_mob_perform_state", new Function0<Unit>() { // from class: com.bytedance.im.mangguo.answer.IMFacialMobUtils$mobPerformState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str3 = actionType;
                String str4 = stage;
                String str5 = state;
                String str6 = str2;
                Integer num3 = num2;
                Long l3 = l2;
                linkedHashMap.put("action_type", str3);
                linkedHashMap.put("stage", str4);
                linkedHashMap.put("state", str5);
                if (str6 != null) {
                    linkedHashMap.put("effect_type", str6);
                }
                if (num3 != null) {
                    num3.intValue();
                    linkedHashMap.put("error_code", num3.toString());
                }
                if (l3 != null) {
                    l3.longValue();
                    linkedHashMap.put("duration", l3.toString());
                }
                C1866710yZG.LJFF("im_face_puzzle_perform_state", linkedHashMap);
                return Unit.INSTANCE;
            }
        }, true);
    }
}
