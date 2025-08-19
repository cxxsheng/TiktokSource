package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import com.ss.android.ugc.aweme.im.sdk.group.model.GroupAnnouncementExtra;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lgb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553540Lgb {
    public static final String LIZ(Conversation conversation) {
        ChatThemeBg usingBgV3;
        String oid;
        if (!IMChatThemeEntranceSettings.LIZ()) {
            return LJFF(conversation);
        }
        ChatTheme chatThemeLIZ = C548820LXp.LIZ(C0LYA.a, conversation);
        if (chatThemeLIZ == null || (usingBgV3 = chatThemeLIZ.getUsingBgV3()) == null || usingBgV3.isDefaultBg() || (oid = usingBgV3.getOid()) == null) {
            return "";
        }
        return oid;
    }

    public static final GroupAnnouncementExtra LIZIZ(Conversation conversation) {
        Object objLJ;
        String str;
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (str = coreInfo.getExt().get("a:s_notice")) != null) {
            try {
                objLJ = GsonUtil.LJ(GroupAnnouncementExtra.class, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.com8.con35", "ggrann2ex", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
            }
        } else {
            objLJ = null;
        }
        return (GroupAnnouncementExtra) objLJ;
    }

    public static final C558160Lo3 LJ(Conversation conversation) {
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        String str;
        if (conversation == null || (settingInfo = conversation.getSettingInfo()) == null || (ext = settingInfo.getExt()) == null || (str = ext.get("a:background_pictures_uri_v2")) == null || str.length() == 0) {
            return null;
        }
        try {
            return (C558160Lo3) GsonUtil.LJ(C558160Lo3.class, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.con35", "waluit", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("wallpaper uri parse v2 error, e = " + e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final HashSet<String> LIZJ(Conversation conversation) throws NumberFormatException {
        int i;
        int i2;
        int i3;
        HashSet<String> hashSet = new HashSet<>();
        Iterator it = ((LinkedHashMap) ConversationExtKt.LJJLJ(conversation)).entrySet().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Map<String, String> localKV = conversation.getLocalKV();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) entry.getKey());
            sb.append("_badge_count");
            String str = localKV.get(StringBuilderCache.release(sb));
            if (str != null) {
                i3 = Integer.parseInt(str);
            } else {
                i3 = 0;
            }
            Map<String, String> localKV2 = conversation.getLocalKV();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) entry.getKey());
            sb2.append("_read_badge_count");
            String str2 = localKV2.get(StringBuilderCache.release(sb2));
            if (str2 != null) {
                i = Integer.parseInt(str2);
            }
            if (i3 - i > 0) {
                hashSet.add(entry.getKey());
            }
        }
        String str3 = conversation.getLocalKV().get("mention_and_send_by_group_owner_badge_count");
        if (str3 != null) {
            i2 = Integer.parseInt(str3);
        } else {
            i2 = 0;
        }
        String str4 = conversation.getLocalKV().get("mention_and_send_by_group_owner_read_badge_count");
        if (str4 != null) {
            i = Integer.parseInt(str4);
        }
        if (i2 - i > 0) {
            hashSet.add("mentioned_by_user");
        }
        return hashSet;
    }

    public static final String LJFF(Conversation conversation) {
        String str;
        String str2;
        boolean z;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        ConversationSettingInfo settingInfo2;
        Map<String, String> ext2;
        String strLIZIZ = null;
        if (conversation != null && (settingInfo2 = conversation.getSettingInfo()) != null && (ext2 = settingInfo2.getExt()) != null) {
            str = ext2.get("a:background_pictures_uri");
        } else {
            str = null;
        }
        if (conversation != null && (settingInfo = conversation.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null) {
            str2 = ext.get("a:background_pictures_uri_v2");
        } else {
            str2 = null;
        }
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (str == null) {
                return "";
            }
            return str;
        }
        try {
            IMLog.i("wallpaper uri v2 = " + str2 + "，v1 = " + str);
            C558160Lo3 c558160Lo3 = (C558160Lo3) GsonUtil.LJ(C558160Lo3.class, str2);
            if (c558160Lo3 != null) {
                strLIZIZ = c558160Lo3.LIZIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.con35", "waluri", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("wallpaper uri parse v2 error, e = " + e + " v2 = " + str2);
        }
        if (C1748690vUu.LIZ(strLIZIZ)) {
            if (strLIZIZ == null) {
                return "";
            }
            return strLIZIZ;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final String LJI(Conversation conversation) {
        String str;
        String str2;
        boolean z;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        ConversationSettingInfo settingInfo2;
        Map<String, String> ext2;
        String strLIZIZ = null;
        if (conversation != null && (settingInfo2 = conversation.getSettingInfo()) != null && (ext2 = settingInfo2.getExt()) != null) {
            str = ext2.get("a:background_pictures_uri");
        } else {
            str = null;
        }
        if (conversation != null && (settingInfo = conversation.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null) {
            str2 = ext.get("a:background_pictures_uri_v2");
        } else {
            str2 = null;
        }
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (str == null) {
                return "";
            }
            return str;
        }
        try {
            IMLog.i("wallpaper uri v2 = " + str2 + "，v1 = " + str);
            C558160Lo3 c558160Lo3 = (C558160Lo3) GsonUtil.LJ(C558160Lo3.class, str2);
            if (c558160Lo3 != null) {
                strLIZIZ = c558160Lo3.LIZIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.con35", "walurifocom12", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("wallpaper uri parse v2 error, e = " + e + " v2 = " + str2);
        }
        if (C1748690vUu.LIZ(strLIZIZ)) {
            if (strLIZIZ == null) {
                return "";
            }
            return strLIZIZ;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final void LIZLLL(Conversation conversation, Context context) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ConversationExtKt.LJI(context, conversation)) {
            return;
        }
        C1838840xqJ.LIZIZ.LJFF().LJI(conversation, context);
    }
}
