package X;

import android.content.Context;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.dispatch.utils.DispatchLogUtil;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.URLEncoder;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06cB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1686006cB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context, IBaseCallbackSchemaHandler.SchemaCallback callback) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        String strLIZJ;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap<String, String> followExtraParamsMap = LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.LONG_PRESS);
        String str2 = followExtraParamsMap.get("report_from_pre");
        if (str2 == null) {
            str2 = "16";
        }
        String str3 = followExtraParamsMap.get("report_from_label");
        if (str3 == null) {
            str3 = "16131";
        }
        String str4 = followExtraParamsMap.get("report_from_action");
        if (str4 == null) {
            str4 = "1613105";
        }
        DispatchLogUtil.LIZ("invokeUnfollow start");
        HashMap map = new HashMap();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            String str5 = "";
            if (!filter.getMap().containsKey("enter_from_merge")) {
                strLIZJ = "";
            } else {
                strLIZJ = filter.getMap().get("enter_from_merge");
            }
            if (!filter.getMap().containsKey("enter_method")) {
                str = "";
            } else {
                str = filter.getMap().get("enter_method");
            }
            if (filter.getMap().containsKey("action_type")) {
                str5 = filter.getMap().get("action_type");
            }
            if (LiveFlavorUtils.isDouyin) {
                strLIZJ = C18452074l.LIZJ();
            }
            map.put("enter_from_merge", strLIZJ);
            map.put("enter_method", str);
            map.put("action_type", str5);
            map.put("request_page", "long_press");
            map.put("to_user_id", String.valueOf(value.getOwnerUserIdString()));
            map.put("event_page", "live_detail");
        }
        String strEncode = URLEncoder.encode(SerializeUtilKt.toJson(map));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report_from_pre=");
        sb.append(str2);
        sb.append("&report_from_label=");
        sb.append(str3);
        sb.append("&report_from_action=");
        sb.append(str4);
        sb.append("&track_params=");
        sb.append(strEncode);
        C1770206pl.LIZ(context, "User/unfollow", StringBuilderCache.release(sb), callback);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r17, com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler.SchemaCallback r18) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1686006cB.LIZ(android.content.Context, com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler$SchemaCallback):void");
    }
}
