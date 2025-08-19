package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueStore;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.158y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205145158y implements C158F {
    public static final C205145158y LIZ = new C205145158y();

    @Override // X.C158F
    public final boolean LIZJ() {
        return NotificationDetailAdaptLargeFontExp.LIZ();
    }

    @Override // X.C158F
    public final boolean LJ() {
        if (LIZIZ() && ABManager.getInstance().getBooleanValue(true, "notice_entrance_merge_adapt_new_session_type", 31744, true)) {
            return true;
        }
        return false;
    }

    @Override // X.C158F
    public final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "notice_entrance_merge_mock", 31744, false)) {
            return true;
        }
        if (C205160159n.LIZIZ() && C205146158z.LIZIZ.couldMergeEntranceLocalIn2EntranceStyle() && ABManager.getInstance().getBooleanValue(true, "notice_entrance_merge", 31744, false)) {
            return true;
        }
        return false;
    }

    @Override // X.C158F
    public final boolean LIZIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "notice_entrance_merge_mock", 31744, false)) {
            return true;
        }
        if (LIZ()) {
            InteractiveGroupValueStore.LIZ.getClass();
            Map<String, Integer> map = InteractiveGroupValueStore.LIZLLL.get(Integer.valueOf(InteractiveGroupValueStore.LIZIZ.get()));
            if (map != null && map.get("23") != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C158F
    public final boolean LIZLLL() {
        if (ABManager.getInstance().getBooleanValue(true, "notice_entrance_merge_filter_mock", 31744, false)) {
            return true;
        }
        if (ABManager.getInstance().getBooleanValue(true, "notice_entrance_merge_new_filter", 31744, false) && LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C158F
    public final boolean LJIJJ() {
        if (ABManager.getInstance().getBooleanValue(true, "notice_entrance_merge_shuffle_mock", 31744, false)) {
            return true;
        }
        if (C205160159n.LIZIZ() && ABManager.getInstance().getBooleanValue(true, "notice_entrance_merge_shuffle_with_im", 31744, false)) {
            return true;
        }
        return false;
    }

    @Override // X.C158F
    public final boolean LJIIL(String str) {
        if (LIZIZ()) {
            if (Intrinsics.areEqual("fans_session", str) || Intrinsics.areEqual("interactive_session", str)) {
                return false;
            }
            return true;
        }
        if (Intrinsics.areEqual("fans_interaction", str)) {
            return false;
        }
        return true;
    }
}
