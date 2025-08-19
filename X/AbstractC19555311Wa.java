package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.model.QuickAppModel;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.11Wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19555311Wa {
    public long LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public JSONObject LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public int LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public int LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public int LJIJJLI;
    public boolean LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;
    public int LJJII;
    public boolean LJJIII;
    public final List<String> LJJIIJ = new LinkedList();

    public final AdDownloadModel LIZ() throws NumberFormatException {
        long j;
        int i;
        String str;
        try {
            j = Long.parseLong(this.LJIIL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.do.api.BaseBridgeAppAd", "createDownloadModelForBridge", "java/lang/Exception", ProfileManager.VERSION);
            j = -1;
        }
        boolean zEquals = "game_room".equals(this.LIZJ);
        AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
        builder.setIsAd(this.LJII);
        builder.setAdId(this.LIZ);
        builder.setClickTrackUrl(this.LJJIIJ);
        if (zEquals) {
            i = 2;
        } else {
            i = 0;
        }
        builder.setModelType(i);
        if (TextUtils.isEmpty(this.LJIIIIZZ)) {
            str = "";
        } else {
            str = this.LJIIIIZZ;
        }
        builder.setLogExtra(str);
        builder.setDownloadUrl(this.LJFF);
        builder.setPackageName(this.LIZLLL);
        builder.setAppName(this.LJ);
        builder.setAppIcon(this.LJIILLIIL);
        builder.setExtra(this.LJI);
        builder.setExtraValue(j);
        QuickAppModel.Builder builder2 = new QuickAppModel.Builder();
        String strSubstring = null;
        builder2.setOpenUrl(null);
        builder.setQuickAppModel(builder2.build());
        builder.setDeepLink(new DeepLink(this.LJIILL, this.LJJ, this.LJJI));
        builder.setVersionCode(this.LJJII);
        if (zEquals) {
            String str2 = this.LJFF;
            if (!TextUtils.isEmpty(str2)) {
                int iLastIndexOf = str2.lastIndexOf("/");
                int iLastIndexOf2 = str2.lastIndexOf(45);
                int iLastIndexOf3 = str2.lastIndexOf(".apk");
                int length = str2.length();
                if (iLastIndexOf2 > 0 && iLastIndexOf < iLastIndexOf2 && iLastIndexOf2 < iLastIndexOf3 && iLastIndexOf3 < length) {
                    strSubstring = str2.substring(iLastIndexOf2 + 1, iLastIndexOf3);
                }
            }
        } else {
            strSubstring = this.LJJIFFI;
        }
        builder.setVersionName(strSubstring);
        return builder.build();
    }
}
