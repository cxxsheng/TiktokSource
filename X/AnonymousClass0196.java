package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("social_familiar_tab_show_recommend_friends_configs")
/* renamed from: X.0196, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0196 {

    @Group(isDefault = true, value = "默认配置")
    public static final AnonymousClass0197 LIZ;
    public static final AnonymousClass0197 LIZIZ;

    static {
        AnonymousClass0197 anonymousClass0197 = new AnonymousClass0197("添加朋友", Boolean.FALSE, Boolean.FALSE, 300);
        LIZ = anonymousClass0197;
        try {
            AnonymousClass0197 anonymousClass01972 = (AnonymousClass0197) SettingsManager.getInstance().getValueSafely("social_familiar_tab_show_recommend_friends_configs", AnonymousClass0197.class, anonymousClass0197);
            if (anonymousClass01972 != null) {
                anonymousClass0197 = anonymousClass01972;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.mul.exp1.FamiliarRecListConfig", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            anonymousClass0197 = LIZ;
        }
        LIZIZ = anonymousClass0197;
    }
}
