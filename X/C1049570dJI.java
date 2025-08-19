package X;

import Y.ACListenerS25S0300000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dJI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049570dJI extends RecyclerView.Adapter<C1049580dJJ> {
    public List<InterfaceC1049590dJK> a;
    public final InterfaceC1049520dJD b;
    public final C1055690dTA c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<InterfaceC1049590dJK> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d046c, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1049580dJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        InterfaceC1049590dJK interfaceC1049590dJK;
        C1049600dJL c1049600dJLMd;
        C1049580dJJ holder = (C1049580dJJ) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<InterfaceC1049590dJK> list = this.a;
        if (list != null && (interfaceC1049590dJK = (InterfaceC1049590dJK) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            interfaceC1049590dJK.onShow();
            holder.getClass();
            holder.c.setImageResource(interfaceC1049590dJK.LIZIZ().LJFF());
            Integer numLJ = interfaceC1049590dJK.LIZIZ().LJ();
            if (numLJ != null) {
                int iIntValue = numLJ.intValue();
                Drawable drawable = holder.c.getDrawable();
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                Context context = holder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DrawableCompat.setTint(drawableMutate, CommentColorUtil.LIZ(context, iIntValue, holder.a.g));
            }
            holder.d.setText(interfaceC1049590dJK.LIZIZ().LJI());
            holder.itemView.setContentDescription(C1044620dBJ.LJJJJZ(interfaceC1049590dJK.LIZIZ().LIZ()));
            TextView textView = holder.d;
            Context context2 = holder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setTextColor(CommentColorUtil.LIZ(context2, R.color.TextSecondary, holder.a.g));
            View iconOuter = holder.b;
            Intrinsics.checkNotNullExpressionValue(iconOuter, "iconOuter");
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(iconOuter);
            c1317904z0LIZ.LIZJ.setCornerRadius(Constants.LJII);
            Context context3 = holder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            c1317904z0LIZ.LIZJ.setColor(CommentColorUtil.LIZ(context3, R.color.__res_0x7f060040, holder.a.g));
            c1317904z0LIZ.LIZJ();
            InterfaceC1049520dJD interfaceC1049520dJD = this.b;
            if (interfaceC1049520dJD != null && (c1049600dJLMd = interfaceC1049520dJD.md()) != null) {
                DuxBadgeView duxBadgeView = holder.e;
                Intrinsics.checkNotNullExpressionValue(duxBadgeView, "<get-guidePoint>(...)");
                if (interfaceC1049590dJK.LIZIZ().LIZLLL() && !interfaceC1049590dJK.LIZIZ().LJIIIIZZ()) {
                    if (!c1049600dJLMd.LJ.getBoolean(C1049600dJL.LIZIZ(c1049600dJLMd.LJII, interfaceC1049590dJK), false)) {
                        duxBadgeView.setVisibility(0);
                        interfaceC1049590dJK.LIZLLL();
                    }
                } else {
                    duxBadgeView.hide();
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS25S0300000_24(interfaceC1049590dJK, this, holder, 40));
        }
    }

    public C1049570dJI(List list, InterfaceC1049520dJD interfaceC1049520dJD, C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.a = list;
        this.b = interfaceC1049520dJD;
        this.c = inputContext;
    }
}
