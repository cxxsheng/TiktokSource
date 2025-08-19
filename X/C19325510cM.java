package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.RadiusLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.recuser.config.RelationPostAwemeConfig;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.recpost.RelationPostAwemeHolder;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.recpost.UIParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10cM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19325510cM extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final RelationPostAwemeConfig a;
    public C19324410cB b;
    public final List<C1901410zTE> c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C19325510cM(RelationPostAwemeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        RadiusLayout radiusLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2c41, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        UIParam uIParam = new UIParam(this.a.LJ);
        if (this.a.LJ.LJII && (radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._39t_res_0x7f0ac400)) != null) {
            radiusLayout.setRadius(0.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(((Number) uIParam.LIZIZ.getValue()).intValue(), ((Number) uIParam.LIZJ.getValue()).intValue()));
        return new RelationPostAwemeHolder(this.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0175  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r11, int r12) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19325510cM.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
