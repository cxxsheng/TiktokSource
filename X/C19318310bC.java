package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.OriginalMusician;
import com.ss.android.ugc.aweme.music.model.LunaDiversionStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.relation.mate.operate.MateOperator;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.OperateMateResponse;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;

/* renamed from: X.10bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19318310bC {
    public static final void LIZJ(User user, String str) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nickname=");
        sb.append(user.getNickname());
        sb.append(", ");
        sb.append(str);
        socialLog.LIZLLL("IContactCellStateHandler", StringBuilderCache.release(sb));
    }

    public static final void LIZLLL(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        eventMapBuilderNewBuilder.appendParam("status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("contact_add_friend_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.adapter.holder.IContactCellStateHandlerKt", "com.ss.android.ugc.aweme.contact.adapter.holder.IContactCellStateHandlerKt", "mobContactAddFriendBtnShow", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LJ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        eventMapBuilderNewBuilder.appendParam("action_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("contact_send_message_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.adapter.holder.IContactCellStateHandlerKt", "com.ss.android.ugc.aweme.contact.adapter.holder.IContactCellStateHandlerKt", "mobContactSendMessageEntrance", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LIZ(final C19318410bD c19318410bD, String str) {
        final String uid;
        User user = c19318410bD.LIZIZ;
        if (user == null || (uid = user.getUid()) == null) {
            return;
        }
        C19311510a6 c19311510a6 = new C19311510a6(uid);
        c19311510a6.LIZIZ = user;
        AddMateExtraParams addMateExtraParams = new AddMateExtraParams();
        addMateExtraParams.LJI = "find_contact_friends";
        addMateExtraParams.LJIIIIZZ = "find_contact_friends";
        addMateExtraParams.LJIIIZ = "find_contact_friends";
        C1DCZ.LIZIZ.LIZJ().LIZ();
        MateOperator.LIZ.LIZ(C0WV9.LIZ(c19318410bD.LIZ), addMateExtraParams, c19311510a6, null, new InterfaceC19311910aA<AddMateResponse>() { // from class: X.10bF
            @Override // X.InterfaceC19311910aA
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC19311910aA
            public final void onRequestFailed(Throwable th) {
            }

            @Override // X.InterfaceC19311910aA
            public final void LIZ(OperateMateResponse operateMateResponse) {
                if (operateMateResponse != null) {
                    ((C19317010az) c19318410bD.LJ).LLLZL(uid, AFLambdaS396S0000000_38.get$arr$(150));
                }
            }
        });
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("contact_add_friend_btn_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.adapter.holder.IContactCellStateHandlerKt", "com.ss.android.ugc.aweme.contact.adapter.holder.IContactCellStateHandlerKt", "mobContactAddFriendBtnClick", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final boolean LIZIZ(User user, String str) {
        LunaDiversionStruct lunaDiversion;
        UserCertInfo accountCertInfoStruct;
        Integer labelStyle;
        C19362310iI c19362310iI = C19362310iI.LIZIZ;
        if (!c19362310iI.LJIIIIZZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("判断是否满足 ");
            sb.append(str);
            sb.append(" Handler: 未命中日常 2.0，return false");
            LIZJ(user, StringBuilderCache.release(sb));
            return false;
        }
        if (user.isBusinessAccount()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("判断是否满足 ");
            sb2.append(str);
            sb2.append(" Handler: 对方是 B 类账号，return false");
            LIZJ(user, StringBuilderCache.release(sb2));
            return false;
        }
        OriginalMusician originalMusician = user.getOriginalMusician();
        if (originalMusician != null) {
            lunaDiversion = originalMusician.getLunaDiversion();
        } else {
            lunaDiversion = null;
        }
        if ((lunaDiversion != null || ((accountCertInfoStruct = user.getAccountCertInfoStruct()) != null && (labelStyle = accountCertInfoStruct.getLabelStyle()) != null && labelStyle.intValue() == 4)) && !c19362310iI.LJFF()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("判断是否满足 ");
            sb3.append(str);
            sb3.append(" Handler: 对方是音乐人账号，return false");
            LIZJ(user, StringBuilderCache.release(sb3));
            return false;
        }
        if (!user.isBlocked() && !user.isBlock) {
            return true;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("判断是否满足 ");
        sb4.append(str);
        sb4.append(" Handler: 拉黑或被拉黑，return false");
        LIZJ(user, StringBuilderCache.release(sb4));
        return false;
    }
}
