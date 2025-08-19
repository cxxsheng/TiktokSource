package X;

import Y.ACListenerS37S0200000_24;
import Y.AObjectS144S0100000_4;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment;
import com.ss.android.ugc.aweme.interaction.digg.vh.LikeUsersViewHolder;
import com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19444410vX extends AbstractC19301710Wm<C19445810vl> {
    public String A;
    public String B;
    public final Object C;
    public Aweme D;
    public List<String> E;
    public final Set<String> F;
    public final Set<String> G;
    public View H;
    public final LifecycleOwner y;
    public String z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        List<T> list = this.mItems;
        if (list != 0) {
            return list.size();
        }
        return 0;
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        if (view == null) {
            return 0;
        }
        return (int) UIUtils.dip2Px(view.getContext(), 75.0f);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i >= 0 && i < this.mItems.size()) {
            return ((C19445810vl) this.mItems.get(i)).LIZ;
        }
        return 1000;
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLLLL(DmtStatusView dmtStatusView) {
        this.H = dmtStatusView;
        LifecycleOwner lifecycleOwner = this.y;
        if (lifecycleOwner instanceof LikeUsersFragment) {
            Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment");
            int i = ((LikeUsersFragment) lifecycleOwner).C;
            boolean z = true;
            if (i != 1 && i != 2 && i != 4 && i != 7) {
                z = false;
            }
            LifecycleOwner lifecycleOwner2 = this.y;
            Intrinsics.checkNotNull(lifecycleOwner2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.digg.LikeUsersFragment");
            ((LikeUsersFragment) lifecycleOwner2).BV(dmtStatusView, z);
        }
    }

    public C19444410vX(LikeUsersFragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.y = owner;
        this.z = "";
        this.A = "";
        this.C = new Object();
        this.E = new ArrayList();
        this.F = new LinkedHashSet();
        this.G = new HashSet();
        UnitUtils.dp2px(25.0d);
        C556160Lkp.LIZ.LJJIZ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 553)), new AObjectS144S0100000_4(this, 90));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = LikeUsersViewHolder.u;
        LifecycleOwner lifecycleOwner = this.y;
        String previousPage = this.z;
        String enterFrom = this.A;
        String str = this.B;
        Set<String> highLightAnimSet = this.F;
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(highLightAnimSet, "highLightAnimSet");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d041b, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        LikeUsersViewHolder likeUsersViewHolder = new LikeUsersViewHolder(lifecycleOwner, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, highLightAnimSet);
        likeUsersViewHolder.k = previousPage;
        likeUsersViewHolder.l = enterFrom;
        likeUsersViewHolder.f10946m = str;
        Object pageOwner = this.C;
        Intrinsics.checkNotNullParameter(pageOwner, "pageOwner");
        likeUsersViewHolder.o = pageOwner;
        return likeUsersViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final LikeUsersViewHolder likeUsersViewHolder;
        FollowAndMessageBlock followAndMessageBlock;
        User user = ((C19445810vl) this.mItems.get(i)).LIZIZ;
        if (user != null && (viewHolder instanceof LikeUsersViewHolder) && (likeUsersViewHolder = (LikeUsersViewHolder) viewHolder) != null) {
            likeUsersViewHolder.p = this.D;
            likeUsersViewHolder.l2(likeUsersViewHolder.h);
            String previousPage = this.z;
            Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            likeUsersViewHolder.k = previousPage;
            String enterFrom = this.A;
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            likeUsersViewHolder.l = enterFrom;
            likeUsersViewHolder.f10946m = this.B;
            boolean zContains = CollectionsKt___CollectionsKt.contains(this.E, user.getUid());
            likeUsersViewHolder.n = user;
            FrescoHelper.LJIIJJI(user.getAvatarLarger(), likeUsersViewHolder.c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(likeUsersViewHolder.itemView, new ACListenerS37S0200000_24(user, likeUsersViewHolder, 56));
            likeUsersViewHolder.i.LIZ(user);
            String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(user);
            if (strLJJIIJ != null && strLJJIIJ.length() != 0) {
                likeUsersViewHolder.d.setVisibility(0);
                likeUsersViewHolder.d.setText(strLJJIIJ);
            } else {
                likeUsersViewHolder.d.setVisibility(8);
                likeUsersViewHolder.d.setText("");
            }
            if (IMProxy.get().getExperimentService().LJJIJIIJI()) {
                C19442610vF c19442610vF = likeUsersViewHolder.h;
                if ((c19442610vF instanceof FollowAndMessageBlock) && (followAndMessageBlock = (FollowAndMessageBlock) c19442610vF) != null) {
                    followAndMessageBlock.LIZIZ(likeUsersViewHolder.p, likeUsersViewHolder.k, false, likeUsersViewHolder.l);
                }
            }
            C19442610vF c19442610vF2 = likeUsersViewHolder.h;
            if (c19442610vF2 != null) {
                c19442610vF2.LJ(user);
            }
            InterfaceC1082820eAv interfaceC1082820eAv = likeUsersViewHolder.q;
            if (interfaceC1082820eAv != null) {
                interfaceC1082820eAv.LIZIZ(user.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.10vc
                    @Override // X.InterfaceC781030Ude
                    public final void LIZ(Pair<Boolean, String> pair) throws Resources.NotFoundException {
                        FollowAndMessageBlock followAndMessageBlock2;
                        C19442610vF c19442610vF3 = likeUsersViewHolder.h;
                        if ((c19442610vF3 instanceof FollowAndMessageBlock) && (followAndMessageBlock2 = (FollowAndMessageBlock) c19442610vF3) != null) {
                            followAndMessageBlock2.LIZ(pair.getFirst().booleanValue());
                        }
                    }
                });
            }
            InterfaceC19437710uS interfaceC19437710uS = (InterfaceC19437710uS) likeUsersViewHolder.s.getValue();
            if (interfaceC19437710uS != null) {
                interfaceC19437710uS.LIZIZ(user);
            }
            likeUsersViewHolder.k2(-1);
            if (zContains && likeUsersViewHolder.n != null && likeUsersViewHolder.g != null && !likeUsersViewHolder.b.contains(likeUsersViewHolder.h2())) {
                TimonTransmit.android_view_View_postDelayed(likeUsersViewHolder.g, new Runnable() { // from class: X.10vo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i2;
                        LinearLayout linearLayout = likeUsersViewHolder.g;
                        int[] iArr = new int[2];
                        Context context = linearLayout.getContext();
                        if (likeUsersViewHolder.j2()) {
                            i2 = R.color.__res_0x7f060040;
                        } else if (likeUsersViewHolder.i2()) {
                            i2 = R.color.__res_0x7f060091;
                        } else {
                            i2 = R.color.BGInputReverse;
                        }
                        iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2);
                        iArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(likeUsersViewHolder.g.getContext(), R.color.SDQuaternary);
                        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(linearLayout, "backgroundColor", iArr);
                        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(...)");
                        objectAnimatorOfInt.setDuration(PageSessionHandleDelay.DEFAULT);
                        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
                        objectAnimatorOfInt.start();
                    }
                }, 300L);
                likeUsersViewHolder.b.add(likeUsersViewHolder.h2());
            }
        }
    }
}
