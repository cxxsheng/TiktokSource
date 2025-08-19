package X;

import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.util.AppbrandUtil;

/* renamed from: X.0wr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800860wr3 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;

    public C1800860wr3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppbrandUtil.getApplicationName(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()));
        sb.append(ResUtils.getString(R.string.__res_0x7f110c36));
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZIZ = ResUtils.getString(R.string.__res_0x7f110c37, AppbrandUtil.getApplicationName(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()));
        this.LIZJ = ResUtils.getString(R.string.__res_0x7f110c33);
        this.LIZLLL = ResUtils.getString(R.string.__res_0x7f110c34);
        this.LJ = ResUtils.getString(R.string.__res_0x7f110c30);
        this.LJFF = ResUtils.getString(R.string.__res_0x7f110c2e);
        this.LJI = ResUtils.getString(R.string.__res_0x7f110c39);
        this.LJII = ResUtils.getString(R.string.__res_0x7f110c38);
        this.LJIIIIZZ = ResUtils.getString(R.string.__res_0x7f110c48);
        this.LJIIIZ = ResUtils.getString(R.string.__res_0x7f110c3f);
        this.LJIIJ = ResUtils.getString(R.string.__res_0x7f110c73);
        this.LJIIJJI = ResUtils.getString(R.string.__res_0x7f110c58);
        this.LJIIL = ResUtils.getString(R.string.__res_0x7f110c31);
        this.LJIILIIL = ResUtils.getString(R.string.__res_0x7f110c5d);
        this.LJIILJJIL = ResUtils.getString(R.string.__res_0x7f110c2f);
    }
}
