package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.seekbar.LandscapeOSeekbarPaymentPreviewDrawer;

/* renamed from: X.0tlQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1682050tlQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LandscapeOSeekbarPaymentPreviewDrawer.DrawerStyle.values().length];
        try {
            iArr[LandscapeOSeekbarPaymentPreviewDrawer.DrawerStyle.PAYMENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.pre.see.LandscapeOSeekbarPaymentPreviewDrawer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LandscapeOSeekbarPaymentPreviewDrawer.DrawerStyle.ADS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lon.lan.hom.new5.pre.see.LandscapeOSeekbarPaymentPreviewDrawer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
