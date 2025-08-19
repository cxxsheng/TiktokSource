package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("search_tab_config")
/* renamed from: X.0gS5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170340gS5 {
    public static final C1170340gS5 LIZ = new C1170340gS5();

    @Group(isDefault = true, value = "默认tab列表")
    public static final TabFeedModel[] LIZIZ;
    public static final List<TabFeedModel> LIZJ;
    public static final TabFeedModel LIZLLL;
    public static List<? extends TabFeedModel> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [T, com.ss.android.ugc.aweme.framework.tab.TabFeedModel[]] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, com.ss.android.ugc.aweme.framework.tab.TabFeedModel[]] */
    static {
        int i;
        ?? r12 = {new TabFeedModel("general", "综合", 1), new TabFeedModel(UGCMonitor.TYPE_VIDEO, "视频", 2), new TabFeedModel("user", "用户", 3), new TabFeedModel("goods", "商品", 8), new TabFeedModel("live", "直播", 6), new TabFeedModel("music", "音乐", 4), new TabFeedModel("poi", "地点", 7), new TabFeedModel("hashtag", "话题", 5)};
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = r12;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            i = 2;
            callScope.getCallResult().value = new TabFeedModel[]{new TabFeedModel("general", "综合", 1), new TabFeedModel(UGCMonitor.TYPE_VIDEO, "视频", 2), new TabFeedModel("user", "用户", 3)};
        } else {
            i = 2;
        }
        LIZIZ = (TabFeedModel[]) callScope.getCallResult().value;
        LIZJ = CollectionsKt__CollectionsKt.mutableListOf(new TabFeedModel(UGCMonitor.TYPE_VIDEO, "视频", i));
        LIZLLL = new TabFeedModel("image", "图片", 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ() {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1170340gS5.LIZIZ():java.util.List");
    }

    public static Object LIZ(String str, Type type) {
        String str2;
        Object valueByKey = ConfigCenter.getInstance().getValueByKey(str, true);
        Object objFromJson = null;
        if (valueByKey instanceof String) {
            str2 = (String) valueByKey;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        try {
            objFromJson = new Gson().fromJson(str2, type);
            return objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.api.abs1.sea190", "gcond", "java/lang/Exception", ProfileManager.VERSION);
            return objFromJson;
        }
    }
}
