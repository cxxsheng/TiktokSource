package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.route.AdRouterParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0qXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558200qXf {
    public final AdRouterParams LIZ = new AdRouterParams(null);

    public final void LIZIZ(String str) {
        AdRouterParams.CommonData commonData = this.LIZ.getCommonData();
        if (str == null) {
            str = "";
        }
        commonData.getClass();
        commonData.LJ = str;
    }

    public final void LIZJ(String str) {
        AdRouterParams.DownloadData downloadData = this.LIZ.getDownloadData();
        if (str == null) {
            str = "";
        }
        downloadData.getClass();
        downloadData.LJI = str;
    }

    public final void LIZLLL(String str) {
        AdRouterParams.DownloadData downloadData = this.LIZ.getDownloadData();
        if (str == null) {
            str = "";
        }
        downloadData.getClass();
        downloadData.LJFF = str;
    }

    public final void LJFF(String str) {
        AdRouterParams.DownloadData downloadData = this.LIZ.getDownloadData();
        if (str == null) {
            str = "";
        }
        downloadData.getClass();
        downloadData.LIZ = str;
    }

    public final void LJII(String str) {
        AdRouterParams.CommonData commonData = this.LIZ.getCommonData();
        if (str == null) {
            str = "";
        }
        commonData.getClass();
        commonData.LIZJ = str;
    }

    public final void LJIIIIZZ(String str) {
        C0US2 c0us2 = this.LIZ.LIZJ;
        if (str == null) {
            str = "";
        }
        c0us2.getClass();
        c0us2.LIZ = str;
    }

    public final void LJIIIZ(String str) {
        AdRouterParams.DownloadData downloadData = this.LIZ.getDownloadData();
        if (str == null) {
            str = "";
        }
        downloadData.getClass();
        downloadData.LIZIZ = str;
    }

    public final void LJIIJ(String str) {
        AdRouterParams.WebUrlData webUrlData = this.LIZ.getWebUrlData();
        if (str == null) {
            str = "";
        }
        webUrlData.getClass();
        webUrlData.LIZIZ = str;
    }

    public final void LJIIJJI(String str) {
        AdRouterParams.WebUrlData webUrlData = this.LIZ.getWebUrlData();
        if (str == null) {
            str = "";
        }
        webUrlData.getClass();
        webUrlData.LIZ = str;
    }

    public final void LJI(List list) {
        Collection<? extends String> arrayList;
        List<String> geckoChannel = this.LIZ.getLynxData().getGeckoChannel();
        if (geckoChannel != null) {
            geckoChannel.clear();
            if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                arrayList = new ArrayList<>();
            }
            geckoChannel.addAll(arrayList);
        }
    }

    public final void LIZ(String str) {
        try {
            this.LIZ.getCommonData().LIZIZ = Long.parseLong(str);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mannor_data.rou.adr4", "adId", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJ(String str) {
        try {
            this.LIZ.getCommonData().LIZ = Long.parseLong(str);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mannor_data.rou.adr4", "cre1id", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
