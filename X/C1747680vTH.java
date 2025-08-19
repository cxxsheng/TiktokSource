package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.LruCache;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfFireConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.PetElfTaskListConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.pet.cache.PetInviteCache;
import com.ss.android.ugc.aweme.im.streak.pet.data.PetElfInviteInfoResponse;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vTH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747680vTH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJI() {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            DuxToast.showToast(C1740710vI2.LIZJ(), R.string.__res_0x7f11461a, (Drawable) null);
        } else {
            Task.call(new Callable() { // from class: X.0L1s
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    DuxToast.showToast(C1740710vI2.LIZJ(), R.string.__res_0x7f11461a, (Drawable) null);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0vTJ] */
    public static C1747700vTJ LIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        ?? r2 = new Object() { // from class: X.0vTJ

            @SerializedName("pet_elf_task_settings")
            public PetElfTaskListConfig LIZ;

            @SerializedName("pet_elf_invite_card")
            public JsonObject LIZIZ;

            public final void LIZ(JsonObject jsonObject) {
                this.LIZIZ = jsonObject;
            }

            public final void LIZIZ(PetElfTaskListConfig petElfTaskListConfig) {
                this.LIZ = petElfTaskListConfig;
            }
        };
        LruCache<Long, C1501120p3b> lruCache = PetInviteCache.LIZ;
        r2.LIZ(PetInviteCache.LIZJ(conversation.getConversationShortId()));
        r2.LIZIZ(C1747730vTM.LJI(conversation));
        return r2;
    }

    public static boolean LIZIZ(Conversation conversation, IMUser iMUser) {
        String conversationId;
        int i = C1730140v0z.LIZ;
        Object objValueOf = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        if (!(!C1730140v0z.LIZIZ(conversationId))) {
            return true;
        }
        if (iMUser != null && iMUser.getFollowStatus() == 2) {
            if (conversation == null) {
                return true;
            }
            ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
            String conversationId2 = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(conversationId2);
            if (c15nbLIZLLL != null) {
                objValueOf = c15nbLIZLLL.a;
            }
            if (objValueOf != StreakState.RECOVER) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("zyh ttt isInviteCardInvaild isisInChatRecover ");
            sb.append(true);
            IMLog.LIZ(StringBuilderCache.release(sb));
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("zyh ttt isInviteCardInvaild followStatus ");
        if (iMUser != null) {
            objValueOf = Integer.valueOf(iMUser.getFollowStatus());
        }
        sb2.append(objValueOf);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        return true;
    }

    public static Pair LJFF(int i, JsonObject jsonObject) {
        C1747690vTI c1747690vTI;
        String strLIZ;
        String strLIZ2;
        C1747710vTK c1747710vTK;
        C1747720vTL c1747720vTLLIZ;
        List<C1747690vTI> listLJJLIIIJLJLI;
        C1747690vTI c1747690vTIPrevious;
        List<C1737720vDD> listLIZJ;
        C1737720vDD c1737720vDD;
        PetElfInviteInfoResponse petElfInviteInfoResponse = (PetElfInviteInfoResponse) GsonUtil.LJI(jsonObject, PetElfInviteInfoResponse.class);
        String strLIZ3 = null;
        if (petElfInviteInfoResponse != null && (listLJJLIIIJLJLI = petElfInviteInfoResponse.LJJLIIIJLJLI()) != null) {
            ListIterator<C1747690vTI> listIterator = listLJJLIIIJLJLI.listIterator(listLJJLIIIJLJLI.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    c1747690vTIPrevious = listIterator.previous();
                    if (c1747690vTIPrevious.LIZIZ() == i) {
                        break;
                    }
                } else {
                    c1747690vTIPrevious = null;
                    break;
                }
            }
            c1747690vTI = c1747690vTIPrevious;
            if (c1747690vTI != null && (listLIZJ = c1747690vTI.LIZJ()) != null && (c1737720vDD = (C1737720vDD) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) != null) {
                strLIZ = c1737720vDD.LIZ();
            }
            strLIZ2 = c1747690vTI.LIZ();
            c1747710vTK = (C1747710vTK) GsonUtil.LJII(C1747710vTK.class, strLIZ2);
            if (c1747710vTK != null && (c1747720vTLLIZ = c1747710vTK.LIZ()) != null) {
                strLIZ3 = c1747720vTLLIZ.LIZ();
            }
            return new Pair(strLIZ, strLIZ3);
        }
        c1747690vTI = null;
        strLIZ = null;
        if (c1747690vTI != null) {
            strLIZ2 = c1747690vTI.LIZ();
        } else {
            strLIZ2 = null;
        }
        c1747710vTK = (C1747710vTK) GsonUtil.LJII(C1747710vTK.class, strLIZ2);
        if (c1747710vTK != null) {
            strLIZ3 = c1747720vTLLIZ.LIZ();
        }
        return new Pair(strLIZ, strLIZ3);
    }

    public static void LIZJ(Context context, IMUser iMUser, C970260bFN dataContext, Message message) {
        String strLIZ;
        Boolean bool = Boolean.FALSE;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        C967750bBK c967750bBKLJFF = ImPetElfFireConfig.LIZ().LJFF();
        if (c967750bBKLJFF != null && (strLIZ = c967750bBKLJFF.LIZ()) != null) {
            Conversation conversation = dataContext.LIZ;
            JSONObject jSONObjectLIZ = C1747730vTM.LIZ(iMUser, dataContext, message, bool, bool, "streak_monster_card", null);
            C1747700vTJ c1747700vTJLIZ = LIZ(conversation);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append("&conversation_short_id=");
            sb.append(conversation.getConversationShortId());
            sb.append("&conversation_id=");
            sb.append(conversation.getConversationId());
            sb.append("&enter_from=chat&need_page_config_scene=off_status_streak_monster_invite");
            PlatformAbility.LIZIZ.getHunter().LIZ(context, StringBuilderCache.release(sb), conversation, null, message, GsonUtil.LJIIL(c1747700vTJLIZ), jSONObjectLIZ, null);
        }
    }

    public static void LIZLLL(Context context, IMUser iMUser, C970260bFN dataContext, Message message, Boolean bool, Boolean bool2, String str, Map map) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt PetElfContinueChatUtil openPetElfInviteCardPage enterMethod ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        Conversation conversation = dataContext.LIZ;
        JSONObject jSONObjectLIZ = C1747730vTM.LIZ(iMUser, dataContext, message, bool, bool2, str, map);
        C967750bBK c967750bBKLJI = ImPetElfFireConfig.LIZ().LJI();
        if (c967750bBKLJI != null && (strLIZ = c967750bBKLJI.LIZ()) != null) {
            C1747700vTJ c1747700vTJLIZ = LIZ(conversation);
            IMKevaConfig.Companion.getClass();
            IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
            String string = Long.valueOf(conversation.getConversationShortId()).toString();
            if (string == null) {
                string = "";
            }
            String petElfInviteWaterLine = iMKevaConfigLIZ.getPetElfInviteWaterLine(string);
            Intrinsics.checkNotNullParameter(petElfInviteWaterLine, "<set-?>");
            C1748590vUk.LJIIJ = petElfInviteWaterLine;
            PlatformAbility.LIZIZ.getHunter().LIZ(context, strLIZ, conversation, null, message, GsonUtil.LJIIL(c1747700vTJLIZ), jSONObjectLIZ, null);
        }
    }
}
