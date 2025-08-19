package X;

import android.os.Bundle;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer;
import com.bytedance.android.livesdkapi.paramtransfer.utils.BusinessParamsType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import org.json.JSONException;

/* renamed from: X.0a0A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922390a0A extends BaseRoomParamsProducer {
    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIJJI() throws JSONException {
        LJIILIIL();
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIL() throws JSONException {
        LJIILIIL();
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final String LIZJ() {
        return C0BO1.LIZ(BusinessParamsType.ROOM_ENTER_PARAMS);
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJI() throws JSONException {
        String string;
        LJIILJJIL();
        Bundle bundle = this.LJ;
        if (bundle != null && (string = bundle.getString("together_live_uid")) != null) {
            LIZ("first_show", "together_live_uid", string);
        }
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJII() throws JSONException {
        String string;
        Bundle bundle = this.LJ;
        if (bundle != null && (string = bundle.getString("together_live_uid")) != null) {
            LIZ("first_show", "together_live_uid", string);
        }
    }

    public final void LJIILJJIL() throws JSONException {
        String string;
        Bundle bundle = this.LJ;
        if (bundle != null && bundle.containsKey("enter_component")) {
            Bundle bundle2 = this.LJ;
            if (bundle2 == null || (string = bundle2.getString("enter_component")) == null) {
                string = "";
            }
            LIZ("first_show", "enter_component", string);
        }
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIIIZZ() throws JSONException {
        Aweme aweme;
        User author;
        String uid;
        Object obj = this.LIZ;
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && (author = aweme.getAuthor()) != null && (uid = author.getUid()) != null && author.liveStatus == 7) {
            LIZ("first_show", "together_live_uid", uid);
        }
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIJ() throws JSONException {
        Aweme aweme;
        IRoom liveRoom;
        ILiveStatusInfo liveStatusInfo;
        IBaseUser liveUser;
        String idString;
        LJIILJJIL();
        Object obj = this.LIZ;
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && (liveRoom = aweme.getLiveRoom()) != null && (liveStatusInfo = liveRoom.getLiveStatusInfo()) != null && liveStatusInfo.getLiveStatus() == 7 && (liveUser = liveStatusInfo.getLiveUser()) != null && (idString = liveUser.getIdString()) != null) {
            LIZ("first_show", "together_live_uid", idString);
        }
    }

    public final void LJIILIIL() throws JSONException {
        User user;
        User user2;
        Object obj = this.LIZ;
        String uid = null;
        if (obj instanceof User) {
            user = (User) obj;
        } else {
            user = null;
        }
        if ((obj instanceof User) && (user2 = (User) obj) != null) {
            uid = user2.getUid();
        }
        if (user != null && uid != null && user.liveStatus == 7) {
            LIZ("first_show", "together_live_uid", uid);
        }
    }

    public C922390a0A(Object obj) {
        super(obj);
    }
}
