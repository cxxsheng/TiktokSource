package X;

import Y.AObjectS144S0100000_4;
import android.view.View;
import android.view.ViewStub;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;

/* renamed from: X.08dL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2202808dL extends AbstractC550510Lbi implements Observer<C09BC> {
    public boolean i;
    public AObjectS144S0100000_4 j;

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
    }

    public abstract void LJIILJJIL(View view);

    public abstract void LJIILL();

    public abstract void LJIILLIIL();

    public abstract void LJIIZILJ();

    public abstract void LJIJ();

    public void LJIJI(C21337418Vl c21337418Vl) {
    }

    public abstract boolean LJIJJ();

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        LJIILL();
    }

    public AbstractC2202808dL(View view) {
        super(view, null);
    }

    @Override // X.AbstractC550510Lbi
    public void LJIIIIZZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("holder_on_pause", this, false);
        c1318760kJT.al1("on_page_selected", this, false);
        c1318760kJT.al1("video_on_pause", this, false);
        c1318760kJT.al1("ad_on_fragment_resume", this, false);
        c1318760kJT.al1("ad_on_fragment_pager_resume", this, false);
        c1318760kJT.al1("on_page_unselected", this, false);
    }

    @Override // X.AbstractC550510Lbi
    public void LJFF(VideoItemParams videoItemParams) {
        LJI(videoItemParams);
        if (!(this.e instanceof ViewStub)) {
            return;
        }
        if (LJIJJ()) {
            if (!this.i) {
                LJIILJJIL(((ViewStub) this.e).inflate());
                this.i = true;
            }
            LJIIZILJ();
            return;
        }
        if (!this.i) {
            return;
        }
        this.e.setVisibility(8);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    @Override // androidx.lifecycle.Observer
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onChanged(X.C09BC r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.a
            boolean r2 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJLJ(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "top view base data key = "
            r1.append(r0)
            if (r5 != 0) goto La5
            java.lang.String r0 = "kvData null"
        L13:
            r1.append(r0)
            java.lang.String r0 = " aweme is live = "
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r5 == 0) goto L32
            if (r2 == 0) goto L32
            java.lang.String r1 = r5.LIZ
            r1.getClass()
            int r0 = r1.hashCode()
            r3 = 0
            switch(r0) {
                case -895459340: goto L33;
                case -23234504: goto L3c;
                case 189888713: goto La9;
                case 249129690: goto Lb2;
                case 350216171: goto L51;
                case 1628582276: goto L85;
                default: goto L32;
            }
        L32:
            return
        L33:
            java.lang.String r0 = "ad_on_fragment_pager_resume"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L45
            return
        L3c:
            java.lang.String r0 = "ad_on_fragment_resume"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L45
            return
        L45:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.a
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJI(r0)
            if (r0 == 0) goto L32
            r4.LJIJ()
            return
        L51:
            java.lang.String r0 = "on_page_selected"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L32
            r4.LJIIZILJ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.a
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJI(r0)
            if (r0 != 0) goto L32
            androidx.fragment.app.Fragment r0 = r4.f
            if (r0 == 0) goto L32
            Y.AObjectS144S0100000_4 r0 = r4.j
            if (r0 != 0) goto L75
            Y.AObjectS144S0100000_4 r1 = new Y.AObjectS144S0100000_4
            r0 = 26
            r1.<init>(r4, r0)
            r4.j = r1
        L75:
            kotlin.Lazy<com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM> r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM.LJFF
            com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM r0 = X.C03HC.LIZ()
            X.0tYA<X.18Vl> r2 = r0.LIZIZ
            androidx.fragment.app.Fragment r1 = r4.f
            Y.AObjectS144S0100000_4 r0 = r4.j
            r2.observe(r1, r0, r3)
            return
        L85:
            java.lang.String r0 = "on_page_unselected"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L32
            r4.LJIILL()
            Y.AObjectS144S0100000_4 r0 = r4.j
            if (r0 == 0) goto La1
            kotlin.Lazy<com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM> r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM.LJFF
            com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM r0 = X.C03HC.LIZ()
            X.0tYA<X.18Vl> r1 = r0.LIZIZ
            Y.AObjectS144S0100000_4 r0 = r4.j
            r1.removeObserver(r0)
        La1:
            r0 = 0
            r4.j = r0
            return
        La5:
            java.lang.String r0 = r5.LIZ
            goto L13
        La9:
            java.lang.String r0 = "holder_on_pause"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lbb
            return
        Lb2:
            java.lang.String r0 = "video_on_pause"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lbb
            return
        Lbb:
            r4.LJIILLIIL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2202808dL.onChanged(X.09BC):void");
    }
}
