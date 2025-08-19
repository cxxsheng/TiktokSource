package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMediaDownloadCommonSetting;
import kotlin.Lazy;

/* renamed from: X.1GMQ, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1GMQ {
    public final C1GMR LIZ;
    public final C1GMO LIZIZ;
    public final String LIZJ;
    public C1GAP LIZLLL;

    public C1GMQ() {
        Lazy lazy = ImMediaDownloadCommonSetting.LIZIZ;
        C1GMR c1gmrLIZ = ((C1GMP) lazy.getValue()).LIZ();
        c1gmrLIZ = c1gmrLIZ == null ? new C1GMR(false, false, false, 0, null, 31, null) : c1gmrLIZ;
        this.LIZ = c1gmrLIZ;
        C1GMO c1gmoLIZIZ = ((C1GMP) lazy.getValue()).LIZIZ();
        this.LIZIZ = c1gmoLIZIZ == null ? new C1GMO("正在保存到本地", "加载中", R.drawable.__res_0x7f0816ad) : c1gmoLIZIZ;
        this.LIZJ = c1gmrLIZ.LIZ();
    }
}
