package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedFrameLayout;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0mUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402530mUa extends RecyclerView.ViewHolder {
    public final DmtStatusView a;
    public final View b;
    public C1402550mUc c;
    public final View d;
    public final View e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1402530mUa(View itemView) throws Throwable {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gkn);
        this.a = dmtStatusView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(itemView.getContext()), R.layout.__res_0x7f0d100e, dmtStatusView, false);
        MomentRoundedFrameLayout momentRoundedFrameLayout = (MomentRoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pl9);
        if (momentRoundedFrameLayout != null) {
            momentRoundedFrameLayout.setRadius((int) MomentUtilsInnerKt.LJ());
        }
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(itemView.getContext()), R.layout.__res_0x7f0d100a, dmtStatusView, false);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(itemView.getContext()), R.layout.__res_0x7f0d100c, dmtStatusView, false);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
        i2(false);
        if (dmtStatusView != null) {
            DmtStatusView.Builder builder = new DmtStatusView.Builder(itemView.getContext());
            builder.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            builder.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            builder.setErrorView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            dmtStatusView.setBuilder(builder);
            dmtStatusView.showLoading();
        }
    }

    public final void i2(boolean z) {
        boolean z2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C1402550mUc c1402550mUc;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        String string;
        String string2;
        String string3;
        String string4;
        TextView textView;
        String string5;
        View view = this.d;
        String str = "";
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0_8_res_0x7f0ab1a0)) != null) {
            if (z) {
                Context context = this.itemView.getContext();
                if (context == null || (string5 = context.getString(R.string.__res_0x7f112d61)) == null) {
                    string5 = "";
                }
            } else {
                BrandService brandService = BrandService.INSTANCE;
                brandService.getClass();
                string5 = brandService.getString(R.string.__res_0x7f112d4a, BrandService.LIZIZ);
            }
            textView.setText(string5);
        }
        C1402550mUc c1402550mUc2 = this.c;
        int i = 0;
        if (c1402550mUc2 != null && c1402550mUc2.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !CloseFriendsRelationService.LIZIZ.LIZLLL()) {
            Context context2 = this.itemView.getContext();
            if (context2 == null || (string3 = context2.getString(R.string.__res_0x7f112d3d)) == null) {
                string3 = "";
            }
            Context context3 = this.itemView.getContext();
            if (context3 == null || (string4 = context3.getString(R.string.__res_0x7f112d3e)) == null) {
                string4 = "";
            }
            h2(string3, string4, R.id.lp1, R.drawable.__res_0x7f081d90, new View.OnClickListener() { // from class: X.04nO
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1245904nO.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1245904nO viewOnClickListenerC1245904nO, View view2) {
                    String simpleName;
                    viewOnClickListenerC1245904nO.getClass();
                    EventBus.getDefault().post(new C05C3(true, false, false));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1245904nO.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.ada.MomentLoadMoreHolder$setEmptyViews$1", "com_ss_android_ugc_aweme_closefriends_moment_adapter_MomentLoadMoreHolder$setEmptyViews$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            View view2 = this.d;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lp1)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
        C1402550mUc c1402550mUc3 = this.c;
        if (c1402550mUc3 != null && c1402550mUc3.LIZIZ) {
            BrandService brandService2 = BrandService.INSTANCE;
            brandService2.getClass();
            String string6 = brandService2.getString(R.string.__res_0x7f112d76, BrandService.LIZIZ);
            Context context4 = this.itemView.getContext();
            if (context4 == null || (string2 = context4.getString(R.string.__res_0x7f112d71)) == null) {
                string2 = "";
            }
            h2(string6, string2, R.id.lp0, R.drawable.__res_0x7f081d8f, new View.OnClickListener() { // from class: X.04nP
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1246004nP.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1246004nP viewOnClickListenerC1246004nP, View view3) {
                    String simpleName;
                    viewOnClickListenerC1246004nP.getClass();
                    EventBus.getDefault().post(new C05C3(false, true, false));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1246004nP.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.ada.MomentLoadMoreHolder$setEmptyViews$2", "com_ss_android_ugc_aweme_closefriends_moment_adapter_MomentLoadMoreHolder$setEmptyViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            View view3 = this.d;
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.lp0)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
        if (C037Y.LIZ() && (c1402550mUc = this.c) != null && c1402550mUc.LIZJ) {
            BrandService brandService3 = BrandService.INSTANCE;
            brandService3.getClass();
            String string7 = brandService3.getString(R.string.__res_0x7f112d3f, BrandService.LIZIZ);
            Context context5 = this.itemView.getContext();
            if (context5 != null && (string = context5.getString(R.string.__res_0x7f112d40)) != null) {
                str = string;
            }
            h2(string7, str, R.id.lp2, R.drawable.__res_0x7f081d91, new View.OnClickListener() { // from class: X.04nQ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, ViewOnClickListenerC1246104nQ.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1246104nQ viewOnClickListenerC1246104nQ, View view4) {
                    String simpleName;
                    viewOnClickListenerC1246104nQ.getClass();
                    EventBus.getDefault().post(new C05C3(false, false, true));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1246104nQ.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.ada.MomentLoadMoreHolder$setEmptyViews$3", "com_ss_android_ugc_aweme_closefriends_moment_adapter_MomentLoadMoreHolder$setEmptyViews$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            View view4 = this.d;
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.lp2)) != null) {
                InterfaceC1402580mUf interfaceC1402580mUfLJJII = MomentService.INSTANCE.LJJII();
                Context context6 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                if (interfaceC1402580mUfLJJII.LIZ(context6)) {
                    i = 8;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(i);
                return;
            }
            return;
        }
        View view5 = this.d;
        if (view5 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.lp2)) == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
    }

    public final void h2(String str, String str2, int i, int i2, View.OnClickListener onClickListener) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.d;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.mxp);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0_8_res_0x7f0ab1a0);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0_1_res_0x7f0ab199);
            if (imageView != null) {
                imageView.setImageResource(i2);
            }
            if (textView != null) {
                textView.setText(str);
            }
            if (textView2 != null) {
                textView2.setText(str2);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, onClickListener);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        }
    }
}
