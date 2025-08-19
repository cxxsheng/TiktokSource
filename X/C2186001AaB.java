package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.logic.model.api.response.ProfileNaviStuffDataModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186001AaB extends RecyclerView.Adapter<C2186011AaC> {
    public final InterfaceC1272204rd a;
    public List<? extends Effect> b;
    public Effect c;
    public List<ProfileNaviStuffDataModel> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C2186001AaB(C2186301Aaf eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.a = eventHandler;
        this.b = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b7c, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2186011AaC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x012c, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append(r10);
        r1.append('/');
        r1.append(r9);
        r1 = com.bytedance.memoryx.StringBuilderCache.release(r1);
        r7.e.setVisibility(0);
        r1 = com.bytedance.lighten.core.Lighten.LIZJ(android.net.Uri.parse(r1));
        r1.with(r7.e.getContext());
        r1.into(r7.e);
        r1.display();
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01aa  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r27, int r28) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2186001AaB.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
