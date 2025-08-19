package X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;

/* renamed from: X.12HN, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12HN {
    public static final Resources LJIILL;
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public float LIZLLL;
    public int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public int LJIIIIZZ;
    public InterfaceC1244704nC LJIIIZ;
    public int LJIIJ;
    public InterfaceC1244704nC LJIIJJI;
    public Drawable LJIIL;
    public C12HW LJIILIIL;
    public int LJIILJJIL;

    static {
        Resources resources;
        C12HE appInfo;
        Context contextLJFF;
        InterfaceC19768712Gc interfaceC19768712GcLIZ = C19769512Gk.LIZ();
        if (interfaceC19768712GcLIZ != null && (appInfo = interfaceC19768712GcLIZ.getAppInfo()) != null && (contextLJFF = appInfo.LJFF()) != null) {
            resources = contextLJFF.getResources();
        } else {
            resources = null;
        }
        LJIILL = resources;
    }

    public C12HN() throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor5;
        String string;
        Resources resources = LJIILL;
        if (resources != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.white);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = -1;
        }
        this.LIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        if (resources != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.black);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = -1;
        }
        this.LIZIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        this.LIZJ = (resources == null || (string = resources.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1165d7)) == null) ? "" : string;
        if (resources != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.white);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = 0;
        }
        this.LJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3;
        if (resources != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.white);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4 = 0;
        }
        this.LJFF = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4;
        if (resources != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, com.ss.android.ugc.aweme.R.color.__res_0x7f06155a);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor5 = 0;
        }
        this.LJI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor5;
        this.LJII = resources != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, com.ss.android.ugc.aweme.R.color.__res_0x7f061559) : 0;
        this.LJIIIIZZ = -1;
        this.LJIIJ = -1;
        this.LJIILJJIL = -1;
    }
}
