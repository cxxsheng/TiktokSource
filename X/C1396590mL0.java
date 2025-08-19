package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mL0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396590mL0 extends AbstractC1367260lZh<C1396610mL2> {
    public final Function1<C1396610mL2, Unit> o;
    public final Function1<C1396610mL2, Unit> p;
    public final Function0<Unit> q;

    @Override // X.AbstractC1367000lZH
    public final int getBasicItemViewType(int i) {
        return R.layout.__res_0x7f0d35cc;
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
        return new C1396600mL1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.o, this.p);
    }

    @Override // X.AbstractC1367000lZH
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        if (viewHolder instanceof C1396600mL1) {
            C1396600mL1 c1396600mL1 = (C1396600mL1) viewHolder;
            Object obj = this.f3277m.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C1396610mL2 data = (C1396610mL2) obj;
            c1396600mL1.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1396600mL1.itemView, new ACListenerS16S0200000_2(c1396600mL1, data, 1104));
            if (data.LIZJ() != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(data.LIZJ()));
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f0806c5;
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0806c5);
                lightenImageRequestBuilderLoad.into(c1396600mL1.c);
                lightenImageRequestBuilderLoad.display();
            } else {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0806c5);
                lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad2.into(c1396600mL1.c);
                lightenImageRequestBuilderLoad2.display();
            }
            c1396600mL1.d.setText(data.LJ());
            TextView textView = c1396600mL1.e;
            List<String> listLIZ = data.LIZ();
            if (listLIZ != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
            } else {
                str = null;
            }
            textView.setText(str);
            c1396600mL1.b.invoke(data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1396590mL0(Function1<? super C1396610mL2, Unit> onSelect, Function1<? super C1396610mL2, Unit> onBind, Function0<Unit> onFooterBind) {
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        Intrinsics.checkNotNullParameter(onFooterBind, "onFooterBind");
        this.o = onSelect;
        this.p = onBind;
        this.q = onFooterBind;
    }
}
