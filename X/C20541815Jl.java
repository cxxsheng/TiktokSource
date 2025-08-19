package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.IMSkyEyeMinTimeForSequentialDialogShowSettings;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityConfigParam;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecuritySkyEyeConversationSettingsConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.net.URLEncoder;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.15Jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20541815Jl {
    public static final C20541215Jf LIZ = new C20541215Jf(IMSkyEyeMinTimeForSequentialDialogShowSettings.LIZ());
    public static String LIZIZ = "";

    @JvmStatic
    public static final void LIZ() {
        IMLog.i("SkyEyeDialog finishDialog");
        LIZIZ = "";
    }

    @JvmStatic
    public static final boolean LIZIZ(int i, Activity activity, long j, String interventionCode, String bizScene, ImSecurityInterventionConfig config, Conversation conversation) {
        long conversationShortId;
        long conversationShortId2;
        IMUser iMUserLJIJJLI;
        String uid;
        long conversationShortId3;
        boolean z;
        String strLIZ;
        String string;
        String strLJIIJJI;
        String conversationId;
        String uniqueId;
        boolean z2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(interventionCode, "interventionCode");
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        Intrinsics.checkNotNullParameter(config, "config");
        boolean z3 = true;
        boolean z4 = false;
        if (LIZIZ.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SkyEyeDialog handleUnderAgeProblem, but already doing intervention ");
            sb.append(LIZIZ);
            IMLog.i(StringBuilderCache.release(sb));
            return false;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        if (conversation != null) {
            conversationShortId = conversation.getConversationShortId();
        } else {
            conversationShortId = -1;
        }
        Keva keva = c1754050vdYLJ.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("safe_popup_previous_show_time_");
        sb2.append(conversationShortId);
        long j2 = keva.getLong(StringBuilderCache.release(sb2), 0L);
        if (System.currentTimeMillis() - j2 <= IMSkyEyeMinTimeForSequentialDialogShowSettings.LIZ()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("currentConvPreviousShowTime ");
            sb3.append(j2);
            sb3.append(", minTime ");
            sb3.append(IMSkyEyeMinTimeForSequentialDialogShowSettings.LIZ());
            IMLog.i(StringBuilderCache.release(sb3));
            return false;
        }
        if (i != 1 && i != 2 && i != 3) {
            if (i == 5) {
                Keva keva2 = C1754050vdY.LJ().LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("key_old_man_dialog_show_type_");
                sb4.append(i);
                keva2.storeLong(StringBuilderCache.release(sb4), System.currentTimeMillis());
            }
        } else {
            C1754050vdY.LJ().LJLZ(i);
        }
        C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
        if (conversation != null) {
            conversationShortId2 = conversation.getConversationShortId();
        } else {
            conversationShortId2 = -1;
        }
        Keva keva3 = c1754050vdYLJ2.LIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("safe_popup_previous_show_time_");
        sb5.append(conversationShortId2);
        keva3.storeLong(StringBuilderCache.release(sb5), System.currentTimeMillis());
        if (conversation != null) {
            iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "ImSkyEyeDetector-handleUnderAgeProblem");
        } else {
            iMUserLJIJJLI = null;
        }
        if (iMUserLJIJJLI == null || (uid = iMUserLJIJJLI.getUid()) == null) {
            uid = "";
        }
        LIZIZ = interventionCode;
        ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
        List<ImSecurityConfigParam> listLJIIL = config.LJIIL();
        if (listLJIIL != null) {
            for (ImSecurityConfigParam imSecurityConfigParam : listLJIIL) {
                if (imSecurityConfigParam != null && (strLIZ = imSecurityConfigParam.LIZ()) != null) {
                    if (conversation == null || (string = Long.valueOf(conversation.getConversationShortId()).toString()) == null) {
                        string = "";
                    }
                    z4 = z4;
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(strLIZ, "{conv_short_id}", string, z4, 4, (Object) null), "{opposite_uid}", uid, z4, 4, (Object) null);
                    try {
                        JsonObject jsonObject = new JsonObject();
                        if (conversation != null) {
                            conversationId = conversation.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        jsonObject.addProperty("conversation_id", conversationId);
                        if (iMUserLJIJJLI != null) {
                            uniqueId = iMUserLJIJJLI.getUniqueId();
                        } else {
                            uniqueId = null;
                        }
                        jsonObject.addProperty("unique_id", uniqueId);
                        if (iMUserLJIJJLI != null && iMUserLJIJJLI.isBlock() == z3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        jsonObject.addProperty("is_blocked", Boolean.valueOf(z2));
                        strLJIIJJI = GsonUtil.LJIIJJI(jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.ims4", "hund2agepro18", "java/lang/Exception", ProfileManager.VERSION);
                        z4 = false;
                        C559630LqQ.LJI(e, false, false, 12);
                        strLJIIJJI = "";
                    }
                    String strEncode = URLEncoder.encode(strLJIIJJI, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                    imSecurityConfigParam.LIZJ(StringsKt__StringsJVMKt.replace$default(strReplace$default, "{extra}", strEncode, z4, 4, (Object) null));
                }
                z3 = true;
            }
        }
        ImSecuritySkyEyeConversationSettingsConfig imSecuritySkyEyeConversationSettingsConfig = new ImSecuritySkyEyeConversationSettingsConfig(interventionCode, String.valueOf(j), "");
        if (conversation != null) {
            conversationShortId3 = conversation.getConversationShortId();
            if (conversation.isGroupChat()) {
                z = true;
            }
            iLegacyServiceLJFF.LJJJJIZL(activity, interventionCode, bizScene, config, imSecuritySkyEyeConversationSettingsConfig, uid, conversationShortId3, z, null, "under_age");
            return true;
        }
        conversationShortId3 = -1;
        z = false;
        iLegacyServiceLJFF.LJJJJIZL(activity, interventionCode, bizScene, config, imSecuritySkyEyeConversationSettingsConfig, uid, conversationShortId3, z, null, "under_age");
        return true;
    }
}
