package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.BaseAdapter;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0kx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343310kx4 extends BaseAdapter {
    public final List<NewFaceStickerBean> a = new ArrayList();
    public final Context b;
    public int c;
    public final Boolean d;

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        List<NewFaceStickerBean> list = this.a;
        if (list == null) {
            return 0;
        }
        return ((ArrayList) list).size();
    }

    public C1343310kx4(FragmentActivity fragmentActivity, Boolean bool) {
        this.d = Boolean.FALSE;
        this.b = fragmentActivity;
        this.d = bool;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        C1343320kx5 c1343320kx5;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.b), R.layout.__res_0x7f0d1e92, viewGroup, false);
            c1343320kx5 = new C1343320kx5();
            c1343320kx5.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ljt);
            if (this.d.booleanValue()) {
                c1343320kx5.LIZ.setBackgroundResource(R.drawable.__res_0x7f0823c7);
            }
            c1343320kx5.LIZIZ = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4__res_0x7f0aa3b5);
            view.setTag(c1343320kx5);
        } else {
            c1343320kx5 = (C1343320kx5) view.getTag();
        }
        c1343320kx5.LIZIZ.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f085c8c);
        FrescoHelper.LJIIJJI(((NewFaceStickerBean) ((ArrayList) this.a).get(i)).iconUrl, c1343320kx5.LIZIZ);
        if (((NewFaceStickerBean) ((ArrayList) this.a).get(i)).mIsSelect) {
            c1343320kx5.LIZ.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1343320kx5.LIZ, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.start();
            return view;
        }
        c1343320kx5.LIZ.setVisibility(4);
        return view;
    }
}
