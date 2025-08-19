package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.FpsVersionOpt_2600;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0ehB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102820ehB implements InterfaceC2137908Ja {
    public static final C1102820ehB a = new C1102820ehB();
    public static volatile boolean b;
    public static volatile Aweme c;

    @Override // X.InterfaceC2137908Ja
    public final void Uj(Aweme aweme) {
        String aid;
        c = aweme;
        C1109240erX.LIZ.getClass();
        if (((Boolean) FpsVersionOpt_2600.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAwemeChanged() called with: newAweme = ");
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            CrashlyticsWrapper.log(4, "UGUndertakeBizShower", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onAwemeChanged() called with: newAweme = ");
            sb2.append(aweme);
            CrashlyticsWrapper.log(4, "UGUndertakeBizShower", StringBuilderCache.release(sb2));
        }
        C1109240erX.LIZ();
    }
}
