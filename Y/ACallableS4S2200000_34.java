package Y;

import X.C0MPA;
import X.C1710920uVz;
import X.C1710930uW0;
import X.C1717280ugF;
import X.C1723450uqC;
import X.C1730230v18;
import X.C1736770vBg;
import X.C1736990vC2;
import X.C1740710vI2;
import X.C1855070yGU;
import X.C1866710yZG;
import X.C20437114rG;
import X.InterfaceC557060LmH;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources;
import com.ss.android.ugc.aweme.im.abtest.IMLazyDownloadResources;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.SingleEnterpriseUserServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.im.fps.ActionType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ACallableS4S2200000_34 implements Callable {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS4S2200000_34 aCallableS4S2200000_34) {
        SingleEnterpriseUserServiceLogic singleEnterpriseUserServiceLogic = (SingleEnterpriseUserServiceLogic) aCallableS4S2200000_34.l2;
        String str = aCallableS4S2200000_34.s0;
        String str2 = aCallableS4S2200000_34.s1;
        OfflineInfo offlineInfo = (OfflineInfo) aCallableS4S2200000_34.l3;
        singleEnterpriseUserServiceLogic.getClass();
        SystemContent systemContent = new SystemContent();
        systemContent.setType(114);
        systemContent.setTips(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113ee0));
        SystemContent.Key key = new SystemContent.Key();
        key.setAction(4);
        key.setLink("enterprise_user_notice");
        key.setKey(ProfileManager.VERSION);
        key.setName(offlineInfo.getText());
        key.setExtra(MapsKt__MapsKt.mapOf(new Pair("uid", str), new Pair("sec_uid", str2), new Pair("open_url", offlineInfo.getAction()), new Pair("company_name", offlineInfo.getText()), new Pair("conversation_id", singleEnterpriseUserServiceLogic.d.getConversationId())));
        systemContent.setTemplate(new SystemContent.Key[]{key});
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(singleEnterpriseUserServiceLogic.d.getConversationId());
        if (conversationLJII != null) {
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
            builderLIZ.conversation(conversationLJII);
            builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
            builderLIZ.msgType(1);
            Message messageBuild = builderLIZ.build();
            messageBuild.setMsgStatus(2);
            messageBuild.putLocalCache(-1, Boolean.TRUE);
            C1736770vBg.LIZ(messageBuild, null, null, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS4S2200000_34 aCallableS4S2200000_34) {
        List<CommonResources> list = (List) aCallableS4S2200000_34.l2;
        String str = aCallableS4S2200000_34.s0;
        C1736990vC2 c1736990vC2 = (C1736990vC2) aCallableS4S2200000_34.l3;
        String str2 = aCallableS4S2200000_34.s1;
        for (CommonResources commonResources : list) {
            if (commonResources.LIZIZ(str)) {
                c1736990vC2.getClass();
                boolean zLIZ = false;
                if (IMLazyDownloadResources.LIZ() && (Intrinsics.areEqual(commonResources.getName(), "激励聊天全屏动画") || Intrinsics.areEqual(commonResources.getName(), "进度涨满"))) {
                    if (C1730230v18.LIZ(false, false) || C1730230v18.LIZ(true, false)) {
                        zLIZ = true;
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.DISK_OPT;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("激励动画是否需要下载 ");
                    sb.append(zLIZ);
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                } else if (!IMLazyDownloadResources.LIZ() || (!CollectionsKt___CollectionsKt.contains(C1855070yGU.LIZIZ.LJFF().LJIJI(), commonResources.getName()) && !Intrinsics.areEqual(commonResources.getName(), "激励聊天达成群聊全屏动画"))) {
                    c1736990vC2.LIZJ(commonResources, str2, null);
                } else {
                    zLIZ = C1730230v18.LIZ(true, false);
                    IMModuleTag iMModuleTag2 = IMModuleTag.DISK_OPT;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("激励群聊动画是否需要下载 ");
                    sb2.append(zLIZ);
                    IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                }
                if (zLIZ) {
                    c1736990vC2.LIZJ(commonResources, str2, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS4S2200000_34 aCallableS4S2200000_34) throws JSONException {
        Map linkedHashMap;
        Function0<? extends Map<String, String>> function0;
        Map<String, String> mapInvoke;
        String str;
        Function0<? extends Map<String, String>> function02;
        Map<String, String> mapInvoke2;
        String str2;
        Map<String, String> mapInvoke3;
        String str3;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(aCallableS4S2200000_34.s0);
        if (conversationLJII != null) {
            linkedHashMap = C1717280ugF.LJ(conversationLJII);
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            if (ConversationExtKt.LLJILJIL(conversationLJII, true)) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            linkedHashMap.put("is_format_chat", str3);
        }
        List<C1710930uW0> list = (List) aCallableS4S2200000_34.l2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (list != null) {
            for (C1710930uW0 c1710930uW0 : list) {
                Function0<? extends Map<String, String>> function03 = c1710930uW0.LIZLLL;
                if (function03 == null || (mapInvoke3 = function03.invoke()) == null || (str2 = mapInvoke3.get("position")) == null) {
                    str2 = "";
                }
                if (!TextUtils.isEmpty(str2)) {
                    List list2 = (List) linkedHashMap2.get(str2);
                    if (list2 == null) {
                        linkedHashMap2.put(str2, CollectionsKt__CollectionsKt.mutableListOf(c1710930uW0));
                    } else {
                        list2.add(c1710930uW0);
                    }
                }
            }
        }
        Map map = (Map) aCallableS4S2200000_34.l3;
        String str4 = aCallableS4S2200000_34.s1;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            C1710920uVz c1710920uVz = (C1710920uVz) ((Map.Entry) it.next()).getValue();
            int i = c1710920uVz.LJ;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            if (c1710920uVz.LJI) {
                List<C1710930uW0> list3 = (List) linkedHashMap2.get(String.valueOf(i));
                JSONObject jSONObject = new JSONObject();
                if (list3 != null) {
                    for (C1710930uW0 c1710930uW02 : list3) {
                        ActionType actionType = c1710930uW02.LIZ;
                        ActionType actionType2 = ActionType.CELL_FILL_STATES;
                        if (actionType == actionType2 || actionType == ActionType.BEFORE_BIND || actionType == ActionType.BIND_CELL_STATE) {
                            Object objOpt = jSONObject.opt(actionType.toString());
                            if (actionType == actionType2 || actionType == ActionType.BEFORE_BIND ? (function0 = c1710930uW02.LIZLLL) == null || (mapInvoke = function0.invoke()) == null || (str = mapInvoke.get("cell_name")) == null : actionType != ActionType.BIND_CELL_STATE || (function02 = c1710930uW02.LIZLLL) == null || (mapInvoke2 = function02.invoke()) == null || (str = mapInvoke2.get("cell_type")) == null) {
                                str = "";
                            }
                            if (objOpt == null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put(str, Float.valueOf((c1710930uW02.LIZJ - c1710930uW02.LIZIZ) / 1000.0f));
                                jSONObject.put(actionType.toString(), jSONObject2);
                            } else if ((objOpt instanceof JSONObject) && !TextUtils.isEmpty(str)) {
                                ((JSONObject) objOpt).put(str, Float.valueOf((c1710930uW02.LIZJ - c1710930uW02.LIZIZ) / 1000.0f));
                            }
                        }
                    }
                }
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt2 = jSONObject.opt(next);
                    if (objOpt2 instanceof JSONObject) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("state_");
                        sb.append(next);
                        linkedHashMap3.put(StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objOpt2));
                    }
                }
            }
            linkedHashMap3.put("rips_vh_msg_type", String.valueOf(c1710920uVz.LIZ));
            linkedHashMap3.put("rips_vh_awe_type", String.valueOf(c1710920uVz.LIZIZ));
            linkedHashMap3.put("rips_vh_c_duration", String.valueOf(c1710920uVz.LIZJ));
            linkedHashMap3.put("rips_vh_b_duration", String.valueOf(c1710920uVz.LIZLLL));
            linkedHashMap3.put("rips_use_cell_mode", String.valueOf(c1710920uVz.LJI));
            linkedHashMap3.put("rips_use_cell_mode_cached", String.valueOf(c1710920uVz.LJII));
            linkedHashMap3.put("rips_create_from", String.valueOf(c1710920uVz.LJFF));
            linkedHashMap3.put("position", String.valueOf(c1710920uVz.LJ));
            linkedHashMap3.put("un_read_cnt", str4);
            Map<String, String> map2 = c1710920uVz.LJIIIIZZ;
            if (map2 != null) {
                linkedHashMap3.putAll(map2);
            }
            C1866710yZG.LJFF("im_chat_page_vh_monitor", MapsKt__MapsKt.plus(linkedHashMap3, linkedHashMap));
        }
        List list4 = (List) aCallableS4S2200000_34.l2;
        if (list4 != null) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                ((C1710930uW0) it2.next()).LIZ();
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public ACallableS4S2200000_34(Object obj, String str, String str2, Object obj2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = obj2;
    }
}
