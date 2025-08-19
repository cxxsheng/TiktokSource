package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396570mKy extends AbstractC1367260lZh<C1396660mL7> {
    public final Function1<C1396660mL7, Unit> o;
    public final Function1<C1396660mL7, Unit> p;
    public final Function0<Unit> q;

    @Override // X.AbstractC1367000lZH
    public final int getBasicItemViewType(int i) {
        return R.layout.__res_0x7f0d35d2;
    }

    @Override // X.AbstractC1367010lZI, X.AbstractC1367000lZH
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        super.onBindFooterViewHolder(viewHolder);
        this.q.invoke();
    }

    @Override // X.AbstractC1367000lZH
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1396580mKz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.o, this.p);
    }

    @Override // X.AbstractC1367000lZH
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C1396580mKz) {
            C1396580mKz c1396580mKz = (C1396580mKz) viewHolder;
            Object obj = this.f3277m.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C1396660mL7 data = (C1396660mL7) obj;
            c1396580mKz.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1396580mKz.itemView, new ACListenerS16S0200000_2(c1396580mKz, data, 1105));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(data.LJI()));
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(c1396580mKz.c);
            Context context = c1396580mKz.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CircleOptions.Builder builder = new CircleOptions.Builder();
            builder.LIZIZ = C693020R0f.LIZ(context, 1.0f);
            builder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF");
            builder.roundAsCircle(true);
            CircleOptions circleOptionsBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(circleOptionsBuild, "build(...)");
            lightenImageRequestBuilderLoad.circle(circleOptionsBuild);
            lightenImageRequestBuilderLoad.display();
            c1396580mKz.d.setText(data.LJFF());
            c1396580mKz.e.setText(data.LIZ());
            String strLIZ = data.LIZ();
            if (strLIZ != null && strLIZ.length() == 0) {
                c1396580mKz.e.setVisibility(8);
            } else {
                c1396580mKz.e.setVisibility(0);
            }
            c1396580mKz.b.invoke(data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1396570mKy(Function1<? super C1396660mL7, Unit> onSelect, Function1<? super C1396660mL7, Unit> onBind, Function0<Unit> onFooterBind) {
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        Intrinsics.checkNotNullParameter(onFooterBind, "onFooterBind");
        this.o = onSelect;
        this.p = onBind;
        this.q = onFooterBind;
    }
}
