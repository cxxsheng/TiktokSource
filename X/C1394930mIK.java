package X;

import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mIK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1394930mIK extends RecyclerView.Adapter<C1394970mIO> {
    public final C0UCM a;
    public final C0RE3 b;
    public final List<C1395010mIS> c;
    public final /* synthetic */ C1394920mIJ d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2032, parent, false);
        if (this.d.h.LIZLLL) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().width = Math.max((int) (((C706770RhA.LJIIIZ(parent.getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.d.h.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 5.7f), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1394970mIO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbsToolbarItemConfiguration absToolbarItemConfigurationLJIIJJI;
        SmartImageView smartImageView;
        C1394970mIO holder = (C1394970mIO) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1395010mIS c1395010mIS = (C1395010mIS) ((ArrayList) this.c).get(i);
        InterfaceC1394960mIN interfaceC1394960mIN = this.b.LJFF.LIZ;
        if (interfaceC1394960mIN != null) {
            absToolbarItemConfigurationLJIIJJI = interfaceC1394960mIN.LJIIJJI(c1395010mIS.a);
        } else {
            absToolbarItemConfigurationLJIIJJI = null;
        }
        int i2 = c1395010mIS.c;
        if (i2 != -1) {
            SmartImageView smartImageView2 = holder.a;
            if (smartImageView2 != null) {
                smartImageView2.setImageResource(i2);
            }
        } else {
            Drawable drawable = c1395010mIS.e;
            if (drawable != null) {
                SmartImageView smartImageView3 = holder.a;
                if (smartImageView3 != null) {
                    smartImageView3.setImageDrawable(drawable);
                }
            } else {
                C2226908hE c2226908hE = c1395010mIS.d;
                if (c2226908hE != null && (smartImageView = holder.a) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                }
            }
        }
        Float f = c1395010mIS.k;
        if (f != null && !Intrinsics.areEqual(f, 1.0f)) {
            SmartImageView smartImageView4 = holder.a;
            if (smartImageView4 != null) {
                smartImageView4.setAlpha(0.5f);
            }
            TextView textView = holder.b;
            if (textView != null) {
                textView.setAlpha(0.5f);
            }
        } else {
            SmartImageView smartImageView5 = holder.a;
            if (smartImageView5 != null) {
                smartImageView5.setAlpha(0.8f);
            }
            TextView textView2 = holder.b;
            if (textView2 != null) {
                textView2.setAlpha(1.0f);
            }
        }
        TextView textView3 = holder.b;
        if (textView3 != null) {
            textView3.setText(c1395010mIS.f);
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1373670lk2.LIZLLL(itemView, new ALambdaS303S0300000_29(this, holder, absToolbarItemConfigurationLJIIJJI, 31));
        C1394920mIJ c1394920mIJ = this.d;
        View itemView2 = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        c1394920mIJ.LLJJIJIL(c1395010mIS, absToolbarItemConfigurationLJIIJJI, itemView2);
    }

    public C1394930mIK(C1394920mIJ c1394920mIJ, C0UCM toolbarApi, C0RE3 componentConfig) {
        Intrinsics.checkNotNullParameter(toolbarApi, "toolbarApi");
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        this.d = c1394920mIJ;
        this.a = toolbarApi;
        this.b = componentConfig;
        this.c = new ArrayList();
    }
}
