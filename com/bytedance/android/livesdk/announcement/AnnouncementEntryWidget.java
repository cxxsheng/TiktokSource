package com.bytedance.android.livesdk.announcement;

import X.C1460660o0L;
import X.C1487900oiH;
import X.C1488080oiZ;
import X.C1488160oih;
import X.C1488240oip;
import X.InterfaceC1488050oiW;
import X.InterfaceC1488180oij;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announce.AnnouncementTimeHelper;
import com.bytedance.android.livesdk.announcement.AnnouncementViewModel;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnnouncementEntryWidget extends LiveRecyclableWidget {
    public final boolean a;
    public final String b;
    public InterfaceC1488180oij c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6225m;
    public final Lazy n;
    public final Lazy o;
    public AnnouncementViewModel p;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4379;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.c = null;
    }

    public final TextView Ig() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView Jg() {
        return (TextView) this.k.getValue();
    }

    public final TextView Kg() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final C1488160oih Lg() {
        return (C1488160oih) this.g.getValue();
    }

    public final void th() {
        NextLiveData<AnnouncementInfo> nextLiveData;
        AnnouncementInfo value;
        AnnouncementViewModel announcementViewModel = this.p;
        if (announcementViewModel != null && (nextLiveData = announcementViewModel.f6226m) != null && (value = nextLiveData.getValue()) != null && value.auditStatus == 1) {
            ALogger.d("announcement", "openSettingDialog: auditing,skip open");
            ToastUtil.centerToast("公告审核中，请勿重复提交");
            return;
        }
        boolean needShowFanGroupEntry = ((IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class)).getNeedShowFanGroupEntry();
        InterfaceC1488180oij interfaceC1488180oij = this.c;
        if (interfaceC1488180oij != null) {
            interfaceC1488180oij.close();
        }
        C1488240oip c1488240oip = AnnouncementSettingDialog2.Companion;
        Context context = this.context;
        boolean z = this.a;
        String str = this.b;
        String str2 = this.d;
        boolean z2 = this.e;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_page", "setting_panel"), TuplesKt.to("event_page", "live_take_page"));
        InterfaceC1488050oiW interfaceC1488050oiW = new InterfaceC1488050oiW() { // from class: X.0oii
            @Override // X.InterfaceC1488050oiW
            public final void LIZ(boolean z3, AnnouncementInfo announcementInfo, C182W c182w) {
            }

            @Override // X.InterfaceC1488050oiW
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1488050oiW
            public final void onDismiss() {
                AnnouncementViewModel announcementViewModel2 = this.LIZ.p;
                if (announcementViewModel2 != null) {
                    AnnouncementViewModel.al1(announcementViewModel2);
                }
            }
        };
        c1488240oip.getClass();
        C1488240oip.LIZJ(context, z, str, "livepage", str2, false, needShowFanGroupEntry, false, z2, mapMutableMapOf, interfaceC1488050oiW);
        C1487900oiH.LJIILIIL("livepage");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load announce entry widget : request page -> ");
        sb.append(this.b);
        sb.append("; live type -> ");
        sb.append(this.d);
        sb.append("; light theme : ");
        sb.append(this.a);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        UtilityKotlinExtentionsKt.LJIL(containerView);
        AnnouncementViewModel announcementViewModelLIZ = C1460660o0L.LIZ(this.context);
        if (announcementViewModelLIZ != null) {
            if (this.f) {
                uh(announcementViewModelLIZ.f6226m.getValue());
            }
            AnnouncementViewModel.al1(announcementViewModelLIZ);
            Object obj = this.context;
            if (obj instanceof LifecycleOwner) {
                NextLiveData<AnnouncementInfo> nextLiveData = announcementViewModelLIZ.f6226m;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                nextLiveData.observe((LifecycleOwner) obj, new AObjectS167S0100000_30(this, 69));
                if (!this.f) {
                    NextLiveData<C1488080oiZ> nextLiveData2 = announcementViewModelLIZ.n;
                    Object obj2 = this.context;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    nextLiveData2.observe((LifecycleOwner) obj2, new AObjectS167S0100000_30(this, 70));
                }
            }
        } else {
            announcementViewModelLIZ = null;
        }
        this.p = announcementViewModelLIZ;
        ((TextView) this.l.getValue()).setTextColor(Lg().LIZ);
        Ig().setTextColor(Lg().LIZIZ);
        ((TextView) this.o.getValue()).setTextColor(Lg().LIZ);
        Drawable drawable = Lg().LJI;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        Kg().setCompoundDrawables(null, null, drawable, null);
        Kg().setTextColor(Lg().LIZIZ);
        UtilityKotlinExtentionsKt.LJIL(Kg());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Kg(), new ACListenerS40S0100000_2(this, 523));
        this.containerView.setFocusable(true);
        this.containerView.setClickable(true);
    }

    public final void uh(AnnouncementInfo announcementInfo) {
        if (!isAlive()) {
            ALogger.d("announcement", "entry widget isAlive -> false !");
            return;
        }
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        UtilityKotlinExtentionsKt.LJIL(containerView);
        if (announcementInfo != null && !Intrinsics.areEqual(announcementInfo.available, Boolean.FALSE)) {
            if (!announcementInfo.isValid()) {
                Object value = this.h.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                UtilityKotlinExtentionsKt.LJIJI((View) value);
                UtilityKotlinExtentionsKt.LJIL(Kg());
                Kg().setText("未设置");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Kg(), new ACListenerS40S0100000_2(this, 528));
                return;
            }
            if (announcementInfo.bannedStatus == 1) {
                final long j = announcementInfo.banFinishTime;
                final int i = announcementInfo.banType;
                Object value2 = this.h.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                UtilityKotlinExtentionsKt.LJIJI((View) value2);
                UtilityKotlinExtentionsKt.LJIL(Kg());
                TextView textViewJg = Jg();
                Intrinsics.checkNotNullExpressionValue(textViewJg, "<get-mTvAnnounceStatus>(...)");
                UtilityKotlinExtentionsKt.LJIJI(textViewJg);
                Kg().setText("已封禁");
                Kg().setClickable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.containerView, new View.OnClickListener() { // from class: X.04ra
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1271904ra.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1271904ra viewOnClickListenerC1271904ra, View view) {
                        String simpleName;
                        if (i == 0) {
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f118fb1, AnnouncementTimeHelper.LIZ.formatBanTime(j * 1000)));
                        } else {
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f118fb0, AnnouncementTimeHelper.LIZ.formatBanTime(j * 1000)));
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1271904ra.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.AnnouncementEntryWidget$renderForbiddenAnnounce$1", "com_bytedance_android_livesdk_announcement_AnnouncementEntryWidget$renderForbiddenAnnounce$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                return;
            }
            UtilityKotlinExtentionsKt.LJIL(Kg());
            Kg().setClickable(true);
            Kg().setText("修改");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(announcementInfo.scheduledTimeText);
            sb.append(" | ");
            sb.append(announcementInfo.content);
            String strRelease = StringBuilderCache.release(sb);
            Object value3 = this.h.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            UtilityKotlinExtentionsKt.LJIL((View) value3);
            Ig().setText(strRelease);
            int i2 = announcementInfo.auditStatus;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        TextView textViewJg2 = Jg();
                        Intrinsics.checkNotNullExpressionValue(textViewJg2, "<get-mTvAnnounceStatus>(...)");
                        UtilityKotlinExtentionsKt.LJIJI(textViewJg2);
                        return;
                    } else {
                        Kg().setText("去填写");
                        Ig().setText("上次提交内容已过期，请重新填写");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("AnnouncementEntryWidget: announcement set out-dated,switch:");
                        sb2.append(announcementInfo.switchStatus);
                        ALogger.w("announcement", StringBuilderCache.release(sb2));
                        return;
                    }
                }
                TextView textViewJg3 = Jg();
                Intrinsics.checkNotNullExpressionValue(textViewJg3, "<get-mTvAnnounceStatus>(...)");
                UtilityKotlinExtentionsKt.LJIL(textViewJg3);
                Jg().setText("未通过");
                Kg().setText("去填写");
                Ig().setText("上次提交内容未通过审核，请重新填写");
                Jg().setBackground(Lg().LJFF);
                Jg().setTextColor(Lg().LJ);
                return;
            }
            TextView textViewJg4 = Jg();
            Intrinsics.checkNotNullExpressionValue(textViewJg4, "<get-mTvAnnounceStatus>(...)");
            UtilityKotlinExtentionsKt.LJIL(textViewJg4);
            Jg().setText("审核中");
            Jg().setBackground(Lg().LIZLLL);
            Jg().setTextColor(Lg().LIZJ);
            return;
        }
        ViewGroup containerView2 = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView2, "containerView");
        UtilityKotlinExtentionsKt.LJIJI(containerView2);
    }

    public AnnouncementEntryWidget(boolean z, String requestPage, InterfaceC1488180oij interfaceC1488180oij, String liveType, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        this.a = z;
        this.b = requestPage;
        this.c = interfaceC1488180oij;
        this.d = liveType;
        this.e = z2;
        this.f = z3;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 645));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 639));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 644));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 640));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 641));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 642));
        this.f6225m = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 56));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 638));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 643));
    }
}
