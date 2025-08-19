package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_impl.screen_cast.mob.PadScreenShareMobType;
import com.ss.android.ugc.aweme.pad_impl.screen_cast.mob.PadScreenSharePopClickType;
import java.net.URLDecoder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219441Bn1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("url_content", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_cast_wrong_url", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.screen_cast.mob.PadProjectScreenMobHelper", "com.ss.android.ugc.aweme.pad_impl.screen_cast.mob.PadProjectScreenMobHelper", "mobPadCastUrlError", "(Ljava/lang/String;)V", "0");
    }

    public static C2219461Bn3 LIZ(String str) {
        if (str == null) {
            return null;
        }
        Uri uri = Uri.parse(URLDecoder.decode(str, "UTF-8"));
        try {
            if (!uri.isOpaque()) {
                C2219461Bn3 c2219461Bn3 = new C2219461Bn3(uri.getQueryParameter("author_id"), uri.getQueryParameter("room_id"), uri.getQueryParameter("from_device_id"), uri.getQueryParameter("from_user_id"), uri.getQueryParameter(Scene.SCENE_SERVICE), uri.getQueryParameter("enter_from_on_cellphone"), uri.getQueryParameter("previous_page_on_cellphone"), uri.getQueryParameter("is_landscape_status_on_cellphone"), uri.getQueryParameter("enter_method_on_cellphone"), uri.getQueryParameter("aweme_type"));
                String queryParameter = uri.getQueryParameter("enter_from_merge");
                if (queryParameter != null && queryParameter.length() != 0 && !Intrinsics.areEqual(queryParameter, "null")) {
                    c2219461Bn3.LJIIJ = queryParameter;
                }
                return c2219461Bn3;
            }
            LIZIZ(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get PadScreenShareMobParam Error:");
            sb.append(uri);
            ALog.e("PadProjectScreenMobHelper", StringBuilderCache.release(sb));
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.scr29.mob.pad54", "gmp", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get PadScreenShareMobParam Error:");
            sb2.append(uri);
            ALog.e("PadProjectScreenMobHelper", StringBuilderCache.release(sb2));
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(PadScreenShareMobType mobType, String str, PadScreenSharePopClickType padScreenSharePopClickType) {
        String str2;
        String str3;
        String str4;
        String str5;
        int iIsLogin;
        String str6;
        Intrinsics.checkNotNullParameter(mobType, "mobType");
        C2219461Bn3 c2219461Bn3LIZ = LIZ(str);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String value = null;
        if (c2219461Bn3LIZ != null) {
            str2 = c2219461Bn3LIZ.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        if (c2219461Bn3LIZ != null) {
            str3 = c2219461Bn3LIZ.LIZIZ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", str3);
        if (c2219461Bn3LIZ != null) {
            str4 = c2219461Bn3LIZ.LIZJ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_device_id", str4);
        if (c2219461Bn3LIZ != null) {
            str5 = c2219461Bn3LIZ.LIZLLL;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_user_id", str5);
        if (c2219461Bn3LIZ != null && (str6 = c2219461Bn3LIZ.LJIIJ) != null && str6.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", c2219461Bn3LIZ.LJIIJ);
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            iIsLogin = iAccountUserServiceUserService.isLogin();
        } else {
            iIsLogin = -1;
        }
        eventMapBuilderNewBuilder.appendParam("is_login", iIsLogin);
        if (mobType == PadScreenShareMobType.CLICK_POP) {
            if (padScreenSharePopClickType != null) {
                value = padScreenSharePopClickType.getValue();
            }
            eventMapBuilderNewBuilder.appendParam("action_type", value);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(mobType.getValue(), eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.screen_cast.mob.PadProjectScreenMobHelper", "com.ss.android.ugc.aweme.pad_impl.screen_cast.mob.PadProjectScreenMobHelper", "mobPadScreenShare", "(Lcom/ss/android/ugc/aweme/pad_impl/screen_cast/mob/PadScreenShareMobType;Ljava/lang/String;Lcom/ss/android/ugc/aweme/pad_impl/screen_cast/mob/PadScreenSharePopClickType;)V", "0");
    }
}
