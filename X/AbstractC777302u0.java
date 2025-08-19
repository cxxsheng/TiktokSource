package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ab.NoticeSettingsPageSubtitleConfig;

/* renamed from: X.02u0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC777302u0 extends AbstractC768402sZ {
    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJFF() {
        String strLIZIZ;
        C777602u3 c777602u3 = (C777602u3) NoticeSettingsPageSubtitleConfig.LIZ.getValue();
        if (c777602u3 == null || (strLIZIZ = c777602u3.LIZIZ()) == null || strLIZIZ.length() == 0) {
            return C03BS.LIZ(R.string.__res_0x7f117f3c);
        }
        return strLIZIZ;
    }
}
