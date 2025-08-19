package X;

import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.cut_downloader.AbsDownloadService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wV5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787240wV5 {
    public final String LIZ;
    public String LIZIZ;
    public final Set<Integer> LIZJ;
    public final /* synthetic */ AbsDownloadService LIZLLL;

    public C1787240wV5(AbsDownloadService this$0, String downloadUrl) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        this.LIZLLL = this$0;
        this.LIZ = downloadUrl;
        this.LIZJ = new LinkedHashSet();
    }

    public final void LIZ(String url, String filePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!Intrinsics.areEqual(url, this.LIZ)) {
            return;
        }
        Set<Integer> set = this.LIZJ;
        AbsDownloadService absDownloadService = this.LIZLLL;
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            List list = (List) ((LinkedHashMap) absDownloadService.b).get(Integer.valueOf(iIntValue));
            if (list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    try {
                        ((InterfaceC1787130wUu) it2.next()).onSuccess(url, filePath);
                    } catch (RemoteException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.cut14.abs50", "su", "android/os/RemoteException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        this.LIZJ.clear();
        this.LIZIZ = filePath;
    }
}
