package X;

import Y.ACListenerS4S0201000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.CardItemHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301030BkI extends RecyclerView.Adapter<CardItemHolder> {
    public final float a;
    public final float b;
    public final float c;
    public final C0BCJ d;
    public List<C0DDM> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d15e2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new CardItemHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        CardItemHolder holder = (CardItemHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2().setMaxWidth((int) this.a);
        holder.h2().setMaxHeight((int) this.b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.h2(), new ACListenerS4S0201000_6(i, this, holder, 6));
        GenericDraweeHierarchy hierarchy = holder.h2().getHierarchy();
        hierarchy.setPlaceholderImage(R.drawable.__res_0x7f08252f);
        hierarchy.setFailureImage(R.drawable.__res_0x7f08252f);
        RoundingParams roundingParams = hierarchy.getRoundingParams();
        if (roundingParams != null) {
            roundingParams.setCornersRadius(this.c);
        }
        FrescoHelper.LJIILIIL(holder.h2(), this.e.get(i).LIZ(), (int) this.a, (int) this.b);
    }

    public C301030BkI(float f, float f2, float f3, C301080BkN on) {
        Intrinsics.checkNotNullParameter(on, "on");
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = on;
        this.e = new ArrayList();
    }
}
