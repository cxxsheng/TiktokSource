package X;

import com.ss.android.ugc.aweme.im.abtest.IMFeedQuickShareBtnShowOptExp;
import com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248961CtX {
    public static final Map<String, C2248951CtW> LIZ = new LinkedHashMap();

    public static boolean LIZ(String str) {
        FeedImQuickShareBtnShowState feedImQuickShareBtnShowState;
        if (((Number) IMFeedQuickShareBtnShowOptExp.LIZ.getValue()).intValue() <= 0 || str == null) {
            return false;
        }
        C2248951CtW c2248951CtW = (C2248951CtW) ((LinkedHashMap) LIZ).get(str);
        if (c2248951CtW == null || (feedImQuickShareBtnShowState = c2248951CtW.LIZJ) == null) {
            feedImQuickShareBtnShowState = FeedImQuickShareBtnShowState.NONE;
        }
        if (FeedImQuickShareBtnShowState.UNBIND == feedImQuickShareBtnShowState) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(int i) {
        if (((Number) IMFeedQuickShareBtnShowOptExp.LIZ.getValue()).intValue() <= 0 || i < 0) {
            return;
        }
        Iterator it = ((LinkedHashMap) LIZ).entrySet().iterator();
        while (it.hasNext()) {
            C2248951CtW c2248951CtW = (C2248951CtW) ((Map.Entry) it.next()).getValue();
            if (c2248951CtW != null && Math.abs(c2248951CtW.LIZ - i) > ((Number) IMFeedQuickShareBtnShowOptExp.LIZ.getValue()).intValue()) {
                it.remove();
            }
        }
    }

    public static void LIZJ(String str, FeedImQuickShareBtnShowState toState, int i, Map map) {
        FeedImQuickShareBtnShowState feedImQuickShareBtnShowState;
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (((Number) IMFeedQuickShareBtnShowOptExp.LIZ.getValue()).intValue() <= 0 || str == null) {
            return;
        }
        if (i < 0 && FeedImQuickShareBtnShowState.SHOWN == toState) {
            return;
        }
        Map<String, C2248951CtW> map2 = LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        C2248951CtW c2248951CtW = (C2248951CtW) linkedHashMap.get(str);
        if (c2248951CtW == null || (feedImQuickShareBtnShowState = c2248951CtW.LIZJ) == null) {
            feedImQuickShareBtnShowState = FeedImQuickShareBtnShowState.NONE;
        }
        if (FeedImQuickShareBtnShowState.SHOWN == toState) {
            C2248951CtW c2248951CtW2 = new C2248951CtW(i, map);
            FeedImQuickShareBtnShowState feedImQuickShareBtnShowStateTrans = feedImQuickShareBtnShowState.trans(toState);
            Intrinsics.checkNotNullParameter(feedImQuickShareBtnShowStateTrans, "<set-?>");
            c2248951CtW2.LIZJ = feedImQuickShareBtnShowStateTrans;
            map2.put(str, c2248951CtW2);
            return;
        }
        C2248951CtW c2248951CtW3 = (C2248951CtW) linkedHashMap.get(str);
        if (c2248951CtW3 == null) {
            return;
        }
        FeedImQuickShareBtnShowState feedImQuickShareBtnShowStateTrans2 = feedImQuickShareBtnShowState.trans(toState);
        Intrinsics.checkNotNullParameter(feedImQuickShareBtnShowStateTrans2, "<set-?>");
        c2248951CtW3.LIZJ = feedImQuickShareBtnShowStateTrans2;
        map2.put(str, c2248951CtW3);
    }
}
