package X;

import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yB9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851760yB9 extends SkylightVHComponent<C1852000yBX> implements InterfaceC1852050yBc {
    public AppCompatTextView LJIIJJI;

    @Override // X.AbstractC1852350yC6
    public final void LJJLIIIJJIZ() {
        this.LJIIJJI = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id._15n_res_0x7f0ab6ba);
    }

    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        Object obj = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        }
        if ((obj instanceof LiveInfo) && obj != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1852350yC6
    public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        Object obj;
        C1852870yCw c1852870yCw;
        C1852000yBX c1852000yBX = new C1852000yBX();
        BaseInfo baseInfo = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        } else {
            obj = null;
        }
        if (obj instanceof RecommendFriendsInfo) {
            baseInfo = (BaseInfo) obj;
        }
        c1852000yBX.LIZ = baseInfo;
        return c1852000yBX;
    }

    @Override // X.InterfaceC1852050yBc
    public final void LJJII(String str, boolean z) {
        if (z && str != null) {
            AppCompatTextView appCompatTextView = this.LJIIJJI;
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(0);
            }
            AppCompatTextView appCompatTextView2 = this.LJIIJJI;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(str);
                return;
            }
            return;
        }
        AppCompatTextView appCompatTextView3 = this.LJIIJJI;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
    public final void LJJZZIII(C1852000yBX state, UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJZZIII(state, from);
        if (this.LJIIIIZZ) {
            AppCompatTextView appCompatTextView = this.LJIIJJI;
            if (appCompatTextView != null) {
                appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJLIIIIJ().getContext(), R.color.white));
            }
            AppCompatTextView appCompatTextView2 = this.LJIIJJI;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setBackgroundResource(R.drawable.im_bg_session_chatroom);
            }
        }
    }
}
