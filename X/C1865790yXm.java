package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushTimeOptSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2Delegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865790yXm {
    public static final C1865790yXm LIZ = new C1865790yXm();
    public static boolean LIZIZ = true;

    public static boolean LJ() {
        return NotificationManager.LIZ().LJJJ(C1740710vI2.LJ(), Boolean.FALSE);
    }

    public static boolean LJFF() {
        return NotificationManager.LIZ().LJJJJJ(C1740710vI2.LJ());
    }

    public static boolean LJI() {
        C1740710vI2.LJ();
        return NotificationManager.LIZ().LJJIIJZLJL();
    }

    public static boolean LJIIIIZZ() {
        return NotificationManager.LIZ().LJJIL(C1740710vI2.LJ());
    }

    public static boolean LJIIIZ() {
        return NotificationManager.LIZ().LJJIII(C1740710vI2.LJ());
    }

    public static boolean LJIIJJI() {
        return NotificationManager.LIZ().LJJJJLL(C1740710vI2.LJ());
    }

    public static boolean LJIIL() {
        return NotificationManager.LIZ().LJJJLL(C1740710vI2.LJ());
    }

    public static boolean LJIILJJIL() {
        return PlatformAbility.LIZIZ.getApplication().isNightMode();
    }

    public static Activity LIZJ() {
        Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
        while (it.hasNext()) {
            Activity activity = (Activity) it.next();
            if (LJIILIIL(activity)) {
                return activity;
            }
        }
        return null;
    }

    public static boolean LIZLLL() {
        if (PlatformAbility.LIZIZ.getSplashAd().LIZIZ() && !((Boolean) ImPushTimeOptSetting.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJII() {
        Activity activityLJ = C1740710vI2.LJ();
        if (NotificationManager.LIZ().LJIIL(activityLJ) || NotificationManager.LIZ().LJJIII(activityLJ) || NotificationManager.LIZ().LJJIL(activityLJ) || NotificationManager.LIZ().LJJIIJZLJL()) {
            return true;
        }
        return false;
    }

    public static void LJIILL() {
        if (TextUtils.isEmpty("milestone_card")) {
            C1726060uuP.LIZIZ("aweme://videoRecord/live?record_tab_only", "jump_open_live_page_empty");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://videoRecord/live?record_tab_only&source_params={enter_from:");
        sb.append("milestone_card");
        sb.append('}');
        C1726060uuP.LIZIZ(StringBuilderCache.release(sb), "jump_open_live_page");
    }

    public static void LJIJI() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeNotice().setNoticeUnReadCount(platformAbility.getSocialNotice().LJJJJJ(), 0, true);
        IMLog2.INSTANCE.getDelegate().logPostUnread(platformAbility.getSocialNotice().LJJJJJ(), 0, "postCreateGroupPromptUnreadCount");
        platformAbility.getAwemeNotice().LJJIJIL(platformAbility.getSocialNotice().LJJJJJ(), 0);
    }

    public static void LJIJJ() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJIIZILJ().getClass();
        platformAbility.getAwemeNotice().setNoticeUnReadCount(platformAbility.getSocialNotice().LJJIJL(), 0, true);
        IMLog2.INSTANCE.getDelegate().logPostUnread(platformAbility.getSocialNotice().LJJIJL(), 0, "postEnterGroupReviewUnreadCount");
        platformAbility.getAwemeNotice().LJJIJIL(platformAbility.getSocialNotice().LJJIJL(), 0);
    }

    public static boolean LJIILIIL(Activity activity) {
        return PlatformAbility.LIZIZ.getAwemeMain().isMainActivity(activity);
    }

    public static void LIZIZ(Context context) {
        if (context != null) {
            PlatformAbility.LIZIZ.getFriends().LJJII(context, 0, "message", "message", "", null);
        }
    }

    public final boolean LIZ(boolean z) {
        if (LIZLLL() || LJIIJ(null, z)) {
            return false;
        }
        return true;
    }

    public static void LJIJ(int i) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1861440yQl awemeNotice = platformAbility.getAwemeNotice();
        platformAbility.getSocialNotice().LJLJJL();
        awemeNotice.setNoticeUnReadCount(99201, i, true);
        IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
        platformAbility.getSocialNotice().LJLJJL();
        delegate.logPostUnread(99201, i, "postCSBBoxUnreadCount");
        InterfaceC1861440yQl awemeNotice2 = platformAbility.getAwemeNotice();
        platformAbility.getSocialNotice().LJLJJL();
        awemeNotice2.LJJIJIL(99201, i);
    }

    public static void LJIL(int i) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeNotice().setNoticeUnReadCount(platformAbility.getSocialNotice().LJJIII(), i, true);
        IMLog2.INSTANCE.getDelegate().logPostUnread(platformAbility.getSocialNotice().LJJIII(), i, "postWorkBenchUnreadCount");
        platformAbility.getAwemeNotice().LJJIJIL(platformAbility.getSocialNotice().LJJIII(), i);
    }

    public static boolean LJIIJ(Activity activity, boolean z) {
        if (activity == null) {
            activity = C1740710vI2.LJ();
        }
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        if (iNotificationManagerLIZ.LJII(activity) || iNotificationManagerLIZ.LJJIII(activity)) {
            return true;
        }
        if ((!z && iNotificationManagerLIZ.LJJJ(activity, Boolean.FALSE)) || iNotificationManagerLIZ.LJJIL(activity) || iNotificationManagerLIZ.LJIIIIZZ(activity) || iNotificationManagerLIZ.LJIILIIL(activity)) {
            return true;
        }
        return false;
    }

    public static void LJIILLIIL(AnonymousClass1677 poiBean, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(poiBean, "poiBean");
        String strLJJ = C1854550yFe.LJJ(sessionInfo);
        String strLJJIII = C1854550yFe.LJJIII(sessionInfo);
        String strLJJIIJZLJL = C1854550yFe.LJJIIJZLJL(sessionInfo);
        String strLJJII = C1854550yFe.LJJII(sessionInfo);
        InterfaceC1854590yFi poi = PlatformAbility.LIZIZ.getPoi();
        Intrinsics.checkNotNull(strLJJ);
        Intrinsics.checkNotNull(strLJJIII);
        Intrinsics.checkNotNull(strLJJIIJZLJL);
        Intrinsics.checkNotNull(strLJJII);
        poi.LIZIZ(poiBean, strLJJ, strLJJIII, strLJJIIJZLJL, strLJJII);
    }

    public static void LJIJJLI(int i, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeNotice().setNoticeUnReadCount(platformAbility.getSocialNotice().LJJJLIIL(), i, true);
        IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
        int iLJJJLIIL = platformAbility.getSocialNotice().LJJJLIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postFlowUnreadCount ");
        sb.append(scene);
        delegate.logPostUnread(iLJJJLIIL, i, StringBuilderCache.release(sb));
        platformAbility.getAwemeNotice().LJJIJIL(platformAbility.getSocialNotice().LJJJLIIL(), i);
    }

    public static void LJIIZILJ(Context context, String str, String str2, String str3, String str4, SessionInfo sessionInfo, Bundle bundle, Object obj) {
        String conversationId;
        String string;
        String string2;
        Bundle bundle2;
        String string3;
        String string4;
        User user = new User();
        user.setUid(str);
        user.setSecUid(str2);
        if (str3 != null) {
            user.setBroadcasterRoomId(Long.parseLong(str3));
        }
        if (context == null) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        String strLJJ = C1854550yFe.LJJ(sessionInfo);
        if (StringsKt__StringsKt.isBlank(strLJJ)) {
            if (bundle != null && (string4 = bundle.getString("chat_type")) != null) {
                jsonObject.addProperty("chat_type", string4);
            }
        } else {
            jsonObject.addProperty("chat_type", strLJJ);
        }
        jsonObject.addProperty("group_type", C1854550yFe.LJJIII(sessionInfo));
        jsonObject.addProperty("private_type", C1854550yFe.LJJIIJZLJL(sessionInfo));
        String string5 = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        jsonObject.addProperty("conversation_id", conversationId);
        jsonObject.addProperty("group_chat_owner_id", C1854550yFe.LJJIFFI(sessionInfo));
        jsonObject.addProperty("group_owner_type", C1854550yFe.LJJII(sessionInfo));
        if (bundle == null || (string = bundle.getString("ecom_info")) == null) {
            string = "introduce_info";
        }
        jsonObject.addProperty("ecom_info", string);
        String str5 = "";
        if (bundle == null || (string2 = bundle.getString("coupon_type")) == null) {
            string2 = "";
        }
        jsonObject.addProperty("coupon_type", string2);
        if (bundle != null) {
            String string6 = bundle.getString("life_extra_info");
            if (string6 != null) {
                jsonObject.addProperty("life_extra_info", string6);
            }
            String string7 = bundle.getString(PlatformAbility.LIZIZ.getLive().LJIIIZ());
            if (string7 != null) {
                str5 = string7;
            }
        }
        jsonObject.addProperty("from_user_id", str5);
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        bundle2.putString(platformAbility.getLive().LJIILIIL(), jsonObject.toString());
        bundle2.putString(platformAbility.getLive().LJIL(), jsonObject.toString());
        InterfaceC1858670yMI live = platformAbility.getLive();
        if (bundle != null) {
            string5 = bundle.getString(platformAbility.getLive().LJIIIZ());
            string3 = bundle.getString("from_request_id");
        } else {
            string3 = null;
        }
        live.LJJII(context, user, bundle2, "chat", str4, string5, string3, obj);
    }
}
