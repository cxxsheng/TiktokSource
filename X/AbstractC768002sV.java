package X;

import android.content.Context;

/* renamed from: X.02sV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC768002sV implements InterfaceC768602sb {
    public final String LIZ = "item_push_live";
    public final String LIZIZ = "";
    public final String LIZJ = "live_push";

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJFF() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZ() {
        return C768102sW.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return !C768902se.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final void LIZJ(Context context, String str) {
        C768102sW.LIZ(this, context, str);
    }
}
