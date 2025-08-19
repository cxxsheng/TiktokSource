package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kmt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531960Kmt {
    public static final C531960Kmt LIZ = new C531960Kmt();
    public static final Map<String, Map<String, String>> LIZIZ = new LinkedHashMap();
    public static final ConcurrentHashMap<String, Map<String, String>> LIZJ = new ConcurrentHashMap<>();

    static {
        PlatformAbility.LIZIZ.getAccount().LIZLLL(new InterfaceC19388710mY() { // from class: X.0Kmu
            @Override // X.InterfaceC19388710mY
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getAccount().LJIILLIIL();
                if (i != 3) {
                    platformAbility.getAccount().LJIIJ();
                    if (i != 2) {
                        return;
                    }
                }
                ((LinkedHashMap) C531960Kmt.LIZIZ).clear();
                C531960Kmt.LIZJ.clear();
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_OWNER_AB;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stableABParamsMap clear ");
                sb.append(i);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        });
    }

    public final void LIZLLL(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(convId);
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            Map<String, Map<String, String>> map = LIZIZ;
            map.put(convId, LIZ(convId));
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_OWNER_AB;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syncStableABParams ");
            sb.append(convId);
            sb.append(" , params: ");
            sb.append(((LinkedHashMap) map).get(convId));
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
    }

    public final Map<String, String> LIZ(String str) {
        boolean z;
        String str2;
        Map<String, String> localKV;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_OWNER_AB;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getABParams error conv_id is null: ");
            sb.append(str);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return new LinkedHashMap();
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && (localKV = conversationLJII.getLocalKV()) != null) {
            str2 = localKV.get("group_owner_all_ab_exp");
        } else {
            str2 = null;
        }
        Map<String, String> map = LIZJ.get(str);
        if (map == null) {
            try {
                map = (Map) GsonUtil.LIZIZ(str2, new TypeToken<Map<String, ? extends String>>() { // from class: X.088h
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.com.gro36", "gabp", "java/lang/Exception", ProfileManager.VERSION);
                IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_OWNER_AB;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getABParams failed conv_id: ");
                sb2.append(str);
                sb2.append(", params: ");
                sb2.append(str2);
                IMLog2.LIZLLL(iMModuleTag2, StringBuilderCache.release(sb2), e);
                C559630LqQ.LJI(e, false, false, 14);
                map = null;
            }
            if (map != null) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_OWNER_AB, "getABParams conv_id: " + str + ", params is from gson", null);
                LIZJ.put(str, map);
            }
        }
        if (map == null) {
            return new LinkedHashMap();
        }
        return map;
    }

    public final void LIZJ(String convId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_OWNER_AB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveABParams conv_id: ");
        sb.append(convId);
        sb.append(", params: ");
        sb.append(map);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(convId);
        if (map == null) {
            LIZJ.remove(convId);
        } else {
            LIZJ.put(convId, map);
        }
        conversationModelImplLIZ.LJIJI("group_owner_all_ab_exp", GsonUtil.LJIIL(map));
    }

    public final <T> T LIZIZ(String str, C531980Kmv<T> config) {
        String str2;
        T tInvoke;
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LIZIZ) {
            Map map = (Map) ((LinkedHashMap) LIZIZ).get(str);
            if (map != null) {
                str2 = (String) map.get(config.LIZ);
            } else {
                str2 = null;
            }
        } else {
            str2 = LIZ(str).get(config.LIZ);
        }
        try {
            tInvoke = config.LIZLLL.invoke(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.com.gro36", "getABValue", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_OWNER_AB;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getABValue conv_id: ");
            sb.append(str);
            sb.append(", key: ");
            sb.append(config.LIZ);
            sb.append(", default value = ");
            sb.append(config.LIZJ);
            sb.append(", value = ");
            sb.append(str2);
            IMLog2.LIZLLL(iMModuleTag, StringBuilderCache.release(sb), e);
            tInvoke = config.LIZJ;
        }
        IMLog2.LJIIJ(IMModuleTag.GROUP_OWNER_AB, "getABValue conv_id: " + str + ", key: " + config.LIZ + " ,result: " + tInvoke + ", stable: " + config.LIZIZ + ", realValue: " + str2, null);
        if (tInvoke == null) {
            return config.LIZJ;
        }
        return tInvoke;
    }
}
