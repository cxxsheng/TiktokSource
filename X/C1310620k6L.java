package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.TeenMinorKnowledge;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k6L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310620k6L extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1310450k64 a;
    public final List<TeenMinorKnowledge> b = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C1310620k6L(C1310450k64 c1310450k64) {
        this.a = c1310450k64;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        if ((view instanceof DmtTextView) && (dmtTextView = (DmtTextView) view) != null) {
            final TeenMinorKnowledge teenMinorKnowledge = (TeenMinorKnowledge) ((ArrayList) this.b).get(i);
            C2203208dP.LIZIZ(dmtTextView, new InterfaceC1067450dm8() { // from class: X.0k6O
                @Override // X.InterfaceC1067450dm8
                public final ITrackContext mh() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8
                public final InterfaceC1067450dm8 referrerTrackNode() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8
                public final InterfaceC1067450dm8 parentTrackNode() {
                    TeenAmeBaseFragment teenAmeBaseFragment;
                    C1310450k64 c1310450k64 = this.a;
                    if (c1310450k64 != null) {
                        teenAmeBaseFragment = c1310450k64.LIZ;
                    } else {
                        teenAmeBaseFragment = null;
                    }
                    if (!(teenAmeBaseFragment instanceof InterfaceC1067450dm8)) {
                        return null;
                    }
                    return (InterfaceC1067450dm8) teenAmeBaseFragment;
                }

                @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
                public final void w9(C03B7 params) {
                    Long wikiId;
                    int i2;
                    Intrinsics.checkNotNullParameter(params, "params");
                    params.LIZJ("encyclopedia", "show_type", false, "default");
                    if (teenMinorKnowledge.isNewWiki()) {
                        wikiId = teenMinorKnowledge.getNewWikiId();
                    } else {
                        wikiId = teenMinorKnowledge.getWikiId();
                    }
                    params.LIZJ(wikiId, "pedia_id", false, "default");
                    params.LIZJ(teenMinorKnowledge.getPointId(), "knowledge_keyword_id", false, "default");
                    params.LIZJ(teenMinorKnowledge.getTitle(), "knowledge_keyword_title", false, "default");
                    if (teenMinorKnowledge.isNewWiki()) {
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                    params.LIZJ(Integer.valueOf(i2), "encyclopedia_type", false, "default");
                }
            });
            dmtTextView.setText(teenMinorKnowledge.getTitle());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(dmtTextView, teenMinorKnowledge, 1125));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final DmtTextView dmtTextView = new DmtTextView(parent.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new RecyclerView.LayoutParams(-2, -2));
        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f085e89);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.TextPrimary));
        double d = 12;
        double d2 = 7;
        dmtTextView.setPadding(UnitUtils.dp2px(d), UnitUtils.dp2px(d2), UnitUtils.dp2px(d), UnitUtils.dp2px(d2));
        return new RecyclerView.ViewHolder(dmtTextView) { // from class: X.0k6Q
        };
    }
}
