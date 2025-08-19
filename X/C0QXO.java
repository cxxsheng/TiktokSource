package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.album.settings.PhotoTabLivePhotoStatic;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.template.ExtensionKt;

/* renamed from: X.0QXO, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0QXO extends RecyclerView.ViewHolder {
    public final SmartImageView a;
    public final TextView b;
    public final TextView c;
    public final FrameLayout d;
    public final View e;
    public String f;
    public MyMediaModel g;
    public final C676080QXb<DmtTextView> h;
    public final C676080QXb<DmtTextView> i;
    public final C676080QXb<View> j;
    public View k;
    public SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public View f2028m;
    public TextView n;
    public int o;
    public boolean p;
    public long q;
    public long r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public float f2029t;
    public boolean u;
    public String v;
    public final /* synthetic */ MvImageChooseAdapter w;

    public final void i2(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (z) {
            this.n.setVisibility(0);
        } else {
            this.n.setVisibility(4);
        }
        this.n.measure(0, 0);
        this.f2028m.measure(0, 0);
        float measuredWidth = this.n.getMeasuredWidth();
        this.n.getMeasuredHeight();
        float fLIZ = C427150GiE.LIZ(20.0d);
        float fLIZ2 = C427150GiE.LIZ(20.0d);
        this.f2028m.getMeasuredWidth();
        float measuredHeight = this.f2028m.getMeasuredHeight();
        this.l.setPivotX(fLIZ);
        this.l.setPivotY(fLIZ2);
        float f7 = 1.0f;
        if (z) {
            f = 1.0f;
            f2 = 0.8f;
        } else {
            f = 0.8f;
            f2 = 1.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.l, "scaleX", f, f2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.l, "scaleY", f, f2);
        float f8 = 0.0f;
        if (z) {
            f3 = 0.0f;
        } else {
            f3 = 1.0f;
            f7 = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f2028m, "alpha", f3, f7);
        float fLIZ3 = measuredWidth + C427150GiE.LIZ(8.0d);
        if (z) {
            f4 = 0.0f;
            f5 = -fLIZ3;
        } else {
            f4 = -fLIZ3;
            f5 = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.l, "translationX", f4, f5);
        float f9 = (measuredHeight - (fLIZ2 * 0.8f)) / 2.0f;
        if (z) {
            f6 = 0.0f;
            f8 = -f9;
        } else {
            f6 = -f9;
        }
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.l, "translationY", f6, f8);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.start();
    }

    public final void j2(boolean z) {
        C676080QXb<View> c676080QXb;
        View view;
        boolean z2;
        boolean z3;
        boolean z4;
        if (this.j == null) {
            return;
        }
        if (z && (!PhotoTabLivePhotoStatic.LIZ() || !this.u)) {
            this.j.LIZIZ(0);
            if (AlbumChangeLivePhotoState.LIZ() && (c676080QXb = this.j) != null && c676080QXb.LIZIZ && (view = c676080QXb.LIZJ) != null && view.getVisibility() == 0 && this.g.isLivePhotoType()) {
                if (this.k == null) {
                    View view2 = this.j.LIZJ;
                    this.k = view2;
                    this.l = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.m8__res_0x7f0a58bb);
                    this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id._2lw_res_0x7f0ab9eb);
                    this.f2028m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.pli);
                }
                if (this.n.getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                MyMediaModel myMediaModel = this.g;
                if (myMediaModel.b >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (myMediaModel.y == LivePhotoMode.LIVE) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (Boolean.valueOf(z4).booleanValue()) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0803f7);
                    lightenImageRequestBuilderLoad.into(this.l);
                    lightenImageRequestBuilderLoad.display();
                    this.n.setText(R.string.__res_0x7f1152cf);
                } else {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0803f6);
                    lightenImageRequestBuilderLoad2.into(this.l);
                    lightenImageRequestBuilderLoad2.display();
                    this.n.setText(R.string.__res_0x7f1152d0);
                }
                if (z2) {
                    if (!z3) {
                        i2(false);
                        return;
                    }
                    return;
                } else {
                    if (!z3) {
                        return;
                    }
                    i2(true);
                    return;
                }
            }
            return;
        }
        this.j.LIZIZ(8);
    }

    public final String h2(CharSequence charSequence, MyMediaModel myMediaModel, boolean z) {
        String str;
        String str2;
        if (charSequence != null && charSequence.toString().length() >= 3) {
            String strSubstring = charSequence.toString().substring(0, charSequence.length() - 3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            SparseArray<String> sparseArray = this.w.A;
            if (z) {
                str2 = sparseArray.get(R.string.__res_0x7f11239a);
            } else {
                str2 = sparseArray.get(R.string.__res_0x7f1123ab);
            }
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.w.LLLLLL(myMediaModel));
        SparseArray<String> sparseArray2 = this.w.A;
        if (z) {
            str = sparseArray2.get(R.string.__res_0x7f11239a);
        } else {
            str = sparseArray2.get(R.string.__res_0x7f1123ab);
        }
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QXO(MvImageChooseAdapter mvImageChooseAdapter, View view, AvAlbumModel avAlbumModel) {
        super(view);
        this.w = mvImageChooseAdapter;
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qo2);
        this.i = new C676080QXb<>((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fsj));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lhq);
        this.b = textView;
        if (AlbumChangeLivePhotoState.LIZ()) {
            this.j = new C676080QXb<>((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o9v));
        } else {
            this.j = new C676080QXb<>((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ngb));
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i0m);
        this.d = frameLayout;
        if (C0QQO.LIZIZ(C0QQO.LIZ)) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            int i = mvImageChooseAdapter.j / 2;
            layoutParams.height = i;
            layoutParams.width = i;
        }
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tj__res_0x7f0a80b7);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ge8);
        this.o = avAlbumModel.g2;
        C676080QXb<DmtTextView> c676080QXb = new C676080QXb<>((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3pl_res_0x7f0ac0d0));
        this.h = c676080QXb;
        view.getContext();
        if (C0QQO.LIZLLL(Integer.valueOf(avAlbumModel.a)) || ExtensionKt.LJIIIIZZ(avAlbumModel.a) || ExtensionKt.LIZLLL(avAlbumModel.a) || (AlbumExtensionKt.LIZJ(mvImageChooseAdapter.f) && !mvImageChooseAdapter.r)) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) c676080QXb.LIZ();
            appCompatTextView.setTextAppearance(view.getContext(), R.style.__res_0x7f1207c5);
            ((FrameLayout.LayoutParams) appCompatTextView.getLayoutParams()).height = (int) UIUtils.dip2Px(view.getContext(), 18.0f);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(view.getContext(), 18.0f), (int) UIUtils.dip2Px(view.getContext(), 18.0f));
            int iDip2Px = (int) UIUtils.dip2Px(view.getContext(), 4.0f);
            layoutParams2.setMargins(0, iDip2Px, iDip2Px, 0);
            layoutParams2.gravity = 8388613;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        }
    }
}
