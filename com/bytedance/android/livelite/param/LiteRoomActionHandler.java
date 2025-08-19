package com.bytedance.android.livelite.param;

import X.C0BUO;
import X.C269110AZu;
import X.C284320AyR;
import X.C444270HNm;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livelite.utils.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Pair;

/* loaded from: classes52.dex */
public class LiteRoomActionHandler {
    public static String TAG = "LiteRoomActionHandler";

    public static boolean canHandle(Uri uri) {
        return !TextUtils.isEmpty(uri.getQueryParameter("room_id"));
    }

    public static Pair<Long, Bundle> parse(Context context, Uri uri) {
        return handleEnterLive(context, uri);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Long] */
    public static Pair<Long, Bundle> handleEnterLive(Context context, Uri uri) {
        String queryParameter;
        Integer numValueOf;
        Boolean boolValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Long lValueOf;
        Long l;
        String strValueOf = "c.b.a.liv12.par1.lit1";
        String queryParameter2 = uri.getQueryParameter("room_id");
        Boolean boolValueOf2 = null;
        if (TextUtils.isEmpty(queryParameter2)) {
            ALogger.LIZJ(TAG, "no room id found in uri: " + uri);
            return null;
        }
        long jLIZ = C269110AZu.LIZ(queryParameter2);
        if (jLIZ <= 0) {
            C0BUO.LIZ(context, context.getString(R.string.__res_0x7f119fea), 0);
            ALogger.LIZ(TAG, "handleEnterLive fail: room_id " + queryParameter2 + " can not convert to valid long type");
            return null;
        }
        String queryParameter3 = uri.getQueryParameter("enter_from_merge");
        String queryParameter4 = uri.getQueryParameter("enter_method");
        String queryParameter5 = uri.getQueryParameter("owner_open_id");
        if (TextUtils.isEmpty(queryParameter5)) {
            queryParameter5 = uri.getQueryParameter("anchor_id");
        }
        try {
            queryParameter = uri.getQueryParameter("room_layout");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv12.par1.lit1", "henliv", "java/lang/Throwable", ProfileManager.VERSION);
            queryParameter = null;
        }
        try {
            numValueOf = Integer.valueOf(Integer.parseInt(uri.getQueryParameter("enter_room_num")));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.liv12.par1.lit1", "henliv", "java/lang/Throwable", ProfileManager.VERSION);
            numValueOf = null;
        }
        try {
            boolValueOf2 = Boolean.valueOf(Boolean.parseBoolean(uri.getQueryParameter("auto_enter")));
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.liv12.par1.lit1", "henliv", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(uri.getQueryParameter("is_from_preview")));
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.a.liv12.par1.lit1", "henliv", "java/lang/Throwable", ProfileManager.VERSION);
            boolValueOf = null;
        }
        try {
            numValueOf2 = Integer.valueOf(Integer.parseInt(uri.getQueryParameter("is_plugin_install_when_enter_room")));
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.a.liv12.par1.lit1", "henliv", "java/lang/Throwable", ProfileManager.VERSION);
            numValueOf2 = null;
        }
        try {
            numValueOf3 = Integer.valueOf(Integer.parseInt(uri.getQueryParameter("is_plugin_load_when_enter_room")));
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.b.a.liv12.par1.lit1", "henliv", "java/lang/Throwable", ProfileManager.VERSION);
            numValueOf3 = null;
        }
        try {
            lValueOf = Long.valueOf(Long.parseLong(uri.getQueryParameter("plugin_load_time")));
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.b.a.liv12.par1.lit1", "henliv", "java/lang/Throwable", ProfileManager.VERSION);
            lValueOf = null;
        }
        try {
            strValueOf = Long.valueOf(Long.parseLong(uri.getQueryParameter("try_enter_room_time")));
            l = strValueOf;
        } catch (Throwable th8) {
            CatcherTrace.reportThrowable(th8, strValueOf, "henliv", "java/lang/Throwable", ProfileManager.VERSION);
            l = null;
        }
        String strLIZ = C444270HNm.LIZ(uri.getQueryParameter("pullStreamData"), "naZ=Q%#3xu2f5vs9");
        C284320AyR c284320AyR = new C284320AyR();
        c284320AyR.LIZ = jLIZ;
        c284320AyR.LJIIIIZZ = queryParameter5;
        c284320AyR.LJIIIZ = uri.getQueryParameter(Constants.APP_ID);
        c284320AyR.LJIIJ = uri.getQueryParameter("xigua_uid");
        c284320AyR.LIZIZ = uri.getQueryParameter("enter_from_v3");
        c284320AyR.LIZJ = queryParameter3;
        uri.getQueryParameter("enter_method");
        c284320AyR.LJI = 1L;
        c284320AyR.LIZLLL = queryParameter4;
        c284320AyR.LJ = uri.getQueryParameter("request_id");
        c284320AyR.LJFF = uri.getQueryParameter("log_pb");
        c284320AyR.LJIIJJI = uri.getQueryParameter("feed_extra_params");
        c284320AyR.LJIIL = strLIZ;
        c284320AyR.LJIILIIL = queryParameter;
        c284320AyR.LJIILJJIL = numValueOf;
        c284320AyR.LJIILL = boolValueOf2;
        c284320AyR.LJIILLIIL = boolValueOf;
        c284320AyR.LJIIZILJ = numValueOf2;
        c284320AyR.LJIJ = numValueOf3;
        c284320AyR.LJIJI = lValueOf;
        c284320AyR.LJIJJ = l;
        return handleEnterRoom(context, c284320AyR);
    }

    public static Pair<Long, Bundle> handleEnterRoom(Context context, C284320AyR c284320AyR) {
        if (c284320AyR.LIZ <= 0) {
            ALogger.LIZ(TAG, "handleEnterRoom, params.roomId <= 0");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("live.intent.extra.ROOM_ID", c284320AyR.LIZ);
        bundle.putString("live.intent.extra.ENTER_LIVE_SOURCE", null);
        bundle.putString("live.intent.extra.REQUEST_ID", c284320AyR.LJ);
        bundle.putString("live.intent.extra.LOG_PB", c284320AyR.LJFF);
        bundle.putLong("live.intent.extra.USER_FROM", c284320AyR.LJI);
        bundle.putInt("enter_room_type", -1);
        bundle.putString("author_id", c284320AyR.LJIIIIZZ);
        bundle.putString("source", null);
        bundle.putString("anchor_id", c284320AyR.LJIIIIZZ);
        if (!TextUtils.isEmpty(c284320AyR.LJIIJJI)) {
            bundle.putString("feed_extra_params", c284320AyR.LJIIJJI);
        }
        if (c284320AyR.LJII == null) {
            c284320AyR.LJII = new Bundle();
        }
        c284320AyR.LJII.putString("enter_from", c284320AyR.LIZIZ);
        c284320AyR.LJII.putString("enter_from_merge", c284320AyR.LIZJ);
        c284320AyR.LJII.putString("enter_method", c284320AyR.LIZLLL);
        c284320AyR.LJII.putString("request_page", null);
        c284320AyR.LJII.putString("anchor_type", null);
        c284320AyR.LJII.putString("push_type", null);
        String str = c284320AyR.LJIILIIL;
        if (str != null) {
            c284320AyR.LJII.putString("room_layout", str);
        }
        Boolean bool = c284320AyR.LJIILL;
        if (bool != null) {
            c284320AyR.LJII.putBoolean("auto_enter", bool.booleanValue());
        }
        Boolean bool2 = c284320AyR.LJIILLIIL;
        if (bool2 != null) {
            c284320AyR.LJII.putBoolean("is_from_preview", bool2.booleanValue());
        }
        Integer num = c284320AyR.LJIIZILJ;
        if (num != null) {
            c284320AyR.LJII.putInt("is_plugin_install_when_enter_room", num.intValue());
        }
        Integer num2 = c284320AyR.LJIJ;
        if (num2 != null) {
            c284320AyR.LJII.putInt("is_plugin_load_when_enter_room", num2.intValue());
        }
        Long l = c284320AyR.LJIJI;
        if (l != null) {
            c284320AyR.LJII.putLong("plugin_load_time", l.longValue());
        }
        Long l2 = c284320AyR.LJIJJ;
        if (l2 != null) {
            c284320AyR.LJII.putLong("try_enter_room_time", l2.longValue());
        }
        Integer num3 = c284320AyR.LJIILJJIL;
        if (num3 != null) {
            c284320AyR.LJII.putInt("enter_room_num", num3.intValue());
        }
        if (!TextUtils.isEmpty(null)) {
            bundle.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", null);
        }
        if (!TextUtils.isEmpty(c284320AyR.LJIIL)) {
            bundle.putString("live.intent.extra.PULL_SHARE_URL", c284320AyR.LJIIL);
        }
        if (!TextUtils.isEmpty(c284320AyR.LJIIIZ)) {
            bundle.putLong("anchor_aid", C269110AZu.LIZ(c284320AyR.LJIIIZ));
        }
        if (!TextUtils.isEmpty(c284320AyR.LJIIJ)) {
            bundle.putLong("xg_uid", C269110AZu.LIZ(c284320AyR.LJIIJ));
        }
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", c284320AyR.LJII);
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", c284320AyR.LJII);
        return new Pair<>(Long.valueOf(c284320AyR.LIZ), bundle);
    }
}
