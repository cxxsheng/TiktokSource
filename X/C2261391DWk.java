package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileHolderMethodCostOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PostUnreadNoticeInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261391DWk extends AbstractC2261431DWo {
    public C1693150u3K LIZJ;
    public DmtTextView LIZLLL;
    public String LJ;
    public int LJFF;
    public int LJI;
    public String LJII;

    @Override // X.C1DY5
    public final boolean isVisible() {
        return true;
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        return this.LJ;
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LJJLIIIJJI() {
        int i = this.LJFF;
        String str = "";
        if (i > 0) {
            String str2 = this.LJII;
            if (str2 != null) {
                str = str2;
            }
            C1017580cTh.LIZ(i, str, UGCMonitor.EVENT_COMMENT);
            return;
        }
        int i2 = this.LJI;
        if (i2 <= 0) {
            return;
        }
        String str3 = this.LJII;
        if (str3 != null) {
            str = str3;
        }
        C1017580cTh.LIZ(i2, str, "like");
    }

    public final void LIZLLL() {
        DmtTextView dmtTextView;
        if (ProfileHolderMethodCostOptExp.LIZ() && this.LIZLLL == null) {
            C1693150u3K c1693150u3K = this.LIZJ;
            if (c1693150u3K != null) {
                dmtTextView = (DmtTextView) c1693150u3K.LIZ(R.id._3h0_res_0x7f0abf98);
            } else {
                dmtTextView = null;
            }
            this.LIZLLL = dmtTextView;
        }
        int i = 99;
        if (this.LJFF > 0) {
            StringBuilder sb = StringBuilderCache.get();
            int i2 = this.LJFF;
            if (i2 <= 99) {
                i = i2;
            }
            sb.append(i);
            sb.append("个新评论");
            this.LJ = StringBuilderCache.release(sb);
        } else if (this.LJI > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            int i3 = this.LJI;
            if (i3 <= 99) {
                i = i3;
            }
            sb2.append(i);
            sb2.append("个新点赞");
            this.LJ = StringBuilderCache.release(sb2);
        }
        DmtTextView dmtTextView2 = this.LIZLLL;
        if (dmtTextView2 != null) {
            ViewExtensionsKt.LJIIIIZZ(dmtTextView2);
        }
        DmtTextView dmtTextView3 = this.LIZLLL;
        if (dmtTextView3 != null) {
            dmtTextView3.setText(this.LJ);
        }
        if (LIZIZ()) {
            LIZJ(14, this.LIZLLL);
        }
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.LIZ(itemView);
        if (ProfileHolderMethodCostOptExp.LIZ()) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3h1_res_0x7f0abf99);
            if (viewStub != null) {
                this.LIZJ = new C1693150u3K(viewStub);
                return;
            }
            return;
        }
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3h1_res_0x7f0abf99);
        if (viewStub2 == null) {
            return;
        }
        this.LIZLLL = (DmtTextView) new C1693150u3K(viewStub2).LIZ(R.id._3h0_res_0x7f0abf98);
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJ(aweme, z)) {
            LIZLLL();
            return true;
        }
        DmtTextView dmtTextView = this.LIZLLL;
        if (dmtTextView != null) {
            ViewExtensionsKt.makeGone(dmtTextView);
            return false;
        }
        return false;
    }

    public final boolean LJ(Aweme aweme, boolean z) {
        int iIntValue;
        int iIntValue2;
        Integer unreadDiggCount;
        Integer unreadCommentCount;
        if (z) {
            return false;
        }
        this.LJII = aweme.getAid();
        PostUnreadNoticeInfo postUnreadNoticeInfo = aweme.postUnreadNoticeInfo;
        if (postUnreadNoticeInfo != null && (unreadCommentCount = postUnreadNoticeInfo.getUnreadCommentCount()) != null) {
            iIntValue = unreadCommentCount.intValue();
        } else {
            iIntValue = 0;
        }
        this.LJFF = iIntValue;
        PostUnreadNoticeInfo postUnreadNoticeInfo2 = aweme.postUnreadNoticeInfo;
        if (postUnreadNoticeInfo2 != null && (unreadDiggCount = postUnreadNoticeInfo2.getUnreadDiggCount()) != null) {
            iIntValue2 = unreadDiggCount.intValue();
        } else {
            iIntValue2 = 0;
        }
        this.LJI = iIntValue2;
        if (this.LJFF <= 0 && iIntValue2 <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        if (LJ(aweme, z)) {
            LIZLLL();
            return true;
        }
        DmtTextView dmtTextView = this.LIZLLL;
        if (dmtTextView != null) {
            ViewExtensionsKt.makeGone(dmtTextView);
            return false;
        }
        return false;
    }
}
