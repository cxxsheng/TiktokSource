package X;

import android.text.TextUtils;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.feed.data.FeedViewRoomInfoStore;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PVC, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PVC {
    public static IInteractService LIZ;

    static {
        new ArrayList();
    }

    public static final String LJFF() {
        String ownerUserIdString;
        FeedViewRoomInfoStore feedViewRoomInfoStore;
        IRoom room;
        String ownerUserIdString2;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room2 = C313670CBe.LJ().getRoom();
        String str = "";
        if (room2 == null || (value = room2.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        if (LIZ == null) {
            LIZ = (IInteractService) ServiceManager.getService(IInteractService.class);
        }
        IInteractService iInteractService = LIZ;
        if (iInteractService != null && (feedViewRoomInfoStore = iInteractService.getFeedViewRoomInfoStore()) != null && (room = feedViewRoomInfoStore.getRoom()) != null && (ownerUserIdString2 = room.getOwnerUserIdString()) != null) {
            str = ownerUserIdString2;
        }
        if (!TextUtils.isEmpty(ownerUserIdString)) {
            return ownerUserIdString;
        }
        return str;
    }

    public static final long LJI(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return KtExtFunsKt.parseLong(userId);
    }

    public static final JSONObject LJ(int i, long j) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("cmd", i).put("id", j);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject LIZJ(int r7, com.bytedance.android.livesdk.message.model.KtvMusic r8, java.lang.String r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PVC.LIZJ(int, com.bytedance.android.livesdk.message.model.KtvMusic, java.lang.String):org.json.JSONObject");
    }

    public static final JSONObject LIZLLL(int i, float f, Integer num, Boolean bool) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cmd", i);
        jSONObject.put("row", num);
        jSONObject.put("score", Float.valueOf(f));
        jSONObject.put("show_score", bool);
        return jSONObject;
    }

    public static final JSONObject LIZ(float f, float f2, float f3, int i, int i2, String anchorId, int i3, String str, Integer num) throws JSONException {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cur_tone", Float.valueOf(f));
        jSONObject.put("standard_tone", Float.valueOf(f2));
        jSONObject.put("score", Float.valueOf(f3));
        jSONObject.put("sentence_index", i);
        jSONObject.put("hit_type", i2);
        if (str == null) {
            str = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        }
        Intrinsics.checkNotNull(str);
        jSONObject.put("sender_user_id", LJI(str));
        jSONObject.put("anchor_id", KtExtFunsKt.parseLong(anchorId));
        jSONObject.put("combo", i3);
        jSONObject.put("forward", num);
        return jSONObject;
    }

    public static final JSONObject LIZIZ(String str, String str2, String str3, String str4, long j, String str5, float f, boolean z, String tips, boolean z2, long j2, String anchorId, double d) throws JSONException {
        Intrinsics.checkNotNullParameter(tips, "tips");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("avatar_thumb", str);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("user_id", KtExtFunsKt.parseLong(str2));
        jSONObject.put("sec_uid", str3);
        jSONObject.put("nick_name", str4);
        jSONObject.put("percentage", j);
        jSONObject.put("song_title", str5);
        jSONObject.put("score", Float.valueOf(f));
        jSONObject.put("is_high_score", z);
        jSONObject.put("midi_tips", tips);
        jSONObject.put("hit_record_ab", z2);
        jSONObject.put("song_id", j2);
        jSONObject.put("threshold", d);
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNull(currentUserIdStr);
        jSONObject.put("sender_user_id", LJI(currentUserIdStr));
        jSONObject.put("anchor_id", KtExtFunsKt.parseLong(anchorId));
        return jSONObject;
    }
}
