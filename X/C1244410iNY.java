package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("bpea_hybrid_config")
/* renamed from: X.0iNY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244410iNY {

    @Group
    public static final C1244420iNZ LIZ = new C1244420iNZ(false, false, false, 300, 60);

    public static C1244420iNZ LIZ() {
        C1244420iNZ c1244420iNZ = (C1244420iNZ) SettingsManager.getInstance().getValueSafely("bpea_hybrid_config", C1244420iNZ.class, LIZ);
        if (c1244420iNZ == null) {
            return new C1244420iNZ(false, false, false, 300L, 60L);
        }
        return c1244420iNZ;
    }
}
