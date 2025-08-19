package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.base.BeautifyAdjustPercentBar;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nI8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433250nI8 extends RecyclerView.Adapter<C1433270nIA> {
    public final C1433240nI7 a;
    public final InterfaceC1433280nIB b;
    public Sticker c;
    public final Map<String, Integer> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C1434790nKc> composerConfigList;
        Sticker sticker = this.c;
        if (sticker != null && (composerConfigList = sticker.getComposerConfigList()) != null) {
            return composerConfigList.size();
        }
        return 0;
    }

    public C1433250nI8(C1433240nI7 config, C1433170nI0 onLevelChangeListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onLevelChangeListener, "onLevelChangeListener");
        this.a = config;
        this.b = onLevelChangeListener;
        this.d = new LinkedHashMap();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3aec, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0nIA
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Sticker sticker;
        List<C1434790nKc> composerConfigList;
        final C1434790nKc c1434790nKc;
        int iLIZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        BeautifyAdjustPercentBar beautifyAdjustPercentBar = (BeautifyAdjustPercentBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.l9k);
        if (beautifyAdjustPercentBar != null && (sticker = this.c) != null && (composerConfigList = sticker.getComposerConfigList()) != null && (c1434790nKc = composerConfigList.get(holder.getAdapterPosition())) != null) {
            C1433240nI7 c1433240nI7 = this.a;
            beautifyAdjustPercentBar.D1(c1433240nI7.LIZ, c1433240nI7.LIZIZ, c1433240nI7.LIZJ);
            beautifyAdjustPercentBar.E1(c1434790nKc.LJ(), this.a.LIZLLL);
            beautifyAdjustPercentBar.setEnableSingeAdjust(this.a.LJ);
            if (c1434790nKc.LIZIZ()) {
                beautifyAdjustPercentBar.H1(50, -50, c1434790nKc.LIZ(), false);
            } else {
                beautifyAdjustPercentBar.H1(100, 0, c1434790nKc.LIZ(), true);
            }
            Integer num = (Integer) ((LinkedHashMap) this.d).get(c1434790nKc.LJFF());
            if (num != null) {
                iLIZ = num.intValue();
            } else {
                iLIZ = c1434790nKc.LIZ();
            }
            beautifyAdjustPercentBar.setPercent(iLIZ);
            beautifyAdjustPercentBar.setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0nI9
                @Override // X.InterfaceC1394760mI3
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZ(int i2) {
                    C1433250nI8 c1433250nI8 = this.LIZ;
                    Sticker sticker2 = c1433250nI8.c;
                    if (sticker2 != null) {
                        c1433250nI8.b.LIZ(sticker2, c1434790nKc);
                    }
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZLLL(int i2) {
                    C1433250nI8 c1433250nI8 = this.LIZ;
                    Sticker sticker2 = c1433250nI8.c;
                    if (sticker2 != null) {
                        c1433250nI8.b.LIZIZ(sticker2, c1434790nKc, i2);
                    }
                }
            });
        }
    }
}
