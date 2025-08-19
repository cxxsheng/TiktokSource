package X;

import android.content.Context;
import com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry;

/* renamed from: X.02rC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC759902rC implements ISettingSearchRegistry {
    public final String LIZ = "private_message_permission";

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public boolean LIZ() {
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
    public String LIZLLL() {
        return getId();
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final void LIZJ(Context context, String str) {
        C03BQ.LIZ(this, context, str);
    }
}
