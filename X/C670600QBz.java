package X;

import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.VoiceLiveThemeMiddlewareApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.theme.ThemeRedDotUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.GetLatestBGResponse;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670600QBz implements C078W, C0C47 {
    public final Context a;
    public final LifecycleOwner b;
    public C0QC0 c;
    public FrameLayout d;
    public View e;
    public final CompositeDisposable f;
    public IVoiceLiveTheme g;
    public boolean h;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C0C47
    public final void Ld(IVoiceLiveTheme previousTheme, IVoiceLiveTheme currentTheme) {
        Intrinsics.checkNotNullParameter(previousTheme, "previousTheme");
        Intrinsics.checkNotNullParameter(currentTheme, "currentTheme");
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C670600QBz.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    public C670600QBz(Context context, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = context;
        this.b = lifecycleOwner;
        this.f = new CompositeDisposable();
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        C0QC0 c0qc0CreateVoiceLiveThemeDialog = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).createVoiceLiveThemeDialog(this.a, false, null, 3);
        this.c = c0qc0CreateVoiceLiveThemeDialog;
        if (c0qc0CreateVoiceLiveThemeDialog != null) {
            c0qc0CreateVoiceLiveThemeDialog.registerPanelListener(this);
        }
        if (view instanceof ViewGroup) {
            this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        }
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
        Observable<C941030aUE<GetLatestBGResponse>> latestOfficeBg = ((VoiceLiveThemeMiddlewareApi) LiveClient.get().getService(VoiceLiveThemeMiddlewareApi.class)).getLatestOfficeBg(3);
        if (latestOfficeBg != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = latestOfficeBg.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 306), 132), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(66), 132))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.f);
            }
        }
        C0Q7B themeManager = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getThemeManager(true);
        if (themeManager != null) {
            themeManager.LIZ(3, this.b, new AObjectS153S0100000_15(this, 52));
        }
    }

    public static void LIZ(C670600QBz c670600QBz, View view) {
        boolean z;
        String simpleName;
        String str;
        c670600QBz.getClass();
        ALogger.i("[VideoTalk]ToolbarVideoThemeBehavior", "onClick");
        C0QC0 c0qc0 = c670600QBz.c;
        if (c0qc0 != null && !c0qc0.isShowing()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C0QC0 c0qc02 = c670600QBz.c;
            if (c0qc02 != null) {
                c0qc02.updateBgType(3);
            }
            C0QC0 c0qc03 = c670600QBz.c;
            if (c0qc03 != null) {
                c0qc03.show();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr.toString();
            linkedHashMap.put("anchor_id", currentUserIdStr);
            linkedHashMap.put("event_page", "live_take_detail");
            linkedHashMap.put("function_type", TalkRoomLogUtils.LJFF());
            linkedHashMap.put("live_type", "video_live");
            linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
            if (c670600QBz.h) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("if_dot", str);
            String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
            if (functionType2 == null) {
                functionType2 = "";
            }
            linkedHashMap.put("function_type2", functionType2);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_entrance_click", linkedHashMap, IRoom.class);
        }
        IVoiceLiveTheme iVoiceLiveTheme = c670600QBz.g;
        if (iVoiceLiveTheme != null) {
            ThemeRedDotUtilKt.increaseThemeRedDotCount("play", 3, iVoiceLiveTheme.getImageUri(), 2.0d);
        }
        c670600QBz.h = false;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c670600QBz.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.to.ToolbarVideoThemeBehavior", "com_bytedance_android_live_liveinteract_voicechat_toolbar_ToolbarVideoThemeBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
