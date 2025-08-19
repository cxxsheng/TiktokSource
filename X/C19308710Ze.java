package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.10Ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19308710Ze {
    public static final Context LIZ = AppContextManager.INSTANCE.getApplicationContext();

    public static int LIZLLL() {
        if (TiktokSkinHelper.isNightMode()) {
            return R.drawable.__res_0x7f084f03;
        }
        return R.drawable.__res_0x7f084eff;
    }

    public static int LIZ() {
        if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMusicianGuideUseLunaArtistAbTestValue() == 4) {
            if (TiktokSkinHelper.isNightMode()) {
                return R.drawable.__res_0x7f084f01;
            }
            return R.drawable.__res_0x7f084efe;
        }
        if (TiktokSkinHelper.isNightMode()) {
            return R.drawable.__res_0x7f084f03;
        }
        return R.drawable.__res_0x7f084edc;
    }

    public static int LIZIZ() {
        if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMusicianGuideUseLunaArtistAbTestValue() == 4) {
            if (!TiktokSkinHelper.isNightMode()) {
                return R.color.__res_0x7f0601ad;
            }
            return R.color.__res_0x7f0601ae;
        }
        if (TiktokSkinHelper.isNightMode()) {
            return R.color.__res_0x7f0601ad;
        }
        return R.color.__res_0x7f0601ae;
    }

    public static int LIZJ() {
        if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMusicianGuideUseLunaArtistAbTestValue() == 4) {
            if (TiktokSkinHelper.isNightMode()) {
                if (!ProfileLargeFontRefineExp.LIZ()) {
                    return R.drawable.__res_0x7f085039;
                }
                return R.drawable.__res_0x7f08503a;
            }
            if (!ProfileLargeFontRefineExp.LIZ()) {
                return R.drawable.__res_0x7f08503b;
            }
            return R.drawable.__res_0x7f08503c;
        }
        if (TiktokSkinHelper.isNightMode()) {
            return R.drawable.__res_0x7f08503b;
        }
        return R.drawable.__res_0x7f085039;
    }
}
