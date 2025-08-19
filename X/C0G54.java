package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.feed.recommend.FamiliarRecommendScene;
import com.ss.android.ugc.aweme.feed.recommend.FamiliarRecommendSceneManager;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("recommend_to_friends_entrance_extra_scene")
/* renamed from: X.0G54, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G54 {

    @Group(isDefault = true, value = "默认：多场景")
    public static final ArrayList<String> LIZ;

    static {
        new C0G54();
        Lazy lazy = FamiliarRecommendSceneManager.LIZ;
        FamiliarRecommendScene[] familiarRecommendSceneArrValues = FamiliarRecommendScene.values();
        ArrayList arrayList = new ArrayList(familiarRecommendSceneArrValues.length);
        for (FamiliarRecommendScene familiarRecommendScene : familiarRecommendSceneArrValues) {
            String strName = familiarRecommendScene.name();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = strName.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        LIZ = new ArrayList<>(arrayList);
    }
}
