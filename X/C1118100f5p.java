package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("android_fake_icon_config")
/* renamed from: X.0f5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118100f5p {
    public static final C1118100f5p LIZ = new C1118100f5p();

    @Group(isDefault = true)
    public static final C1118110f5q LIZIZ = new C1118110f5q(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("friend", new C1118120f5r("snssdk1128://aweme/familiar", "抖音朋友", "friend_fake_icon.png", "new_friend_fake_icon.png", 1, 3)), TuplesKt.to("hot_spot", new C1118120f5r("snssdk1128://search/trending", "抖音热榜", "hot_spot_fake_icon.png", "hot_spot_fake_icon.png", 1, 3))));
    public static C1118110f5q LIZJ;

    public static C1118110f5q LIZ() {
        C1118110f5q c1118110f5q;
        C1118110f5q c1118110f5q2 = LIZJ;
        if (c1118110f5q2 != null) {
            Intrinsics.checkNotNull(c1118110f5q2, "null cannot be cast to non-null type com.bytedance.android.ug.expore.widget.settiings.FakeIconModel");
            return c1118110f5q2;
        }
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c1118110f5q = LIZIZ;
            C1118110f5q c1118110f5q3 = (C1118110f5q) settingsManager.getValueSafely("android_fake_icon_config", C1118110f5q.class, c1118110f5q);
            if (c1118110f5q3 != null) {
                c1118110f5q = c1118110f5q3;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.set17.fak6", "gva", "java/lang/Exception", ProfileManager.VERSION);
            c1118110f5q = LIZIZ;
        }
        LIZJ = c1118110f5q;
        Intrinsics.checkNotNull(c1118110f5q, "null cannot be cast to non-null type com.bytedance.android.ug.expore.widget.settiings.FakeIconModel");
        return c1118110f5q;
    }
}
