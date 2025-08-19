package X;

import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.PetElfTaskListConfig;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS115S1200000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vTM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747730vTM {
    public static final MutableLiveData<C1705700uNZ> LIZ;
    public static final MutableLiveData LIZIZ;

    static {
        MutableLiveData<C1705700uNZ> mutableLiveData = new MutableLiveData<>();
        LIZ = mutableLiveData;
        LIZIZ = mutableLiveData;
    }

    public static String LJ(C15NB data) {
        C1747810vTU c1747810vTU;
        Intrinsics.checkNotNullParameter(data, "data");
        C1747820vTV c1747820vTV = data.i;
        if (c1747820vTV != null && (c1747810vTU = c1747820vTV.LIZ) != null) {
            String strLIZIZ = c1747810vTU.LIZIZ();
            String strLIZJ = c1747810vTU.LIZJ();
            if (strLIZIZ != null && strLIZIZ.length() != 0 && strLIZJ != null && strLIZJ.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZIZ);
                sb.append(':');
                sb.append(strLIZJ);
                return StringBuilderCache.release(sb);
            }
        }
        return null;
    }

    public static PetElfTaskListConfig LJI(Conversation conversation) {
        IBusinessData iBusinessDataLJJJJLL = C1754270vdu.LIZIZ().LJJJJLL("pet_elf_task", new C1730100v0v(conversation, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 65534));
        if (iBusinessDataLJJJJLL instanceof PetElfTaskListConfig) {
            return (PetElfTaskListConfig) iBusinessDataLJJJJLL;
        }
        return null;
    }

    public static String LJFF(C15NB streakBizData) {
        String strLIZ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(streakBizData, "streakBizData");
        C1747820vTV c1747820vTV = streakBizData.i;
        if (c1747820vTV != null) {
            strLIZ = c1747820vTV.LIZ();
        } else {
            strLIZ = null;
        }
        C1747820vTV c1747820vTV2 = streakBizData.i;
        if (c1747820vTV2 != null) {
            strLIZIZ = c1747820vTV2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        String str = streakBizData.c;
        if (strLIZ == null || strLIZ.length() == 0 || strLIZIZ == null || strLIZIZ.length() == 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(':');
        sb.append(strLIZIZ);
        sb.append(':');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static JSONObject LIZJ(C970260bFN c970260bFN) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, String> mapEmptyMap = c970260bFN.LIZIZ.f4172m;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            for (Map.Entry<String, String> entry : mapEmptyMap.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            Map<String, String> map = c970260bFN.LIZIZ.f4172m;
            String str5 = "";
            if (map == null || (str = map.get("a:consecutive_chat")) == null) {
                str = "";
            }
            jSONObject.put("consecutive_chat", str);
            Map<String, String> map2 = c970260bFN.LIZIZ.f4172m;
            if (map2 == null || (str2 = map2.get("a:consecutive_chat_data")) == null) {
                str2 = "";
            }
            jSONObject.put("consecutive_chat_data", str2);
            Map<String, String> map3 = c970260bFN.LIZIZ.f4172m;
            if (map3 == null || (str3 = map3.get("a:pet_elf_parenting")) == null) {
                str3 = "";
            }
            jSONObject.put("pet_elf_parenting", str3);
            Map<String, String> map4 = c970260bFN.LIZIZ.f4172m;
            if (map4 != null && (str4 = map4.get("a:pet_elf_ids")) != null) {
                str5 = str4;
            }
            jSONObject.put("pet_elf_ids", str5);
            jSONObject.put("streak_status", C1750640vY3.LIZJ(c970260bFN.LIZIZ.a));
            jSONObject.put("streak_monster_status", C20553215Nv.LIZIZ.LJIJI(c970260bFN.LIZ.getConversationId()).getSecond().intValue());
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.uti.pet1", "gcon3petext1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZLLL(X.C970260bFN r11) throws org.json.JSONException {
        /*
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            X.15NB r0 = r11.LIZIZ
            java.lang.String r5 = LJFF(r0)
            r4 = 1
            r7 = 0
            if (r5 == 0) goto L97
            int r0 = r5.length()
            if (r0 == 0) goto L97
            r2 = 0
        L16:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "zyh ttt 火花宠物挂件 getConversationPetInfo info"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " needShowHide"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            if (r5 == 0) goto L71
            java.lang.String r0 = ":"
            java.lang.String[] r6 = new java.lang.String[]{r0}
            r9 = 6
            r10 = 0
            r8 = r7
            java.util.List r5 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)
            if (r5 == 0) goto L71
            int r1 = r5.size()
            r0 = 3
            if (r1 != r0) goto L71
            r0 = 2
            java.lang.Object r1 = r5.get(r0)
            java.lang.String r0 = "noValue"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L94
            if (r2 == 0) goto L85
            java.lang.String r2 = "hide"
        L5a:
            java.lang.String r1 = "pet_id"
            java.lang.Object r0 = r5.get(r7)
            r3.put(r1, r0)
            java.lang.String r1 = "stage"
            java.lang.Object r0 = r5.get(r4)
            r3.put(r1, r0)
            java.lang.String r0 = "color"
            r3.put(r0, r2)
        L71:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "zyh ttt 火花宠物挂件 getConversationPetInfo result"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            return r3
        L85:
            X.15NB r2 = r11.LIZIZ
            com.ss.android.ugc.aweme.im.streak.constant.StreakState r1 = r2.a
            com.ss.android.ugc.aweme.im.streak.constant.StreakState r0 = com.ss.android.ugc.aweme.im.streak.constant.StreakState.RECOVER
            if (r1 == r0) goto L94
            com.ss.android.ugc.aweme.im.streak.constant.StreakState r0 = com.ss.android.ugc.aweme.im.streak.constant.StreakState.GRAY
            if (r1 == r0) goto L94
            java.lang.String r2 = r2.c
            goto L5a
        L94:
            java.lang.String r2 = "disable"
            goto L5a
        L97:
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r2 = X.C1750190vXK.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r11.LIZ
            long r0 = r0.getConversationShortId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r5 = r2.getPetELfConvLastPetInfo(r0)
            r2 = 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1747730vTM.LIZLLL(X.0bFN):org.json.JSONObject");
    }

    public static void LJIIIZ(Activity activity, Conversation conversation, String str) {
        String str2;
        if (activity != null && conversation != null) {
            if (Intrinsics.areEqual(str, "click_at")) {
                str2 = "ai_pet_elf_at";
            } else if (Intrinsics.areEqual(str, "scene_conversation")) {
                str2 = "ai_pet_elf_avatar";
            } else {
                str2 = "unknown";
            }
            ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            StreakDataRepository.LJ(conversationId, new ALambdaS115S1200000_34(activity, conversation, str2, 10));
        }
    }

    public static boolean LJIIIIZZ(Conversation conversation, C15NB data, boolean z, boolean z2) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!C1755000vf5.LIZ(conversation) && z2) {
            IMLog2.LJIIJ(IMModuleTag.STREAK, "zyh ttt continue_chat_isOpen close", null);
            return true;
        }
        IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "isConvPetInvild");
        if (iMUserLJIJJLI != null && iMUserLJIJJLI.getFollowStatus() == 2) {
            if (z && C1750640vY3.LIZ(data.a)) {
                IMModuleTag iMModuleTag = IMModuleTag.STREAK;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("zyh ttt 火花消失了 ");
                sb.append(data);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (!z2) {
                    int i = C1730140v0z.LIZ;
                    if (C1730140v0z.LIZIZ(conversation.getConversationId())) {
                    }
                }
                return true;
            }
            return false;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.STREAK;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("zyh ttt BaseFlamePetSynopsisCardViewHolder followStatus ");
        if (iMUserLJIJJLI != null) {
            numValueOf = Integer.valueOf(iMUserLJIJJLI.getFollowStatus());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        return true;
    }

    public static JSONObject LJII(boolean z, boolean z2, C1748590vUk c1748590vUk, C970260bFN dataContext, int i) {
        long j;
        Object objValueOf;
        String str;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            c1748590vUk = null;
        }
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("conversation_ext", LIZJ(dataContext));
            if (z) {
                if (z2) {
                    str = "left";
                } else {
                    str = "right";
                }
                jSONObject.put("onside", str);
            }
            jSONObject.put("pet_info", LIZLLL(dataContext));
            JSONObject jSONObject2 = new JSONObject();
            long j2 = 0;
            if (c1748590vUk != null) {
                j = c1748590vUk.LIZJ;
            } else {
                j = 0;
            }
            jSONObject2.put("client_ext_update_time", j);
            if (c1748590vUk != null) {
                j2 = c1748590vUk.LJFF;
            }
            jSONObject2.put("client_achieve_update_time", j2);
            jSONObject.put("update_time", jSONObject2);
            if (c1748590vUk != null) {
                objValueOf = Integer.valueOf(c1748590vUk.LJI);
            } else {
                objValueOf = "";
            }
            jSONObject.put("update_reason", objValueOf);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.uti.pet1", "gwidclid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IMLog.LIZ("zyh ttt getWidgetClientData " + jSONObject);
        return jSONObject;
    }

    public static JSONObject LIZ(IMUser iMUser, C970260bFN dataContext, Message message, Boolean bool, Boolean bool2, String str, Map map) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        JSONObject jSONObjectLIZIZ = LIZIZ(1, dataContext, message, bool, bool2, str, iMUser);
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObjectLIZIZ.put((String) entry.getKey(), entry.getValue());
            }
        }
        return jSONObjectLIZIZ;
    }

    public static JSONObject LIZIZ(int i, C970260bFN dataContext, Message message, Boolean bool, Boolean bool2, String str, IMUser iMUser) throws JSONException {
        int i2;
        String content;
        C1747810vTU c1747810vTU;
        C1747750vTO c1747750vTO;
        Map<String, C1747750vTO> mapLIZ;
        Map<String, C1747750vTO> mapLIZ2;
        C1747750vTO c1747750vTO2;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZIZ3;
        Map<String, C1747750vTO> mapLIZ3;
        String strLIZIZ4;
        String strLIZIZ5;
        String string;
        JSONObject jSONObjectOrNull;
        String str2;
        IMUser iMUserLJIJJ = iMUser;
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        int i3 = 0;
        boolean z = false;
        String str3 = "0";
        if (i != 1) {
            if (i != 2) {
                return new JSONObject();
            }
            JSONObject jSONObject = new JSONObject();
            Map<String, String> mapEmptyMap = dataContext.LIZIZ.f4172m;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            for (Map.Entry<String, String> entry : mapEmptyMap.entrySet()) {
                String key = entry.getKey();
                Object jSONObjectOrNull2 = StringExt_androidKt.toJSONObjectOrNull(entry.getValue());
                if (jSONObjectOrNull2 == null) {
                    jSONObjectOrNull2 = entry.getValue();
                }
                jSONObject.put(key, jSONObjectOrNull2);
            }
            jSONObject.put("enter_from", C1747460vSv.LIZ(dataContext.LIZ));
            jSONObject.put("enter_method", str);
            int i4 = C1730140v0z.LIZ;
            if (C1730140v0z.LIZ(dataContext.LIZ.getConversationId())) {
                str3 = ProfileManager.VERSION;
            }
            jSONObject.put("is_b_account_conv", str3);
            Pair<Integer, Integer> pairLJIJI = C20553215Nv.LIZIZ.LJIJI(dataContext.LIZ.getConversationId());
            jSONObject.put("streak_status", pairLJIJI.getFirst().intValue());
            jSONObject.put("streak_monster_status", pairLJIJI.getSecond().intValue());
            if (C1730140v0z.LIZ == 0) {
                z = true;
            }
            jSONObject.put("user_streak_enable", z);
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        Conversation conversation = dataContext.LIZ;
        if (iMUserLJIJJ == null && (iMUserLJIJJ = ConversationExtKt.LJIJJ(conversation, "IMHunterDataUtils")) == null) {
            iMUserLJIJJ = ConversationExtKt.LJIJJLI(conversation, "IMHunterDataUtils");
        }
        try {
            if (C1747680vTH.LIZIZ(conversation, iMUserLJIJJ)) {
                jSONObject2.put("invaild", 1);
            }
            String strLIZ = C1747460vSv.LIZ(conversation);
            jSONObject2.put("enter_method", str);
            jSONObject2.put("enter_from", strLIZ);
            if (C1755000vf5.LIZ(conversation)) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject2.put("consecutive_chat_switch_status", i2);
            C1747750vTO c1747750vTO3 = null;
            String strLIZ2 = null;
            Integer numValueOf = null;
            String uid = null;
            c1747750vTO3 = null;
            if (message == null) {
                content = null;
            } else {
                content = message.getContent();
            }
            FlamePetSynopsisContent flamePetSynopsisContent = (FlamePetSynopsisContent) GsonUtil.LJII(FlamePetSynopsisContent.class, content);
            C15NB c15nb = dataContext.LIZIZ;
            C1747820vTV c1747820vTV = c15nb.i;
            if (c1747820vTV != null) {
                c1747810vTU = c1747820vTV.LIZ;
            } else {
                c1747810vTU = null;
            }
            if (LJ(c15nb) != null) {
                if (c1747810vTU == null) {
                    strLIZIZ4 = null;
                } else {
                    strLIZIZ4 = c1747810vTU.LIZIZ();
                }
                if (!Intrinsics.areEqual(strLIZIZ4, "0")) {
                    if (c1747810vTU != null) {
                        strLIZIZ5 = c1747810vTU.LIZIZ();
                    } else {
                        strLIZIZ5 = null;
                    }
                    if (flamePetSynopsisContent == null) {
                        string = null;
                    } else {
                        string = Integer.valueOf(flamePetSynopsisContent.getPetId()).toString();
                    }
                    if (Intrinsics.areEqual(strLIZIZ5, string)) {
                        Map<String, String> map = dataContext.LIZIZ.f4172m;
                        if (map != null && (str2 = map.get("a:pet_elf_parenting")) != null) {
                            jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str2);
                        } else {
                            jSONObjectOrNull = null;
                        }
                        jSONObject2.put("a:pet_elf_parenting", jSONObjectOrNull);
                    }
                }
            }
            Boolean bool3 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool3)) {
                jSONObject2.put("is_sender", 1);
                if (c1747810vTU != null && (mapLIZ3 = c1747810vTU.LIZ()) != null) {
                    c1747750vTO2 = mapLIZ3.get(PlatformAbility.LIZIZ.getAccount().getCurUser().getUid());
                } else {
                    c1747750vTO2 = null;
                }
                if (c1747750vTO2 != null) {
                    strLIZIZ = c1747750vTO2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (c1747810vTU != null) {
                    strLIZIZ2 = c1747810vTU.LIZIZ();
                } else {
                    strLIZIZ2 = null;
                }
                if (strLIZIZ != null && strLIZIZ2 != null && !Intrinsics.areEqual(strLIZIZ, strLIZIZ2)) {
                    if (c1747750vTO2 == null) {
                        strLIZIZ3 = null;
                    } else {
                        strLIZIZ3 = c1747750vTO2.LIZIZ();
                    }
                    jSONObject2.put("pet_id", strLIZIZ3);
                    if (c1747750vTO2 != null) {
                        strLIZ2 = c1747750vTO2.LIZ();
                    }
                    jSONObject2.put("cancel_invite_message_id", strLIZ2);
                }
            } else if (message != null) {
                if (flamePetSynopsisContent != null) {
                    numValueOf = Integer.valueOf(flamePetSynopsisContent.getPetId());
                }
                jSONObject2.put("pet_id", numValueOf);
                if (message.isSelf()) {
                    i3 = 1;
                }
                jSONObject2.put("is_sender", i3);
            } else {
                if (c1747810vTU != null && (mapLIZ2 = c1747810vTU.LIZ()) != null) {
                    c1747750vTO = mapLIZ2.get(PlatformAbility.LIZIZ.getAccount().getCurUser().getUid());
                } else {
                    c1747750vTO = null;
                }
                if (c1747810vTU != null && (mapLIZ = c1747810vTU.LIZ()) != null) {
                    if (iMUserLJIJJ != null) {
                        uid = iMUserLJIJJ.getUid();
                    }
                    c1747750vTO3 = mapLIZ.get(uid);
                }
                if (Intrinsics.areEqual(bool2, bool3) && c1747750vTO == null) {
                    jSONObject2.put("is_sender", 1);
                } else if (c1747750vTO != null) {
                    jSONObject2.put("pet_id", c1747750vTO.LIZIZ());
                    jSONObject2.put("is_sender", 1);
                    jSONObject2.put("cancel_invite_message_id", c1747750vTO.LIZ());
                } else if (c1747750vTO3 != null) {
                    jSONObject2.put("pet_id", c1747750vTO3.LIZIZ());
                    jSONObject2.put("is_sender", 0);
                }
            }
            IMLog.i("zyh ttt getInviteCardExt " + jSONObject2);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.uti.PetInviteUtil", "ginv3carext1", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject2;
        }
    }
}
