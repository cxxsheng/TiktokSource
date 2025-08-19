package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("inner_flow_config")
/* renamed from: X.01Jb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C354401Jb {
    public static final C01LX LIZ = (C01LX) SettingsManager.getInstance().getValueSafely("inner_flow_config", C01LX.class, null);
}
