package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;

@NoCache
@SettingsKey("send_push_event_config")
/* renamed from: X.0HkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453910HkI {

    @Group(english = "default send push event config", isDefault = true, value = "默认配置")
    public static final C453940HkL LIZ;

    static {
        C453940HkL c453940HkL = new C453940HkL();
        c453940HkL.LIZIZ(new C453930HkK(true, 2, 1800));
        LIZ = c453940HkL;
    }
}
