package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IExtension;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909400ZfD {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("enter_method", "enter_from_merge", "enter_from", "is_other_channel", "source", "enter_from_ad_type");

    public static void LIZJ(Bundle bundle, Pair param) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(param, "param");
        LJ(bundle, (String) param.getFirst(), (String) param.getSecond());
    }

    public static void LIZIZ(Bundle bundle, Map params) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(params, "params");
        for (Object obj : params.keySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String str = (String) obj;
            LJ(bundle, str, (String) params.get(str));
        }
    }

    public static void LIZ(Bundle bundle, Bundle bundle2) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle2 == null) {
            return;
        }
        Bundle bundle3 = bundle.getBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG");
        if (bundle3 == null) {
            bundle3 = new Bundle();
            bundle.putBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG", bundle3);
        }
        for (String str : bundle2.keySet()) {
            if (str != null && (LIZ.contains(str) || bundle3.containsKey(str))) {
                bundle2.remove(str);
            }
        }
        bundle3.putAll(bundle2);
    }

    public static void LIZLLL(Bundle bundle, Room room) {
        boolean z;
        String str;
        String str2;
        CommentaryRoomInfo commentaryRoomInfo;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (room == null) {
            return;
        }
        IExtension extensionFlex = room.getExtensionFlex();
        if (extensionFlex != null && extensionFlex.getLayout() == 1) {
            z = true;
            str = ProfileManager.VERSION;
        } else {
            z = false;
            str = "0";
        }
        bundle.putString("is_live_streaming", str);
        if (z) {
            IExtension extensionFlex2 = room.getExtensionFlex();
            if (extensionFlex2 != null && extensionFlex2.getDisplayMode() == 0) {
                str2 = "live_streaming_priority";
            } else {
                str2 = "live_streaming_personal_priority";
            }
            bundle.putString("streaming_layout", str2);
            Room room2 = AwemeUtilsKt.toRoom(room);
            if (room2 != null && (commentaryRoomInfo = room2.commentaryRoomInfo) != null) {
                bundle.putString("to_anchor_id", commentaryRoomInfo.getUserIdStr());
                bundle.putString("to_room_id", String.valueOf(commentaryRoomInfo.roomId));
                bundle.putString("to_room_name", commentaryRoomInfo.title);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0077 A[Catch: all -> 0x008b, LOOP:0: B:26:0x0071->B:28:0x0077, LOOP_END, TryCatch #2 {all -> 0x008b, blocks: (B:25:0x006d, B:26:0x0071, B:28:0x0077, B:29:0x0085), top: B:37:0x006d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.os.Bundle r10, org.json.JSONObject r11) throws org.json.JSONException {
        /*
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            if (r11 != 0) goto L8
            return
        L8:
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            java.lang.String r5 = "extra_room_business_extra"
            java.lang.String r0 = ""
            java.lang.String r0 = r10.getString(r5, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r4 = "live_activity"
            java.lang.String r8 = "1"
            if (r0 != 0) goto L68
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch: java.lang.Exception -> L4c
            java.lang.String r0 = r10.getString(r5)     // Catch: java.lang.Exception -> L4c
            r9.<init>(r0)     // Catch: java.lang.Exception -> L4c
            java.lang.Object r1 = r9.opt(r4)     // Catch: java.lang.Exception -> L4f
            if (r1 == 0) goto L64
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L3f
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L4f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L4f
            r0.<init>(r1)     // Catch: java.lang.Exception -> L4f
            goto L66
        L3f:
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L46
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L4f
            goto L63
        L46:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L4f
            r1.<init>()     // Catch: java.lang.Exception -> L4f
            goto L63
        L4c:
            r3 = move-exception
            r9 = r6
            goto L50
        L4f:
            r3 = move-exception
        L50:
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.s.a.u.aw.l.com14.roo2.ent29"
            java.lang.String r0 = "ulivacj"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r8)
            java.lang.String r1 = "FeedLiveOperateParam"
            java.lang.String r0 = r3.getMessage()
            com.ss.android.agilelogger.ALog.d(r1, r0)
            goto L64
        L63:
            r7 = r1
        L64:
            r6 = r9
            goto L68
        L66:
            r6 = r9
            r7 = r0
        L68:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.Iterator r2 = r11.keys()     // Catch: java.lang.Throwable -> L8b
        L71:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L85
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L8b
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r0 = r11.opt(r1)     // Catch: java.lang.Throwable -> L8b
            r7.putOpt(r1, r0)     // Catch: java.lang.Throwable -> L8b
            goto L71
        L85:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8b
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L8b
            goto L9c
        L8b:
            r3 = move-exception
            java.lang.String r2 = "pual"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "c.s.a.u.aw.f.mon.jso25"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r8)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
        L9c:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r7)
            r6.put(r4, r0)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)
            r10.putString(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C909400ZfD.LJFF(android.os.Bundle, org.json.JSONObject):void");
    }

    public static void LJ(Bundle bundle, String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || LIZ.contains(str)) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("live.intent.extra.EXTRA_COMMON_LOG");
        if (bundle2 == null) {
            bundle2 = new Bundle();
            bundle.putBundle("live.intent.extra.EXTRA_COMMON_LOG", bundle2);
        }
        if (!bundle2.containsKey(str)) {
            bundle2.putString(str, str2);
        }
    }
}
