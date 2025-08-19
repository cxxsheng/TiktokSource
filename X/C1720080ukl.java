package X;

import android.text.TextUtils;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionbarMobHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionbarNetConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.AcbMonitorSetting;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarConf;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarShowInfo;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ukl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720080ukl {
    public static final ConcurrentHashMap<String, List<String>> LIZ = new ConcurrentHashMap<>();
    public static final Set<String> LIZIZ = Collections.synchronizedSet(new HashSet());

    public static boolean LIZ(float f) {
        if (new SecureRandom().nextFloat() <= f) {
            return true;
        }
        return false;
    }

    public static ActionbarConf LIZLLL(String str) {
        ActionbarNetConfig actionbarNetConfig;
        BaseActionbarDataConfig baseActionbarDataConfig = C1719980ukb.LIZLLL(str).LIZ;
        if (baseActionbarDataConfig != null && (actionbarNetConfig = (ActionbarNetConfig) baseActionbarDataConfig.LIZIZ.getValue()) != null) {
            return actionbarNetConfig.LIZIZ;
        }
        return null;
    }

    public static String LIZIZ(ActionbarButtonConf buttonConf) {
        boolean z;
        ActionbarShowInfo actionbarShowInfo;
        String strLJI;
        Intrinsics.checkNotNullParameter(buttonConf, "buttonConf");
        String id = buttonConf.getId();
        if (id != null && id.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            List<ActionbarShowInfo> listLJI = buttonConf.LJI();
            if (listLJI == null || (actionbarShowInfo = (ActionbarShowInfo) CollectionsKt___CollectionsKt.getOrNull(listLJI, 0)) == null || (strLJI = actionbarShowInfo.LJI()) == null) {
                return "";
            }
            return strLJI;
        }
        String id2 = buttonConf.getId();
        if (id2 == null) {
            return "";
        }
        return id2;
    }

    public static String LIZJ(C1721670unK c1721670unK) {
        Integer numValueOf;
        if (c1721670unK != null && (numValueOf = Integer.valueOf(c1721670unK.LJIILJJIL)) != null) {
            if (numValueOf.intValue() == 1) {
                return "bigButton";
            }
            if (numValueOf.intValue() == 0) {
                return "normalButton";
            }
            if (numValueOf.intValue() == -501) {
                return "strangerTypeV2Button";
            }
            if (numValueOf.intValue() == -500) {
                return "strangerTypeButton";
            }
            if (numValueOf.intValue() == -400) {
                return "groupOwnerRoleButton";
            }
            if (numValueOf.intValue() == -300) {
                return "groupMemberRoleButton";
            }
            return "";
        }
        return "";
    }

    public static void LJI(long j, C1720070ukk refreshActionbarConfigParam, String str, String chatType) {
        Map map;
        Boolean bool;
        String configName;
        Intrinsics.checkNotNullParameter(refreshActionbarConfigParam, "refreshActionbarConfigParam");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        if (str != null && (map = (Map) AcbMonitorSetting.LIZIZ.getValue()) != null && (bool = (Boolean) map.get("acb_total_time")) != null && bool.booleanValue()) {
            Set<String> set = LIZIZ;
            if (!set.contains(str)) {
                set.add(str);
                ActionbarConf actionbarConfLIZLLL = LIZLLL(str);
                String scene = null;
                if (actionbarConfLIZLLL != null) {
                    configName = actionbarConfLIZLLL.getConfigName();
                } else {
                    configName = null;
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("calculate_time", String.valueOf(j));
                InterfaceC1720680ulj interfaceC1720680ulj = refreshActionbarConfigParam.LIZLLL;
                if (interfaceC1720680ulj != null) {
                    scene = interfaceC1720680ulj.getScene();
                }
                c1849320y7D.LJJIFFI("helper_scene", scene);
                c1849320y7D.LJI(Boolean.valueOf(refreshActionbarConfigParam.LJI), "preload");
                c1849320y7D.LJJIFFI("chat_type", chatType);
                c1849320y7D.LJJIFFI("config_name", configName);
                C1866710yZG.LJFF("action_bar_get_data", c1849320y7D.builder());
            }
        }
    }

    public static void LJFF(final String str, final String scene, final String str2, final boolean z, final boolean z2) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map map = (Map) AcbMonitorSetting.LIZIZ.getValue();
        if (map != null && (bool = (Boolean) map.get("strategy_data_monitor")) != null && bool.booleanValue()) {
            Task.callInBackground(new Callable() { // from class: X.0Bfp
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String errorReason;
                    boolean z3 = z2;
                    int i = !z3 ? 1 : 0;
                    if (z3) {
                        if (z) {
                            errorReason = "miss_tree";
                        } else if (TextUtils.isEmpty(str)) {
                            errorReason = "miss_config";
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("miss_");
                            sb.append(str);
                            errorReason = StringBuilderCache.release(sb);
                        }
                    } else {
                        errorReason = "";
                    }
                    String scene2 = scene;
                    String str3 = str2;
                    if (str3 == null) {
                        str3 = "0";
                    }
                    Intrinsics.checkNotNullParameter(scene2, "scene");
                    Intrinsics.checkNotNullParameter(errorReason, "errorReason");
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJIL(i, "status");
                    c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene2);
                    c1849320y7D.LJJIFFI("decision_duration", str3);
                    if (i == 0) {
                        c1849320y7D.LJJIFFI("err_reason", errorReason);
                    }
                    C1866710yZG.LJFF("im_decision_performance", c1849320y7D.builder());
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LJ(String str, String str2, String str3, String str4, List list, String str5, List list2) {
        int i;
        boolean zIsEmpty = list2.isEmpty();
        if (list.isEmpty()) {
            if (zIsEmpty) {
                ActionbarMobHelper.LJII("", 1, "", str2, str3, str, str4, str5, "");
                return;
            } else {
                ActionbarMobHelper.LJII(list2.toString(), 0, list.toString(), str2, str3, str, str4, str5, "");
                return;
            }
        }
        if (zIsEmpty) {
            ActionbarMobHelper.LJII(list2.toString(), 0, list.toString(), str2, str3, str, str4, str5, list.toString());
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList(list);
        arrayList2.retainAll(list2);
        list.removeAll(arrayList2);
        list2.removeAll(arrayList2);
        if (list.isEmpty() && list2.isEmpty()) {
            i = 1;
        } else {
            i = 0;
        }
        String string = list2.toString();
        String string2 = list.toString();
        String string3 = arrayList.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        ActionbarMobHelper.LJII(string, i, string2, str2, str3, str, str4, str5, string3);
    }
}
