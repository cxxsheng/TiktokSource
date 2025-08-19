package com.bytedance.android.livesdk.chatroom.roommanage.admin;

import X.AbstractC1882007Ip;
import X.AnonymousClass0764;
import X.C04YG;
import X.C05F3;
import X.C07IB;
import X.C07ID;
import X.C07IE;
import X.C07IF;
import X.C07IU;
import X.C07IV;
import X.C0XF0;
import X.C0XNL;
import X.C1621630sBy;
import X.C1672406Zz;
import X.C1783506ru;
import X.C1881607Il;
import X.C849740XEz;
import X.InterfaceC1162704Zy;
import X.InterfaceC1878707Hi;
import X.InterfaceC1879707Hs;
import X.ViewOnClickListenerC1672206Zx;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.AdminFaqDialog;
import com.bytedance.android.livesdk.chatroom.roommanage.common.RoomManageButton;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.Items;

/* loaded from: classes34.dex */
public final class LiveRoomAdminManageListView extends FrameLayout implements C07IV, InterfaceC1879707Hs {
    public final InterfaceC1878707Hi a;
    public final String b;
    public View c;
    public TextView d;
    public RecyclerView e;
    public LoadingStatusView f;
    public View g;
    public ImageView h;
    public TextView i;
    public ImageView j;
    public boolean k;
    public final C849740XEz l;

    /* renamed from: m, reason: collision with root package name */
    public final LiveRoomAdminManageListPresenter f6326m;

    public final LiveRoomAdminManageListPresenter getPresenter() {
        return this.f6326m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter = this.f6326m;
        Disposable disposable = liveRoomAdminManageListPresenter.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        liveRoomAdminManageListPresenter.LJFF.clear();
        liveRoomAdminManageListPresenter.LJII = false;
    }

    @Override // X.InterfaceC1879707Hs
    public final void unbind() {
        LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter = this.f6326m;
        Disposable disposable = liveRoomAdminManageListPresenter.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        liveRoomAdminManageListPresenter.LJFF.clear();
        liveRoomAdminManageListPresenter.LJII = false;
    }

    private final AbstractC1882007Ip getAdminUserBinder() {
        String str = this.b;
        if (Intrinsics.areEqual(str, "from_toolbar")) {
            final LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter = this.f6326m;
            return new AbstractC1882007Ip(liveRoomAdminManageListPresenter) { // from class: X.07Io
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(liveRoomAdminManageListPresenter);
                    Intrinsics.checkNotNullParameter(liveRoomAdminManageListPresenter, "presenter");
                }

                @Override // X.AbstractC1882007Ip
                public final void LJII(C1881607Il item, C1881707Im holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.d.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623b9));
                    holder.j.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623a8));
                    holder.f.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061dac));
                    holder.g.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061dac));
                    holder.h.setStyle(new C1882407It(C1621630sBy.LJ(R.color.__res_0x7f0623a8), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086ead)));
                    holder.f.setBackgroundResource(R.drawable.__res_0x7f086eac);
                    holder.f.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061dac));
                }
            };
        }
        if (Intrinsics.areEqual(str, "from_chat_room")) {
            final LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter2 = this.f6326m;
            return new AbstractC1882007Ip(liveRoomAdminManageListPresenter2) { // from class: X.07In
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(liveRoomAdminManageListPresenter2);
                    Intrinsics.checkNotNullParameter(liveRoomAdminManageListPresenter2, "presenter");
                }

                @Override // X.AbstractC1882007Ip
                public final void LJII(C1881607Il item, C1881707Im holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.d.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d6a));
                    holder.j.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d63));
                    holder.g.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d63));
                    RoomManageButton roomManageButton = holder.h;
                    int iLJ = C1621630sBy.LJ(R.color.__res_0x7f061d51);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(C1621630sBy.LIZIZ(1000.0f));
                    gradientDrawable.setStroke((int) C1621630sBy.LIZIZ(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                    roomManageButton.setStyle(new C1882407It(iLJ, gradientDrawable));
                    TextView textView = holder.f;
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setShape(0);
                    gradientDrawable2.setCornerRadius(C1621630sBy.LIZIZ(1000.0f));
                    gradientDrawable2.setStroke((int) C1621630sBy.LIZIZ(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    textView.setBackground(gradientDrawable2);
                    holder.f.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d51));
                }
            };
        }
        final LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter3 = this.f6326m;
        return new AbstractC1882007Ip(liveRoomAdminManageListPresenter3) { // from class: X.07Io
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(liveRoomAdminManageListPresenter3);
                Intrinsics.checkNotNullParameter(liveRoomAdminManageListPresenter3, "presenter");
            }

            @Override // X.AbstractC1882007Ip
            public final void LJII(C1881607Il item, C1881707Im holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.d.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623b9));
                holder.j.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623a8));
                holder.f.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061dac));
                holder.g.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061dac));
                holder.h.setStyle(new C1882407It(C1621630sBy.LJ(R.color.__res_0x7f0623a8), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086ead)));
                holder.f.setBackgroundResource(R.drawable.__res_0x7f086eac);
                holder.f.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061dac));
            }
        };
    }

    @Override // X.InterfaceC1879707Hs
    public final void bind() {
        boolean z;
        View view;
        InterfaceC1162704Zy<C1783506ru> interfaceC1162704ZyQm1;
        C1783506ru value;
        RecyclerView recyclerView = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyQm1 = roomContextLIZLLL.qm1()) != null && (value = interfaceC1162704ZyQm1.getValue()) != null && value.al1().getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C07ID c07id = new C07ID(context);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119a31);
        String string = getContext().getString(R.string.__res_0x7f11a0ed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Intrinsics.checkNotNull(strLJJIII);
        c07id.setEmptyConfig(new C07IE(string, strLJJIII));
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d22a3, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 411)));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        AnonymousClass0764 anonymousClass0764 = new AnonymousClass0764(context2);
        LoadingStatusView loadingStatusView = this.f;
        if (loadingStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            loadingStatusView = null;
        }
        C07IB c07ibLIZ = C07IB.LIZ(getContext());
        c07ibLIZ.LIZJ = c07id;
        c07ibLIZ.LIZLLL = viewInflate;
        c07ibLIZ.LIZIZ = anonymousClass0764;
        loadingStatusView.setBuilder(c07ibLIZ);
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnBack");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 412)));
        View view3 = this.g;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPermission");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 413)));
        ImageView imageView = this.h;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPermissionFaq");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: X.04l7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ViewEventTracker.onViewClick(view4);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view4);
                } else {
                    OperateMonitor.onClick(view4, ViewOnClickListenerC1231804l7.class.getName());
                    LIZ(this, view4);
                }
            }

            public static void LIZ(ViewOnClickListenerC1231804l7 viewOnClickListenerC1231804l7, View view4) {
                viewOnClickListenerC1231804l7.getClass();
                Context context3 = view4.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdminFaqDialog(context3));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1231804l7.toString() + ',' + view4.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.admin.LiveRoomAdminManageListView$bind$4", "com_bytedance_android_livesdk_chatroom_roommanage_admin_LiveRoomAdminManageListView$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (LiveFlavorUtils.isDouyin) {
            if (this.k) {
                view = this.h;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivPermissionFaq");
                    view = null;
                }
                UtilityKotlinExtentionsKt.LJIL(view);
            } else {
                view = this.g;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPermission");
                    view = null;
                }
                UtilityKotlinExtentionsKt.LJIL(view);
            }
        }
        C849740XEz c849740XEz = this.l;
        c849740XEz.LLLLJI(Object.class, new C0XF0<Object, RecyclerView.ViewHolder>() { // from class: X.04uT
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, Object item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C952940anR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cb2, parent, false));
            }
        });
        c849740XEz.LLLLJI(C1672406Zz.class, new ViewOnClickListenerC1672206Zx());
        c849740XEz.LLLLJI(C1881607Il.class, getAdminUserBinder());
        c849740XEz.LLLLJI(C07IU.class, new C07IF());
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adminManagerList");
        } else {
            recyclerView = recyclerView2;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.l);
        this.f6326m.LIZJ();
    }

    @Override // X.C07IL
    public void setList(Items items) {
        Intrinsics.checkNotNullParameter(items, "items");
        C849740XEz c849740XEz = this.l;
        c849740XEz.a = items;
        c849740XEz.notifyDataSetChanged();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.admin.LiveRoomAdminManageListView", "com_bytedance_android_livesdk_chatroom_roommanage_admin_LiveRoomAdminManageListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C07IL
    public void setEmptyViewShow(boolean z) {
        RecyclerView recyclerView = null;
        if (z) {
            LoadingStatusView loadingStatusView = this.f;
            if (loadingStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
                loadingStatusView = null;
            }
            UtilityKotlinExtentionsKt.LJIL(loadingStatusView);
            LoadingStatusView loadingStatusView2 = this.f;
            if (loadingStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
                loadingStatusView2 = null;
            }
            loadingStatusView2.LIZIZ();
            RecyclerView recyclerView2 = this.e;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adminManagerList");
            } else {
                recyclerView = recyclerView2;
            }
            UtilityKotlinExtentionsKt.LJIJI(recyclerView);
            return;
        }
        LoadingStatusView loadingStatusView3 = this.f;
        if (loadingStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            loadingStatusView3 = null;
        }
        loadingStatusView3.LIZ();
        LoadingStatusView loadingStatusView4 = this.f;
        if (loadingStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            loadingStatusView4 = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(loadingStatusView4);
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adminManagerList");
        } else {
            recyclerView = recyclerView3;
        }
        UtilityKotlinExtentionsKt.LJIL(recyclerView);
    }

    @Override // X.C07IL
    public void setErrorViewShow(boolean z) {
        TextView textView = null;
        if (z) {
            LoadingStatusView loadingStatusView = this.f;
            if (loadingStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
                loadingStatusView = null;
            }
            UtilityKotlinExtentionsKt.LJIL(loadingStatusView);
            LoadingStatusView loadingStatusView2 = this.f;
            if (loadingStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
                loadingStatusView2 = null;
            }
            loadingStatusView2.LIZJ();
            RecyclerView recyclerView = this.e;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adminManagerList");
                recyclerView = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(recyclerView);
            TextView textView2 = this.d;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAdminCount");
            } else {
                textView = textView2;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView);
            return;
        }
        LoadingStatusView loadingStatusView3 = this.f;
        if (loadingStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            loadingStatusView3 = null;
        }
        loadingStatusView3.LIZ();
        LoadingStatusView loadingStatusView4 = this.f;
        if (loadingStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            loadingStatusView4 = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(loadingStatusView4);
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adminManagerList");
            recyclerView2 = null;
        }
        UtilityKotlinExtentionsKt.LJIL(recyclerView2);
        TextView textView3 = this.d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAdminCount");
        } else {
            textView = textView3;
        }
        UtilityKotlinExtentionsKt.LJIL(textView);
    }

    @Override // X.C07IL
    public void setLoadingViewShow(boolean z) {
        TextView textView = null;
        if (z) {
            LoadingStatusView loadingStatusView = this.f;
            if (loadingStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
                loadingStatusView = null;
            }
            UtilityKotlinExtentionsKt.LJIL(loadingStatusView);
            LoadingStatusView loadingStatusView2 = this.f;
            if (loadingStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
                loadingStatusView2 = null;
            }
            loadingStatusView2.LIZLLL();
            RecyclerView recyclerView = this.e;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adminManagerList");
                recyclerView = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(recyclerView);
            TextView textView2 = this.d;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAdminCount");
            } else {
                textView = textView2;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView);
            return;
        }
        LoadingStatusView loadingStatusView3 = this.f;
        if (loadingStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            loadingStatusView3 = null;
        }
        loadingStatusView3.LIZ();
        LoadingStatusView loadingStatusView4 = this.f;
        if (loadingStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingStatusView");
            loadingStatusView4 = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(loadingStatusView4);
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adminManagerList");
            recyclerView2 = null;
        }
        UtilityKotlinExtentionsKt.LJIL(recyclerView2);
        TextView textView3 = this.d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAdminCount");
        } else {
            textView = textView3;
        }
        UtilityKotlinExtentionsKt.LJIL(textView);
    }

    @Override // X.C07IL
    public final void LIZ(int i, int i2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getContext().getString(R.string.__res_0x7f11a46b));
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(i);
        sb.append('/');
        sb.append(i2);
        sb.append(')');
        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
        TextView textView = this.d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAdminCount");
            textView = null;
        }
        textView.setText(spannableStringBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveRoomAdminManageListView(Context context, Room room, InterfaceC1878707Hi panelHandle, String source) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelHandle, "panelHandle");
        Intrinsics.checkNotNullParameter(source, "source");
        this.a = panelHandle;
        this.b = source;
        this.l = new C849740XEz();
        this.f6326m = new LiveRoomAdminManageListPresenter(this, room, panelHandle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3e6b, this, true).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08632d));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1mo_res_0x7f0ab3bf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._74_res_0x7f0a05a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mf2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (LoadingStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2vw_res_0x7f0abb7d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k06);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._75_res_0x7f0a05a8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._77_res_0x7f0a05aa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        ImageView imageView = null;
        if (Intrinsics.areEqual(source, "from_toolbar")) {
            TextView textView = this.d;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAdminCount");
                textView = null;
            }
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061dac));
            TextView textView2 = this.i;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView2 = null;
            }
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623b6));
            ImageView imageView2 = this.j;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBack");
                imageView2 = null;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f086a48);
            ImageView imageView3 = this.h;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPermissionFaq");
            } else {
                imageView = imageView3;
            }
            imageView.setImageResource(R.drawable.__res_0x7f086ca8);
            return;
        }
        if (!Intrinsics.areEqual(source, "from_chat_room")) {
            return;
        }
        TextView textView3 = this.d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAdminCount");
            textView3 = null;
        }
        textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d63));
        TextView textView4 = this.i;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView4 = null;
        }
        textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d51));
        ImageView imageView4 = this.j;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            imageView4 = null;
        }
        imageView4.setImageResource(R.drawable.__res_0x7f086d00);
        ImageView imageView5 = this.h;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPermissionFaq");
        } else {
            imageView = imageView5;
        }
        imageView.setImageResource(R.drawable.__res_0x7f086ca9);
    }
}
