package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ab.NoticeSettingsPageSubtitleConfig;

/* renamed from: X.02u2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC777502u2 extends AbstractC768402sZ {
    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public String LJFF() {
        String strLIZLLL;
        C777602u3 c777602u3 = (C777602u3) NoticeSettingsPageSubtitleConfig.LIZ.getValue();
        if (c777602u3 == null || (strLIZLLL = c777602u3.LIZLLL()) == null || strLIZLLL.length() == 0) {
            return C03BS.LIZ(R.string.__res_0x7f117f48);
        }
        return strLIZLLL;
    }
}
