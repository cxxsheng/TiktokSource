package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("search_gold_refactor_from_list")
/* renamed from: X.0gHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163870gHe {

    @Group(isDefault = true, value = "默认金币手搜来源")
    public static final String[] LIZ;
    public static final String[] LIZIZ;

    static {
        String[] strArr;
        String[] strArr2 = {"search_sug", "search_history", "normal_search", "voice_input_middle_page", "enrich_sug", "recom_search", "default_search_keyword"};
        LIZ = strArr2;
        try {
            strArr = (String[]) ABManager.getInstance().getValueSafely(true, "search_gold_refactor_from_list", 31744, strArr2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ab.ex.SearchGoldLogicRefacSourceList", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            strArr = LIZ;
        }
        LIZIZ = strArr;
    }
}
