package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.host.tempo2.view.DitoTempo2View;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0za2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1905630za2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DitoTempo2View a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public RunnableC1905630za2(DitoTempo2View ditoTempo2View, String str, String str2) {
        this.a = ditoTempo2View;
        this.b = str;
        this.c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C1910780ziL c1910780ziL;
        DitoNode ditoNode;
        Map<String, String> template;
        DitoTempo2View ditoTempo2View = this.a;
        String str = this.b;
        String str2 = this.c;
        try {
            C1905690za8 model = ditoTempo2View.getModel();
            String str3 = null;
            if (model != null && (c1910780ziL = model.LJI) != 0) {
                Pair[] pairArr = new Pair[2];
                C1532150pre c1532150pre = C1532150pre.LJ;
                c1532150pre.getClass();
                String strLIZ = c1532150pre.LIZ();
                C1905690za8 model2 = ditoTempo2View.getModel();
                if (model2 != null && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                    str3 = template.get("url");
                }
                pairArr[0] = TuplesKt.to("geckoId", GeckoUtils.getLatestChannelVersion("offlineX", strLIZ, Uri.parse(str3).getQueryParameter("channel")).toString());
                pairArr[1] = TuplesKt.to("bundle", ditoTempo2View.getBundle());
                c1910780ziL.LIZ = MapsKt__MapsKt.mapOf(pairArr);
                c1910780ziL.LIZIZ = str;
                c1910780ziL.LIZLLL = str2;
                str3 = c1910780ziL;
            }
            Result.m1866constructorimpl(str3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.tempo2.v.DitoTempo2View$updateCustomComponentStats$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
