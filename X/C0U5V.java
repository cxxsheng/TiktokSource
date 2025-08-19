package X;

import Y.ACListenerS2S0201000_3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.common.base.Strings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.imagetemplate.templatelist.TemplateListScene;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U5V, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U5V extends RecyclerView.Adapter<C0U5Y> {
    public final InterfaceC1678006at a;
    public final ArrayList<C0U52> b;
    public int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C0U5V(TemplateListScene templateListScene, ArrayList mDatas) {
        Intrinsics.checkNotNullParameter(mDatas, "mDatas");
        this.a = templateListScene;
        this.b = mDatas;
        this.c = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d1d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0U5Y(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strLIZ;
        C0U5Y holder = (C0U5Y) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1678006at interfaceC1678006at = this.a;
        if (interfaceC1678006at != null) {
            interfaceC1678006at.LLJ(holder, i);
            View view = holder.itemView;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS2S0201000_3(this, i, holder, 6));
            }
        }
        Long lLJFF = this.b.get(i).LJFF();
        if (lLJFF != null && lLJFF.longValue() == -1) {
            holder.a.setVisibility(8);
            holder.b.setVisibility(0);
        } else {
            holder.a.setVisibility(0);
            holder.b.setVisibility(8);
            C770790U5i c770790U5iLIZ = this.b.get(i).LIZ();
            String strLIZ2 = null;
            if (c770790U5iLIZ != null) {
                strLIZ = c770790U5iLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            if (Strings.isNullOrEmpty(strLIZ)) {
                SimpleDraweeView simpleDraweeView = holder.a;
                C770790U5i c770790U5iLIZ2 = this.b.get(i).LIZ();
                if (c770790U5iLIZ2 != null) {
                    strLIZ2 = c770790U5iLIZ2.LIZJ();
                }
                AVFrescoHelper.bindImage(simpleDraweeView, strLIZ2);
            } else {
                SimpleDraweeView simpleDraweeView2 = holder.a;
                C770790U5i c770790U5iLIZ3 = this.b.get(i).LIZ();
                if (c770790U5iLIZ3 != null) {
                    strLIZ2 = c770790U5iLIZ3.LIZ();
                }
                AVFrescoHelper.bindImage(simpleDraweeView2, strLIZ2);
            }
        }
        if (i == this.c) {
            holder.c.setVisibility(0);
        } else {
            holder.c.setVisibility(8);
        }
        try {
            ViewGroup.LayoutParams layoutParams = holder.d.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
            if (i == 0) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = C423810Gcq.LIZ(16.0d);
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = C423810Gcq.LIZ(6.0d);
            } else if (i == this.b.size() - 1) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = C423810Gcq.LIZ(6.0d);
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = C423810Gcq.LIZ(16.0d);
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = C423810Gcq.LIZ(6.0d);
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = C423810Gcq.LIZ(6.0d);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ima1.tem3.TemplateListScene$TemplateListAdapter", "obivhol", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
