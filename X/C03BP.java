package X;

import android.content.Context;
import com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry;

/* renamed from: X.03BP, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C03BP implements ISettingSearchRegistry {
    public final String LIZ = "manage_video_chapter";
    public final String LIZIZ = "";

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

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final void LIZJ(Context context, String str) {
        C03BQ.LIZ(this, context, str);
    }
}
