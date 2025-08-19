package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1EOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284931EOy extends AbsPagerAdapter {
    public final List<C264250AHc> d;
    public final String e;
    public final InterfaceC2284941EOz f;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<C264250AHc> list = this.d;
        if (list == null) {
            return 0;
        }
        if (((ArrayList) list).size() > 1) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return ((ArrayList) this.d).size();
    }

    @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (obj == null) {
            return;
        }
        View view = (View) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        if (this.a.size() < ((ArrayList) this.d).size()) {
            this.a.add(view);
        }
    }

    @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        C2284921EOx c2284921EOx;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d3c93, viewGroup, false);
            c2284921EOx = new C2284921EOx(view, viewGroup.getContext(), this.e, this.f);
            view.setTag(c2284921EOx);
        } else {
            c2284921EOx = (C2284921EOx) view.getTag();
        }
        List<C264250AHc> list = this.d;
        if (list != null && !((ArrayList) list).isEmpty()) {
            List<C264250AHc> list2 = this.d;
            C264250AHc c264250AHc = (C264250AHc) ((ArrayList) list2).get(i % ((ArrayList) list2).size());
            c2284921EOx.LJII = i % ((ArrayList) this.d).size();
            c2284921EOx.LJ = c264250AHc;
            if (c264250AHc != null) {
                c2284921EOx.LIZJ.setVisibility(8);
                String strLJ = c264250AHc.LJ();
                if (c264250AHc.LIZJ() != null && c264250AHc.LIZJ().getUrls() != null && c264250AHc.LIZJ().getUrls().size() > 0) {
                    c2284921EOx.LIZ.setImageURI(c264250AHc.LIZJ().getUrls().get(0));
                }
                if (TextUtils.isEmpty(strLJ)) {
                    c2284921EOx.LIZIZ.setVisibility(8);
                } else {
                    c2284921EOx.LIZIZ.setVisibility(0);
                    c2284921EOx.LIZIZ.setText(strLJ);
                    return view;
                }
            }
        }
        return view;
    }

    public C2284931EOy(Context context, LayoutInflater layoutInflater, String str, InterfaceC2284941EOz interfaceC2284941EOz) {
        super(context, layoutInflater);
        this.d = new ArrayList();
        this.e = str;
        this.f = interfaceC2284941EOz;
    }
}
