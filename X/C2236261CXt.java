package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("familiar_recommend_entrance_share_panel_pos")
/* renamed from: X.1CXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236261CXt extends AbstractC2238181Cc9<Integer> {
    public static final C2236261CXt LIZJ = new C2236261CXt();

    @Override // X.AbstractC2238181Cc9
    public final Integer LIZ() {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("familiar_recommend_entrance_share_panel_pos", 0));
    }
}
