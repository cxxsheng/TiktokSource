package X;

import Y.ACListenerS42S0100000_4;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08dB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2201808dB extends AbstractC1309630k4k implements Observer<C09BC> {
    public DmtTextView j;
    public DmtTextView k;

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2201808dB(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("user_tracking_seek_bar_start", this, false);
        c1318760kJT.al1("user_tracking_seek_bar_end", this, false);
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2 = null;
        if (view != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iho);
        } else {
            dmtTextView = null;
        }
        this.j = dmtTextView;
        if (view != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ihh);
        }
        this.k = dmtTextView2;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS42S0100000_4(this, 539));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            String str = c09bc.LIZ;
            int iHashCode = str.hashCode();
            if (iHashCode != -1443754244) {
                if (iHashCode == -160283069 && str.equals("user_tracking_seek_bar_start")) {
                    this.c.setAlpha(0.0f);
                    return;
                }
                return;
            }
            if (!str.equals("user_tracking_seek_bar_end")) {
                return;
            }
            this.c.setAlpha(1.0f);
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        Aweme aweme;
        User author;
        User author2;
        super.LJII(c1309640k4l);
        Aweme aweme2 = this.d;
        String nickname = null;
        if (aweme2 != null && (author2 = aweme2.getAuthor()) != null) {
            nickname = author2.getNickname();
        }
        int i = 0;
        if ((nickname == null || nickname.length() == 0) && 1 != 0) {
            DmtTextView dmtTextView = this.k;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
        } else {
            DmtTextView dmtTextView2 = this.k;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            DmtTextView dmtTextView3 = this.k;
            if (dmtTextView3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(nickname);
                dmtTextView3.setText(StringBuilderCache.release(sb));
            }
        }
        DmtTextView dmtTextView4 = this.j;
        if (dmtTextView4 != null) {
            Aweme aweme3 = this.d;
            if (aweme3 != null && aweme3.getAuthor() != null && ((aweme = this.d) == null || (author = aweme.getAuthor()) == null || author.getAuthorSourceType() != 2)) {
                i = 8;
            }
            dmtTextView4.setVisibility(i);
        }
    }
}
