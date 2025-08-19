package X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentVideoType;
import com.ss.android.ugc.aweme.payment.util.EntertainmentLabelType;
import com.ss.android.ugc.aweme.payment.util.TagType;
import com.ss.ugc.aweme.EntertainmentItemLabel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693100u3F extends AbstractC2261431DWo {
    public DuxTextView LIZJ;
    public C1693150u3K LIZLLL;

    @Override // X.C1DY5
    public final boolean isVisible() {
        return ViewUtils.LJI(this.LIZJ);
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        DuxTextView duxTextView;
        CharSequence text;
        if (!isVisible() || (duxTextView = this.LIZJ) == null || (text = duxTextView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2vf_res_0x7f0abb6c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJ(Aweme aweme, boolean z) {
        int value;
        int value2;
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        if (!z) {
            C1693110u3G c1693110u3G = C1693110u3G.LIZIZ;
            if (c1693110u3G.LJ(aweme) != TagType.NONE.getValue()) {
                String string = null;
                if (this.LIZJ == null) {
                    C1693150u3K c1693150u3K = this.LIZLLL;
                    if (c1693150u3K != null) {
                        duxTextView = (DuxTextView) c1693150u3K.LIZ(R.id._2vc_res_0x7f0abb69);
                    } else {
                        duxTextView = null;
                    }
                    this.LIZJ = duxTextView;
                }
                c1693110u3G.LIZLLL(this.LIZJ, aweme, false, null);
                if (c1693110u3G.LJ(aweme) == TagType.UNPAID.getValue() && (C1693080u3D.LJIILLIIL(aweme) || aweme.entertainmentVideoType == EntertainmentVideoType.SingleVideo.getType() || C1693080u3D.LJIIJJI(aweme))) {
                    c1693110u3G.LIZJ(this.LIZJ);
                }
                C1692490u2G c1692490u2G = C1692490u2G.LIZIZ;
                if (c1692490u2G.LJIIIZ(aweme) && !AccountProxyService.get().userService().isMe(aweme.getAuthorUid())) {
                    DuxTextView duxTextView2 = this.LIZJ;
                    EntertainmentItemLabel entertainmentItemLabel = new EntertainmentItemLabel();
                    if (c1692490u2G.LJIIIIZZ(aweme)) {
                        value2 = EntertainmentLabelType.SERIES_PLAY_AHEAD_COVER_LABEL_UNLOCKED.getValue();
                    } else {
                        value2 = EntertainmentLabelType.SERIES_PLAY_AHEAD_COVER_LABEL_NOT_UNLOCKED.getValue();
                    }
                    entertainmentItemLabel.type = value2;
                    if (c1692490u2G.LJIIIIZZ(aweme)) {
                        Context context = this.LIZ;
                        if (context != null) {
                            string = context.getString(R.string.__res_0x7f111b91);
                        }
                    } else {
                        Context context2 = this.LIZ;
                        if (context2 != null) {
                            string = context2.getString(R.string.__res_0x7f111b90);
                        }
                    }
                    entertainmentItemLabel.text = string;
                    c1693110u3G.LIZIZ(duxTextView2, entertainmentItemLabel, true);
                } else if (C1693080u3D.LJIILIIL(aweme)) {
                    DuxTextView duxTextView3 = this.LIZJ;
                    EntertainmentItemLabel entertainmentItemLabel2 = new EntertainmentItemLabel();
                    if (C1693090u3E.LJIJI(aweme)) {
                        value = EntertainmentLabelType.LONG_VIDEO_VIP_LABEL_PAID.getValue();
                    } else {
                        value = EntertainmentLabelType.LONG_VIDEO_VIP_LABEL_NOT_PAID.getValue();
                    }
                    entertainmentItemLabel2.type = value;
                    Context context3 = this.LIZ;
                    if (context3 != null) {
                        string = context3.getString(R.string.__res_0x7f111b84);
                    }
                    entertainmentItemLabel2.text = string;
                    c1693110u3G.LIZIZ(duxTextView3, entertainmentItemLabel2, true);
                }
            }
        }
        if (LIZIZ()) {
            LIZJ(14, this.LIZJ);
        } else {
            LIZJ(12, this.LIZJ);
        }
        return isVisible();
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        if ((i == 0 || i == 2 || i == 16) && !z) {
            C1693110u3G c1693110u3G = C1693110u3G.LIZIZ;
            if (c1693110u3G.LJ(aweme) != TagType.NONE.getValue()) {
                if (this.LIZJ == null) {
                    C1693150u3K c1693150u3K = this.LIZLLL;
                    if (c1693150u3K != null) {
                        duxTextView = (DuxTextView) c1693150u3K.LIZ(R.id._2vc_res_0x7f0abb69);
                    } else {
                        duxTextView = null;
                    }
                    this.LIZJ = duxTextView;
                }
                c1693110u3G.LIZLLL(this.LIZJ, aweme, false, null);
                if (c1693110u3G.LJ(aweme) == TagType.UNPAID.getValue() && (C1693080u3D.LJIILLIIL(aweme) || aweme.entertainmentVideoType == EntertainmentVideoType.SingleVideo.getType() || C1693080u3D.LJIIJJI(aweme))) {
                    c1693110u3G.LIZJ(this.LIZJ);
                }
            }
        }
        if (LIZIZ()) {
            LIZJ(14, this.LIZJ);
        } else {
            LIZJ(12, this.LIZJ);
        }
        return isVisible();
    }
}
