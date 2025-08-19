package X;

import Y.AObjectS137S0000000_46;
import Y.AObjectS143S0000000_53;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.CommentLikeListView;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Y5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C872770Y5o {
    public final ImageView LIZ;
    public final TextView LIZIZ;
    public final ViewGroup LIZJ;
    public CommentLikeListView LIZLLL;
    public long LJ;
    public int LJFF;
    public C1ERC LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final InterfaceC872790Y5q LJIIL;
    public boolean LJIILIIL;
    public final Context LJIILJJIL;
    public Aweme LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public boolean LJIJ;
    public final boolean LJIJI;
    public final C872780Y5p LJIJJ;

    public void LJIIJ() {
        this.LJIJ = false;
    }

    public boolean LJFF() {
        return this.LJIILIIL;
    }

    public void LJIIL() {
        if (this.LIZ == null) {
            return;
        }
        this.LIZ.animate().scaleY(0.0f).scaleX(0.0f).setDuration(120L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new RunnableC2280381E7l(this, (String) AwemePaasTargetUtilsKt.call(new AObjectS143S0000000_53(6)))).start();
    }

    public final void LIZ() {
        String strRelease;
        if (this.LIZIZ == null) {
            return;
        }
        if (this.LJIILIIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已选中，赞");
            sb.append(this.LIZIZ.getText().toString());
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("赞");
            sb2.append(this.LIZIZ.getText().toString());
            strRelease = StringBuilderCache.release(sb2);
        }
        C0HHR.LIZ(this.LIZJ, strRelease);
    }

    public final void LJ() {
        int i;
        ImageView imageView = this.LIZ;
        if (imageView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i2 = layoutParams.width;
        int i3 = this.LJII;
        if (i2 == i3 && (i = layoutParams.height) == this.LJIIIIZZ) {
            int i4 = this.LJIIIZ;
            if (i2 != i4 || i != this.LJIIJ) {
                layoutParams.width = i4;
                layoutParams.height = this.LJIIJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, layoutParams);
            }
        } else {
            layoutParams.width = i3;
            layoutParams.height = this.LJIIIIZZ;
            this.LIZ.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, layoutParams);
        }
        if (this.LJIIJJI >= 0) {
            if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS137S0000000_46(8))).booleanValue() && this.LJIJI) {
                this.LIZ.setImageResource(R.drawable.__res_0x7f0841ec);
                return;
            } else {
                this.LIZ.setImageResource(this.LJIIJJI);
                return;
            }
        }
        this.LIZ.setImageResource(R.drawable.__res_0x7f081f63);
    }

    public void LJIIIZ(CommentLikeListView commentLikeListView) {
        this.LIZLLL = commentLikeListView;
    }

    public String LIZJ(long j) {
        if (j <= 0) {
            if (!this.LJIILLIIL) {
                return "";
            }
            return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112493);
        }
        return C1HGI.LIZIZ(j);
    }

    public final void LIZLLL(Aweme aweme) {
        if (this.LJIILJJIL != null && aweme != null) {
            if (!this.LJIILIIL) {
                LJIILL(true);
            } else {
                LJIILL(false);
            }
        }
    }

    public void LJIILJJIL(boolean z) {
        int i = this.LJIIJJI;
        if (i > 0) {
            this.LIZ.setImageDrawable(ContextCompat.getDrawable(this.LJIILJJIL, i));
        }
        this.LIZ.setSelected(z);
    }

    public void LJIILIIL(final View view) {
        if (view == null) {
            return;
        }
        view.animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new Runnable() { // from class: X.03pt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
            }
        }).start();
    }

    public void LIZIZ(Aweme aweme) {
        long diggCount;
        TextView textView;
        this.LJIILL = aweme;
        if (!this.LJIIZILJ) {
            String strLIZIZ = C877450YNo.LIZIZ(aweme);
            if (!TextUtils.isEmpty(strLIZIZ) && (textView = this.LIZIZ) != null) {
                textView.setText(strLIZIZ);
            }
        }
        if (this.LJIILL.getStatistics() == null) {
            diggCount = 0;
        } else {
            diggCount = this.LJIILL.getStatistics().getDiggCount();
        }
        this.LJ = diggCount;
        this.LJFF = this.LJIILL.getUserDigg();
        boolean z = true;
        if (this.LJIILL.getUserDigg() != 1) {
            z = false;
        }
        LJIILL(z);
        LIZ();
    }

    public void LJIILL(boolean z) {
        if (this.LJIILL != null) {
            this.LJIILIIL = z;
            ImageView imageView = this.LIZ;
            if (imageView == null) {
                return;
            }
            imageView.setSelected(z);
            if (!this.LJIIZILJ) {
                TextView textView = this.LIZIZ;
                if (textView == null) {
                    return;
                }
                if (z) {
                    if (this.LJFF == 1) {
                        textView.setText(LIZJ(this.LJ));
                    } else {
                        textView.setText(LIZJ(this.LJ + 1));
                    }
                } else if (this.LJFF == 1) {
                    textView.setText(LIZJ(this.LJ - 1));
                } else {
                    textView.setText(LIZJ(this.LJ));
                }
            } else {
                CommentLikeListView commentLikeListView = this.LIZLLL;
                if (commentLikeListView == null) {
                    return;
                }
                if (z) {
                    if (this.LJFF == 1) {
                        commentLikeListView.LIZIZ(this.LJ);
                    } else {
                        commentLikeListView.LIZIZ(this.LJ + 1);
                    }
                } else if (this.LJFF == 1) {
                    commentLikeListView.LIZIZ(this.LJ - 1);
                } else {
                    commentLikeListView.LIZIZ(this.LJ);
                }
            }
            LIZ();
        }
    }

    public final void LJI(long j, String str) {
        LJII(j, str, "click_like", null);
    }

    public void LJIIJJI(View view, Aweme aweme) {
        if (aweme == null) {
            return;
        }
        if (!this.LJIILIIL && aweme.getUserDigg() == 0) {
            if (this.LJIJ) {
                LJIIL();
                return;
            } else {
                LJIILJJIL(true);
                return;
            }
        }
        if (this.LJIJ) {
            LJIILIIL(view);
        } else {
            LJIILJJIL(false);
        }
    }

    public void LJIIIIZZ(long j, Aweme aweme) {
        if (aweme != null && aweme.getStatus() != null && NetworkUtils.isNetworkAvailable(this.LJIILJJIL) && aweme.getUserDigg() == 0 && aweme.isCanPlay() && !aweme.getStatus().isDelete() && !PrivacyPermissionService.LIZIZ.LIZ(aweme) && !this.LJIILIIL) {
            LJIILL(true);
            InterfaceC872790Y5q interfaceC872790Y5q = this.LJIIL;
            if (interfaceC872790Y5q != null) {
                interfaceC872790Y5q.LLLLIL("click_double_like", 1, j, this.LJIILL);
            }
            LJIIL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJII(final long j, final String str, final String str2, Map map) {
        String aid;
        final Map map2 = map;
        if (DiggNotCheckLoginExperiment.LJFF()) {
            Aweme aweme = this.LJIILL;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = "";
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aid);
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
            AccountProxyService.showLogin(currentActivity, str, "click_like", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0Y5n
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LJII(j, str, str2, map2);
                }
            });
            return;
        }
        LJIIJJI(this.LIZ, this.LJIILL);
        if (!NetworkUtils.isNetworkAvailable(this.LJIILJJIL)) {
            DmtToast.makeNegativeToast(this.LJIILJJIL, R.string.network_unavailable).show();
            return;
        }
        Aweme aweme2 = this.LJIILL;
        if (this.LJIILJJIL == null || aweme2 == null) {
            return;
        }
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put("btm_id", this.LJIIL.LLILLL());
        boolean z = true;
        if (!this.LJIILIIL && aweme2.getUserDigg() == 0) {
            LJIILL(true);
            InterfaceC872790Y5q interfaceC872790Y5q = this.LJIIL;
            if (interfaceC872790Y5q == 0) {
                return;
            }
            interfaceC872790Y5q.P(this.LJIILL, 1, str2, j, map2);
            return;
        }
        if (this.LJIILIIL && aweme2.getUserDigg() != 0) {
            LJIILL(false);
            InterfaceC872790Y5q interfaceC872790Y5q2 = this.LJIIL;
            if (interfaceC872790Y5q2 == 0) {
                return;
            }
            interfaceC872790Y5q2.P(this.LJIILL, 0, str2, j, map2);
            return;
        }
        if (aweme2.getUserDigg() != 1) {
            z = false;
        }
        this.LJIILIIL = z;
        LJIILL(z);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Y5p] */
    public C872770Y5o(Context context, ImageView imageView, TextView textView, InterfaceC872790Y5q interfaceC872790Y5q, boolean z) {
        this.LJIIJJI = -1;
        this.LJIILLIIL = true;
        this.LJIJ = true;
        this.LJIJI = true;
        this.LJIJJ = new InterfaceC880280YYl() { // from class: X.0Y5p
            /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
            @Override // X.InterfaceC880280YYl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onAnimationEnd() {
                /*
                    r3 = this;
                    X.0Y5o r0 = r3.LIZ
                    android.widget.ImageView r2 = r0.LIZ
                    if (r2 != 0) goto L7
                    return
                L7:
                    r0 = 254(0xfe, float:3.56E-43)
                    r2.setImageAlpha(r0)
                    X.0Y5o r1 = r3.LIZ
                    int r0 = r1.LJIIJJI
                    if (r0 < 0) goto L43
                    Y.AObjectS137S0000000_46 r1 = new Y.AObjectS137S0000000_46
                    r0 = 9
                    r1.<init>(r0)
                    java.lang.Object r0 = com.ss.aweme.paas.AwemePaasTargetUtilsKt.call(r1)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L38
                    X.0Y5o r1 = r3.LIZ
                    boolean r0 = r1.LJIJI
                    if (r0 == 0) goto L38
                    android.content.Context r1 = r1.LJIILJJIL
                    r0 = 2131247596(0x7f0841ec, float:1.811173E38)
                    android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
                L34:
                    r2.setImageDrawable(r0)
                    return
                L38:
                    X.0Y5o r0 = r3.LIZ
                    android.content.Context r1 = r0.LJIILJJIL
                    int r0 = r0.LJIIJJI
                    android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
                    goto L34
                L43:
                    android.content.Context r1 = r1.LJIILJJIL
                    r0 = 2131238755(0x7f081f63, float:1.8093798E38)
                    android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
                    goto L34
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C872780Y5p.onAnimationEnd():void");
            }
        };
        this.LJIILJJIL = context;
        this.LJIIL = interfaceC872790Y5q;
        this.LJIIZILJ = z;
        this.LIZ = imageView;
        this.LIZIZ = textView;
        this.LJII = (int) UIUtils.dip2Px(context, 25.0f);
        this.LJIIIIZZ = (int) UIUtils.dip2Px(context, 25.0f);
        int iDip2Px = (int) UIUtils.dip2Px(context, 25.0f);
        this.LJIIIZ = iDip2Px;
        this.LJIIJ = iDip2Px;
        LJ();
    }

    public C872770Y5o(Context context, ImageView imageView, TextView textView, InterfaceC872790Y5q interfaceC872790Y5q, int i, int i2) {
        this(context, imageView, textView, interfaceC872790Y5q, i, i2, true);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Y5p] */
    public C872770Y5o(Context context, ImageView imageView, TextView textView, InterfaceC872790Y5q interfaceC872790Y5q, int i, int i2, boolean z) {
        this.LJIIJJI = -1;
        this.LJIILLIIL = true;
        this.LJIJ = true;
        this.LJIJI = true;
        this.LJIJJ = new InterfaceC880280YYl() { // from class: X.0Y5p
            @Override // X.InterfaceC880280YYl
            public final void onAnimationEnd() {
                /*
                    this = this;
                    X.0Y5o r0 = r3.LIZ
                    android.widget.ImageView r2 = r0.LIZ
                    if (r2 != 0) goto L7
                    return
                L7:
                    r0 = 254(0xfe, float:3.56E-43)
                    r2.setImageAlpha(r0)
                    X.0Y5o r1 = r3.LIZ
                    int r0 = r1.LJIIJJI
                    if (r0 < 0) goto L43
                    Y.AObjectS137S0000000_46 r1 = new Y.AObjectS137S0000000_46
                    r0 = 9
                    r1.<init>(r0)
                    java.lang.Object r0 = com.ss.aweme.paas.AwemePaasTargetUtilsKt.call(r1)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L38
                    X.0Y5o r1 = r3.LIZ
                    boolean r0 = r1.LJIJI
                    if (r0 == 0) goto L38
                    android.content.Context r1 = r1.LJIILJJIL
                    r0 = 2131247596(0x7f0841ec, float:1.811173E38)
                    android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
                L34:
                    r2.setImageDrawable(r0)
                    return
                L38:
                    X.0Y5o r0 = r3.LIZ
                    android.content.Context r1 = r0.LJIILJJIL
                    int r0 = r0.LJIIJJI
                    android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
                    goto L34
                L43:
                    android.content.Context r1 = r1.LJIILJJIL
                    r0 = 2131238755(0x7f081f63, float:1.8093798E38)
                    android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
                    goto L34
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C872780Y5p.onAnimationEnd():void");
            }
        };
        this.LJIJI = z;
        this.LJIILJJIL = context;
        this.LJIIL = interfaceC872790Y5q;
        this.LJIIZILJ = false;
        this.LIZ = imageView;
        this.LIZIZ = textView;
        this.LIZJ = null;
        if (i2 > 0) {
            this.LJIIJJI = i2;
        }
        float f = i < 0 ? 20 : i;
        this.LJII = (int) UIUtils.dip2Px(context, f);
        this.LJIIIIZZ = (int) UIUtils.dip2Px(context, f);
        this.LJIIIZ = (int) UIUtils.dip2Px(context, f);
        this.LJIIJ = (int) UIUtils.dip2Px(context, f);
        LJ();
    }
}
