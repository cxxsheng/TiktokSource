package X;

import com.im.platform.PlatformAbility;

/* renamed from: X.15Jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20541015Jd extends AbstractC768402sZ {
    public final String LIZIZ = "私信通知";

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJFF() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C768902se.LIZ();
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJ() {
        if (PlatformAbility.LIZIZ.getSettings().LJIILJJIL()) {
            return "item_push_chat_and_voip";
        }
        return this.LIZ;
    }
}
