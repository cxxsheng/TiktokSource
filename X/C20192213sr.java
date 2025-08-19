package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.experiment.LocationPermissionDialogExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.functions.Function1;

/* renamed from: X.13sr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final /* synthetic */ class C20192213sr implements Function1 {
    public final /* synthetic */ C20192113sq a;
    public final /* synthetic */ int b;

    public /* synthetic */ C20192213sr(C20192113sq c20192113sq, int i) {
        this.a = c20192113sq;
        this.b = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C20192113sq c20192113sq = this.a;
        int i = this.b;
        c20192113sq.getClass();
        if (((Integer) obj).intValue() == 0) {
            InterfaceC455570Hmy interfaceC455570Hmy = (InterfaceC455570Hmy) C455520Hmt.LIZ(InterfaceC455580Hmz.class);
            if (interfaceC455570Hmy != null) {
                interfaceC455570Hmy.LIZ(c20192113sq.b.requireContext());
            } else {
                CrashlyticsWrapper.log(6, "FeedRecommendFragment", "ugDataSDK Service not registered");
            }
        }
        C20234413zf c20234413zf = c20192113sq.b;
        if (!c20234413zf.D) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isAllowCurrent is ");
            sb.append(C20234413zf.XV());
            ALog.i("FeedRecommendFragment", StringBuilderCache.release(sb));
            if (C20234413zf.XV()) {
                if (((Number) LocationPermissionDialogExp.LIZ.getValue()).intValue() >= 1 && i >= ((Number) r1.getValue()).intValue() - 1 && c20234413zf.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                    C773340UFd c773340UFd = new C773340UFd();
                    c773340UFd.LIZ = i;
                    EventBusWrapper.post(c773340UFd);
                    c20234413zf.D = true;
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
