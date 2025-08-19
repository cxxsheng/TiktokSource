package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;

@SettingsKey("im_delete_not_float_and_hint")
/* renamed from: X.019r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3300019r {

    @Group(isDefault = true, value = "线上")
    public static final C01KO LIZ;
    public static final Map<Integer, List<Integer>> LIZIZ;

    static {
        C01KO c01ko = new C01KO(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(1, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{233, 232}))));
        LIZ = c01ko;
        try {
            C01KO c01ko2 = (C01KO) SettingsManager.getInstance().getValueSafely("im_delete_not_float_and_hint", C01KO.class, c01ko);
            if (c01ko2 != null) {
                c01ko = c01ko2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.IMDeleteNotFloatAndHint", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c01ko = LIZ;
        }
        LIZIZ = c01ko.LIZ();
    }
}
