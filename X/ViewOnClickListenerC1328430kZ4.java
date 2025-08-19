package X;

import Y.ATListenerS450S0200000_28;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.tabs.effect.EffectDesignerProfileReworkManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kZ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewOnClickListenerC1328430kZ4 extends AbstractC1331410kds<NewFaceSticker> implements View.OnClickListener {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f3192t = 0;
    public final JSONObject f;
    public final String g;
    public final TextView h;
    public final TextView i;
    public final SmartImageView j;
    public final RemoteRoundImageView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f3193m;
    public final ViewGroup n;
    public final ViewGroup o;
    public final Context p;
    public final boolean q;
    public final int r;
    public long s;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1331410kds, X.InterfaceC1332560kfj
    public final boolean k() {
        Lazy lazy = EffectDesignerProfileReworkManager.LIZ;
        NewFaceSticker newFaceSticker = (NewFaceSticker) this.a;
        if (newFaceSticker != null && newFaceSticker.hasDynamicCover() && this.j != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        UrlModel dynamicCover = ((NewFaceSticker) this.a).getDynamicCover();
        if (dynamicCover != null) {
            int i = C1893800zGx.LIZ;
            SmartImageView coverView = this.j;
            Intrinsics.checkNotNull(coverView);
            Intrinsics.checkNotNullParameter(coverView, "coverView");
            if (C1893800zGx.LIZIZ && C1893800zGx.LIZ(dynamicCover)) {
                C1893800zGx.LIZLLL(coverView, dynamicCover, null, false, "EffectListItemViewHolder", "", null, true, null);
                return;
            } else {
                j2();
                return;
            }
        }
        j2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j2() {
        RemoteRoundImageView remoteRoundImageView = this.k;
        if (remoteRoundImageView != null) {
            remoteRoundImageView.setVisibility(0);
        }
        SmartImageView smartImageView = this.j;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        UrlModel iconUrl = ((NewFaceSticker) this.a).getIconUrl();
        if (iconUrl != null) {
            FrescoHelper.LJIIJJI(iconUrl, this.k);
            return;
        }
        RemoteRoundImageView remoteRoundImageView2 = this.k;
        if (remoteRoundImageView2 == null) {
            return;
        }
        remoteRoundImageView2.setActualImageResource(R.drawable.__res_0x7f081e27);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            k2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1328430kZ4.class.getName());
            k2(this, view);
        }
    }

    public static void k2(ViewOnClickListenerC1328430kZ4 viewOnClickListenerC1328430kZ4, View v) {
        viewOnClickListenerC1328430kZ4.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.p2y) {
            viewOnClickListenerC1328430kZ4.l2(v, "name");
        } else if (id == R.id.p2x) {
            viewOnClickListenerC1328430kZ4.l2(v, "head");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1328430kZ4.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tab3.ef.EffectListItemViewHolder", "com_ss_android_ugc_aweme_tabs_effect_EffectListItemViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l2(View view, String str) {
        String str2;
        String str3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str4 = "personal_homepage";
        if (this.q) {
            str2 = "personal_homepage";
        } else {
            str2 = "others_homepage";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        T t2 = this.a;
        Intrinsics.checkNotNull(t2);
        eventMapBuilderNewBuilder.appendParam("prop_id", ((NewFaceSticker) t2).getEffectId());
        eventMapBuilderNewBuilder.appendParam("scene_id", "1001");
        T t3 = this.a;
        Intrinsics.checkNotNull(t3);
        eventMapBuilderNewBuilder.appendParam("from_user_id", ((NewFaceSticker) t3).getOwnerId());
        T t4 = this.a;
        Intrinsics.checkNotNull(t4);
        eventMapBuilderNewBuilder.appendParam("log_pb", ((NewFaceSticker) t4).getLogPb());
        eventMapBuilderNewBuilder.appendParam("is_prop_creator", this.q ? 1 : 0);
        if (this.q) {
            str3 = "personal_homepage";
        } else {
            str3 = "others_homepage";
        }
        eventMapBuilderNewBuilder.appendParam("prop_from_origin_source", str3);
        ProfileMobEvent.LIZJ(ProfileMobEvent.Name.enter_prop_detail, eventMapBuilderNewBuilder.builder(), this.f);
        ArrayList arrayList = new ArrayList();
        T t5 = this.a;
        Intrinsics.checkNotNull(t5);
        String effectId = ((NewFaceSticker) t5).getEffectId();
        Intrinsics.checkNotNull(effectId);
        arrayList.add(effectId);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "aweme://stickers/detail");
        smartRouteBuildRoute.withParam("extra_sticker_from", "reuse");
        smartRouteBuildRoute.withParam("extra_stickers", arrayList);
        smartRouteBuildRoute.withParam("is_prop_creator", this.r);
        if (!this.q) {
            str4 = "others_homepage";
        }
        smartRouteBuildRoute.withParam("enter_from", str4);
        smartRouteBuildRoute.withParam("tab_name", this.g);
        smartRouteBuildRoute.withParam("shoot_previous_page", "prop_creator_homepage");
        smartRouteBuildRoute.withParam("enter_timestamp", System.currentTimeMillis());
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1328430kZ4(View itemView, boolean z, JSONObject jSONObject, int i, String str) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = jSONObject;
        this.g = str;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.p = context;
        this.q = z;
        this.r = i;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mxj);
        this.j = smartImageView;
        this.k = (RemoteRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mxk);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3io_res_0x7f0abfb5);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._18l_res_0x7f0ab730);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bqb);
        LongPressLayout longPressLayout = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p2x);
        LongPressLayout longPressLayout2 = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p2y);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3gk_res_0x7f0abf60);
        this.f3193m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2e8_res_0x7f0ab8d9);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bqb);
        this.n = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y3h);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fx8);
        Lazy lazy = EffectDesignerProfileReworkManager.LIZ;
        if (longPressLayout != null) {
            longPressLayout.setTimeInterval(LivePhotoEditExperiments.DEFAULT);
            longPressLayout.setListener(new InterfaceC1312030k8c() { // from class: X.0eOb
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1312030k8c
                public final void LIZ(float f, float f2) {
                    String str2;
                    if (this.LIZ.q) {
                        Lazy lazy2 = EffectDesignerProfileReworkManager.LIZ;
                        Intrinsics.checkNotNullExpressionValue(C10W6.LIZJ(), "getCurUser(...)");
                        ViewOnClickListenerC1328430kZ4 viewOnClickListenerC1328430kZ4 = this.LIZ;
                        NewFaceSticker newFaceSticker = (NewFaceSticker) viewOnClickListenerC1328430kZ4.a;
                        if (newFaceSticker != null) {
                            User userLIZJ = C10W6.LIZJ();
                            Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
                            if (userLIZJ.getVerificationType() == 5 && !newFaceSticker.hasDynamicCover()) {
                                return;
                            }
                            LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
                            if (viewOnClickListenerC1328430kZ4.q) {
                                str2 = "personal_homepage";
                            } else {
                                str2 = "others_homepage";
                            }
                            builder.LJII(str2);
                            builder.LJIIIIZZ("prop_list");
                            builder.LIZLLL(R.style.__res_0x7f120784);
                            LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
                            Context context2 = viewOnClickListenerC1328430kZ4.p;
                            LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
                            LongPressPanelParams longPressPanelParamsLIZ = LongPressPanelParams.Companion.LIZ(longPressDialogConfig, LongPressPanelOccasion.EXTRA_TEMPLATE_EFFECTIVE_TAB);
                            longPressPanelParamsLIZ.o = new C1090990eO6(newFaceSticker, null);
                            LongPressPanelLauncher.launch(context2, longPressPanelParamsLIZ, (InterfaceC2238708j8<C21629419e5>) null);
                        }
                    }
                }
            });
            longPressLayout.setTapListener(new ATListenerS450S0200000_28(this, longPressLayout, 0));
        }
        if (longPressLayout2 != null) {
            longPressLayout2.setTimeInterval(LivePhotoEditExperiments.DEFAULT);
            longPressLayout2.setListener(new InterfaceC1312030k8c() { // from class: X.0eOb
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1312030k8c
                public final void LIZ(float f, float f2) {
                    String str2;
                    if (this.LIZ.q) {
                        Lazy lazy2 = EffectDesignerProfileReworkManager.LIZ;
                        Intrinsics.checkNotNullExpressionValue(C10W6.LIZJ(), "getCurUser(...)");
                        ViewOnClickListenerC1328430kZ4 viewOnClickListenerC1328430kZ4 = this.LIZ;
                        NewFaceSticker newFaceSticker = (NewFaceSticker) viewOnClickListenerC1328430kZ4.a;
                        if (newFaceSticker != null) {
                            User userLIZJ = C10W6.LIZJ();
                            Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
                            if (userLIZJ.getVerificationType() == 5 && !newFaceSticker.hasDynamicCover()) {
                                return;
                            }
                            LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
                            if (viewOnClickListenerC1328430kZ4.q) {
                                str2 = "personal_homepage";
                            } else {
                                str2 = "others_homepage";
                            }
                            builder.LJII(str2);
                            builder.LJIIIIZZ("prop_list");
                            builder.LIZLLL(R.style.__res_0x7f120784);
                            LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
                            Context context2 = viewOnClickListenerC1328430kZ4.p;
                            LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
                            LongPressPanelParams longPressPanelParamsLIZ = LongPressPanelParams.Companion.LIZ(longPressDialogConfig, LongPressPanelOccasion.EXTRA_TEMPLATE_EFFECTIVE_TAB);
                            longPressPanelParamsLIZ.o = new C1090990eO6(newFaceSticker, null);
                            LongPressPanelLauncher.launch(context2, longPressPanelParamsLIZ, (InterfaceC2238708j8<C21629419e5>) null);
                        }
                    }
                }
            });
            longPressLayout2.setTapListener(new ATListenerS450S0200000_28(this, longPressLayout2, 0));
        }
        this.b = smartImageView;
    }
}
