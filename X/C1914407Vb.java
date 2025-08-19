package X;

import Y.ACListenerS41S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.NewPaidLiveUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1914407Vb extends C07VV {
    public final String k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public View f1268m;
    public TextView n;
    public TextView o;
    public TextView p;

    @Override // X.C07VV
    public final Integer LIZ() {
        return Integer.valueOf(R.layout.__res_0x7f0d4016);
    }

    @Override // X.C07VV
    public final void LJII() throws Throwable {
        HSImageView hSImageView;
        HSImageView hSImageView2;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        TextView textView2;
        super.LJII();
        ViewGroup viewGroup2 = this.c;
        TextView textView3 = null;
        if (viewGroup2 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.k_m_res_0x7f0a4c9b);
        } else {
            hSImageView = null;
        }
        this.f = hSImageView;
        ViewGroup viewGroup3 = this.c;
        if (viewGroup3 != null) {
            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.k_l_res_0x7f0a4c9a);
        } else {
            hSImageView2 = null;
        }
        this.g = hSImageView2;
        ViewGroup viewGroup4 = this.c;
        if (viewGroup4 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.k_k_res_0x7f0a4c99);
        } else {
            viewGroup = null;
        }
        this.l = viewGroup;
        ViewGroup viewGroup5 = this.c;
        if (viewGroup5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.k4__res_0x7f0a4b52);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.f1268m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup6 = this.c;
        if (viewGroup6 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.k4_);
        } else {
            textView = null;
        }
        this.n = textView;
        ViewGroup viewGroup7 = this.c;
        if (viewGroup7 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.k_n_res_0x7f0a4c9c);
        } else {
            textView2 = null;
        }
        this.o = textView2;
        ViewGroup viewGroup8 = this.c;
        if (viewGroup8 != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.k_o_res_0x7f0a4c9d);
        }
        this.p = textView3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1914407Vb(IPaidSceneScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidRoomIMMaskView[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(scope.getSceneEnum());
        sb.append("][");
        sb.append(scope.getPaidSceneViewEntry());
        sb.append(']');
        this.k = StringBuilderCache.release(sb);
    }

    @Override // X.C07PL
    public final void aL0(IRenderView iRenderView, boolean z) {
        boolean z2;
        ViewGroup viewGroup;
        if (this.i) {
            ViewGroup viewGroup2 = this.c;
            if ((viewGroup2 == null || viewGroup2.getVisibility() != 0) && (viewGroup = this.c) != null) {
                viewGroup.setVisibility(0);
            }
            ALogger.d(this.k, "render has rendered, skip");
            return;
        }
        LJIIIIZZ();
        View view = this.f1268m;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 224));
        }
        TextView textView = this.n;
        if (textView != null) {
            String strLJJIII = this.b.LJII;
            if (strLJJIII == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a33c);
            }
            textView.setText(strLJJIII);
        }
        TextView textView2 = this.p;
        if (textView2 != null) {
            String strLJJIII2 = this.b.LJ;
            if (strLJJIII2 == null) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a343);
            }
            textView2.setText(strLJJIII2);
        }
        TextView textView3 = this.o;
        if (textView3 != null) {
            String strLJJII = this.b.LJFF;
            if (strLJJII == null) {
                NewPaidLiveUtils newPaidLiveUtils = NewPaidLiveUtils.LIZ;
                Room roomLIZLLL = LIZLLL();
                if (roomLIZLLL != null && roomLIZLLL.isMergeFirstShow()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                strLJJII = newPaidLiveUtils.LJJII(null, z2, false);
            }
            textView3.setText(strLJJII);
        }
        logTempMaskShow();
        ViewGroup viewGroup3 = this.c;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        this.i = true;
    }
}
