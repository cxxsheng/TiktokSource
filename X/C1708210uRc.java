package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.AbImDeepSeekModeExp;
import com.ss.android.ugc.aweme.im.abtest.AbImDeepSeekSwitchExp;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708210uRc {
    public final Context LIZ;
    public final String LIZIZ;
    public final FormatLoggerServiceLogic LIZJ;
    public final C1711350uWg LIZLLL;

    public C1708210uRc(Context context, String str, FormatLoggerServiceLogic formatLoggerServiceLogic, C1711350uWg c1711350uWg) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = formatLoggerServiceLogic;
        this.LIZLLL = c1711350uWg;
    }

    public static void LIZIZ(C1708210uRc c1708210uRc, InterfaceC580460Miv taskBuilder, BaseContent baseContent, Map map, InterfaceC1709990uUU interfaceC1709990uUU, Map map2, C1724660us9 c1724660us9) {
        Intrinsics.checkNotNullParameter(taskBuilder, "taskBuilder");
        LIZ(c1708210uRc, baseContent, map, interfaceC1709990uUU, c1724660us9, null, map2, taskBuilder, null, 128);
    }

    public static void LIZ(final C1708210uRc c1708210uRc, final BaseContent baseContent, final Map map, final InterfaceC1709990uUU interfaceC1709990uUU, C1724660us9 c1724660us9, MsgRefInfoWrapper msgRefInfoWrapper, Map map2, InterfaceC580460Miv interfaceC580460Miv, Map map3, int i) {
        final InterfaceC580460Miv interfaceC580460Miv2 = interfaceC580460Miv;
        final Map map4 = map2;
        final MsgRefInfoWrapper msgRefInfoWrapper2 = msgRefInfoWrapper;
        final C1724660us9 c1724660us92 = c1724660us9;
        final Map map5 = null;
        if ((i & 8) != 0) {
            c1724660us92 = null;
        }
        if ((i & 16) != 0) {
            msgRefInfoWrapper2 = null;
        }
        if ((i & 32) != 0) {
            map4 = null;
        }
        if ((i & 64) != 0) {
            interfaceC580460Miv2 = null;
        }
        if ((i & 128) == 0) {
            map5 = map3;
        }
        new C2348771Gq8(c1708210uRc.LIZ, new InterfaceC2348781Gq9() { // from class: X.0uRb
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                Map<String, String> linkedHashMap;
                String aiExt;
                Object value;
                InterfaceC1162704Zy<Map<String, String>> interfaceC1162704ZyDl1;
                C1711350uWg c1711350uWg = this.LIZ.LIZLLL;
                if (c1711350uWg != null && (interfaceC1162704ZyDl1 = c1711350uWg.dl1()) != null) {
                    linkedHashMap = interfaceC1162704ZyDl1.getValue();
                } else {
                    linkedHashMap = null;
                }
                FormatLoggerServiceLogic formatLoggerServiceLogic = this.LIZ.LIZJ;
                if (formatLoggerServiceLogic != null && linkedHashMap != null) {
                    linkedHashMap.put("req_index", String.valueOf(formatLoggerServiceLogic.h + 1));
                    linkedHashMap.put("message_index", String.valueOf(formatLoggerServiceLogic.q + 1));
                }
                Map<String, String> map6 = map5;
                if (map6 != null && linkedHashMap != null) {
                    linkedHashMap.putAll(map6);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                linkedHashMap2.putAll(linkedHashMap);
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ.LIZIZ);
                if (conversationLJII != null) {
                    Map<String, String> ext = conversationLJII.getExt();
                    if (ext == null || (value = ext.get("a:ai_ds_switch")) == null) {
                        value = AbImDeepSeekSwitchExp.LIZ.getValue();
                    }
                    if (Intrinsics.areEqual(value, ProfileManager.VERSION) && ((Boolean) AbImDeepSeekModeExp.LIZ.getValue()).booleanValue()) {
                        linkedHashMap2.put("model_name", "deepseek");
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendMsg aiExt is ");
                BaseContent baseContent2 = baseContent;
                if (baseContent2 != null) {
                    aiExt = baseContent2.getAiExt();
                } else {
                    aiExt = null;
                }
                sb.append(aiExt);
                IMLog.LIZIZ("FormatSendMessageHandler", StringBuilderCache.release(sb));
                BaseContent baseContent3 = baseContent;
                if (baseContent3 != null) {
                    String jSONString = FormatExtensionKtKt.toJSONString(linkedHashMap2);
                    if (jSONString == null) {
                        jSONString = "";
                    }
                    baseContent3.setAiExt(jSONString);
                }
                InterfaceC580460Miv interfaceC580460MivLIZIZ = interfaceC580460Miv2;
                if (interfaceC580460MivLIZIZ == null) {
                    interfaceC580460MivLIZIZ = C1743660vMn.LIZIZ(null);
                }
                Map<String, String> linkedHashMap3 = map4;
                if (linkedHashMap3 == null) {
                    linkedHashMap3 = new LinkedHashMap<>();
                }
                linkedHashMap3.put("a:robot_query_scene", "2");
                BaseContent baseContent4 = baseContent;
                if (baseContent4 != null) {
                    C1717080ufv c1717080ufv = MsgRefInfoWrapper.Companion;
                    MsgRefInfoWrapper msgRefInfoWrapper3 = msgRefInfoWrapper2;
                    c1717080ufv.getClass();
                    C1717080ufv.LJ(baseContent4, msgRefInfoWrapper3);
                }
                BaseContent baseContent5 = baseContent;
                if (baseContent5 != null && baseContent5.hasExternalRef()) {
                    MsgRefInfoWrapper.Companion.getClass();
                    C1717080ufv.LIZ(linkedHashMap3);
                }
                C1743650vMm c1743650vMmLJ = interfaceC580460MivLIZIZ.LJ(this.LIZ.LIZIZ);
                c1743650vMmLJ.LJIIJ(baseContent);
                c1743650vMmLJ.LIZ.LJII = map;
                C1724660us9 c1724660us93 = c1724660us92;
                MsgRefInfoWrapper msgRefInfoWrapper4 = msgRefInfoWrapper2;
                if (true ^ linkedHashMap3.isEmpty()) {
                    c1743650vMmLJ.LIZ.LJFF = linkedHashMap3;
                }
                if (c1724660us93 != null) {
                    c1743650vMmLJ.LJI(c1724660us93);
                }
                if (msgRefInfoWrapper4 != null) {
                    MsgRefInfoWrapper.Companion.getClass();
                    C1717080ufv.LJFF(c1743650vMmLJ, msgRefInfoWrapper4);
                }
                final InterfaceC1709990uUU interfaceC1709990uUU2 = interfaceC1709990uUU;
                interfaceC580460MivLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0uRd
                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LJ(Conversation conversation, List list, Map map7) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZ(Conversation conversation, Message message) {
                        InterfaceC1709990uUU interfaceC1709990uUU3 = interfaceC1709990uUU2;
                        if (interfaceC1709990uUU3 != null) {
                            interfaceC1709990uUU3.LIZ(conversation, message);
                        }
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                        InterfaceC1709990uUU interfaceC1709990uUU3 = interfaceC1709990uUU2;
                        if (interfaceC1709990uUU3 != null) {
                            interfaceC1709990uUU3.LIZIZ(conversation, message, iMError);
                        }
                    }
                });
            }
        }).sendMsg();
    }
}
