package X;

import android.content.Context;
import com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry;

/* renamed from: X.02rI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC760502rI implements ISettingSearchRegistry {
    public final String LIZ;
    public final String LIZIZ;

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return "";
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
    public final String LIZLLL() {
        return getId();
    }

    public AbstractC760502rI() {
        String str;
        if (C805902yc.LIZ()) {
            str = "privacy_manager";
        } else {
            str = "find_my_way";
        }
        this.LIZ = str;
        this.LIZIZ = "";
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final void LIZJ(Context context, String str) {
        C03BQ.LIZ(this, context, str);
    }
}
