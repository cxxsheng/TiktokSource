package X;

import Y.ACListenerS48S0100000_11;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0J8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491410J8u extends RecyclerView.Adapter<C491420J8v> {
    public final int a;
    public List<C0J18> b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final C492590JDi g;
    public final BdpAppContext h;
    public final ACListenerS48S0100000_11 i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C0J18> list = this.b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d257d, viewGroup, false);
        if (C492550JDe.LIZIZ == null) {
            C492550JDe.LIZIZ();
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(C492550JDe.LIZIZ.LJIIL);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable2);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(stateListDrawable);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q3n);
        if (C492550JDe.LIZIZ == null) {
            C492550JDe.LIZIZ();
        }
        textView.setTextColor(C492550JDe.LIZIZ.LJIIJ);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q3h);
        if (C492550JDe.LIZIZ == null) {
            C492550JDe.LIZIZ();
        }
        textView2.setTextColor(C492550JDe.LIZIZ.LJIIJJI);
        return new C491420J8v(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MetaInfo metaInfo;
        C491420J8v c491420J8v = (C491420J8v) viewHolder;
        C0J18 c0j18 = this.b.get(i);
        if (c0j18 != null && (metaInfo = c0j18.LIZ) != null) {
            c491420J8v.itemView.setTag(R.id.q3n, Integer.valueOf(i));
            if (i == 0) {
                ((ViewGroup.MarginLayoutParams) c491420J8v.itemView.getLayoutParams()).topMargin = this.c;
            } else {
                ((ViewGroup.MarginLayoutParams) c491420J8v.itemView.getLayoutParams()).topMargin = 0;
            }
            if (i == getItemCount() - 1) {
                ((ViewGroup.MarginLayoutParams) c491420J8v.itemView.getLayoutParams()).bottomMargin = this.e;
            } else {
                ((ViewGroup.MarginLayoutParams) c491420J8v.itemView.getLayoutParams()).bottomMargin = 0;
            }
            View view = c491420J8v.itemView;
            int i2 = this.a;
            int i3 = this.d / 2;
            view.setPadding(i2, i3, i2, i3);
            if (TextUtils.isEmpty(metaInfo.icon)) {
                RoundedImageView roundedImageView = c491420J8v.a;
                if (C492550JDe.LIZIZ == null) {
                    C492550JDe.LIZIZ();
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(C492550JDe.LIZIZ.LJIIIIZZ);
                roundedImageView.setImageDrawable(gradientDrawable);
            } else {
                try {
                    BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
                    Context context = c491420J8v.itemView.getContext();
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(metaInfo.icon);
                    if (C492550JDe.LIZIZ == null) {
                        C492550JDe.LIZIZ();
                    }
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setShape(0);
                    gradientDrawable2.setColor(C492550JDe.LIZIZ.LJIIIIZZ);
                    bdpLoadImageOptions.placeholder(gradientDrawable2);
                    bdpLoadImageOptions.into(c491420J8v.a);
                    bdpImageService.loadImage(context, bdpLoadImageOptions);
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v1.ui.mgd1", "obivhol", "java/lang/RuntimeException", ProfileManager.VERSION);
                    AppBrandLogger.eWithThrowable("_MG_Adapter", "onBindViewHolder: load image failed", e);
                }
            }
            c491420J8v.b.setText(String.valueOf(metaInfo.appName));
            c491420J8v.c.setText(c0j18.LIZIZ);
        }
    }

    public C491410J8u(BdpAppContext bdpAppContext, List<C0J18> list, int i, int i2, int i3, C492590JDi c492590JDi, String str) {
        this.a = 12;
        this.h = bdpAppContext;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = c492590JDi;
        this.f = str;
        if (list != null && !list.isEmpty()) {
            this.b = list;
            notifyDataSetChanged();
        } else {
            this.b = Collections.emptyList();
            notifyDataSetChanged();
        }
        bdpAppContext.getApplicationContext();
        this.a = (int) C496360JRv.LIZIZ(12);
        this.i = new ACListenerS48S0100000_11(this, 31);
    }
}
