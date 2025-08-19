package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.security.privicy.ExpireLinkList;
import com.ss.android.ugc.aweme.im.security.privicy.ImAbSendMessageCheckExperiment;
import com.ss.android.ugc.aweme.im.security.privicy.ImAbSendMessageCheckIgnoreSettings;
import com.ss.android.ugc.aweme.im.security.privicy.ImCheckerReporter;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744080vNT {
    public static final void LJII(C1724620us5 c1724620us5) {
        Intrinsics.checkNotNullParameter(c1724620us5, "<this>");
        c1724620us5.LJIIJJI.put("has_enter_chat_time", "true");
    }

    public static final String LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
            Object tag = view.getTag(R.id.le8);
            if (tag instanceof String) {
                return (String) tag;
            }
            return null;
        }
        return null;
    }

    public static final void LJIIIIZZ(BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(baseContent, "<this>");
        if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
            C1744090vNU c1744090vNU = C1744090vNU.LIZ;
            synchronized (c1744090vNU) {
                if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
                    c1744090vNU.LIZ(baseContent, CollectionsKt__CollectionsKt.emptyList(), LinkScene.WHITE_LIST);
                }
            }
        }
    }

    public static final void LIZJ(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
            view.setTag(R.id.le8, str);
        }
    }

    public static final void LIZLLL(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
            view.setTag(R.id.le8, C1754620veT.LIZJ(str));
        }
    }

    public static final void LJ(Object obj, LinkScene scene) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
            synchronized (C1744090vNU.LIZ) {
                if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
                    C1744100vNV c1744100vNV = C1744090vNU.LIZIZ.get(Integer.valueOf(obj.hashCode()));
                    if (c1744100vNV == null) {
                        return;
                    }
                    if (c1744100vNV.LIZIZ == scene) {
                        C1744090vNU.LIZJ(c1744100vNV, 0);
                    }
                }
            }
        }
    }

    public static final void LIZ(Object obj, String str, LinkScene scene) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!ImAbSendMessageCheckExperiment.LIZ() || ImAbSendMessageCheckIgnoreSettings.LIZ() || str == null) {
            return;
        }
        C561850Lu0.LIZ.getClass();
        C561850Lu0.LIZ(str);
        C1744090vNU.LIZ.LIZ(obj, CollectionsKt__CollectionsJVMKt.listOf(str), scene);
    }

    public static final void LIZIZ(Object obj, List<String> conversationIds, LinkScene scene) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(conversationIds, "conversationIds");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
            C561850Lu0 c561850Lu0 = C561850Lu0.LIZ;
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(conversationIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            c561850Lu0.getClass();
            C561850Lu0.LIZ(strJoinToString$default);
            C1744090vNU.LIZ.LIZ(obj, conversationIds, scene);
        }
    }

    public static final void LJI(Object obj, Object obj2, LinkScene scene) {
        String str;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!ImAbSendMessageCheckExperiment.LIZ() || ImAbSendMessageCheckIgnoreSettings.LIZ() || obj2 == null) {
            return;
        }
        if (obj instanceof View) {
            View view = (View) obj;
            String strLJFF = LJFF(view);
            if (strLJFF == null) {
                C559630LqQ.LJFF("link to view with no cid", ((C1744120vNX) ImAbSendMessageCheckExperiment.LIZIZ.getValue()).LIZLLL(), false, false, 12);
                ImCheckerReporter.LIZJ(new C1744200vNf(6, scene, new Throwable(), null, null, null, null, null, String.valueOf(view.getId()), 248));
                return;
            } else {
                C561850Lu0.LIZ.getClass();
                C561850Lu0.LIZ(strLJFF);
                C1744090vNU.LIZ.LIZ(obj, CollectionsKt__CollectionsJVMKt.listOf(strLJFF), scene);
            }
        } else if (obj instanceof IMContact) {
            String strLIZLLL = C1748520vUd.LIZLLL((IMContact) obj);
            C561850Lu0 c561850Lu0 = C561850Lu0.LIZ;
            if (strLIZLLL == null) {
                str = "";
            } else {
                str = strLIZLLL;
            }
            c561850Lu0.getClass();
            C561850Lu0.LIZ(str);
            C1744090vNU c1744090vNU = C1744090vNU.LIZ;
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            c1744090vNU.LIZ(obj, CollectionsKt__CollectionsJVMKt.listOf(strLIZLLL), scene);
        }
        synchronized (C1744090vNU.LIZ) {
            if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
                C1744100vNV c1744100vNV = C1744090vNU.LIZIZ.get(Integer.valueOf(obj.hashCode()));
                if (c1744100vNV == null) {
                    C559630LqQ.LJFF("IMMessageChecker link source not found, plz check code", ((C1744120vNX) ImAbSendMessageCheckExperiment.LIZIZ.getValue()).LIZLLL(), false, false, 12);
                    ImCheckerReporter.LIZJ(new C1744200vNf(5, scene, new Throwable(), null, null, null, null, null, obj.toString(), 248));
                } else {
                    if (((ArrayList) c1744100vNV.LJI).isEmpty()) {
                        C1744090vNU.LJFF(c1744100vNV, obj2, scene);
                    } else {
                        C1744090vNU.LJ(c1744100vNV, obj2, scene);
                    }
                }
            }
        }
    }

    public static final void LJIIIZ(Object obj, String key, LinkScene scene) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!ImAbSendMessageCheckExperiment.LIZ()) {
            return;
        }
        synchronized (C1744090vNU.LIZ) {
            if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
                Integer numRemove = C1744090vNU.LIZJ.remove(key);
                if (numRemove != null) {
                    C1744100vNV c1744100vNV = C1744090vNU.LIZIZ.get(Integer.valueOf(numRemove.intValue()));
                    if (c1744100vNV == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("IMMessageChecker no source found to resume, key:");
                        sb.append(key);
                        sb.append(", scene: ");
                        sb.append(scene);
                        C559630LqQ.LJFF(StringBuilderCache.release(sb), ((C1744120vNX) ImAbSendMessageCheckExperiment.LIZIZ.getValue()).LIZLLL(), false, false, 12);
                        ImCheckerReporter.LIZJ(new C1744200vNf(4, scene, new Throwable(), null, null, null, null, null, key, 248));
                        return;
                    }
                    C1744090vNU.LJ(c1744100vNV, obj, scene);
                    return;
                }
                ImCheckerReporter.LIZJ(new C1744200vNf(3, scene, new Throwable(), null, null, null, null, null, key, 248));
            }
        }
    }

    public static final void LJIIJ(Object obj, String key, LinkScene scene) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
            synchronized (C1744090vNU.LIZ) {
                if (ImAbSendMessageCheckExperiment.LIZ() && !ImAbSendMessageCheckIgnoreSettings.LIZ()) {
                    int iHashCode = obj.hashCode();
                    if (C1744090vNU.LIZIZ.get(Integer.valueOf(iHashCode)) == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("IMMessageChecker link source: ");
                        sb.append(obj);
                        sb.append(" not found, plz check code, scene: ");
                        sb.append(scene);
                        C559630LqQ.LJFF(StringBuilderCache.release(sb), ((C1744120vNX) ImAbSendMessageCheckExperiment.LIZIZ.getValue()).LIZLLL(), false, false, 12);
                        ImCheckerReporter.LIZJ(new C1744200vNf(1, scene, new Throwable(), null, null, null, null, null, key, 248));
                        return;
                    }
                    ExpireLinkList<String, Integer> expireLinkList = C1744090vNU.LIZJ;
                    Integer num = expireLinkList.get(key);
                    if (num != null && num.intValue() == iHashCode) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("IMMessageChecker duplicate waiting key ");
                        sb2.append(key);
                        sb2.append(", scene: ");
                        sb2.append(scene);
                        C559630LqQ.LJFF(StringBuilderCache.release(sb2), ((C1744120vNX) ImAbSendMessageCheckExperiment.LIZIZ.getValue()).LIZLLL(), false, false, 12);
                        ImCheckerReporter.LIZJ(new C1744200vNf(2, scene, new Throwable(), null, null, null, null, null, key, 248));
                        return;
                    }
                    expireLinkList.put(key, Integer.valueOf(iHashCode));
                }
            }
        }
    }
}
