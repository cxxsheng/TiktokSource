package Y;

import X.AbstractC1444290nZw;
import X.C04AZ;
import X.C0XNL;
import X.C1417590mss;
import X.C1422820n1J;
import X.C1431860nFt;
import X.C1434790nKc;
import X.C1435400nLb;
import X.C1437410nOq;
import X.C1437470nOw;
import X.C1437490nOy;
import X.C1444370na4;
import X.C1444500naH;
import X.C1637570sbg;
import X.C629350Ofa;
import X.C629380Ofd;
import X.C658270Pl8;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1422810n1I;
import X.InterfaceC1430390nDW;
import X.InterfaceC1572905z2;
import android.app.Activity;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.LiveTypeButton;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.avadjust.lens.LiveLensAdapter;
import com.bytedance.android.live.effect.avadjust.lens.LiveLensFragment;
import com.bytedance.android.live.wallet.platform.api.IWalletApi;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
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
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public class ACListenerS19S0400000_30 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS19S0400000_30 aCListenerS19S0400000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS19S0400000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S0400000_30.class.getName());
            LIZ$0(aCListenerS19S0400000_30, view);
        }
    }

    public static final void onClick$1(ACListenerS19S0400000_30 aCListenerS19S0400000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS19S0400000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S0400000_30.class.getName());
            LIZ$1(aCListenerS19S0400000_30, view);
        }
    }

    public static final void onClick$2(ACListenerS19S0400000_30 aCListenerS19S0400000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS19S0400000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S0400000_30.class.getName());
            LIZ$2(aCListenerS19S0400000_30, view);
        }
    }

    public static void LIZ$0(ACListenerS19S0400000_30 aCListenerS19S0400000_30, View view) {
        String simpleName = null;
        if (((C1417590mss) aCListenerS19S0400000_30.l0).LIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((TextView) aCListenerS19S0400000_30.l1, null);
            ((TextView) aCListenerS19S0400000_30.l1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00ffffff"));
            ProgressBar progressBar = (ProgressBar) aCListenerS19S0400000_30.l2;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            if (view != null) {
                final C1417590mss c1417590mss = (C1417590mss) aCListenerS19S0400000_30.l0;
                TextView textView = (TextView) aCListenerS19S0400000_30.l1;
                View view2 = (View) aCListenerS19S0400000_30.l3;
                ProgressBar progressBar2 = (ProgressBar) aCListenerS19S0400000_30.l2;
                Intrinsics.checkNotNullExpressionValue(view.getContext(), "getContext(...)");
                final InterfaceC1422810n1I d = c1417590mss.LIZ;
                final AObjectS77S0400000_30 aObjectS77S0400000_30 = new AObjectS77S0400000_30(textView, aCListenerS19S0400000_30, view2, progressBar2, 0);
                Intrinsics.checkNotNullParameter(d, "d");
                HashMap map = new HashMap();
                map.put("match_type", ProfileManager.VERSION);
                Observable<C941030aUE<C1422820n1J>> observableAckCertAuth = ((IWalletApi) ((InterfaceC1430390nDW) C658270Pl8.LIZ(InterfaceC1430390nDW.class)).getService(IWalletApi.class)).ackCertAuth(map);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                observableAckCertAuth.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Object) new Function1() { // from class: X.0n1H
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v0, types: [X.0msr] */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String str;
                        InterfaceC1422810n1I interfaceC1422810n1I = d;
                        Function0 function0 = aObjectS77S0400000_30;
                        final C1417590mss c1417590mss2 = c1417590mss;
                        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                        if (c1430760nE7 != null) {
                            C1422820n1J c1422820n1J = (C1422820n1J) c1430760nE7.data;
                            if (c1422820n1J != null && c1422820n1J.LIZ) {
                                interfaceC1422810n1I.dismissSelf();
                                function0.invoke();
                                InterfaceC1417570msq interfaceC1417570msqLIZIZ = C21160317kc.LIZIZ(C21163017l3.LIZIZ());
                                Activity activityHost = interfaceC1422810n1I.host();
                                String strMerchantId = interfaceC1422810n1I.merchantId();
                                String strAppId = interfaceC1422810n1I.appId();
                                C1422820n1J c1422820n1J2 = (C1422820n1J) c1430760nE7.data;
                                if (c1422820n1J2 != null) {
                                    str = c1422820n1J2.LIZIZ;
                                } else {
                                    str = null;
                                }
                                interfaceC1417570msqLIZIZ.LJJLIIIJL(activityHost, strMerchantId, strAppId, str, new InterfaceC19854912fY() { // from class: X.0msr
                                    @Override // X.InterfaceC19854912fY
                                    public final void onCancel() throws JSONException {
                                        InterfaceC1414680moB interfaceC1414680moB = c1417590mss2.LIZIZ;
                                        if (interfaceC1414680moB != null) {
                                            ((C1414670moA) interfaceC1414680moB).LIZ.lambda$invoke$0(false);
                                        }
                                    }

                                    @Override // X.InterfaceC19854912fY
                                    public final void onSuccess() throws JSONException {
                                        InterfaceC1414680moB interfaceC1414680moB = c1417590mss2.LIZIZ;
                                        if (interfaceC1414680moB != null) {
                                            ((C1414670moA) interfaceC1414680moB).LIZ.lambda$invoke$0(true);
                                        }
                                    }
                                });
                            } else {
                                C21198317qk.LIZIZ("授权失败", 0);
                                function0.invoke();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, 0), new AConsumerS117S0100000_30((Object) new AObjectS321S0100000_30(aObjectS77S0400000_30, 0), 1));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS19S0400000_30.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.wal.pla.bu.ver.VerifyAuthHandler$initViews$2", "com_bytedance_android_live_wallet_platform_business_verify_VerifyAuthHandler$initViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS19S0400000_30 aCListenerS19S0400000_30, View view) {
        AbstractC1444290nZw value;
        C1444370na4 c1444370na4;
        C1444500naH c1444500naH = (C1444500naH) aCListenerS19S0400000_30.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) ((TextView) ((C1444500naH) aCListenerS19S0400000_30.l0).LIZ(R.id.ca0)).getText());
        sb.append(" 已选中");
        c1444500naH.setContentDescription(StringBuilderCache.release(sb));
        String simpleName = null;
        if (StartPageAbConfig.LIZLLL()) {
            InterfaceC1572905z2 interfaceC1572905z2 = (InterfaceC1572905z2) aCListenerS19S0400000_30.l1;
            if (interfaceC1572905z2 != null && (c1444370na4 = (C1444370na4) interfaceC1572905z2.getAbility(C1444370na4.class)) != null) {
                value = c1444370na4.getValue();
            } else {
                value = null;
            }
            if (!Intrinsics.areEqual(value, ((LiveTypeButton) aCListenerS19S0400000_30.l2).getTitleType())) {
                ((C1444500naH) aCListenerS19S0400000_30.l0).LIZJ(((PreviewWidgetContext) aCListenerS19S0400000_30.l3).gl1().getValue(), (PreviewWidgetContext) aCListenerS19S0400000_30.l3, (LiveTypeButton) aCListenerS19S0400000_30.l2, (InterfaceC1572905z2) aCListenerS19S0400000_30.l1);
            }
        } else {
            LiveMode value2 = ((PreviewWidgetContext) aCListenerS19S0400000_30.l3).gl1().getValue();
            if (value2 != ((LiveTypeButton) aCListenerS19S0400000_30.l2).getLiveMode()) {
                ((C1444500naH) aCListenerS19S0400000_30.l0).LIZJ(value2, (PreviewWidgetContext) aCListenerS19S0400000_30.l3, (LiveTypeButton) aCListenerS19S0400000_30.l2, (InterfaceC1572905z2) aCListenerS19S0400000_30.l1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS19S0400000_30.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.SelectLiveTypeRadicalItem$bindView$1", "com_bytedance_android_live_broadcast_widget_SelectLiveTypeRadicalItem$bindView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS19S0400000_30 aCListenerS19S0400000_30, View view) {
        boolean z;
        String name;
        String strLJFF;
        List<String> tags;
        Sticker sticker;
        List<String> tags2;
        List<String> tags3;
        boolean z2;
        String str;
        String simpleName = null;
        String str2 = "open";
        String str3 = "";
        try {
            if (((C1437410nOq) aCListenerS19S0400000_30.l0).LIZ == 0) {
                if (((C1437470nOw) aCListenerS19S0400000_30.l1).LIZIZ == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z3 = !z2;
                C629380Ofd.LIZ = z3;
                RxBus.LIZJ().LIZ(new C629350Ofa(z3));
                LiveLensFragment liveLensFragment = (LiveLensFragment) aCListenerS19S0400000_30.l2;
                HashMap<String, String> map = new HashMap<>();
                if (!z3) {
                    str2 = "close";
                }
                map.put("stability_status", str2);
                if (z3) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                map.put("stability_gear", str);
                liveLensFragment.uV("livesdk_sound_image_set_tab_camera_lens_stability_select_click", "", map);
            } else {
                Sticker sticker2 = ((LiveLensFragment) aCListenerS19S0400000_30.l2).f;
                if (sticker2 != null) {
                    if (((C1437470nOw) aCListenerS19S0400000_30.l1).LIZIZ > 0.0f && (tags = sticker2.getTags()) != null && !tags.isEmpty()) {
                        List<String> list = LiveEffectContext.LJII;
                        List<Sticker> currentSticker = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ);
                        if (!currentSticker.isEmpty() && (sticker = currentSticker.get(0)) != null && (tags2 = sticker.getTags()) != null && (tags3 = sticker2.getTags()) != null) {
                            Iterator<T> it = tags3.iterator();
                            while (it.hasNext()) {
                                if (tags2.contains(it.next())) {
                                    ToastUtil.centerToast("请关闭当前特效后再尝试");
                                    break;
                                }
                            }
                        }
                    }
                    C1437490nOy.LJFF.put(Long.valueOf(sticker2.getId()), Float.valueOf(((C1437470nOw) aCListenerS19S0400000_30.l1).LIZIZ));
                    if (((C1437470nOw) aCListenerS19S0400000_30.l1).LIZIZ == 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        List<String> list2 = LiveEffectContext.LJII;
                        C1435400nLb.LIZ(((LiveLensFragment) aCListenerS19S0400000_30.l2).c).LIZ().addCurrentSticker("live_camera_move", sticker2, "LiveLensFragmentrefreshTabLayout");
                        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(((LiveLensFragment) aCListenerS19S0400000_30.l2).c).LIZ();
                        C1434790nKc smallItemConfig = sticker2.getSmallItemConfig();
                        if (smallItemConfig == null || (strLJFF = smallItemConfig.LJFF()) == null) {
                            strLJFF = "";
                        }
                        iLiveEffectComposerManagerLIZ.LLLZIL("live_camera_move", sticker2, strLJFF, ((C1437470nOw) aCListenerS19S0400000_30.l1).LIZIZ, ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
                    } else {
                        List<String> list3 = LiveEffectContext.LJII;
                        C1435400nLb.LIZ(((LiveLensFragment) aCListenerS19S0400000_30.l2).c).LIZ().removeCurrentSticker("live_camera_move", sticker2, "LiveLensFragmentrefreshTabLayout");
                    }
                    LiveLensFragment liveLensFragment2 = (LiveLensFragment) aCListenerS19S0400000_30.l2;
                    Sticker sticker3 = liveLensFragment2.f;
                    if (sticker3 != null && (name = sticker3.getName()) != null) {
                        str3 = name;
                    }
                    HashMap<String, String> map2 = new HashMap<>();
                    C1437470nOw c1437470nOw = (C1437470nOw) aCListenerS19S0400000_30.l1;
                    if (c1437470nOw.LIZIZ <= 0.0f) {
                        str2 = "close";
                    }
                    map2.put("follow_status", str2);
                    map2.put("follow_gear", c1437470nOw.LIZ);
                    map2.put("follow_value", String.valueOf(c1437470nOw.LIZIZ));
                    liveLensFragment2.uV("livesdk_sound_image_set_tab_camera_lens_follow_select_click", str3, map2);
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS19S0400000_30.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                    return;
                }
                return;
            }
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ava3.lens.LiveLensFragment$refreshTabLayout$1$1$1$1", "com_bytedance_android_live_effect_avadjust_lens_LiveLensFragment$refreshTabLayout$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        ((C1437410nOq) aCListenerS19S0400000_30.l0).LJFF = ((C1437470nOw) aCListenerS19S0400000_30.l1).LIZIZ;
        LiveLensFragment liveLensFragment3 = (LiveLensFragment) aCListenerS19S0400000_30.l2;
        C04AZ c04az = (C04AZ) aCListenerS19S0400000_30.l3;
        Iterator it2 = ((ArrayList) liveLensFragment3.k).iterator();
        while (it2.hasNext()) {
            ((C04AZ) it2.next()).D1(false);
        }
        c04az.D1(true);
        LiveLensAdapter liveLensAdapter = (LiveLensAdapter) ((LiveLensFragment) aCListenerS19S0400000_30.l2).j.getValue();
        int i = liveLensAdapter.d;
        if (i >= 0 && i < ((ArrayList) liveLensAdapter.c).size()) {
            liveLensAdapter.notifyItemChanged(liveLensAdapter.d);
        }
    }

    public ACListenerS19S0400000_30(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj4;
        this.l2 = obj;
        this.l3 = obj2;
    }
}
