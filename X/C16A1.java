package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16A1, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C16A1 implements AnonymousClass1689<C16A3> {
    public final View a;
    public final AtomicInteger b;

    public abstract View LIZ();

    public abstract SmartImageView LIZJ();

    public abstract DmtTextView LIZLLL();

    @Override // X.AnonymousClass1689
    public final void reset() {
    }

    public C16A1(View origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.a = origin;
        this.b = new AtomicInteger();
    }

    @Override // X.AnonymousClass1689
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C16A3 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.b.incrementAndGet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("render:");
        sb.append(this.b.get());
        sb.append(", state:");
        sb.append(state);
        ALog.d("PoiAnchor#SuffixView", StringBuilderCache.release(sb));
        LIZ().setVisibility(8);
        LIZLLL().setVisibility(8);
        SmartImageView smartImageViewLIZJ = LIZJ();
        if (smartImageViewLIZJ instanceof View) {
            smartImageViewLIZJ.setVisibility(8);
        }
        if (!state.LIZIZ) {
            return;
        }
        LJFF(state.LIZJ, state.LIZLLL, state.LJ);
    }

    public void LJFF(String str, UrlModel urlModel, C1013310cMo c1013310cMo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("render:");
        sb.append(this.b.get());
        sb.append(", renderAnchorSuffix:");
        sb.append(str);
        sb.append(": icon:");
        sb.append(urlModel);
        ALog.d("PoiAnchor#SuffixView", StringBuilderCache.release(sb));
        if (str == null) {
            return;
        }
        DmtTextView dmtTextViewLIZLLL = LIZLLL();
        SmartImageView smartImageViewLIZJ = LIZJ();
        if (smartImageViewLIZJ instanceof View) {
            smartImageViewLIZJ.setVisibility(8);
        }
        dmtTextViewLIZLLL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getContext().getResources(), R.color.__res_0x7f060097));
        C1214150hak.LJIIIIZZ(dmtTextViewLIZLLL, 0);
        float fLIZ = 11.0f;
        if (FeedUiOptAB.LIZJ()) {
            fLIZ = FeedUiOptAB.LIZ(11.0f);
        }
        dmtTextViewLIZLLL.setTextSize(2, fLIZ);
        if (urlModel != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 183);
            sb2.append(str);
            C16A8.LIZJ(null, dmtTextViewLIZLLL, StringBuilderCache.release(sb2));
        } else {
            C16A8.LIZJ(null, dmtTextViewLIZLLL, str);
        }
        View viewLIZ = LIZ();
        if (urlModel == null) {
            viewLIZ.setVisibility(dmtTextViewLIZLLL.getVisibility());
        } else {
            viewLIZ.setVisibility(8);
        }
    }
}
