package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.host.tempo.view.DitoTempoModel;
import com.bytedance.locallife.host.tempo.view.DitoTempoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0za3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1905640za3 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DitoTempoView<Object> a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public RunnableC1905640za3(DitoTempoView<Object> ditoTempoView, String str, String str2) {
        this.a = ditoTempoView;
        this.b = str;
        this.c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C1910780ziL c1910780ziL;
        DitoNode ditoNode;
        Map<String, String> template;
        DitoTempoView<Object> ditoTempoView = this.a;
        String str = this.b;
        String str2 = this.c;
        try {
            DitoTempoModel model = ditoTempoView.getModel();
            String str3 = null;
            if (model != null && (c1910780ziL = model.LJI) != 0) {
                Pair[] pairArr = new Pair[2];
                C1532150pre c1532150pre = C1532150pre.LJ;
                c1532150pre.getClass();
                String strLIZ = c1532150pre.LIZ();
                DitoTempoModel model2 = ditoTempoView.getModel();
                if (model2 != null && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                    str3 = template.get("url");
                }
                pairArr[0] = TuplesKt.to("geckoId", GeckoUtils.getLatestChannelVersion("offlineX", strLIZ, Uri.parse(str3).getQueryParameter("channel")).toString());
                pairArr[1] = TuplesKt.to("bundle", ditoTempoView.getBundle());
                c1910780ziL.LIZ = MapsKt__MapsKt.mapOf(pairArr);
                c1910780ziL.LIZIZ = str;
                c1910780ziL.LIZLLL = str2;
                str3 = c1910780ziL;
            }
            Result.m1866constructorimpl(str3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.tem1.v.DitoTempoView$updateCustomComponentStats$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
