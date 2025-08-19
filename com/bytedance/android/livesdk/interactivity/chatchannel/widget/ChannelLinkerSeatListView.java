package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.C05F3;
import X.C0BMW;
import X.C0XNL;
import X.C1580920r8J;
import X.C1585950rGQ;
import X.C1586350rH4;
import X.C1586420rHB;
import X.C1621630sBy;
import X.C1827710xYM;
import X.C1955507eY;
import X.C849740XEz;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1586050rGa;
import Y.AConsumerS119S0100000_32;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.interactivity.chatchannel.model.ChannelLinkUserInfo;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelLinkerSeatListView;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.adapter.viewbinder.ChannelLinkerSeatUserViewBinder;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class ChannelLinkerSeatListView extends ConstraintLayout {
    public boolean A;
    public final CompositeDisposable B;
    public Disposable C;
    public final CompositeDisposable D;
    public final int E;
    public Animator F;
    public final ConstraintLayout a;
    public final View b;
    public final HSImageView c;
    public final View d;
    public final HSImageView e;
    public final ProgressBar f;
    public final View g;
    public final ViewGroup h;
    public final HSImageView i;
    public final ChannelRingView j;
    public ValueAnimator k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f6602m;
    public C849740XEz n;
    public ChannelLinkUserInfo o;
    public final List<ChannelLinkUserInfo> p;
    public int q;
    public List<ChannelLinkUserInfo> r;
    public List<ChannelLinkUserInfo> s;

    /* renamed from: t, reason: collision with root package name */
    public final Queue<ChannelLinkUserInfo> f6603t;
    public boolean u;
    public ChannelLinkUserInfo v;
    public InterfaceC1579180r5V w;
    public IChannelLinkService x;
    public InterfaceC1579000r5D y;
    public Function0<Unit> z;

    public final void P1() {
        if (this.u) {
            return;
        }
        ChannelLinkUserInfo channelLinkUserInfo = (ChannelLinkUserInfo) ((LinkedList) this.f6603t).poll();
        this.v = channelLinkUserInfo;
        if (channelLinkUserInfo == null) {
            UtilityKotlinExtentionsKt.LJIJI(this.h);
        } else {
            Intrinsics.checkNotNull(channelLinkUserInfo);
            UtilityKotlinExtentionsKt.LJIL(this.h);
            ImageUtil.LJIIL(this.i, channelLinkUserInfo.LIZ.getAvatarThumb());
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(1400L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 47));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0rGY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ChannelLinkerSeatListView channelLinkerSeatListView = this.a;
                    channelLinkerSeatListView.u = false;
                    channelLinkerSeatListView.P1();
                }
            });
            this.k = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setRepeatCount(4);
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
            this.u = true;
        }
        T1(this.r, this.s);
    }

    public final void D1(IChannelLinkService iChannelLinkService) {
        this.x = iChannelLinkService;
        this.D.clear();
        this.D.add(RxUtilKt.LJ(iChannelLinkService.LJIILJJIL()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 597), 297)));
        List<IChannelLinkService.IOnlineUserLinkerStatus> value = iChannelLinkService.LJIILJJIL().getValue();
        if (value != null) {
            L1(value);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.w.ChannelLinkerSeatListView", "com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelLinkerSeatListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void H1(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        if (this.g.getVisibility() == i) {
            return;
        }
        if (z) {
            UtilityKotlinExtentionsKt.LJIL(this.g);
            this.g.setAlpha(0.0f);
            this.g.animate().alpha(1.0f).setDuration(200L).setInterpolator(new LinearInterpolator()).start();
        } else {
            this.g.animate().cancel();
            UtilityKotlinExtentionsKt.LJIJI(this.g);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I1(List<? extends User> list) {
        String secUid;
        ChannelLinkUserInfo.ChannelUserRole channelUserRole;
        PropertyOwner owner;
        User user;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (User user2 : list) {
            String secUid2 = user2.getSecUid();
            InterfaceC1579180r5V interfaceC1579180r5V = this.w;
            if (interfaceC1579180r5V != null && (owner = interfaceC1579180r5V.getOwner()) != null && (user = (User) owner.c) != null) {
                secUid = user.getSecUid();
            } else {
                secUid = null;
            }
            if (Intrinsics.areEqual(secUid2, secUid)) {
                channelUserRole = ChannelLinkUserInfo.ChannelUserRole.Manager;
            } else {
                channelUserRole = ChannelLinkUserInfo.ChannelUserRole.Guest;
            }
            arrayList.add(new ChannelLinkUserInfo(user2, new C1580920r8J(channelUserRole, true), null));
        }
        T1(this.r, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L1(List<? extends IChannelLinkService.IOnlineUserLinkerStatus> list) {
        String secUid;
        ChannelLinkUserInfo.ChannelUserRole channelUserRole;
        PropertyOwner owner;
        User user;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (IChannelLinkService.IOnlineUserLinkerStatus iOnlineUserLinkerStatus : list) {
            IBaseUser user2 = iOnlineUserLinkerStatus.LIZIZ().getUser();
            if (user2 == null) {
                return;
            }
            String secUid2 = user2.getSecUid();
            InterfaceC1579180r5V interfaceC1579180r5V = this.w;
            if (interfaceC1579180r5V != null && (owner = interfaceC1579180r5V.getOwner()) != null && (user = (User) owner.c) != null) {
                secUid = user.getSecUid();
            } else {
                secUid = null;
            }
            if (Intrinsics.areEqual(secUid2, secUid)) {
                channelUserRole = ChannelLinkUserInfo.ChannelUserRole.Manager;
            } else {
                channelUserRole = ChannelLinkUserInfo.ChannelUserRole.Audience;
            }
            C1580920r8J c1580920r8J = new C1580920r8J(channelUserRole, true);
            ChannelLinkUserInfo.LinkUserInfo linkUserInfo = new ChannelLinkUserInfo.LinkUserInfo(iOnlineUserLinkerStatus.LIZIZ().getRtcUserId(), iOnlineUserLinkerStatus.LIZIZ().getLinkStatus(), iOnlineUserLinkerStatus.LIZIZ().getSilenceStatus(), iOnlineUserLinkerStatus.LIZ());
            Intrinsics.checkNotNull(user2, "null cannot be cast to non-null type com.bytedance.android.live.base.model.user.User");
            arrayList.add(new ChannelLinkUserInfo((User) user2, c1580920r8J, linkUserInfo));
        }
        T1(arrayList, this.s);
    }

    public final void Q1(ChannelLinkUserInfo channelLinkUserInfo) {
        String secUid;
        ChannelLinkUserInfo.LinkUserInfo linkUserInfo;
        ChannelLinkUserInfo.LinkUserInfo linkUserInfo2;
        User user;
        if (channelLinkUserInfo.LIZIZ.LIZ != ChannelLinkUserInfo.ChannelUserRole.Manager) {
            return;
        }
        ChannelLinkUserInfo channelLinkUserInfo2 = this.o;
        IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel = null;
        if (channelLinkUserInfo2 != null && (user = channelLinkUserInfo2.LIZ) != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        if (!Intrinsics.areEqual(secUid, channelLinkUserInfo.LIZ.getSecUid())) {
            ImageUtil.LJIIL(this.c, channelLinkUserInfo.LIZ.getAvatarThumb());
            String nickName = channelLinkUserInfo.LIZ.getNickName();
            Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
            HSImageView hSImageView = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11933c));
            sb.append(nickName);
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f119307));
            LiveAccessibilityHelper.LIZ(hSImageView, StringBuilderCache.release(sb));
        }
        if (channelLinkUserInfo.LIZJ != null && this.A) {
            UtilityKotlinExtentionsKt.LJIL(this.d);
            UtilityKotlinExtentionsKt.LJIL(this.e);
            ChannelLinkUserInfo.LinkUserInfo linkUserInfo3 = channelLinkUserInfo.LIZJ;
            if (linkUserInfo3 != null) {
                ChannelLinkUserInfo channelLinkUserInfo3 = this.o;
                if (channelLinkUserInfo3 != null && (linkUserInfo = channelLinkUserInfo3.LIZJ) != null && linkUserInfo3.getSilenceStatus() == linkUserInfo.getSilenceStatus()) {
                    if (linkUserInfo3.getSilenceStatus() == 0) {
                        IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel2 = linkUserInfo3.getVolumeLevel();
                        ChannelLinkUserInfo channelLinkUserInfo4 = this.o;
                        if (channelLinkUserInfo4 != null && (linkUserInfo2 = channelLinkUserInfo4.LIZJ) != null) {
                            volumeLevel = linkUserInfo2.getVolumeLevel();
                        }
                        if (volumeLevel2 != volumeLevel) {
                            UtilityKotlinExtentionsKt.LJIL(this.f);
                            this.f.setProgress(C1586350rH4.LIZ(linkUserInfo3.getVolumeLevel()));
                        }
                    }
                } else if (linkUserInfo3.getSilenceStatus() == 0) {
                    ImageLoader.LIZIZ(this.e, R.drawable.__res_0x7f087129);
                    UtilityKotlinExtentionsKt.LJIL(this.f);
                    this.f.setProgress(C1586350rH4.LIZ(linkUserInfo3.getVolumeLevel()));
                } else {
                    ImageLoader.LIZIZ(this.e, R.drawable.__res_0x7f087128);
                    UtilityKotlinExtentionsKt.LJIJI(this.f);
                }
            }
        } else {
            UtilityKotlinExtentionsKt.LJIJI(this.d);
            UtilityKotlinExtentionsKt.LJIJI(this.e);
            UtilityKotlinExtentionsKt.LJIJI(this.f);
        }
        this.o = channelLinkUserInfo;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChannelLinkerSeatListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E1(User targetUser, InterfaceC1579180r5V interfaceC1579180r5V) {
        IChannelLinkService iChannelLinkService = this.x;
        if (iChannelLinkService != null) {
            String idString = targetUser.getIdString();
            Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
            if (iChannelLinkService.LJIIJJI(idString)) {
                long channelId = interfaceC1579180r5V.getChannelId();
                User channelOwnerUser = (User) interfaceC1579180r5V.getOwner().c;
                Intrinsics.checkNotNullParameter(targetUser, "targetUser");
                Intrinsics.checkNotNullParameter(channelOwnerUser, "channelOwnerUser");
                UserProfileEvent userProfileEvent = new UserProfileEvent(targetUser);
                userProfileEvent.mSource = "room_channel_link";
                String idStr = channelOwnerUser.getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                String secUid = channelOwnerUser.getSecUid();
                Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
                userProfileEvent.mChannelLinkReportModel = new C1955507eY(channelId, idStr, secUid);
                userProfileEvent.fromRoomChannelType = 1;
                userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
                RxBus.LIZJ().LIZ(userProfileEvent);
                return;
            }
        }
        C1585950rGQ.LJ(targetUser);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    public final void T1(List<ChannelLinkUserInfo> list, List<ChannelLinkUserInfo> list2) {
        Object next;
        int i;
        Animator animator;
        Object next2;
        ChannelLinkUserInfo.ChannelUserRole channelUserRole;
        boolean z;
        ChannelLinkUserInfo.ChannelUserRole channelUserRole2;
        boolean z2;
        C1580920r8J c1580920r8J;
        C1580920r8J c1580920r8J2;
        String secUid;
        PropertyOwner owner;
        User user;
        this.r = list;
        this.s = list2;
        ArrayList arrayList = new ArrayList();
        if ((!this.r.isEmpty()) && this.A) {
            arrayList.addAll(this.r);
        }
        if (!this.s.isEmpty()) {
            List<ChannelLinkUserInfo> list3 = this.s;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list3) {
                ChannelLinkUserInfo channelLinkUserInfo = (ChannelLinkUserInfo) obj;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next3 = it.next();
                    if (Intrinsics.areEqual(((ChannelLinkUserInfo) next3).LIZ.getSecUid(), channelLinkUserInfo.LIZ.getSecUid())) {
                        if (next3 == null) {
                        }
                    }
                }
                arrayList2.add(obj);
            }
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                String secUid2 = ((ChannelLinkUserInfo) next).LIZ.getSecUid();
                InterfaceC1579180r5V interfaceC1579180r5V = this.w;
                if (interfaceC1579180r5V != null && (owner = interfaceC1579180r5V.getOwner()) != null && (user = (User) owner.c) != null) {
                    secUid = user.getSecUid();
                } else {
                    secUid = null;
                }
                if (Intrinsics.areEqual(secUid2, secUid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ChannelLinkUserInfo channelLinkUserInfo2 = (ChannelLinkUserInfo) next;
        TypeIntrinsics.asMutableCollection(arrayList).remove(channelLinkUserInfo2);
        if (channelLinkUserInfo2 != null) {
            Q1(channelLinkUserInfo2);
        }
        ChannelLinkUserInfo channelLinkUserInfo3 = this.v;
        if (channelLinkUserInfo3 != null) {
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next2 = it3.next();
                    if (Intrinsics.areEqual(((ChannelLinkUserInfo) next2).LIZ.getSecUid(), channelLinkUserInfo3.LIZ.getSecUid())) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            ChannelLinkUserInfo channelLinkUserInfo4 = (ChannelLinkUserInfo) next2;
            if (channelLinkUserInfo4 != null && (c1580920r8J2 = channelLinkUserInfo4.LIZIZ) != null) {
                channelUserRole = c1580920r8J2.LIZ;
            } else {
                channelUserRole = null;
            }
            if (channelUserRole == ChannelLinkUserInfo.ChannelUserRole.Audience) {
                z = true;
            } else {
                z = false;
            }
            if (channelLinkUserInfo4 != null && (c1580920r8J = channelLinkUserInfo4.LIZIZ) != null) {
                channelUserRole2 = c1580920r8J.LIZ;
            } else {
                channelUserRole2 = null;
            }
            if (channelUserRole2 == ChannelLinkUserInfo.ChannelUserRole.Guest) {
                z2 = true;
            } else {
                z2 = false;
            }
            ChannelLinkUserInfo.ChannelUserRole channelUserRole3 = channelLinkUserInfo3.LIZIZ.LIZ;
            if (channelUserRole3 == ChannelLinkUserInfo.ChannelUserRole.GuestApplicant && (z2 || z)) {
                ValueAnimator valueAnimator = this.k;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            } else if (channelUserRole3 == ChannelLinkUserInfo.ChannelUserRole.LinkApplicant && z) {
                ValueAnimator valueAnimator2 = this.k;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
            } else {
                TypeIntrinsics.asMutableCollection(arrayList).remove(channelLinkUserInfo4);
            }
        }
        if (this.v == null) {
            i = 4;
        } else {
            i = 3;
        }
        int size = arrayList.size();
        final ArrayList arrayListSubList = arrayList;
        if (size > i) {
            arrayListSubList = arrayList.subList(0, i);
        }
        final List list4 = CollectionsKt___CollectionsKt.toList(this.p);
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list4, arrayListSubList) { // from class: X.0rGd
            public final List<ChannelLinkUserInfo> a;
            public final List<ChannelLinkUserInfo> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(list4, "oldDatas");
                Intrinsics.checkNotNullParameter(arrayListSubList, "newDatas");
                this.a = list4;
                this.b = arrayListSubList;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i2, int i3) {
                boolean z3;
                ChannelLinkUserInfo channelLinkUserInfo5 = this.a.get(i2);
                ChannelLinkUserInfo channelLinkUserInfo6 = this.b.get(i3);
                boolean zAreEqual = Intrinsics.areEqual(channelLinkUserInfo5.LIZ.getSecUid(), channelLinkUserInfo6.LIZ.getSecUid());
                if (channelLinkUserInfo5.LIZIZ.LIZ == channelLinkUserInfo6.LIZIZ.LIZ) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (zAreEqual && z3) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i2, int i3) {
                Integer numValueOf;
                Integer numValueOf2;
                IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel;
                boolean z3;
                ChannelLinkUserInfo channelLinkUserInfo5 = this.a.get(i2);
                ChannelLinkUserInfo channelLinkUserInfo6 = this.b.get(i3);
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo = channelLinkUserInfo5.LIZJ;
                IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel2 = null;
                if (linkUserInfo != null) {
                    numValueOf = Integer.valueOf(linkUserInfo.getSilenceStatus());
                } else {
                    numValueOf = null;
                }
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo2 = channelLinkUserInfo6.LIZJ;
                if (linkUserInfo2 != null) {
                    numValueOf2 = Integer.valueOf(linkUserInfo2.getSilenceStatus());
                } else {
                    numValueOf2 = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(numValueOf, numValueOf2);
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo3 = channelLinkUserInfo5.LIZJ;
                if (linkUserInfo3 != null) {
                    volumeLevel = linkUserInfo3.getVolumeLevel();
                } else {
                    volumeLevel = null;
                }
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo4 = channelLinkUserInfo6.LIZJ;
                if (linkUserInfo4 != null) {
                    volumeLevel2 = linkUserInfo4.getVolumeLevel();
                }
                if (volumeLevel == volumeLevel2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (zAreEqual && z3) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i2, int i3) {
                Integer numValueOf;
                Integer numValueOf2;
                IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel;
                boolean z3;
                ChannelLinkUserInfo channelLinkUserInfo5 = this.a.get(i2);
                ChannelLinkUserInfo channelLinkUserInfo6 = this.b.get(i3);
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo = channelLinkUserInfo5.LIZJ;
                IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel2 = null;
                if (linkUserInfo != null) {
                    numValueOf = Integer.valueOf(linkUserInfo.getSilenceStatus());
                } else {
                    numValueOf = null;
                }
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo2 = channelLinkUserInfo6.LIZJ;
                if (linkUserInfo2 != null) {
                    numValueOf2 = Integer.valueOf(linkUserInfo2.getSilenceStatus());
                } else {
                    numValueOf2 = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(numValueOf, numValueOf2);
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo3 = channelLinkUserInfo5.LIZJ;
                if (linkUserInfo3 != null) {
                    volumeLevel = linkUserInfo3.getVolumeLevel();
                } else {
                    volumeLevel = null;
                }
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo4 = channelLinkUserInfo6.LIZJ;
                if (linkUserInfo4 != null) {
                    volumeLevel2 = linkUserInfo4.getVolumeLevel();
                }
                if (volumeLevel == volumeLevel2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (zAreEqual && z3) {
                    return super.getChangePayload(i2, i3);
                }
                Bundle bundle = new Bundle();
                bundle.putSerializable("link_user_info_changed", channelLinkUserInfo6.LIZJ);
                return bundle;
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        ((ArrayList) this.p).clear();
        ((ArrayList) this.p).addAll(arrayListSubList);
        if (((ArrayList) this.p).isEmpty() && this.v == null) {
            H1(false);
        } else if (!((ArrayList) this.p).isEmpty() || this.v != null) {
            H1(true);
        } else {
            H1(true);
        }
        C849740XEz c849740XEz = this.n;
        if (c849740XEz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkSeatAdapter");
            c849740XEz = null;
        }
        diffResultCalculateDiff.dispatchUpdatesTo(c849740XEz);
        int size2 = ((ArrayList) this.p).size();
        if (size2 > this.q) {
            Animator animator2 = this.F;
            if (animator2 != null && animator2.isRunning() && (animator = this.F) != null) {
                animator.cancel();
            }
            if (getWidth() == 0) {
                this.q = size2;
                return;
            }
            final int i2 = this.E * (size2 - this.q);
            float f = -i2;
            this.l.setTranslationX(f);
            this.h.setTranslationX(f);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            measure(iMakeMeasureSpec, iMakeMeasureSpec);
            final int measuredWidth = getMeasuredWidth() - i2;
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.a);
            constraintSet.connect(this.b.getId(), 7, -1, 7);
            constraintSet.applyTo(this.a);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i2);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0rGX
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it4) {
                    Intrinsics.checkNotNullParameter(it4, "it");
                    Object animatedValue = it4.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    LayoutParamExtensionsKt.LJIILL(this.a.b, measuredWidth + ((Integer) animatedValue).intValue());
                    this.a.l.setTranslationX(-(i2 - r2));
                    this.a.h.setTranslationX(-(i2 - r2));
                }
            });
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0rGW
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ConstraintSet constraintSet2 = new ConstraintSet();
                    ChannelLinkerSeatListView channelLinkerSeatListView = this.a;
                    constraintSet2.clone(channelLinkerSeatListView.a);
                    LayoutParamExtensionsKt.LJIILL(channelLinkerSeatListView.b, 0);
                    constraintSet2.constrainWidth(channelLinkerSeatListView.b.getId(), 0);
                    constraintSet2.connect(channelLinkerSeatListView.b.getId(), 7, R.id.d0e, 7);
                    constraintSet2.applyTo(this.a.a);
                    this.a.l.setTranslationX(0.0f);
                    this.a.h.setTranslationX(0.0f);
                }
            });
            this.F = valueAnimatorOfInt;
            valueAnimatorOfInt.start();
        } else {
            Animator animator3 = this.F;
            if (animator3 != null) {
                animator3.cancel();
            }
            this.F = null;
        }
        this.q = size2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0rGZ] */
    public ChannelLinkerSeatListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        this.p = arrayList;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.f6603t = new LinkedList();
        this.B = new CompositeDisposable();
        this.D = new CompositeDisposable();
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(34);
        this.E = iLJIIJ;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d38d6, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xjn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = constraintLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.byu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dcb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.db__res_0x7f0a1a31);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        HSImageView hSImageView2 = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.e = hSImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.db__res_0x7f0a1a30);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ProgressBar progressBar = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.f = progressBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.keg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.own);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a2y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.h = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a2z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        HSImageView hSImageView3 = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.i = hSImageView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a2x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.j = (ChannelRingView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._026_res_0x7f0ab00e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._027_res_0x7f0ab00f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.f6602m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 598)));
        UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        UtilityKotlinExtentionsKt.LJIJI(hSImageView2);
        UtilityKotlinExtentionsKt.LJIJI(progressBar);
        this.n = new C849740XEz(arrayList);
        this.q = arrayList.size();
        C849740XEz c849740XEz = this.n;
        C849740XEz c849740XEz2 = null;
        if (c849740XEz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkSeatAdapter");
            c849740XEz = null;
        }
        c849740XEz.LLLLJI(ChannelLinkUserInfo.class, new ChannelLinkerSeatUserViewBinder(new InterfaceC1586050rGa() { // from class: X.0rGZ
            @Override // X.InterfaceC1586050rGa
            public final void LIZ(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                ChannelLinkerSeatListView channelLinkerSeatListView = this.LIZ;
                InterfaceC1579180r5V interfaceC1579180r5V = channelLinkerSeatListView.w;
                if (interfaceC1579180r5V != null) {
                    channelLinkerSeatListView.E1(user, interfaceC1579180r5V);
                }
            }
        }));
        SSLinearLayoutManager sSLinearLayoutManager = new SSLinearLayoutManager(getContext(), 0);
        if (!C1586420rHB.LIZ.getValue().booleanValue()) {
            sSLinearLayoutManager.setItemPrefetchEnabled(false);
        }
        C849740XEz c849740XEz3 = this.n;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkSeatAdapter");
            c849740XEz3 = null;
        }
        recyclerView.setAdapter(c849740XEz3);
        recyclerView.setLayoutManager(sSLinearLayoutManager);
        recyclerView.addItemDecoration(new C0BMW(UtilityKotlinExtentionsKt.LJIIJ(4)));
        C1827710xYM c1827710xYM = new C1827710xYM(iLJIIJ);
        c1827710xYM.setAddDuration(300L);
        recyclerView.setItemAnimator(c1827710xYM);
        recyclerView.setImportantForAccessibility(2);
        C849740XEz c849740XEz4 = this.n;
        if (c849740XEz4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkSeatAdapter");
        } else {
            c849740XEz2 = c849740XEz4;
        }
        c849740XEz2.notifyDataSetChanged();
        if (arrayList.isEmpty()) {
            H1(false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView3, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 594)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 595)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 596)));
    }
}
