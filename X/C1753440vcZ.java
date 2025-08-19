package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.model.GroupAnnouncementExtra;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.FloatingBarItemEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0vcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753440vcZ {
    public static final C1753440vcZ LIZ;

    static {
        C1753440vcZ c1753440vcZ = new C1753440vcZ();
        LIZ = c1753440vcZ;
        EventBusWrapper.register(c1753440vcZ);
    }

    public static GroupAnnouncementExtra LIZ(Conversation conversation) {
        String notice;
        String str;
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        Object objLJ = null;
        if (coreInfo != null && (notice = coreInfo.getNotice()) != null && notice.length() != 0 && (str = coreInfo.getExt().get("a:s_notice")) != null) {
            try {
                objLJ = GsonUtil.LJ(GroupAnnouncementExtra.class, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.ut.gro15", "ggrann2ex", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
            }
        }
        return (GroupAnnouncementExtra) objLJ;
    }

    public static void LIZIZ(Conversation conversation) {
        Map linkedHashMap;
        long jLongValue;
        Long longOrNull;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        IMLog2.LJIIJ(IMModuleTag.GROUP_ANNOUNCE_HINT, "markGroupAnnouncementRead(conversation)", null);
        GroupAnnouncementExtra groupAnnouncementExtraLIZ = LIZ(conversation);
        if (groupAnnouncementExtraLIZ == null) {
            return;
        }
        ConversationSettingInfo settingInfo = conversation.getSettingInfo();
        if (settingInfo == null || (ext = settingInfo.getExt()) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(ext)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        long updateTime = groupAnnouncementExtraLIZ.getUpdateTime();
        String str = (String) linkedHashMap.get("a:s_last_read_group_notice_time");
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        LIZJ(conversation, updateTime, jLongValue, linkedHashMap);
    }

    @Subscribe
    public final void markGroupAnnounceRead(FloatingBarItemEvent floatingBarEvent) {
        String str;
        Long longOrNull;
        Map linkedHashMap;
        long jLongValue;
        Long longOrNull2;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(floatingBarEvent, "floatingBarEvent");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_ANNOUNCE_HINT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("floatingBarEvent(");
        sb.append(floatingBarEvent);
        sb.append(')');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (floatingBarEvent.getOpt() == 1 || floatingBarEvent.getOpt() == 2) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(floatingBarEvent.getCid());
            if (conversationLJII == null) {
                IMLog2.LIZJ(iMModuleTag, "markGroupAnnounceRead conversation is null");
                return;
            }
            Map<String, String> extra = floatingBarEvent.getBarModel().getExtra();
            if (extra != null && (str = extra.get("update_time")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                ConversationSettingInfo settingInfo = conversationLJII.getSettingInfo();
                if (settingInfo == null || (ext = settingInfo.getExt()) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(ext)) == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                String str2 = (String) linkedHashMap.get("a:s_last_read_group_notice_time");
                if (str2 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                    jLongValue = longOrNull2.longValue();
                } else {
                    jLongValue = 0;
                }
                LIZJ(conversationLJII, longOrNull.longValue(), jLongValue, linkedHashMap);
                return;
            }
            IMLog2.LIZJ(iMModuleTag, "markGroupAnnounceRead updateTime is null");
        }
    }

    public static void LIZJ(Conversation conversation, long j, long j2, Map map) {
        Long lValueOf = Long.valueOf(j);
        if (lValueOf.longValue() > j2 && 1 != 0) {
            long jLongValue = lValueOf.longValue();
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_ANNOUNCE_HINT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("markGroupAnnounceRead updateTime(");
            sb.append(j);
            sb.append(") > lastReadTime(");
            sb.append(j2);
            sb.append(')');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            map.put("a:s_last_read_group_notice_time", String.valueOf(jLongValue));
            ConversationSettingInfo settingInfo = conversation.getSettingInfo();
            if (settingInfo != null) {
                settingInfo.setExt(map);
            }
            ConversationExtKt.LLLII(conversation, "a:s_last_read_group_notice_time", String.valueOf(jLongValue), true);
            ConversationExtKt.LLLIIII(conversation, "a:s_last_read_group_notice_time", String.valueOf(jLongValue), new IRequestListener<Conversation>() { // from class: X.0Ji0
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation2) {
                }
            });
            return;
        }
        IMLog2.LJIIL(IMModuleTag.GROUP_ANNOUNCE_HINT, "markGroupAnnounceRead updateTime = lastReadTime");
    }
}
