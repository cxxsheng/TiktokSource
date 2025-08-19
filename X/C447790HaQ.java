package X;

import android.app.Application;
import com.bytedance.common.model.ClientDisplayFeature;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.push.interfaze.IAccountService;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0HaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447790HaQ {
    public static C447790HaQ LJJJJIZL;
    public final Application LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final int LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final C0HZU LJIIJ;
    public final List<C0HKX> LJIIJJI;
    public final C0HK3 LJIIL;
    public final C451270Hg2 LJIILIIL;
    public final String LJIILJJIL;
    public final InterfaceC449000HcN LJIILL;
    public final InterfaceC448890HcC LJIILLIIL;
    public final InterfaceC448950HcI LJIIZILJ;
    public final C0HIC LJIJ;
    public final InterfaceC448540Hbd LJIJI;
    public final boolean LJIJJ;
    public final IAccountService LJIJJLI;
    public final C0HIB LJIL;
    public final boolean LJJ;
    public final long LJJI;
    public final C448470HbW LJJIII;
    public final int[] LJJIIJ;
    public final boolean LJJIIZ;
    public final String LJJIIZI;
    public final InterfaceC448920HcF LJJIJ;
    public final boolean LJJIJIIJI;
    public final boolean LJJIJIIJIL;
    public final boolean LJJIJIL;
    public final IPushCommonConfiguration LJJIJL;
    public final boolean LJJIL;
    public final boolean LJJIZ;
    public final boolean LJJJ;
    public final boolean LJJJI;
    public final boolean LJJJIL;
    public final boolean LJJJJ;
    public volatile PushCommonConfiguration LJJJJI;
    public boolean LJJIIJZLJL = true;
    public final boolean LJJIFFI = false;
    public final boolean LJJII = false;
    public final ClientDisplayFeature LJJIJLIJ = null;

    public final PushCommonConfiguration LIZ() {
        if (this.LJJJJI == null) {
            synchronized (this) {
                if (this.LJJJJI == null) {
                    this.LJJJJI = new PushCommonConfiguration();
                    this.LJJJJI.mApplication = this.LIZ;
                    this.LJJJJI.mAid = this.LIZIZ;
                    this.LJJJJI.mHost = this.LJIILJJIL;
                    this.LJJJJI.mVersionCode = this.LIZJ;
                    this.LJJJJI.mUpdateVersionCode = this.LIZLLL;
                    this.LJJJJI.mVersionName = this.LJ;
                    this.LJJJJI.mAppName = this.LJIIIZ;
                    this.LJJJJI.mChannel = this.LJII;
                    this.LJJJJI.mExtraParams = this.LJIILLIIL;
                    this.LJJJJI.getClass();
                    this.LJJJJI.mEnableRealTimeReportEvent = this.LJJIFFI;
                    this.LJJJJI.mIsDebugMode = this.LJFF;
                    this.LJJJJI.mIPushCommonEventSender = this.LJIIL;
                    this.LJJJJI.mIsThroughMsgEncrypt = this.LJJIJIIJIL;
                    this.LJJJJI.mEnableAlog = this.LJJIIZ;
                    this.LJJJJI.mAbProvider = null;
                    this.LJJJJI.mIPushCommonConfiguration = this.LJJIJL;
                    this.LJJJJI.mIsBoe = this.LJJII;
                    this.LJJJJI.mClientDisplayFeature = this.LJJIJLIJ;
                    this.LJJJJI.mSelfAid = String.valueOf(this.LIZIZ);
                    this.LJJJJI.mProcess = this.LJIIIIZZ;
                    this.LJJJJI.mEnableLazy = this.LJJIL;
                    this.LJJJJI.mIsLaunchFromIcon = this.LJJJJ;
                }
            }
        }
        return this.LJJJJI;
    }

    public C447790HaQ(Application application, C448060Har c448060Har, boolean z, int i, String str, C0HZU c0hzu, List list, C0HK3 c0hk3, C451270Hg2 c451270Hg2, String str2, InterfaceC449000HcN interfaceC449000HcN, InterfaceC448890HcC interfaceC448890HcC, InterfaceC448950HcI interfaceC448950HcI, C0HIC c0hic, InterfaceC448540Hbd interfaceC448540Hbd, boolean z2, IAccountService iAccountService, C0HIB c0hib, C448470HbW c448470HbW, int[] iArr, InterfaceC448920HcF interfaceC448920HcF, C447950Hag c447950Hag) {
        this.LIZ = application;
        this.LIZIZ = c448060Har.LIZ;
        this.LIZJ = c448060Har.LIZIZ;
        this.LIZLLL = c448060Har.LIZLLL;
        this.LJ = c448060Har.LIZJ;
        this.LJII = c448060Har.LJ;
        this.LJIIIZ = c448060Har.LJFF;
        this.LJFF = z;
        this.LJI = i;
        this.LJIIIIZZ = str;
        this.LJIIJ = c0hzu;
        this.LJIIJJI = new CopyOnWriteArrayList(list);
        this.LJIIL = c0hk3;
        this.LJIILIIL = c451270Hg2;
        this.LJIILJJIL = str2;
        this.LJIILL = interfaceC449000HcN;
        this.LJIILLIIL = interfaceC448890HcC;
        this.LJIIZILJ = interfaceC448950HcI;
        this.LJIJ = c0hic;
        this.LJIJI = interfaceC448540Hbd;
        this.LJIJJ = z2;
        this.LJIJJLI = iAccountService;
        this.LJIL = c0hib;
        this.LJJ = c447950Hag.LJIIZILJ;
        this.LJJI = c447950Hag.LJIJ;
        this.LJJIII = c448470HbW;
        this.LJJIIJ = iArr;
        this.LJJIJ = interfaceC448920HcF;
        this.LJJIIZ = c447950Hag.LJJ;
        this.LJJIIZI = c447950Hag.LJJI;
        this.LJJIJIIJI = c447950Hag.LJJIFFI;
        this.LJJIJIIJIL = c447950Hag.LJJII;
        this.LJJIJL = c447950Hag.LJJIIJ;
        this.LJJIJIL = c447950Hag.LJJIII;
        this.LJJIL = c447950Hag.LJJIIJZLJL;
        this.LJJJ = c447950Hag.LJJIIZI;
        this.LJJIZ = c447950Hag.LJJIIZ;
        this.LJJJI = c447950Hag.LJJIJ;
        this.LJJJIL = c447950Hag.LJJIJIIJI;
        this.LJJJJ = c447950Hag.LJJIJIIJIL;
    }
}
