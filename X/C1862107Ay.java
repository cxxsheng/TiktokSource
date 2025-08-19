package X;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import Y.ADListenerS292S0000000_3;
import Y.AObjectS102S0000000_3;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.ASSET_ANIM_ID_MAP;
import com.bytedance.android.livesdk.skin.SkinHelper;
import com.bytedance.android.livesdk.utils.IDataCenterInject;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.07Ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1862107Ay extends AbstractC18572079b {
    public final View.OnClickListener I;

    /* renamed from: J, reason: collision with root package name */
    public View f1246J;
    public LottieAnimationView K;
    public C1438100nPx L;
    public final float M;
    public final float N;

    /* renamed from: O, reason: collision with root package name */
    public Disposable f1247O;
    public final C07B6 P;

    @Override // X.AbstractC18572079b
    public final C06RT LJII() {
        return C1673506aA.LIZLLL();
    }

    public final void LJIILJJIL() {
        if (VSMediaUIConfigHelper.LIZJ(this.f) && SkinHelper.shouldChangeLandscapeSkin(this.p, 8)) {
            this.K.setImageResource(0);
            SkinHelper.renderLandscapeSkin(this.p, 8, this.f1246J);
        }
    }

    public final void LJIILLIIL() {
        C1438100nPx c1438100nPx = this.L;
        if (c1438100nPx != null && c1438100nPx.LJII()) {
            this.L.LIZLLL();
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.f;
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
            if (roomContextLIZ != null) {
                roomContextLIZ.bn1().LIZ(new AObjectS102S0000000_3(5));
            }
        }
    }

    @Override // X.AbstractC18572079b, X.AbstractC1799506uU, X.C078W
    public final void qd(AbstractC1128204Mr abstractC1128204Mr) {
        super.qd(abstractC1128204Mr);
        if (abstractC1128204Mr instanceof C07BA) {
            LJIILIIL();
        }
    }

    @Override // X.AbstractC18572079b, android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIILL(this, view);
        } else {
            OperateMonitor.onClick(view, C1862107Ay.class.getName());
            LJIILL(this, view);
        }
    }

    public final void LJIIZILJ(Integer num) {
        boolean zBooleanValue = ((Boolean) this.f.get("data_more_dialog_is_show_interact_more", (String) Boolean.FALSE)).booleanValue();
        int i = R.drawable.__res_0x7f086a7d;
        if (!zBooleanValue) {
            this.K.setBackgroundResource(0);
            LottieAnimationView lottieAnimationView = this.K;
            if (LandscapeNewStyleUtils.LIZIZ() || VSMediaUIConfigHelper.LIZJ(this.f)) {
                i = R.drawable.__res_0x7f086a80;
            }
            lottieAnimationView.setImageResource(i);
            LJIILJJIL();
            return;
        }
        if (num.intValue() == 1) {
            long j = ASSET_ANIM_ID_MAP.INSTANCE.getValue().interactIcWaitingId;
            final LottieAnimationView lottieAnimationView2 = this.K;
            final FragmentActivity fragmentActivity = (FragmentActivity) lottieAnimationView2.getContext();
            ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getAssetsManager().Kg0(j, new C1580330r7M() { // from class: X.07BI
                @Override // X.C1580330r7M
                public final String LIZIZ() {
                    return "LandscapeToolbarMoreBehavior.loadLottie";
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void onFailed(Throwable th) {
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void LIZLLL(long j2, final String str) {
                    super.LIZLLL(j2, str);
                    this.LIZJ.f1247O = ((InterfaceC1419010mvA) Single.create(new SingleOnSubscribe() { // from class: X.0rkg
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(SingleEmitter singleEmitter) throws Throwable {
                            String strLIZ;
                            C1603950rjS c1603950rjSLIZ = C1606720rnv.LIZ(str);
                            if (c1603950rjSLIZ != null) {
                                strLIZ = c1603950rjSLIZ.LIZ(C1606010rmm.LIZ);
                            } else {
                                strLIZ = null;
                            }
                            singleEmitter.onSuccess(new JSONObject(FileUtils.readFromFile(new File(strLIZ))));
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(fragmentActivity))).LIZ(new AConsumerS117S0100000_30(lottieAnimationView2, 486));
                }
            }, 2);
            this.K.setBackgroundResource(R.drawable.__res_0x7f086565);
        } else if (num.intValue() == 2) {
            long j2 = ASSET_ANIM_ID_MAP.INSTANCE.getValue().interactIcCallingId;
            final LottieAnimationView lottieAnimationView3 = this.K;
            final FragmentActivity fragmentActivity2 = (FragmentActivity) lottieAnimationView3.getContext();
            ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getAssetsManager().Kg0(j2, new C1580330r7M() { // from class: X.07BI
                @Override // X.C1580330r7M
                public final String LIZIZ() {
                    return "LandscapeToolbarMoreBehavior.loadLottie";
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void onFailed(Throwable th) {
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void LIZLLL(long j22, final String str) {
                    super.LIZLLL(j22, str);
                    this.LIZJ.f1247O = ((InterfaceC1419010mvA) Single.create(new SingleOnSubscribe() { // from class: X.0rkg
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(SingleEmitter singleEmitter) throws Throwable {
                            String strLIZ;
                            C1603950rjS c1603950rjSLIZ = C1606720rnv.LIZ(str);
                            if (c1603950rjSLIZ != null) {
                                strLIZ = c1603950rjSLIZ.LIZ(C1606010rmm.LIZ);
                            } else {
                                strLIZ = null;
                            }
                            singleEmitter.onSuccess(new JSONObject(FileUtils.readFromFile(new File(strLIZ))));
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(fragmentActivity2))).LIZ(new AConsumerS117S0100000_30(lottieAnimationView3, 486));
                }
            }, 2);
            this.K.setBackgroundResource(R.drawable.__res_0x7f086565);
        } else {
            Disposable disposable = this.f1247O;
            if (disposable != null) {
                disposable.dispose();
            }
            this.K.clearAnimation();
            this.K.setBackgroundResource(0);
            LottieAnimationView lottieAnimationView4 = this.K;
            if (LandscapeNewStyleUtils.LIZIZ() || VSMediaUIConfigHelper.LIZJ(this.f)) {
                i = R.drawable.__res_0x7f086a80;
            }
            lottieAnimationView4.setImageResource(i);
        }
        if (LandscapeNewStyleUtils.LIZIZ() || VSMediaUIConfigHelper.LIZJ(this.f)) {
            this.K.setBackgroundResource(0);
        }
        LJIILJJIL();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        super.LJIIIZ(kVData);
        if (kVData != null) {
            String key = kVData.getKey();
            key.getClass();
            switch (key.hashCode()) {
                case 170235087:
                    if (key.equals("data_more_dialog_is_show_interact_more")) {
                        LJIIZILJ((Integer) C0C7H.LJIIJ().LIZIZ);
                        break;
                    }
                    break;
                case 220810209:
                    if (key.equals("cmd_dismiss_apply_popup")) {
                        LJIILLIIL();
                        break;
                    }
                    break;
                case 774252942:
                    if (key.equals("cmd_apply_tips") && !LiveFlavorUtils.isDylite && this.f1246J != null) {
                        String str = C1534205sn.LIZ;
                        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_guide_show", new HashMap(), C274780Aj3.class, Room.class);
                        LJIILLIIL();
                        View viewInflate = LayoutInflater.from(this.K.getContext()).inflate(R.layout.__res_0x7f0d42c6, (ViewGroup) null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a2u), new ACListenerS40S0100000_2(this, 655));
                        C1438100nPx c1438100nPx = new C1438100nPx(this.K.getContext());
                        c1438100nPx.d = viewInflate;
                        c1438100nPx.e = 0;
                        c1438100nPx.n = true;
                        c1438100nPx.f6901m = 5L;
                        c1438100nPx.l = true;
                        c1438100nPx.b = new C1FXX() { // from class: X.07BC
                            @Override // X.C1FXX
                            public final void LIZ() {
                            }

                            @Override // X.C1FXX
                            public final void LIZJ() {
                            }

                            @Override // X.C1FXX
                            public final void LIZIZ() {
                                this.LIZ.LJIILLIIL();
                            }
                        };
                        c1438100nPx.LIZ();
                        this.L = c1438100nPx;
                        TimonTransmit.android_view_View_post(this.f1246J, new Runnable() { // from class: X.07B2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1862107Ay c1862107Ay = this.a;
                                C1438100nPx c1438100nPx2 = c1862107Ay.L;
                                if (c1438100nPx2 != null) {
                                    c1438100nPx2.LJIIIIZZ(c1862107Ay.f1246J, 1, 0, C1621630sBy.LIZJ(c1862107Ay.M), C1621630sBy.LIZJ(this.a.N));
                                }
                            }
                        });
                        this.f.lambda$put$1("cmd_send_show_apply_popup_success", Boolean.TRUE);
                        C04YG c04yg = RoomContext.R9;
                        DataCenter dataCenter = this.f;
                        c04yg.getClass();
                        RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                        if (roomContextLIZ != null) {
                            roomContextLIZ.bn1().LIZ(new AObjectS102S0000000_3(6));
                            break;
                        }
                    }
                    break;
            }
        }
    }

    @Override // X.AbstractC18572079b, X.AbstractC1799506uU, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        super.j0(view, dataCenter);
        C0C7H.LJIIJ().LJIIIZ(this.P);
        LJIILLIIL();
        this.f.removeObserver(this);
    }

    public static void LJIILL(C1862107Ay c1862107Ay, View view) {
        String simpleName;
        c1862107Ay.getClass();
        if (!ILoginGuideService.CC.ins().intercept(new C1803806vB(new C1803906vC(C1861407Ar.LIZJ)))) {
            View.OnClickListener onClickListener = c1862107Ay.I;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            super.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1862107Ay.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.LandscapeToolbarMoreBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_LandscapeToolbarMoreBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC18572079b, X.AbstractC1799506uU, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        int i;
        super.LLLLLLIL(view, dataCenter);
        C1862207Az c1862207Az = new C1862207Az(this.k, false, true);
        c1862207Az.LIZLLL = this.e;
        List<ToolbarButton> stableAreaStateConfigList = this.c;
        Intrinsics.checkNotNullParameter(stableAreaStateConfigList, "stableAreaStateConfigList");
        c1862207Az.LJ = stableAreaStateConfigList;
        Dialog dialogLIZ = c1862207Az.LIZ();
        this.g = dialogLIZ;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogLIZ, new ADListenerS292S0000000_3(0));
        ((IDataCenterInject) this.g).setDataCenter(this.f);
        this.f1246J = view;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rk6);
        this.K = lottieAnimationView;
        if (!LandscapeNewStyleUtils.LIZIZ() && !VSMediaUIConfigHelper.LIZJ(dataCenter)) {
            i = R.drawable.__res_0x7f086a81;
        } else {
            i = R.drawable.__res_0x7f086a80;
        }
        lottieAnimationView.setImageResource(i);
        C0C7H.LJIIJ().LJI(this.P);
        this.f.observe("cmd_apply_tips", this);
        this.f.observe("cmd_dismiss_apply_popup", this);
        this.f.observe("data_more_dialog_is_show_interact_more", this);
        LJIILJJIL();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.07B6] */
    public C1862107Ay(Context context, DataCenter dataCenter, View.OnClickListener onClickListener) {
        super(context, dataCenter);
        this.M = 2.0f;
        this.N = 5.0f;
        this.P = new InterfaceC1698806eF<Integer>() { // from class: X.07B6
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Integer num) {
                Integer num2 = num;
                C1862107Ay c1862107Ay = this.a;
                if (c1862107Ay.K != null) {
                    c1862107Ay.LJIIZILJ(num2);
                }
            }
        };
        this.I = onClickListener;
    }
}
