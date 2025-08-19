package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.07M8, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07M8 {
    public static boolean LIZIZ(Room room) {
        MiddlewareRoomContext middlewareRoomContextMm1;
        RoomAuthStatus roomAuthStatus;
        if (room == null || (middlewareRoomContextMm1 = MiddlewareRoomContext.Mm1(room.getRoomId())) == null) {
            return false;
        }
        C07MA c07ma = C07MA.LIZ;
        if (c07ma.getValue() == null || c07ma.getValue().LIZ != 1 || (roomAuthStatus = room.mRoomAuthStatus) == null || !roomAuthStatus.isEnableGamePointsPlaying(middlewareRoomContextMm1.isAnchor().getValue().booleanValue())) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Context context, DataCenter dataCenter, String str, String str2, String str3) {
        try {
            LIZ(context, dataCenter, str, str2, str3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gam38.ut.pre92", "spre20di", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(Context context, DataCenter dataCenter, String str, String str2, String str3) {
        Room room;
        Uri.Builder builderBuildUpon;
        if (str != null && !str.equals("")) {
            Uri uri = Uri.parse(str);
            Uri.Builder builderBuildUpon2 = null;
            if (context != null && dataCenter != null && uri != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null) {
                int iLIZJ = C1752906my.LIZJ(context);
                HashMap map = new HashMap();
                map.put("room_id", String.valueOf(room.getId()));
                map.put("anchor_id", room.getOwnerUserIdString());
                map.put("web_bg_color", "#00000000");
                map.put("enter_from", str2);
                if (!str3.isEmpty()) {
                    map.put("request_page", str3);
                }
                String strOptString = UriUtils.optString(uri, "fallback_url", "");
                if (!TextUtils.isEmpty(strOptString)) {
                    Uri uri2 = Uri.parse(strOptString);
                    builderBuildUpon2 = UriUtils.removeQueryParameter(Uri.parse(uri2.getQueryParameter("url")), "web_bg_color").buildUpon();
                    builderBuildUpon = UriUtils.removeQueryParameter(uri2, "url").buildUpon();
                } else {
                    builderBuildUpon = null;
                }
                Uri.Builder builderBuildUpon3 = Uri.parse(uri.getQueryParameter("url")).buildUpon();
                for (Map.Entry entry : map.entrySet()) {
                    if (!TextUtils.isEmpty((CharSequence) entry.getValue())) {
                        if (builderBuildUpon2 != null) {
                            builderBuildUpon2.appendQueryParameter((String) entry.getKey(), Uri.encode((String) entry.getValue()));
                        }
                        builderBuildUpon3.appendQueryParameter((String) entry.getKey(), Uri.encode((String) entry.getValue()));
                    }
                }
                if (builderBuildUpon != null) {
                    Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("url", builderBuildUpon2.build().toString());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(UIUtils.px2dip(context, UIUtils.getScreenWidth(context)));
                    sb.append("");
                    Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("width", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((int) (UIUtils.px2dip(context, UIUtils.getScreenWidth(context)) * 1.2f));
                    sb2.append("");
                    Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("height", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(UIUtils.px2dip(context, UIUtils.getScreenHeight(context)));
                    sb3.append("");
                    Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("horizontal_height", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(UIUtils.px2dip(context, iLIZJ));
                    sb4.append("");
                    builderAppendQueryParameter4.appendQueryParameter("horizontal_width", StringBuilderCache.release(sb4));
                }
                Uri.Builder builderAppendQueryParameter5 = UriUtils.removeQueryParameter(UriUtils.removeQueryParameter(uri, "url"), "fallback_url").buildUpon().appendQueryParameter("url", builderBuildUpon3.build().toString()).appendQueryParameter("type", "popup").appendQueryParameter("gravity", "bottom");
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(UIUtils.px2dip(context, UIUtils.getScreenWidth(context)));
                sb5.append("");
                Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("width", StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append((int) (UIUtils.px2dip(context, UIUtils.getScreenWidth(context)) * 1.2f));
                sb6.append("");
                Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("height", StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(UIUtils.px2dip(context, UIUtils.getScreenHeight(context)));
                sb7.append("");
                Uri.Builder builderAppendQueryParameter8 = builderAppendQueryParameter7.appendQueryParameter("horizontal_height", StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(UIUtils.px2dip(context, iLIZJ));
                sb8.append("");
                Uri.Builder builderAppendQueryParameter9 = builderAppendQueryParameter8.appendQueryParameter("horizontal_width", StringBuilderCache.release(sb8)).appendQueryParameter("panel_scene", "predictor");
                if (builderBuildUpon != null) {
                    builderAppendQueryParameter9.appendQueryParameter("fallback_url", builderBuildUpon.build().toString());
                }
                Uri uriBuild = builderAppendQueryParameter9.build();
                if (uriBuild != null) {
                    ((IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class)).handle(context, uriBuild);
                }
            }
        }
    }

    public static String LIZJ(DataCenter dataCenter, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C07MA c07ma = C07MA.LIZ;
        if (c07ma.getValue() == null) {
            return "";
        }
        if (dataCenter != null && z) {
            if (z2) {
                return c07ma.getValue().LIZJ;
            }
            if (z5 && new SSettingKey<Boolean>() { // from class: X.07MB
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                return c07ma.getValue().LJII;
            }
            return c07ma.getValue().LIZIZ;
        }
        if (!z3 && !z4) {
            return c07ma.getValue().LJ;
        }
        return c07ma.getValue().LIZLLL;
    }
}
