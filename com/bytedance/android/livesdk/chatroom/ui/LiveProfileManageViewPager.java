package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import X.C1880107Hw;
import X.InterfaceC1144304Sw;
import X.InterfaceC1804306vG;
import X.InterfaceC1878707Hi;
import X.InterfaceC1879707Hs;
import Y.AUListenerS210S0200000_3;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter;
import com.bytedance.android.live.uikit.viewpager.SSViewPager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.LiveRoomAdminManageListPresenter;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.LiveRoomAdminManageListView;
import com.bytedance.android.livesdk.chatroom.roommanage.manage.LiveRoomManageListView2;
import com.bytedance.android.livesdk.chatroom.roommanage.permission.AnchorModifyAdminPermissionView;
import com.bytedance.android.livesdk.roommanage.LiveRoomManageListView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveProfileManageViewPager extends SSViewPager {
    public ProfileManageViewAdapter a;
    public boolean b;
    public boolean c;
    public ValueAnimator d;

    @Override // androidx.viewpager.widget.ViewPager
    public final boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return false;
    }

    public final ValueAnimator getHeightAnimator() {
        return this.d;
    }

    public final ProfileManageViewAdapter getMAdapter() {
        return this.a;
    }

    public final boolean getNeedUpdateHeightOnHorizontal() {
        return this.c;
    }

    public static final class ProfileManageViewAdapter extends AbsPagerAdapter {
        public final Context d;
        public final InterfaceC1804306vG e;
        public final Room f;
        public final LiveProfileSettingView g;
        public final LiveRoomManageListView h;
        public final C1880107Hw i;
        public final Lazy j;
        public View k;
        public final AnchorModifyAdminPermissionView l;

        /* renamed from: m, reason: collision with root package name */
        public final List<InterfaceC1144304Sw<? extends View>> f6345m;

        @Override // androidx.viewpager.widget.PagerAdapter
        public final int getCount() {
            return this.f6345m.size();
        }

        public final View LJJ() {
            List<InterfaceC1144304Sw<? extends View>> list = this.f6345m;
            return list.get(CollectionsKt__CollectionsKt.getLastIndex(list)).get();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter
        public final void unbindView(View view) {
            if (view instanceof InterfaceC1879707Hs) {
                ((InterfaceC1879707Hs) view).unbind();
            }
        }

        public final void LJJI(Function0<Unit> function0) {
            LiveRoomAdminManageListView liveRoomAdminManageListView = new LiveRoomAdminManageListView(this.d, this.f, this.i, "from_toolbar");
            this.k = liveRoomAdminManageListView;
            if (function0 != null) {
                Intrinsics.checkNotNull(liveRoomAdminManageListView, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.roommanage.admin.LiveRoomAdminManageListView");
                LiveRoomAdminManageListPresenter presenter = liveRoomAdminManageListView.getPresenter();
                presenter.LJIIJ = function0;
                presenter.LIZJ();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = this.f6345m.get(i).get();
            View view3 = view2;
            if (view3 instanceof InterfaceC1879707Hs) {
                ((InterfaceC1879707Hs) view3).bind();
            }
            Intrinsics.checkNotNullExpressionValue(view2, "apply(...)");
            return view3;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r2v2, types: [X.07Hi, X.07Hw] */
        public ProfileManageViewAdapter(boolean z, Context context, LayoutInflater layoutInflater, InterfaceC1804306vG manageClickCallback, Room room, User user, boolean z2, boolean z3, UserProfileEvent userProfileEvent, Bundle bundle) {
            Long lValueOf;
            super(context, layoutInflater);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(manageClickCallback, "manageClickCallback");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.d = context;
            this.e = manageClickCallback;
            this.f = room;
            LiveProfileSettingView liveProfileSettingView = new LiveProfileSettingView(z, context, user, z2, z3, userProfileEvent, bundle);
            this.g = liveProfileSettingView;
            String idStr = null;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
                User owner = room.getOwner();
                if (owner != null) {
                    idStr = owner.getIdStr();
                }
            } else {
                lValueOf = null;
            }
            LiveRoomManageListView liveRoomManageListView = new LiveRoomManageListView(context, idStr, lValueOf);
            this.h = liveRoomManageListView;
            ?? r2 = new InterfaceC1878707Hi() { // from class: X.07Hw
                @Override // X.InterfaceC1878707Hi
                public final void backToAction() {
                    this.a.e.onClick(3);
                }

                @Override // X.InterfaceC1878707Hi
                public final void dismissDialog() {
                    this.a.e.onClick(8);
                }

                @Override // X.InterfaceC1878707Hi
                public final void switchToManageView() {
                    this.a.e.onClick(5);
                }

                @Override // X.InterfaceC1878707Hi
                public final void switchToPermissionView() {
                    this.a.e.onClick(7);
                }
            };
            this.i = r2;
            this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 206));
            this.k = new FrameLayout(context);
            this.l = new AnchorModifyAdminPermissionView(context, room, r2, "from_toolbar");
            this.f6345m = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1144304Sw[]{new InterfaceC1144304Sw() { // from class: X.07Hy
                @Override // X.InterfaceC1144304Sw
                public final Object get() {
                    return this.LIZ.g;
                }
            }, new InterfaceC1144304Sw() { // from class: X.07Hx
                @Override // X.InterfaceC1144304Sw
                public final Object get() {
                    return this.LIZ.j.getValue();
                }
            }, new InterfaceC1144304Sw() { // from class: X.07I0
                @Override // X.InterfaceC1144304Sw
                public final Object get() {
                    return this.LIZ.k;
                }
            }, new InterfaceC1144304Sw() { // from class: X.07Hz
                @Override // X.InterfaceC1144304Sw
                public final Object get() {
                    return this.LIZ.l;
                }
            }});
            liveProfileSettingView.setClickCallback(manageClickCallback);
            liveRoomManageListView.setClickCallback(manageClickCallback);
        }
    }

    public final void LJIIIZ() {
        ProfileManageViewAdapter profileManageViewAdapter = this.a;
        if (profileManageViewAdapter == null) {
            return;
        }
        profileManageViewAdapter.k = new LiveRoomManageListView2(profileManageViewAdapter.d, profileManageViewAdapter.f, profileManageViewAdapter.i);
        setCurrentItem(2, false);
        LJIIJ(profileManageViewAdapter.k);
    }

    public final void LJII() {
        ProfileManageViewAdapter profileManageViewAdapter = this.a;
        if (profileManageViewAdapter != null) {
            profileManageViewAdapter.g.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = profileManageViewAdapter.g.getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = measuredHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        }
    }

    public final boolean LJIIIIZZ() {
        if (getContext().getResources() == null || getContext().getResources().getConfiguration() == null || getContext().getResources().getConfiguration().orientation != 1) {
            return false;
        }
        return true;
    }

    public final void setHeightAnimator(ValueAnimator valueAnimator) {
        this.d = valueAnimator;
    }

    public final void setMAdapter(ProfileManageViewAdapter profileManageViewAdapter) {
        this.a = profileManageViewAdapter;
    }

    public final void setNeedUpdateHeightOnHorizontal(boolean z) {
        this.c = z;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(PagerAdapter pagerAdapter) throws Resources.NotFoundException {
        super.setAdapter(pagerAdapter);
        if (pagerAdapter != null && (pagerAdapter instanceof ProfileManageViewAdapter)) {
            this.a = (ProfileManageViewAdapter) pagerAdapter;
        }
    }

    @Override // com.bytedance.android.live.uikit.viewpager.SSViewPager, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.LiveProfileManageViewPager", "com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.live.uikit.viewpager.SSViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.LiveProfileManageViewPager", "com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJ(View view) {
        if (view != null) {
            if (!LJIIIIZZ() && !this.c) {
                return;
            }
            this.b = false;
            view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = view.getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            int measuredHeight2 = getMeasuredHeight();
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.removeAllListeners();
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredHeight2, measuredHeight);
            this.d = valueAnimatorOfInt;
            if (valueAnimatorOfInt == null) {
                return;
            }
            valueAnimatorOfInt.addUpdateListener(new AUListenerS210S0200000_3(layoutParams, this, 3));
            valueAnimatorOfInt.setDuration(300L).start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveProfileManageViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = true;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        if (!LJIIIIZZ() && !this.c) {
            super.onMeasure(i, i2);
            return;
        }
        if (this.b) {
            int childCount = getChildCount();
            int measuredHeight = 9999;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
                if (childAt instanceof LiveProfileSettingView) {
                    measuredHeight = childAt.getMeasuredHeight();
                }
            }
            i2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
