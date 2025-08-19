package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.api.TriggerCloseHalfType;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0geT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178020geT {
    public static final /* synthetic */ int LIZ = 0;

    public static Float LIZIZ(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                String string = JSONObjectProtectorUtils.getString(jSONObject, "life_half_container_display_height");
                if (string != null) {
                    return Float.valueOf(Float.parseFloat(string));
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.sea23", "gcon4dis1he", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static boolean LIZJ(JSONObject jSONObject) {
        Integer intOrNull;
        if (jSONObject != null) {
            try {
                String string = JSONObjectProtectorUtils.getString(jSONObject, "life_half_container_add_close_button");
                if (string != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null) {
                    if (intOrNull.intValue() == 1) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.sea23", "neeaclobut", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static void LIZ(FragmentActivity fragmentActivity, TriggerCloseHalfType triggerType, boolean z) {
        SearchPartShowResultActivity searchPartShowResultActivity;
        SearchEnterParam searchEnterParam;
        InterfaceC1178070geY interfaceC1178070geY;
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if (triggerType == TriggerCloseHalfType.CLICK_CLOSE && (fragmentActivity instanceof SearchPartShowResultActivity) && (searchPartShowResultActivity = (SearchPartShowResultActivity) fragmentActivity) != null && (searchEnterParam = searchPartShowResultActivity.Q) != null && searchEnterParam.isLife7Page() == 1 && (interfaceC1178070geY = searchPartShowResultActivity.R) != null) {
            SearchPartShowLayout searchPartShowLayout = searchPartShowResultActivity.f11986O;
            if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
                searchPartShowScrollHelper.LIZ.getTranslationY();
            }
            interfaceC1178070geY.LJIIL();
        }
        LIZLLL(fragmentActivity, triggerType, z);
    }

    public static void LIZLLL(FragmentActivity fragmentActivity, TriggerCloseHalfType triggerType, boolean z) {
        SearchPartShowResultActivity searchPartShowResultActivity;
        boolean z2;
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if ((fragmentActivity instanceof SearchPartShowResultActivity) && (searchPartShowResultActivity = (SearchPartShowResultActivity) fragmentActivity) != null) {
            InterfaceC1178070geY interfaceC1178070geY = searchPartShowResultActivity.R;
            if (interfaceC1178070geY == null) {
                if (z) {
                    searchPartShowResultActivity.finish();
                    return;
                }
                return;
            }
            SearchPartShowLayout searchPartShowLayout = searchPartShowResultActivity.f11986O;
            if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null && ((int) searchPartShowScrollHelper.LIZ.getTranslationY()) == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            interfaceC1178070geY.LIZJ(triggerType, z2);
        }
    }

    public static void LJ(FragmentActivity fragmentActivity, Integer num, TriggerCloseHalfType triggerType, SearchResultFragment resultFragment) {
        SearchPartShowResultActivity searchPartShowResultActivity;
        SearchEnterParam searchEnterParam;
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(resultFragment, "resultFragment");
        String enterSearchFrom = null;
        if ((fragmentActivity instanceof SearchPartShowResultActivity) && (searchPartShowResultActivity = (SearchPartShowResultActivity) fragmentActivity) != null && (searchEnterParam = searchPartShowResultActivity.Q) != null && searchEnterParam.isLife7Page() == 1) {
            if (num != null && (num.intValue() == 2 || num.intValue() == 3)) {
                if (!resultFragment.TX()) {
                    SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(fragmentActivity).a;
                    if (searchEnterParam2 != null) {
                        enterSearchFrom = searchEnterParam2.getEnterSearchFrom();
                    }
                    if (!resultFragment.UX(enterSearchFrom)) {
                        LIZLLL(fragmentActivity, triggerType, false);
                        return;
                    }
                    return;
                }
                return;
            }
            LIZ(fragmentActivity, triggerType, false);
        }
    }
}
