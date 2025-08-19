package X;

import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.annotations.ConfigKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.ss.android.ugc.aweme.experiment.FakeExceptionConfig;

@ConfigKey("settings_fake_exception_config")
@NoCache
/* renamed from: X.02Li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C615102Li {

    @Group(isDefault = true, value = "settings_fake_exception_config")
    public static final FakeExceptionConfig LIZ = new FakeExceptionConfig(0, 0.5d);
    public static FakeExceptionConfig LIZIZ;

    public static FakeExceptionConfig LIZ() {
        FakeExceptionConfig fakeExceptionConfig = LIZIZ;
        if (fakeExceptionConfig != null) {
            return fakeExceptionConfig;
        }
        ConfigCenter configCenter = ConfigCenter.getInstance();
        FakeExceptionConfig fakeExceptionConfig2 = LIZ;
        FakeExceptionConfig fakeExceptionConfig3 = (FakeExceptionConfig) configCenter.getValueSafely("settings_fake_exception_config", false, FakeExceptionConfig.class, fakeExceptionConfig2);
        if (fakeExceptionConfig3 != null) {
            fakeExceptionConfig2 = fakeExceptionConfig3;
        }
        LIZIZ = fakeExceptionConfig2;
        return fakeExceptionConfig2;
    }
}
