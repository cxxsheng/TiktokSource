package X;

import Y.AObjectS168S0100000_31;
import Y.AObjectS181S0100000_44;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.195B, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C195B extends AnonymousClass1957 {
    public final AObjectS181S0100000_44 A;
    public final AObjectS168S0100000_31 B;
    public boolean w;
    public final AObjectS181S0100000_44 x;
    public final AObjectS181S0100000_44 y;
    public final AObjectS168S0100000_31 z;

    @Override // X.AnonymousClass1956
    public final String LIZJ() {
        return "compliance_top_page";
    }

    @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AnonymousClass1956
    public final void LJIIJ() {
        if (!this.w) {
            return;
        }
        this.w = false;
        LJIILLIIL("othershow", "compliance");
        AnonymousClass1957.LJIILL(0, "show_result", "compliance", this.b, 0, null);
    }

    @Override // X.AnonymousClass1956, X.C195Y
    public final void release() {
        super.release();
        C195J c195j = this.e;
        if (c195j != null) {
            c195j.p.removeObserver(this.x);
            c195j.q.removeObserver(this.y);
            c195j.f4491t.removeObserver(this.z);
            c195j.r.removeObserver(this.A);
            c195j.u.removeObserver(this.B);
        }
    }

    @Override // X.AnonymousClass1956
    public final void LJFF() {
        C1673830tYA<Object> c1673830tYA;
        C1673830tYA<Object> c1673830tYA2;
        C1673830tYA<C1573630qwY> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        C1673830tYA<String> c1673830tYA5;
        super.LJFF();
        Fragment fragment = this.d;
        if (fragment != null) {
            C195J c195j = this.e;
            if (c195j != null && (c1673830tYA5 = c195j.p) != null) {
                c1673830tYA5.observe(fragment, this.x, false);
            }
            C195J c195j2 = this.e;
            if (c195j2 != null && (c1673830tYA4 = c195j2.q) != null) {
                c1673830tYA4.observe(fragment, this.y, false);
            }
            C195J c195j3 = this.e;
            if (c195j3 != null && (c1673830tYA3 = c195j3.f4491t) != null) {
                c1673830tYA3.observe(fragment, this.z, false);
            }
            C195J c195j4 = this.e;
            if (c195j4 != null && (c1673830tYA2 = c195j4.r) != null) {
                c1673830tYA2.observe(fragment, this.A, false);
            }
            C195J c195j5 = this.e;
            if (c195j5 != null && (c1673830tYA = c195j5.u) != null) {
                c1673830tYA.observe(fragment, this.B, false);
            }
        }
    }

    @Override // X.AnonymousClass1956, X.C195Y
    public final void LIZ(Boolean bool) {
        bool.booleanValue();
        this.w = false;
    }

    @Override // X.AnonymousClass1956
    public final void LJIIJJI(String str) {
        AnonymousClass1957.LJIILL(1, "show_result", "compliance", this.b, !this.w ? 1 : 0, str);
        if (!this.w) {
            return;
        }
        this.w = false;
        if (str == null) {
            return;
        }
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "othershow_fail";
        anonymousClass1922.LIZJ = "compliance";
        anonymousClass1922.LIZLLL = str;
        Aweme mAweme = this.b;
        Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
        anonymousClass1922.LIZJ(mAweme);
        LJIIL(anonymousClass1922.LIZLLL());
    }

    public final void LJIILLIIL(String str, String str2) {
        String string;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        Long groupId;
        String string2;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Long creativeId;
        Aweme aweme = this.b;
        String str3 = "";
        if (aweme == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeId = awemeRawAdLIZIZ3.getCreativeId()) == null || (string = creativeId.toString()) == null) {
            string = "";
        }
        Aweme aweme2 = this.b;
        if (aweme2 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (logExtra = awemeRawAdLIZIZ2.getLogExtra()) == null) {
            logExtra = "";
        }
        Aweme aweme3 = this.b;
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (groupId = awemeRawAdLIZIZ.getGroupId()) != null && (string2 = groupId.toString()) != null) {
            str3 = string2;
        }
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("draw_ad", str, string, logExtra, str3, null);
        c19818112ZcLIZ.LIZLLL(str2, "refer");
        c19818112ZcLIZ.LIZLLL("bullet_card", "sub_refer");
        c19818112ZcLIZ.LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C195B(Context context, Aweme aweme, C195K adHalfWebPage) {
        super(context, aweme, adHalfWebPage);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(adHalfWebPage, "adHalfWebPage");
        this.v = R.drawable.__res_0x7f083237;
        this.x = new AObjectS181S0100000_44(this, 183);
        this.y = new AObjectS181S0100000_44(this, 182);
        this.z = new AObjectS168S0100000_31(this, 78);
        this.A = new AObjectS181S0100000_44(this, 184);
        this.B = new AObjectS168S0100000_31(this, 77);
    }
}
