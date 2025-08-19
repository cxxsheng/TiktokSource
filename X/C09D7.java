package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09D7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09D7 {
    public final Context LIZ;
    public final C2266508nc LIZIZ;
    public final InterfaceC872790Y5q LIZJ;
    public long LIZLLL;
    public int LJ;
    public Aweme LJFF;
    public boolean LJI;
    public final DuxTextView LJII;

    public static String LIZ(long j) {
        if (j <= 0) {
            return "点赞";
        }
        return C1HGI.LIZIZ(j);
    }

    public final void LIZJ(boolean z, boolean z2) {
        String strRelease;
        if (this.LJFF != null) {
            this.LJI = z;
            if (z) {
                this.LIZIZ.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), z2);
            } else {
                this.LIZIZ.LIZIZ(-1, z2);
            }
            if (z) {
                if (this.LJ == 1) {
                    this.LJII.setText(LIZ(this.LIZLLL));
                } else {
                    this.LJII.setText(LIZ(this.LIZLLL + 1));
                }
            } else if (this.LJ == 1) {
                this.LJII.setText(LIZ(this.LIZLLL - 1));
            } else {
                this.LJII.setText(LIZ(this.LIZLLL));
            }
        }
        if (this.LJI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已选中，赞");
            sb.append((Object) this.LJII.getText());
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("未选中，赞");
            sb2.append((Object) this.LJII.getText());
            strRelease = StringBuilderCache.release(sb2);
        }
        C0HHR.LIZ(this.LIZIZ, strRelease);
    }

    public C09D7(Context mContext, C2266508nc diggView, C09D9 c09d9) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(diggView, "diggView");
        this.LIZ = mContext;
        this.LIZIZ = diggView;
        this.LIZJ = c09d9;
        this.LJII = diggView.getTextView();
    }

    public final void LIZIZ(final long j, final String eventFrom, final String str) {
        String aid;
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        if (DiggNotCheckLoginExperiment.LJFF()) {
            Aweme aweme = this.LJFF;
            if (aweme != null) {
                Intrinsics.checkNotNull(aweme);
                aid = aweme.getAid();
            } else {
                aid = "";
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aid);
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
            AccountProxyService.showLogin(currentActivity, eventFrom, "click_like", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.09DC
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LIZIZ(j, eventFrom, str);
                }
            });
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(this.LIZ)) {
            DmtToast.makeNegativeToast(this.LIZ, "网络不可用").show();
            return;
        }
        Aweme aweme2 = this.LJFF;
        if (aweme2 == null) {
            return;
        }
        if (!this.LJI && aweme2.getUserDigg() == 0) {
            LIZJ(true, true);
            InterfaceC872790Y5q interfaceC872790Y5q = this.LIZJ;
            if (interfaceC872790Y5q != null) {
                interfaceC872790Y5q.LLLLIL(str, 1, j, this.LJFF);
            }
        } else {
            boolean z = false;
            if (this.LJI && aweme2.getUserDigg() != 0) {
                LIZJ(false, true);
                InterfaceC872790Y5q interfaceC872790Y5q2 = this.LIZJ;
                if (interfaceC872790Y5q2 != null) {
                    interfaceC872790Y5q2.LLLLIL(str, 0, j, this.LJFF);
                }
            } else {
                if (aweme2.getUserDigg() == 1) {
                    z = true;
                }
                this.LJI = z;
                LIZJ(z, true);
            }
        }
        this.LIZIZ.sendAccessibilityEvent(32768);
    }
}
