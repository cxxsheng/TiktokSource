package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659220tAb extends C1659240tAd {
    public View LIZIZ;
    public View LIZJ;
    public C1659230tAc LIZLLL;
    public C1659230tAc LJ;
    public C1659230tAc LJFF;
    public boolean LJI;

    @Override // X.C1659240tAd
    public final void LIZIZ() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = false;
    }

    public final void LJ(float f) {
        C1659230tAc c1659230tAc = this.LIZLLL;
        C1659230tAc c1659230tAc2 = this.LJ;
        if (c1659230tAc != null && c1659230tAc2 != null) {
            C1664320tIp c1664320tIp = C1664320tIp.LIZIZ;
            float f2 = -f;
            this.LJFF = new C1659230tAc(c1664320tIp.LJ(f2, c1659230tAc.LIZ, c1659230tAc2.LIZ), c1664320tIp.LJ(f2, c1659230tAc.LIZIZ, c1659230tAc2.LIZIZ));
            return;
        }
        this.LJFF = null;
    }

    public final void LIZLLL(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if ((Intrinsics.areEqual(this.LIZIZ, view) && this.LIZLLL != null) || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lgv)) == null) {
            return;
        }
        this.LIZLLL = C1664320tIp.LIZIZ.LIZJ(this.LIZ, Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.hashCode()));
        this.LIZIZ = view;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBeforeColor:");
        sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.hashCode());
        sb.append(' ');
        sb.append(this.LIZLLL);
        StringBuilderCache.release(sb);
    }

    @Override // X.C1659240tAd
    public final void LIZ(Aweme aweme, CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = aweme;
        this.LJI = C1664320tIp.LIZIZ.LJII(new C1664870tJi(params.LIZIZ().LJJJJL, aweme, params.getEventType()));
    }

    public final void LIZJ(View view, Float f) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if ((Intrinsics.areEqual(this.LIZJ, view) && this.LJ != null) || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lgv)) == null) {
            return;
        }
        this.LJ = C1664320tIp.LIZIZ.LIZJ(this.LIZ, Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.hashCode()));
        this.LIZJ = view;
        if (f != null) {
            f.floatValue();
            LJ(f.floatValue() - 1);
        }
    }

    @Override // X.InterfaceC1664830tJe
    public final void transformPage(View page, float f) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (!this.LJI) {
            return;
        }
        if (f == 0.0f) {
            LIZLLL(page);
            LIZJ(page, null);
            LJ(f);
            C1664320tIp.LIZIZ.LIZLLL(this.LIZIZ, this.LJFF);
            return;
        }
        if (f > -1.0f && f < 0.0f) {
            LIZLLL(page);
            LJ(f);
            C1664320tIp.LIZIZ.LIZLLL(this.LIZIZ, this.LJFF);
        } else {
            if (f <= 0.0f || f >= 1.0f) {
                return;
            }
            LIZJ(page, Float.valueOf(f));
            C1664320tIp.LIZIZ.LIZLLL(this.LIZJ, this.LJFF);
        }
    }
}
