package X;

import Y.ARunnableS175S0200000_44;
import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.19Yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21601019Yv implements Observer {
    public C1330400kcF b;
    public boolean c;
    public Aweme d;
    public String e;
    public JSONObject f;
    public int g;
    public C1318760kJT h;
    public final Context i;
    public final View j;
    public View k;

    /* renamed from: m, reason: collision with root package name */
    public Fragment f4519m;
    public C1025120cfr n;
    public int o;
    public int p;
    public VideoItemParams q;
    public String l = "click";
    public final boolean a = true;

    public abstract void LIZ(VideoItemParams videoItemParams);

    public void LIZIZ() {
    }

    public abstract void LIZLLL(C09BC c09bc);

    public abstract void LJFF(View view);

    public boolean LJIIIIZZ(C09BC c09bc) {
        return false;
    }

    public abstract void LJIIIZ(C1318760kJT c1318760kJT);

    public abstract void LJIIJJI();

    public void LJIIL(C09BC c09bc) {
    }

    public void LJIILIIL() {
    }

    public void LJIILJJIL() {
    }

    public void LJIILL() {
    }

    public final boolean LJI() {
        Aweme aweme = this.d;
        if (aweme != null && aweme.isImage()) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (LJII()) {
            DmtToast.makeNegativeToast(this.i, R.string.__res_0x7f110287).show();
            return true;
        }
        return false;
    }

    public boolean LJII() {
        boolean zLJJJLIIL = CommonAdDataBaseUtils.LJJJLIIL(this.d);
        Aweme aweme = this.d;
        if ((aweme == null || !aweme.isAd()) && zLJJJLIIL) {
            return true;
        }
        return false;
    }

    public AbstractC21601019Yv(View view) {
        this.i = view.getContext();
        this.j = view;
        C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(this, 111), true));
    }

    public final void LJIIZILJ(Map<String, Object> map) {
        if (map != null) {
            if (this.a) {
                C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS175S0200000_44(this, map, 41), true));
            } else {
                this.l = (String) map.get("enterMethod");
                this.f = (JSONObject) map.get("reqId");
            }
        }
    }

    public void LJ(VideoItemParams videoItemParams) {
        this.q = videoItemParams;
        if (videoItemParams == null) {
            return;
        }
        if (videoItemParams.LJJJJ() != null) {
            this.d = videoItemParams.LJJJJ();
        } else {
            this.d = videoItemParams.getAweme();
        }
        this.g = videoItemParams.getPageType();
        this.e = videoItemParams.getEventType();
        this.f = videoItemParams.LJJIJIIJIL();
        this.l = videoItemParams.LJIJI();
        this.f4519m = videoItemParams.fragment;
        this.n = videoItemParams.feedItemFragment;
        this.o = videoItemParams.LJI();
        this.p = videoItemParams.LJJIFFI();
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJIIJ, reason: merged with bridge method [inline-methods] */
    public final void onChanged(C09BC c09bc) {
        if (this.a) {
            if (LJIIIIZZ(c09bc)) {
                return;
            }
            if (c09bc != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" ");
                sb.append(c09bc.LIZ);
                StringBuilderCache.release(sb);
            }
            C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS175S0200000_44(this, c09bc, 42), this.a));
            return;
        }
        if (LJIIIIZZ(c09bc)) {
            return;
        }
        if (c09bc != null && !c09bc.LIZ.equals("video_params")) {
            String str = c09bc.LIZ;
            str.getClass();
            if (!str.equals("on_viewpager_page_selected")) {
                if (str.equals("async_widget_unsafe_data")) {
                    Object obj = c09bc.LIZIZ;
                    if (obj == null) {
                        obj = null;
                    }
                    LJIIZILJ((Map) obj);
                }
            } else {
                LJIILIIL();
            }
            LJIIL(c09bc);
            return;
        }
        C09BC c09bcLJIILLIIL = LJIILLIIL(c09bc);
        LIZIZ();
        LIZLLL(c09bcLJIILLIIL);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C09BC LJIILLIIL(X.C09BC r3) {
        /*
            r2 = this;
            if (r3 == 0) goto Le
            java.lang.String r1 = r3.LIZ
            r1.getClass()
            int r0 = r1.hashCode()
            switch(r0) {
                case -1180796502: goto L27;
                case -98766390: goto L19;
                case 986395595: goto Lf;
                default: goto Le;
            }
        Le:
            return r3
        Lf:
            java.lang.String r0 = "async_widget_unsafe_data"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le
            r0 = 2
            goto L22
        L19:
            java.lang.String r0 = "video_params"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le
            r0 = 1
        L22:
            r1 = 0
            switch(r0) {
                case 0: goto L46;
                case 1: goto L3b;
                case 2: goto L30;
                default: goto L26;
            }
        L26:
            return r3
        L27:
            java.lang.String r0 = "on_viewpager_page_selected"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L46
            return r3
        L30:
            java.lang.Object r0 = r3.LIZIZ
            if (r0 == 0) goto L35
            r1 = r0
        L35:
            java.util.Map r1 = (java.util.Map) r1
            r2.LJIIZILJ(r1)
            return r3
        L3b:
            java.lang.Object r0 = r3.LIZIZ
            if (r0 == 0) goto L40
            r1 = r0
        L40:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r1
            r2.LIZ(r1)
            return r3
        L46:
            r2.LJIILIIL()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC21601019Yv.LJIILLIIL(X.09BC):X.09BC");
    }
}
