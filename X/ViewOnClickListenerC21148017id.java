package X;

import Y.ACListenerS4S1101000_43;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17id, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class ViewOnClickListenerC21148017id extends AbstractC21160417kd implements View.OnClickListener {
    public TextView i;
    public TextView j;
    public TextView k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Long f4435m;
    public ImageView n;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40ad;
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC21148017id(C21157217k7 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4435m = 0L;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Lg(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC21148017id.class.getName());
            Lg(this, view);
        }
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.i = (TextView) findViewById(R.id.v02);
        this.j = (TextView) findViewById(R.id.f43);
        this.k = (TextView) findViewById(R.id.da5);
        this.n = (ImageView) findViewById(R.id.vkj);
    }

    @Override // X.AbstractC21160417kd
    public final void Jg(InterfaceC21156717k2 dealSet) {
        Long lValueOf;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        Intrinsics.checkNotNullParameter(dealSet, "dealSet");
        Boolean boolValueOf = Boolean.valueOf(dealSet.LJIIL());
        if (boolValueOf != null && boolValueOf.booleanValue()) {
            IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
            if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
                lValueOf = Long.valueOf(interfaceC21148917imRechargeCenter.getAvailableDiamonds());
            } else {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            int exchangeDiamond = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo().getExchangeDiamond();
            UIUtils.setViewVisibility(this.k, 0);
            C21155417jp.LJII("livesdk_exchange_diamond_show", this.h, strValueOf, exchangeDiamond);
            if (C21161517ko.LIZIZ() && !C1641000shD.LIZJ()) {
                TextView textView = this.k;
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119a6c, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
                }
                TextView textView2 = this.k;
                if (textView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS4S1101000_43(this, strValueOf, exchangeDiamond, 0));
                    return;
                }
                return;
            }
            TextView textView3 = this.k;
            if (textView3 != null) {
                textView3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119a6b, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
            }
            TextView textView4 = this.k;
            if (textView4 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS4S1101000_43(this, strValueOf, exchangeDiamond, 1));
            return;
        }
        UIUtils.setViewVisibility(this.k, 8);
    }

    @Override // X.AbstractC21160417kd
    public final void Kg(long j) {
        Long lValueOf = Long.valueOf(j);
        long jLongValue = 0;
        if (this.d > 0) {
            TextView textView = this.j;
            if (textView != null) {
                Object[] objArr = new Object[4];
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                }
                objArr[0] = Long.valueOf(jLongValue);
                LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
                objArr[1] = liveCoinConfigUtils.getCurrency();
                objArr[2] = Long.valueOf(this.d);
                objArr[3] = liveCoinConfigUtils.getCurrency();
                textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acd3, objArr));
            }
        } else {
            TextView textView2 = this.j;
            if (textView2 != null) {
                Object[] objArr2 = new Object[2];
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                }
                objArr2[0] = Long.valueOf(jLongValue);
                objArr2[1] = LiveCoinConfigUtils.INSTANCE.getCurrency();
                textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acd2, objArr2));
            }
        }
        if (!Intrinsics.areEqual(this.f4435m, lValueOf)) {
            C1148780ftJ.LIZLLL("livesdk_rd_balance_cache_not_accurate", MapsKt__MapsKt.mapOf(TuplesKt.to("balance_cache", String.valueOf(this.f4435m)), TuplesKt.to("real_balance", String.valueOf(lValueOf)), TuplesKt.to("lack_money", String.valueOf(Long.valueOf(this.d)))), IRoom.class, C274780Aj3.class);
        }
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        String strLIZ;
        TextView textView;
        boolean z = this.a.n.LJ;
        String currencyDesc = LiveCoinConfigUtils.INSTANCE.getCurrencyDesc();
        if (z) {
            strLIZ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a434, currencyDesc);
            Intrinsics.checkNotNull(strLIZ);
        } else {
            strLIZ = C633220Olp.LIZ();
        }
        this.l = strLIZ;
        C21148117ie.LIZ(this.a.f.LJJIJIIJI.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 289), 554)), this.e);
        this.f4435m = Long.valueOf(((IRechargeService) C1486800ogV.LIZ(IRechargeService.class)).rechargeCenter().getAvailableDiamonds());
        super.onLoad(objArr);
        String str = this.l;
        if (str != null && (textView = this.i) != null) {
            textView.setText(str);
        }
        if (((C21147017iT) C21146617iP.LJJIIZI.getValue(null, C21146617iP.LIZ[29])).LIZ()) {
            ImageView imageView = this.n;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.n;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS80S0100000_43(this, 115));
            }
        }
    }

    public static void Lg(ViewOnClickListenerC21148017id viewOnClickListenerC21148017id, View view) {
        String simpleName;
        viewOnClickListenerC21148017id.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC21148017id.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.w.RechargeTopWidget", "com_bytedance_android_live_recharge_widget_RechargeTopWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
