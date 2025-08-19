package com.bytedance.android.live.revlink.impl.pk.dialog.viewholder;

import X.C1486800ogV;
import X.C15979067i;
import X.C210220178d;
import X.C210232178p;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final /* synthetic */ class NewPkRecordViewHolder$callBackObject$1$invoke$1$1$1 extends FunctionReferenceImpl implements Function1<IBattleRecord, Unit> {
    public NewPkRecordViewHolder$callBackObject$1$invoke$1$1$1(Object obj) {
        super(1, obj, C210220178d.class, "onGetNewPkRecordInfo", "onGetNewPkRecordInfo(Lcom/bytedance/android/livesdk/link/model/IBattleRecord;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IBattleRecord iBattleRecord) throws JSONException {
        invoke2(iBattleRecord);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IBattleRecord p0) throws JSONException {
        String nickName;
        String str;
        String userId;
        int i;
        String str2;
        IRoom iRoomK6;
        IBaseUserInfo userInfo;
        IBaseUserInfo userInfo2;
        IImageModel avatarThumb;
        List<String> urls;
        IBaseUserInfo userInfo3;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C210220178d c210220178d = (C210220178d) this.receiver;
        C210232178p c210232178p = c210220178d.c;
        Long lValueOf = null;
        if (c210232178p != null) {
            c210232178p.LJII = p0.getFeedbackInfo();
        }
        C210232178p c210232178p2 = c210220178d.c;
        if (c210232178p2 != null) {
            JSONObject jSONObject = new JSONObject();
            IBattleUserInfo battleUserInfo = p0.getBattleUserInfo();
            if (battleUserInfo != null && (userInfo3 = battleUserInfo.getUserInfo()) != null) {
                nickName = userInfo3.getNickName();
            } else {
                nickName = null;
            }
            jSONObject.put("user_name", nickName);
            IBattleUserInfo battleUserInfo2 = p0.getBattleUserInfo();
            if (battleUserInfo2 != null && (userInfo2 = battleUserInfo2.getUserInfo()) != null && (avatarThumb = userInfo2.getAvatarThumb()) != null && (urls = avatarThumb.getUrls()) != null) {
                str = urls.get(0);
            } else {
                str = null;
            }
            jSONObject.put("user_avatar", str);
            jSONObject.put("follow_status", p0.getFollowType());
            IBattleUserInfo battleUserInfo3 = p0.getBattleUserInfo();
            if (battleUserInfo3 != null && (userInfo = battleUserInfo3.getUserInfo()) != null) {
                userId = userInfo.getUserId();
            } else {
                userId = null;
            }
            jSONObject.put("user_id", userId);
            jSONObject.put("sec_user_id", p0.getRivalSecUserId());
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
                lValueOf = Long.valueOf(iRoomK6.getRoomId());
            }
            jSONObject.put("room_id", lValueOf);
            jSONObject.put("battle_id", p0.getBattleId());
            jSONObject.put("channel_id", p0.getChannelId());
            if (p0.getInviteRejectPermanent()) {
                i = 2;
            } else if (Intrinsics.areEqual(p0.getInviteRejectTemporary(), Boolean.TRUE)) {
                i = 1;
            } else {
                i = -1;
            }
            jSONObject.put("ban_type", i);
            if (p0.getBattleResultType() == 1) {
                str2 = "win";
            } else if (p0.getBattleResultType() == 2) {
                str2 = "loss";
            } else {
                str2 = "draw";
            }
            jSONObject.put("pk_result", str2);
            c210232178p2.LJIIIZ = jSONObject;
        }
        C210232178p c210232178p3 = c210220178d.c;
        if (c210232178p3 != null) {
            c210220178d.i2(c210232178p3.LJFF, c210232178p3.LJI, c210232178p3.LIZ, c210232178p3.LIZIZ, c210232178p3.LIZJ, c210232178p3.LIZLLL, c210232178p3.LJ, c210232178p3);
        }
    }
}
