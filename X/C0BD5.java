package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS4S0201000_6;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.model.SelectSource;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BD5, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BD5 extends RecyclerView.Adapter<C0BD6> {
    public final C290550BKg a;
    public C0B5U b;
    public int c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.LIZIZ.size();
    }

    public C0BD5(C290550BKg selectVideoModel) {
        Intrinsics.checkNotNullParameter(selectVideoModel, "selectVideoModel");
        this.a = selectVideoModel;
        InterfaceC290560BKh interfaceC290560BKh = new InterfaceC290560BKh() { // from class: X.0B5W
            @Override // X.C0BOO
            public final void LIZJ(SelectSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.C0BOO
            public final void LJ(SelectSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC290560BKh
            public final void LIZLLL(C0BOG openVideo, SelectSource source) {
                Intrinsics.checkNotNullParameter(openVideo, "openVideo");
                Intrinsics.checkNotNullParameter(source, "source");
                this.LIZ.notifyDataSetChanged();
            }

            @Override // X.InterfaceC290560BKh
            public final void LIZ(C0BOG openVideo, SelectSource source) {
                Intrinsics.checkNotNullParameter(openVideo, "openVideo");
                Intrinsics.checkNotNullParameter(source, "source");
                this.LIZ.notifyItemInserted(this.LIZ.a.LIZIZ.indexOf(openVideo));
            }

            @Override // X.C0BOO
            public final void LIZIZ(int i, int i2, SelectSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }
        };
        selectVideoModel.getClass();
        selectVideoModel.LIZJ.add(interfaceC290560BKh);
        this.d = -1;
    }

    public final void LLLLIL(int i) {
        int i2 = this.d;
        if (i >= 0 && i < getItemCount()) {
            this.d = i;
            notifyItemChanged(i);
        } else {
            this.d = -1;
        }
        if (i2 >= 0 && i2 < getItemCount()) {
            notifyItemChanged(i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d273e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0BD6(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        C0BD6 holder = (C0BD6) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0BOG c0bog = this.a.LIZIZ.get(i);
        Intrinsics.checkNotNullExpressionValue(c0bog, "get(...)");
        C0BOG openVideo = c0bog;
        holder.getClass();
        Intrinsics.checkNotNullParameter(openVideo, "openVideo");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS4S0201000_6(i, holder.d, openVideo, 9));
        List<String> listLIZIZ = openVideo.LIZIZ();
        if (listLIZIZ == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) == null) {
            str = "";
        }
        FrescoHelper.bindImage(holder.a, str);
        Drawable drawable = ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.__res_0x7f082ecd);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
            holder.b.setImageDrawable(drawableMutate);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.b, new ACListenerS19S0200000_6(holder.d, openVideo, 114));
        C0BD5 c0bd5 = holder.d;
        if (i == c0bd5.d && c0bd5.c == 1) {
            holder.c.setVisibility(0);
        } else {
            holder.c.setVisibility(8);
        }
    }
}
