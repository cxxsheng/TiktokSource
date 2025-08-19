package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("achieve_friend_big_card_exp")
/* renamed from: X.01Ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C366501Ns {

    @Group(isDefault = true, value = "线上对照")
    public static final C366401Nr LIZ;
    public static final C366401Nr LIZIZ;

    public static List LIZ() {
        List<Integer> listLIZIZ = LIZIZ.LIZIZ();
        if (listLIZIZ == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{229, 232, 231, 235});
        }
        return listLIZIZ;
    }

    static {
        C366401Nr c366401Nr = new C366401Nr(true, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{229, 232, 231, 235}));
        LIZ = c366401Nr;
        try {
            C366401Nr c366401Nr2 = (C366401Nr) SettingsManager.getInstance().getValueSafely("achieve_friend_big_card_exp", C366401Nr.class, c366401Nr);
            if (c366401Nr2 != null) {
                c366401Nr = c366401Nr2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.AchieveFriendBigCardExp", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c366401Nr = LIZ;
        }
        LIZIZ = c366401Nr;
    }
}
