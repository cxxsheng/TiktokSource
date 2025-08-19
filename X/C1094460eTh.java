package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1094460eTh {
    public boolean LIZIZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return true;
    }

    public boolean LIZJ(Context context, SharePackage sharePackage, boolean z) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    public void LIZLLL(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public void LJFF(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public void LJI(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public static void LIZ(C1440650nU4 c1440650nU4, Map map) {
        Intrinsics.checkNotNullParameter(c1440650nU4, "<this>");
        if (map == null) {
            return;
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                c1440650nU4.LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.bas116", "aal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
