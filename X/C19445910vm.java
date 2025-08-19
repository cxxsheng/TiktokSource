package X;

import Y.ACListenerS16S0200000_2;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.CollectInfoFragment;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.CollectUserInfoViewHolder;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19445910vm extends BaseAdapter<User> {
    public List<String> A;
    public String B;
    public final LifecycleOwner x;
    public String y;
    public Aweme z;

    public C19445910vm(CollectInfoFragment lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.x = lifecycleOwner;
        this.y = "";
        this.A = CollectionsKt__CollectionsKt.emptyList();
        this.B = "";
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CollectUserInfoViewHolder collectUserInfoViewHolder = new CollectUserInfoViewHolder(this.x, parent);
        String str = this.y;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        collectUserInfoViewHolder.l = str;
        collectUserInfoViewHolder.f11865m = this.z;
        String str2 = this.B;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        collectUserInfoViewHolder.n = str2;
        return collectUserInfoViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String uid;
        if (viewHolder instanceof CollectUserInfoViewHolder) {
            CollectUserInfoViewHolder collectUserInfoViewHolder = (CollectUserInfoViewHolder) viewHolder;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            User user = (User) obj;
            boolean zContains = CollectionsKt___CollectionsKt.contains(this.A, ((User) this.mItems.get(i)).getUid());
            collectUserInfoViewHolder.getClass();
            Intrinsics.checkNotNullParameter(user, "user");
            collectUserInfoViewHolder.q = user;
            FrescoHelper.LJIIJJI(user.getAvatarLarger(), collectUserInfoViewHolder.c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(collectUserInfoViewHolder.itemView, R.id.g_1_res_0x7f0a3342), new ACListenerS16S0200000_2(collectUserInfoViewHolder, user, 899));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(collectUserInfoViewHolder.itemView, R.id.puz), new ACListenerS16S0200000_2(collectUserInfoViewHolder, user, 900));
            RelationUserNameBlock relationUserNameBlock = (RelationUserNameBlock) collectUserInfoViewHolder.g.getValue();
            collectUserInfoViewHolder.getLayoutPosition();
            relationUserNameBlock.LIZ(user);
            C19442610vF c19442610vF = (C19442610vF) collectUserInfoViewHolder.i.getValue();
            if (c19442610vF != null) {
                c19442610vF.LJ(user);
            }
            TimonTransmit.android_view_View_removeCallbacks(collectUserInfoViewHolder.itemView, collectUserInfoViewHolder.s);
            if (zContains && (uid = user.getUid()) != null && !((ArrayList) collectUserInfoViewHolder.o).contains(uid)) {
                collectUserInfoViewHolder.p = collectUserInfoViewHolder.getLayoutPosition();
                ((ArrayList) collectUserInfoViewHolder.o).add(uid);
                TimonTransmit.android_view_View_postDelayed(collectUserInfoViewHolder.itemView, collectUserInfoViewHolder.s, 300L);
            }
            InterfaceC19437710uS interfaceC19437710uS = (InterfaceC19437710uS) collectUserInfoViewHolder.f11866t.getValue();
            if (interfaceC19437710uS != null) {
                interfaceC19437710uS.LIZIZ(user);
            }
            collectUserInfoViewHolder.k2(-1);
        }
    }
}
