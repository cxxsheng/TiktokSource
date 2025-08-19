package X;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DYL, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DYL extends AbstractC19264310Ic {
    public ViewStub LJII;
    public View LJIIIZ;
    public View LJIIJ;
    public DmtTextView LJIIJJI;
    public ImageView LJIIL;
    public final long LJIIIIZZ = 250;
    public final Stack<Pair<ViewGroup, boolean[]>> LJIILIIL = new Stack<>();

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        boolean zLJJIII;
        C1DXT c1dxtLIZ;
        Fragment fragment;
        C0XZ2 value;
        C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme != null) {
            C1DXT c1dxtLIZ2 = C1DXD.LIZ(this);
            int i = 0;
            if (c1dxtLIZ2 != null) {
                zLJJIII = c1dxtLIZ2.LJJIII(aweme);
                if (!zLJJIII) {
                }
                ViewStub viewStub = this.LJII;
                Intrinsics.checkNotNull(viewStub);
                viewStub.setVisibility(i);
                if (!zLJJIII && (LJIIIZ() instanceof FragmentActivity) && (c1dxtLIZ = C1DXD.LIZ(this)) != null && (fragment = c1dxtLIZ.LJJ) != null) {
                    IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                    if (iPadMultiScreenDelegate.LJI(fragment)) {
                        Context contextLJIIIZ = LJIIIZ();
                        Intrinsics.checkNotNull(contextLJIIIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        LiveData<C0XZ2> liveDataLJJI = iPadMultiScreenDelegate.LJJI((FragmentActivity) contextLJIIIZ);
                        if (liveDataLJJI != null && (value = liveDataLJJI.getValue()) != null) {
                            int i2 = value.LIZ;
                            if (i2 > 0 && i2 < value.LIZIZ) {
                                DmtTextView dmtTextView = this.LJIIJJI;
                                if (dmtTextView != null) {
                                    dmtTextView.setText(R.string.__res_0x7f116ff2);
                                }
                                ImageView imageView = this.LJIIL;
                                if (imageView != null) {
                                    imageView.setImageResource(R.drawable.__res_0x7f08505a);
                                    return;
                                }
                                return;
                            }
                            DmtTextView dmtTextView2 = this.LJIIJJI;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setText(R.string.__res_0x7f116f51);
                            }
                            ImageView imageView2 = this.LJIIL;
                            if (imageView2 == null) {
                                return;
                            }
                            imageView2.setImageResource(R.drawable.__res_0x7f085060);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            zLJJIII = false;
            i = 8;
            ViewStub viewStub2 = this.LJII;
            Intrinsics.checkNotNull(viewStub2);
            viewStub2.setVisibility(i);
            if (!zLJJIII) {
            }
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(final View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJII = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n9_);
        this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nv__res_0x7f0a5cf6);
        this.LJIIJJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nv8);
        this.LJIIL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nv6);
        ViewStub viewStub = this.LJII;
        if (viewStub != null) {
            viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.1DYO
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub2, View view) {
                    PostLayoutType postLayoutType;
                    DmtTextView dmtTextView;
                    C1DYL c1dyl = this.LIZ;
                    c1dyl.LJIIIZ = view;
                    if (c1dyl.LJIIJ == null) {
                        c1dyl.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nv__res_0x7f0a5cf6);
                    }
                    C1DYL c1dyl2 = this.LIZ;
                    if (c1dyl2.LJIIJJI == null) {
                        c1dyl2.LJIIJJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nv8);
                    }
                    C1DYL c1dyl3 = this.LIZ;
                    if (c1dyl3.LJIIL == null) {
                        c1dyl3.LJIIL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nv6);
                    }
                    C1DYL c1dyl4 = this.LIZ;
                    c1dyl4.getClass();
                    C1DXT c1dxtLIZ = C1DXD.LIZ(c1dyl4);
                    if (c1dxtLIZ != null) {
                        postLayoutType = c1dxtLIZ.LJIIJ;
                    } else {
                        postLayoutType = null;
                    }
                    if (postLayoutType == PostLayoutType.single && (dmtTextView = c1dyl4.LJIIJJI) != null) {
                        dmtTextView.setTextSize(13.0f);
                    }
                }
            });
        }
        ViewStub viewStub2 = this.LJII;
        if (viewStub2 != null) {
            viewStub2.setLayoutResource(R.layout.__res_0x7f0d2b4d);
        }
    }
}
