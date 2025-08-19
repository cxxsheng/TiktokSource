package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.UiConfig;

@ABKey("groupon_live_card_resource_config")
/* renamed from: X.0UoM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787670UoM {
    public static final C787670UoM LIZ = new C787670UoM();

    @Group(isDefault = true)
    public static final UiConfig LIZIZ = new UiConfig(0, "", "", "", null, null, "");

    public static UiConfig LIZ() {
        return (UiConfig) ABManager.getInstance().getValueSafely(true, "groupon_live_card_resource_config", 31744, UiConfig.class, LIZIZ);
    }
}
