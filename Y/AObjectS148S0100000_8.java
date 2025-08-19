package Y;

import X.AbstractC396590Fa2;
import X.C0IRJ;
import X.C0MDJ;
import X.C1050920dLT;
import X.C10W7;
import X.C1740300vHN;
import X.C1740860vIH;
import X.C1748690vUu;
import X.C374000Eeh;
import X.C378970Emi;
import X.C382920Et5;
import X.C395790FXa;
import X.C398270Fck;
import X.C555410Ljc;
import X.C845903Cc;
import X.InterfaceC391130FFc;
import X.RunnableC393280FNj;
import android.content.Context;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizlogic.relationtag.UserRelationTagWidget;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.clonex.CloneXPageVM$dataObserver$1$1;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter$onHomePressedToPause$$inlined$runOnDriverThread$1;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuSurfaceViewCompat;
import com.ss.android.ugc.aweme.friends.friendlist.RelationType;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SpecificMsgListView;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupManagerAddFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.IndexView;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationMemberSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberSelectViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.mate.apply.MateApplyStatusEnum;
import com.ss.android.ugc.aweme.mate.apply.MateApplyViewModel;
import com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo;
import com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM;
import com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$observeRemarkNameChange$remarkNameChangedListener$1$1;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public class AObjectS148S0100000_8 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
        }
    }

    public AObjectS148S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        ((Function1) aObjectS148S0100000_8.l0).invoke(((C374000Eeh) obj).LIZ);
    }

    public static final void onChanged$11(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SearchHeadListView) aObjectS148S0100000_8.l0).LIZJ();
        }
    }

    public static final void onChanged$12(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        ((BaseSelectFragment) aObjectS148S0100000_8.l0).onMemberLoaded((List) obj);
    }

    public static final void onChanged$13(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        ((BaseSelectFragment) aObjectS148S0100000_8.l0).onMemberSelected((List) obj);
    }

    public static final void onChanged$14(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        ((BaseSelectFragment) aObjectS148S0100000_8.l0).onMemberSearched((List) obj);
    }

    public static final void onChanged$17(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            BaseSelectFragment baseSelectFragment = (BaseSelectFragment) aObjectS148S0100000_8.l0;
            num.intValue();
            baseSelectFragment.updateTitleBar();
        }
    }

    public static final void onChanged$2(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        LinkedList linkedList = (LinkedList) obj;
        if (linkedList != null) {
            ((ChooseMusicFragment) aObjectS148S0100000_8.l0).wV().setData(linkedList);
        }
    }

    public static final void onChanged$27(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        C1050920dLT p0 = (C1050920dLT) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((HPFreqVisitedDataExtension) aObjectS148S0100000_8.l0).handleBlockUser(p0);
    }

    public static final void onChanged$21(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        C10W7 c10w7 = (C10W7) obj;
        User userLIZIZ = ((MateListDataRepo) aObjectS148S0100000_8.l0).LIZIZ(c10w7.LIZ);
        if (userLIZIZ != null) {
            userLIZIZ.setRemarkName(c10w7.LIZJ);
        }
    }

    public static final void onChanged$26(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope((MateListSimpleSortVM) aObjectS148S0100000_8.l0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MateListSimpleSortVM$observeRemarkNameChange$remarkNameChangedListener$1$1((MateListSimpleSortVM) aObjectS148S0100000_8.l0, (C10W7) obj, null), 2, null);
    }

    public static final void onChanged$10(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Integer num = (Integer) obj;
        RecyclerView memberListView = ((RelationMemberSelectFragment) aObjectS148S0100000_8.l0).getMemberListView();
        if (memberListView != null) {
            Intrinsics.checkNotNull(num);
            viewHolderFindViewHolderForAdapterPosition = memberListView.findViewHolderForAdapterPosition(num.intValue());
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (viewHolderFindViewHolderForAdapterPosition instanceof RelationMemberSelectViewHolder) {
            AbstractC396590Fa2 abstractC396590Fa2 = (AbstractC396590Fa2) viewHolderFindViewHolderForAdapterPosition;
            Context context = abstractC396590Fa2.c.getContext();
            View view = abstractC396590Fa2.c;
            if (context != null && view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new ARunnableS345S0100000_8(view, 7), 300L);
            }
        }
    }

    public static final void onChanged$16(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        RecyclerView memberListView;
        Integer num = (Integer) obj;
        if (num != null) {
            BaseSelectFragment baseSelectFragment = (BaseSelectFragment) aObjectS148S0100000_8.l0;
            if (num.intValue() == 0 && baseSelectFragment.JV()) {
                IndexView indexViewPV = baseSelectFragment.PV();
                if (indexViewPV != null) {
                    indexViewPV.setVisibility(0);
                    return;
                }
                return;
            }
            IndexView indexViewPV2 = baseSelectFragment.PV();
            if (indexViewPV2 != null) {
                indexViewPV2.setVisibility(8);
            }
            C398270Fck c398270Fck = baseSelectFragment.o;
            if (c398270Fck == null || (memberListView = baseSelectFragment.getMemberListView()) == null) {
                return;
            }
            memberListView.removeItemDecoration(c398270Fck);
        }
    }

    public static final void onChanged$18(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Integer num = (Integer) obj;
        RecyclerView memberListView = ((CreateGroupAndShareSelectFragment) aObjectS148S0100000_8.l0).getMemberListView();
        if (memberListView != null) {
            Intrinsics.checkNotNull(num);
            viewHolderFindViewHolderForAdapterPosition = memberListView.findViewHolderForAdapterPosition(num.intValue());
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (viewHolderFindViewHolderForAdapterPosition instanceof RelationMemberViewHolder) {
            AbstractC396590Fa2 abstractC396590Fa2 = (AbstractC396590Fa2) viewHolderFindViewHolderForAdapterPosition;
            Context context = abstractC396590Fa2.c.getContext();
            View view = abstractC396590Fa2.c;
            if (context != null && view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new ARunnableS345S0100000_8(view, 7), 300L);
            }
        }
    }

    public static final void onChanged$20(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        FollowStatus followStatus = (FollowStatus) obj;
        User userLIZIZ = ((MateListDataRepo) aObjectS148S0100000_8.l0).LIZIZ(followStatus.getUserId());
        if (userLIZIZ != null) {
            if (userLIZIZ.getFollowStatus() != followStatus.getFollowStatus()) {
                userLIZIZ.setFollowStatus(followStatus.getFollowStatus());
            }
            if (userLIZIZ.getFollowerStatus() != followStatus.getFollowerStatus()) {
                userLIZIZ.setFollowerStatus(followStatus.getFollowerStatus());
            }
        }
    }

    public static final void onChanged$22(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        User user = (User) obj;
        C382920Et5 c382920Et5 = (C382920Et5) aObjectS148S0100000_8.l0;
        RelationType relationType = RelationType.USER_NOT_SEE;
        String uid = user.getUid();
        boolean z = true;
        if (user.userNotSee != 1) {
            z = false;
        }
        c382920Et5.LIZIZ(relationType, uid, z);
        ((C382920Et5) aObjectS148S0100000_8.l0).LIZ(user.getUid(), new ALambdaS892S0100000_8(user, 321));
    }

    public static final void onChanged$23(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        boolean z;
        User user = (User) obj;
        C382920Et5 c382920Et5 = (C382920Et5) aObjectS148S0100000_8.l0;
        RelationType relationType = RelationType.USER_NOT_SHOW;
        String uid = user.getUid();
        if (user.userNotShow == 2) {
            z = true;
        } else {
            z = false;
        }
        c382920Et5.LIZIZ(relationType, uid, z);
        ((C382920Et5) aObjectS148S0100000_8.l0).LIZ(user.getUid(), new ALambdaS892S0100000_8(user, 323));
    }

    public static final void onChanged$24(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        C845903Cc c845903Cc = (C845903Cc) obj;
        C382920Et5 c382920Et5 = (C382920Et5) aObjectS148S0100000_8.l0;
        RelationType relationType = RelationType.NOT_SEE_DAILY;
        String str = c845903Cc.LIZ;
        boolean z = true;
        if (c845903Cc.LIZIZ != 1) {
            z = false;
        }
        c382920Et5.LIZIZ(relationType, str, z);
        ((C382920Et5) aObjectS148S0100000_8.l0).LIZ(c845903Cc.LIZ, new ALambdaS892S0100000_8(c845903Cc, 325));
    }

    public static final void onChanged$25(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        C845903Cc c845903Cc = (C845903Cc) obj;
        C382920Et5 c382920Et5 = (C382920Et5) aObjectS148S0100000_8.l0;
        RelationType relationType = RelationType.NOT_SHOW_DAILY;
        String str = c845903Cc.LIZ;
        boolean z = true;
        if (c845903Cc.LIZIZ != 1) {
            z = false;
        }
        c382920Et5.LIZIZ(relationType, str, z);
        ((C382920Et5) aObjectS148S0100000_8.l0).LIZ(c845903Cc.LIZ, new ALambdaS892S0100000_8(c845903Cc, 327));
    }

    public static final void onChanged$4(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapterLIZ = ((DanmakuSurfaceViewCompat) aObjectS148S0100000_8.l0).LIZ();
        if (danmakuSurfaceViewRenderAdapterLIZ != null) {
            danmakuSurfaceViewRenderAdapterLIZ.LJIIIIZZ(false);
            DanmakuContext danmakuContext = danmakuSurfaceViewRenderAdapterLIZ.c;
            if (danmakuContext != null) {
                BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuSurfaceViewRenderAdapter$onHomePressedToPause$$inlined$runOnDriverThread$1(null, danmakuSurfaceViewRenderAdapterLIZ), 2, null);
            }
            danmakuSurfaceViewRenderAdapterLIZ.B.postDelayed(new RunnableC393280FNj(danmakuSurfaceViewRenderAdapterLIZ.h), 1000L);
        }
    }

    public static final void onChanged$9(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Integer num = (Integer) obj;
        RecyclerView memberListView = ((GroupCreateBottomSheetFragment) aObjectS148S0100000_8.l0).getMemberListView();
        if (memberListView != null) {
            Intrinsics.checkNotNull(num);
            viewHolderFindViewHolderForAdapterPosition = memberListView.findViewHolderForAdapterPosition(num.intValue());
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (viewHolderFindViewHolderForAdapterPosition instanceof RelationMemberViewHolder) {
            AbstractC396590Fa2 abstractC396590Fa2 = (AbstractC396590Fa2) viewHolderFindViewHolderForAdapterPosition;
            Context context = abstractC396590Fa2.c.getContext();
            View view = abstractC396590Fa2.c;
            if (context != null && view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new ARunnableS345S0100000_8(view, 7), 300L);
            }
        }
    }

    public static final void onChanged$1(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        String uid;
        FollowStatus followStatus = (FollowStatus) obj;
        String userId = followStatus.getUserId();
        User user = ((UserRelationTagWidget) aObjectS148S0100000_8.l0).j;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(userId, uid)) {
            User user2 = ((UserRelationTagWidget) aObjectS148S0100000_8.l0).j;
            if (user2 != null) {
                if (user2.getFollowStatus() != followStatus.getFollowStatus()) {
                    user2.setFollowStatus(followStatus.getFollowStatus());
                }
                if (user2.getFollowerStatus() != followStatus.getFollowerStatus()) {
                    user2.setFollowerStatus(followStatus.getFollowerStatus());
                }
            }
            ((UserRelationTagWidget) aObjectS148S0100000_8.l0).LJIIIZ();
        }
    }

    public static final void onChanged$3(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        List<Emoji> listEmptyList;
        List<? extends Emoji> list;
        C1740860vIH c1740860vIHLJIILLIIL = ((C1740300vHN) aObjectS148S0100000_8.l0).LJIILLIIL();
        if (c1740860vIHLJIILLIIL != null) {
            listEmptyList = c1740860vIHLJIILLIIL.LIZ();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dataObserver更新，表情总量 ");
        sb.append(listEmptyList.size());
        IMLog.i("CloneXPageVM", StringBuilderCache.release(sb));
        Job job = ((C1740300vHN) aObjectS148S0100000_8.l0).LJIILIIL;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (listEmptyList.isEmpty() && (list = ((C1740300vHN) aObjectS148S0100000_8.l0).LJIILJJIL) != null && !list.isEmpty()) {
            C1740300vHN c1740300vHN = (C1740300vHN) aObjectS148S0100000_8.l0;
            c1740300vHN.LJIILIIL = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDJ.LIZ, null, new CloneXPageVM$dataObserver$1$1(c1740300vHN, listEmptyList, null), 2, null);
        }
        ((C1740300vHN) aObjectS148S0100000_8.l0).LJIIZILJ(listEmptyList);
    }

    public static final void onChanged$5(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        C555410Ljc c555410Ljc = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
        C555410Ljc c555410Ljc2 = null;
        if (c555410Ljc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c555410Ljc = null;
        }
        if (iIntValue < c555410Ljc.b.size()) {
            C555410Ljc c555410Ljc3 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
            if (c555410Ljc3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c555410Ljc3 = null;
            }
            List<Message> list = c555410Ljc3.b;
            Intrinsics.checkNotNull(num);
            list.remove(num.intValue());
            C555410Ljc c555410Ljc4 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
            if (c555410Ljc4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c555410Ljc4 = null;
            }
            c555410Ljc4.notifyItemRemoved(num.intValue());
            C555410Ljc c555410Ljc5 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
            if (c555410Ljc5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                c555410Ljc2 = c555410Ljc5;
            }
            if (c555410Ljc2.b.isEmpty()) {
                ((SpecificMsgListView) aObjectS148S0100000_8.l0).setVisibility(8);
            }
        }
    }

    public static final void onChanged$8(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        C555410Ljc c555410Ljc = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
        C555410Ljc c555410Ljc2 = null;
        if (c555410Ljc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c555410Ljc = null;
        }
        if (iIntValue < c555410Ljc.b.size()) {
            C555410Ljc c555410Ljc3 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
            if (c555410Ljc3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c555410Ljc3 = null;
            }
            List<Message> list = c555410Ljc3.b;
            Intrinsics.checkNotNull(num);
            int iIntValue2 = num.intValue();
            Message message = ((SpecificMsgListView) aObjectS148S0100000_8.l0).getViewModel().c.get(num.intValue());
            Intrinsics.checkNotNullExpressionValue(message, "get(...)");
            list.set(iIntValue2, message);
            C555410Ljc c555410Ljc4 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
            if (c555410Ljc4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                c555410Ljc2 = c555410Ljc4;
            }
            c555410Ljc2.notifyItemChanged(num.intValue(), 0);
        }
    }

    public static final void onChanged$19(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        C378970Emi c378970Emi;
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerUserBlockChanged collected, blockChangedModel: ");
        sb.append(c1050920dLT);
        RelationLog.i("Social_Friends_MateApplyViewModel", StringBuilderCache.release(sb));
        MateApplyViewModel mateApplyViewModel = (MateApplyViewModel) aObjectS148S0100000_8.l0;
        Intrinsics.checkNotNull(c1050920dLT);
        mateApplyViewModel.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateMessageStatusOnBlockChanged, blockChangedModel: ");
        sb2.append(c1050920dLT);
        RelationLog.i("Social_Friends_MateApplyViewModel", StringBuilderCache.release(sb2));
        Iterator<InterfaceC391130FFc> it = mateApplyViewModel.getData().getData().iterator();
        int i = 0;
        while (true) {
            String uid = null;
            if (it.hasNext()) {
                InterfaceC391130FFc next = it.next();
                if (next instanceof C378970Emi) {
                    User userLJIIIIZZ = ((C378970Emi) next).LJIIIIZZ();
                    if (userLJIIIIZZ != null) {
                        uid = userLJIIIIZZ.getUid();
                    }
                    if (Intrinsics.areEqual(uid, c1050920dLT.LIZ)) {
                        if (i > 0) {
                            InterfaceC391130FFc interfaceC391130FFc = mateApplyViewModel.getData().get(i);
                            if ((interfaceC391130FFc instanceof C378970Emi) && (c378970Emi = (C378970Emi) interfaceC391130FFc) != null && c1050920dLT.LIZJ == 1) {
                                if (c378970Emi.LJII() == MateApplyStatusEnum.MATE_APPLY_CHECKING.getValue()) {
                                    c378970Emi.LJIIL(MateApplyStatusEnum.MATE_APPLY_ADD_EXPIRED.getValue());
                                } else if (c378970Emi.LJII() == MateApplyStatusEnum.MATE_APPLY_NEED_CHECK.getValue()) {
                                    c378970Emi.LJIIL(MateApplyStatusEnum.MATE_APPLY_ADDED_EXPIRED.getValue());
                                }
                                mateApplyViewModel.getData().LIZLLL(i, c378970Emi);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static final void onChanged$6(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C555410Ljc c555410Ljc = null;
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "refreshAllMsg", null);
            if (C1748690vUu.LIZIZ(((SpecificMsgListView) aObjectS148S0100000_8.l0).getViewModel().c)) {
                C555410Ljc c555410Ljc2 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
                if (c555410Ljc2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c555410Ljc2 = null;
                }
                List<Message> list = ((SpecificMsgListView) aObjectS148S0100000_8.l0).getViewModel().c;
                Intrinsics.checkNotNullExpressionValue(list, "<get-mediaMessage>(...)");
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                int size = ((SpecificMsgListView) aObjectS148S0100000_8.l0).getViewModel().c.size();
                C395790FXa c395790FXa = ((SpecificMsgListView) aObjectS148S0100000_8.l0).d;
                if (c395790FXa == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                    c395790FXa = null;
                }
                List<Message> listSubList = mutableList.subList(0, Math.min(size, c395790FXa.LIZIZ));
                c555410Ljc2.getClass();
                Intrinsics.checkNotNullParameter(listSubList, "<set-?>");
                c555410Ljc2.b = listSubList;
                C555410Ljc c555410Ljc3 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
                if (c555410Ljc3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    c555410Ljc = c555410Ljc3;
                }
                c555410Ljc.notifyDataSetChanged();
                ((SpecificMsgListView) aObjectS148S0100000_8.l0).setVisibility(0);
                return;
            }
            ((SpecificMsgListView) aObjectS148S0100000_8.l0).setVisibility(8);
        }
    }

    public static final void onChanged$15(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        Collection collection;
        Collection collection2;
        RecyclerView memberListView;
        RecyclerView memberListView2;
        IndexView indexViewPV;
        Pair pair = (Pair) obj;
        if (pair != null && (collection = (Collection) pair.getFirst()) != null && !collection.isEmpty() && (collection2 = (Collection) pair.getSecond()) != null && !collection2.isEmpty()) {
            IndexView indexViewPV2 = ((BaseSelectFragment) aObjectS148S0100000_8.l0).PV();
            if (indexViewPV2 != null) {
                List list = (List) pair.getFirst();
                List list2 = (List) pair.getSecond();
                ((ArrayList) indexViewPV2.c).clear();
                ((ArrayList) indexViewPV2.d).clear();
                String str = "";
                for (int i = 0; i < list.size(); i++) {
                    if (str.equals(list.get(i)) && i != 0) {
                        ArrayList arrayList = (ArrayList) indexViewPV2.d;
                        arrayList.set(arrayList.size() - 1, Integer.valueOf(((Integer) ((ArrayList) indexViewPV2.d).get(r3.size() - 1)).intValue() + ((Integer) list2.get(i)).intValue()));
                    } else {
                        ((ArrayList) indexViewPV2.c).add(list.get(i));
                        ((ArrayList) indexViewPV2.d).add(list2.get(i));
                        str = (String) list.get(i);
                    }
                }
                indexViewPV2.requestLayout();
            }
            if (((BaseSelectFragment) aObjectS148S0100000_8.l0).getMAdapter().LLLLZIL() == 0 && (indexViewPV = ((BaseSelectFragment) aObjectS148S0100000_8.l0).PV()) != null) {
                indexViewPV.setCurrentIndex(0);
            }
            BaseSelectFragment baseSelectFragment = (BaseSelectFragment) aObjectS148S0100000_8.l0;
            C398270Fck c398270Fck = baseSelectFragment.o;
            if (c398270Fck != null && (memberListView2 = baseSelectFragment.getMemberListView()) != null) {
                memberListView2.removeItemDecoration(c398270Fck);
            }
            BaseSelectFragment baseSelectFragment2 = (BaseSelectFragment) aObjectS148S0100000_8.l0;
            C398270Fck c398270Fck2 = new C398270Fck(baseSelectFragment2.getContext(), (List) pair.getFirst(), (List) pair.getSecond());
            BaseSelectFragment baseSelectFragment3 = (BaseSelectFragment) aObjectS148S0100000_8.l0;
            c398270Fck2.s = baseSelectFragment3.p;
            c398270Fck2.r = baseSelectFragment3.getMAdapter().LLLLZIL();
            if (baseSelectFragment3 instanceof GroupManagerAddFragment) {
                GroupManagerAddFragment groupManagerAddFragment = (GroupManagerAddFragment) baseSelectFragment3;
                if (!Intrinsics.areEqual(groupManagerAddFragment.u.getValue(), "source_chat_room") && (memberListView = groupManagerAddFragment.getMemberListView()) != null) {
                    memberListView.addItemDecoration(c398270Fck2);
                }
            }
            baseSelectFragment2.o = c398270Fck2;
            return;
        }
        IndexView indexViewPV3 = ((BaseSelectFragment) aObjectS148S0100000_8.l0).PV();
        if (indexViewPV3 != null) {
            indexViewPV3.setVisibility(8);
        }
    }

    public static final void onChanged$7(AObjectS148S0100000_8 aObjectS148S0100000_8, Object obj) {
        if (Intrinsics.areEqual(obj, "fresh_finish")) {
            if (C1748690vUu.LIZIZ(((SpecificMsgListView) aObjectS148S0100000_8.l0).getViewModel().c)) {
                C555410Ljc c555410Ljc = null;
                if (C0IRJ.LIZIZ) {
                    List<Message> list = ((SpecificMsgListView) aObjectS148S0100000_8.l0).getViewModel().c;
                    Intrinsics.checkNotNullExpressionValue(list, "<get-mediaMessage>(...)");
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                    int size = ((SpecificMsgListView) aObjectS148S0100000_8.l0).getViewModel().c.size();
                    C395790FXa c395790FXa = ((SpecificMsgListView) aObjectS148S0100000_8.l0).d;
                    if (c395790FXa == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                        c395790FXa = null;
                    }
                    final List<Message> listSubList = mutableList.subList(0, Math.min(size, c395790FXa.LIZIZ));
                    C555410Ljc c555410Ljc2 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
                    if (c555410Ljc2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        c555410Ljc2 = null;
                    }
                    final List<Message> list2 = c555410Ljc2.b;
                    DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.0FcS
                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final int getNewListSize() {
                            return listSubList.size();
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final int getOldListSize() {
                            return list2.size();
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final boolean areContentsTheSame(int i, int i2) {
                            if (list2.size() > i && listSubList.size() > i2) {
                                List<Integer> list3 = C575280MaZ.LIZ;
                                boolean zLJFF = C575280MaZ.LJFF(list2.get(i));
                                Message message = listSubList.get(i2);
                                Intrinsics.checkNotNullExpressionValue(message, "get(...)");
                                if (zLJFF == C575280MaZ.LJFF(message)) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final boolean areItemsTheSame(int i, int i2) {
                            if (list2.size() <= i || listSubList.size() <= i2 || list2.get(i).getMsgId() != listSubList.get(i2).getMsgId()) {
                                return false;
                            }
                            return true;
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                    C555410Ljc c555410Ljc3 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
                    if (c555410Ljc3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        c555410Ljc3 = null;
                    }
                    c555410Ljc3.getClass();
                    Intrinsics.checkNotNullParameter(listSubList, "<set-?>");
                    c555410Ljc3.b = listSubList;
                    C555410Ljc c555410Ljc4 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
                    if (c555410Ljc4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        c555410Ljc = c555410Ljc4;
                    }
                    diffResultCalculateDiff.dispatchUpdatesTo(c555410Ljc);
                } else {
                    C555410Ljc c555410Ljc5 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
                    if (c555410Ljc5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        c555410Ljc5 = null;
                    }
                    List<Message> list3 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).getViewModel().c;
                    Intrinsics.checkNotNullExpressionValue(list3, "<get-mediaMessage>(...)");
                    List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list3);
                    int size2 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).getViewModel().c.size();
                    C395790FXa c395790FXa2 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).d;
                    if (c395790FXa2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                        c395790FXa2 = null;
                    }
                    List<Message> listSubList2 = mutableList2.subList(0, Math.min(size2, c395790FXa2.LIZIZ));
                    c555410Ljc5.getClass();
                    Intrinsics.checkNotNullParameter(listSubList2, "<set-?>");
                    c555410Ljc5.b = listSubList2;
                    C555410Ljc c555410Ljc6 = ((SpecificMsgListView) aObjectS148S0100000_8.l0).c;
                    if (c555410Ljc6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        c555410Ljc = c555410Ljc6;
                    }
                    c555410Ljc.notifyDataSetChanged();
                }
                ((SpecificMsgListView) aObjectS148S0100000_8.l0).setVisibility(0);
                return;
            }
            ((SpecificMsgListView) aObjectS148S0100000_8.l0).setVisibility(8);
        }
    }
}
