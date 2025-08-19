package X;

import Y.ACListenerS14S0201000_24;
import Y.ACListenerS25S0300000_24;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.coupon.model.WalletCouponInfo;
import com.ss.android.ugc.aweme.commercialize.coupon.views.CouponListActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0e0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076440e0d extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<AbstractC1033500ctN> a;
    public final boolean b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<AbstractC1033500ctN> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        List<AbstractC1033500ctN> list = this.a;
        if (list == null) {
            return 4;
        }
        return list.get(i).LIZ();
    }

    public C1076440e0d(List<AbstractC1033500ctN> couponList, boolean z) {
        Intrinsics.checkNotNullParameter(couponList, "couponList");
        this.a = couponList;
        this.b = z;
    }

    public static void LLLLIL(View view, boolean z) {
        float f;
        if (!z) {
            f = 0.0f;
        } else {
            f = -180.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", view.getRotation(), f);
        objectAnimatorOfFloat.setDuration(300L);
        view.setTag(Boolean.valueOf(z));
        objectAnimatorOfFloat.start();
    }

    public final void LLLLJI(View view, boolean z) {
        if (z) {
            UIUtils.setLayoutParams(view, -1, UnitUtils.dp2px(88.0d));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
            view.getVisibility();
        } else {
            UIUtils.setLayoutParams(view, 0, 0);
            UIUtils.updateLayoutMargin(view, -3, -3, -3, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
            view.getVisibility();
        }
    }

    public final void LLLLL(long j, boolean z) {
        List<AbstractC1033500ctN> list = this.a;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AbstractC1033500ctN abstractC1033500ctN = (AbstractC1033500ctN) obj;
                if (abstractC1033500ctN instanceof C1076460e0f) {
                    C1076460e0f c1076460e0f = (C1076460e0f) abstractC1033500ctN;
                    if (c1076460e0f.LIZ.getMerchantId() == j && !c1076460e0f.LIZJ) {
                        c1076460e0f.LIZIZ = z;
                        notifyItemChanged(i);
                    }
                }
                i = i2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dcc, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C1076450e0e(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dcd, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    return new C1076480e0h(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dce, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                return new C1032540crp(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dcb, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            return new C1076450e0e(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dcc, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
        return new C1076490e0i(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, com.ss.android.ugc.aweme.commercialize.coupon.model.WalletCouponInfo] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int i2;
        int i3;
        float f;
        String strLJFF;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        if (itemViewType != 0) {
            boolean z = false;
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    if (itemViewType == 3) {
                        AbstractC1033500ctN abstractC1033500ctN = this.a.get(i);
                        if ((holder instanceof C1076480e0h) && (abstractC1033500ctN instanceof C1033480ctL)) {
                            if (((C1033480ctL) abstractC1033500ctN).LIZIZ) {
                                ((C1076480e0h) holder).a.setText("");
                            } else {
                                TextView textView = ((C1076480e0h) holder).a;
                                if (this.b) {
                                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11631d);
                                } else {
                                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116347);
                                }
                                textView.setText(strLJFF);
                            }
                            if (this.b) {
                                C1076480e0h c1076480e0h = (C1076480e0h) holder;
                                c1076480e0h.b.setVisibility(0);
                                c1076480e0h.c.setVisibility(0);
                            } else {
                                C1076480e0h c1076480e0h2 = (C1076480e0h) holder;
                                c1076480e0h2.b.setVisibility(8);
                                c1076480e0h2.c.setVisibility(8);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.04ti
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, ViewOnClickListenerC1285104ti.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(ViewOnClickListenerC1285104ti viewOnClickListenerC1285104ti, View view) {
                                    viewOnClickListenerC1285104ti.getClass();
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("enter_from", "card_bag");
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_invalid_card_bag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.coupon.adapter.CouponMainAdapter", "com.ss.android.ugc.aweme.commercialize.coupon.adapter.CouponMainAdapter$onBindBottomView$1", "com_ss_android_ugc_aweme_commercialize_coupon_adapter_CouponMainAdapter$onBindBottomView$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                                    Intent intent = new Intent(view.getContext(), (Class<?>) CouponListActivity.class);
                                    intent.putExtra("is_coupon_valid", false);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(view.getContext(), intent);
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1285104ti.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.cou.ada.CouponMainAdapter$onBindBottomView$1", "com_ss_android_ugc_aweme_commercialize_coupon_adapter_CouponMainAdapter$onBindBottomView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? r5 = this.a.get(i);
                objectRef.element = r5;
                if (!(holder instanceof C1032540crp) || !(r5 instanceof C1033420ctF)) {
                    return;
                }
                C1032540crp c1032540crp = (C1032540crp) holder;
                C1033420ctF c1033420ctF = (C1033420ctF) r5;
                LLLLLIL(c1033420ctF.LIZIZ, c1032540crp.a, c1033420ctF.LIZJ);
                if (c1032540crp.b.getTag() != null) {
                    Object tag = c1032540crp.b.getTag();
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) tag).booleanValue()) {
                        z = true;
                    }
                }
                boolean z2 = ((C1033420ctF) objectRef.element).LIZJ;
                if (z2 != z) {
                    LLLLIL(c1032540crp.b, z2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS25S0300000_24(objectRef, this, holder, 39));
                return;
            }
            if (!(holder instanceof C1076450e0e)) {
                return;
            }
            AbstractC1033500ctN abstractC1033500ctN2 = this.a.get(i);
            if (!(abstractC1033500ctN2 instanceof C1076460e0f)) {
                return;
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            C1076460e0f c1076460e0f = (C1076460e0f) abstractC1033500ctN2;
            ?? r9 = c1076460e0f.LIZ;
            objectRef2.element = r9;
            if (c1076460e0f.LIZIZ) {
                C1076450e0e c1076450e0e = (C1076450e0e) holder;
                c1076450e0e.a.setText(r9.getTitle());
                c1076450e0e.b.setText(((WalletCouponInfo) objectRef2.element).getValidText());
                FrescoHelper.LJIIJJI(((WalletCouponInfo) objectRef2.element).getBgUrl(), c1076450e0e.c);
                if (c1076460e0f.LIZLLL) {
                    View view = holder.itemView;
                    UIUtils.updateLayoutMargin(view, -3, -3, -3, (int) UIUtils.dip2Px(view.getContext(), 24.0f));
                } else {
                    View view2 = holder.itemView;
                    UIUtils.updateLayoutMargin(view2, -3, -3, -3, (int) UIUtils.dip2Px(view2.getContext(), 12.0f));
                }
                if (!TextUtils.isEmpty(((WalletCouponInfo) objectRef2.element).getHintText())) {
                    c1076450e0e.d.setText(((WalletCouponInfo) objectRef2.element).getHintText());
                    c1076450e0e.d.setVisibility(0);
                } else if (this.b) {
                    c1076450e0e.d.setVisibility(8);
                } else {
                    TextView textView2 = c1076450e0e.d;
                    textView2.setText(C160P.LIZIZ(((WalletCouponInfo) objectRef2.element).getStatus(), textView2.getContext(), false));
                    c1076450e0e.d.setVisibility(0);
                }
                if (((WalletCouponInfo) objectRef2.element).isDefaultHeadImage()) {
                    c1076450e0e.e.setVisibility(8);
                } else {
                    c1076450e0e.e.setVisibility(0);
                }
                TextView textView3 = c1076450e0e.d;
                Context context = textView3.getContext();
                if (this.b) {
                    i2 = R.color.Secondary;
                } else {
                    i2 = R.color.__res_0x7f060097;
                }
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
                TextView textView4 = c1076450e0e.d;
                if (this.b) {
                    i3 = R.drawable.__res_0x7f080ad2;
                } else {
                    i3 = R.drawable.__res_0x7f080ad5;
                }
                textView4.setBackgroundResource(i3);
                View view3 = holder.itemView;
                if (this.b) {
                    f = 1.0f;
                } else {
                    f = 0.75f;
                }
                view3.setAlpha(f);
                WalletCouponInfo walletCouponInfo = (WalletCouponInfo) objectRef2.element;
                Context context2 = holder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                onEvent(walletCouponInfo, context2, "show_coupon");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS14S0201000_24(objectRef2, i, this, 1));
                View itemView = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                LLLLJI(itemView, true);
                return;
            }
            View itemView2 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            LLLLJI(itemView2, false);
            return;
        }
        if (!(holder instanceof C1076490e0i)) {
            return;
        }
        AbstractC1033500ctN abstractC1033500ctN3 = this.a.get(i);
        if (!(abstractC1033500ctN3 instanceof C1033490ctM)) {
            return;
        }
        C1076490e0i c1076490e0i = (C1076490e0i) holder;
        C1033490ctM c1033490ctM = (C1033490ctM) abstractC1033500ctN3;
        c1076490e0i.a.setText(c1033490ctM.LIZJ);
        FrescoHelper.LJIIJJI(c1033490ctM.LIZIZ, c1076490e0i.b);
    }

    public static void LLLLLIL(int i, TextView textView, boolean z) {
        String strLJFF;
        if (!z) {
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f111f7c);
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
            strLJFF = String.format(strLJFF2, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(strLJFF, "format(...)");
        } else {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11314c);
        }
        textView.setText(strLJFF);
    }

    public final void onEvent(WalletCouponInfo walletCouponInfo, Context context, String str) {
        String str2;
        String str3;
        String str4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str5 = "card_bag";
        if (this.b) {
            str2 = "card_bag";
        } else {
            str2 = "invalid_card_bag";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        if (!this.b) {
            str5 = "invalid_card_bag";
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", str5);
        if (this.b) {
            str3 = "click_card_bag";
        } else {
            str3 = "click_invalid_card_bag";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        eventMapBuilderNewBuilder.appendParam("coupon_id", walletCouponInfo.getCouponId());
        eventMapBuilderNewBuilder.appendParam("coupon_type", C160P.LIZIZ(walletCouponInfo.getStatus(), context, true));
        if (walletCouponInfo.getSource() == 0) {
            str4 = "poi_offline";
        } else if (walletCouponInfo.getSource() == 1 && walletCouponInfo.getCouponType() == 1) {
            str4 = "ad_online";
        } else if (walletCouponInfo.getSource() == 1 && walletCouponInfo.getCouponType() == 0) {
            str4 = "ad_offline";
        } else if (walletCouponInfo.getSource() == 2 && walletCouponInfo.getCouponType() == 3) {
            str4 = "dou_coupon";
        } else if (walletCouponInfo.getSource() == 2) {
            str4 = "live_coupon";
        } else {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("source_type", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.coupon.adapter.CouponMainAdapter", "com.ss.android.ugc.aweme.commercialize.coupon.adapter.CouponMainAdapter", "onEvent", "(Lcom/ss/android/ugc/aweme/commercialize/coupon/model/WalletCouponInfo;Landroid/content/Context;Ljava/lang/String;)V", "0");
    }
}
