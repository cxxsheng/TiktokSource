package X;

import Y.AConsumerS102S0100000_15;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.VoiceLiveThemeApi;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.theme.ThemeRedDotUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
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
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670590QBy implements C078W {
    public final C0Q7N a;
    public final C0Q7M b;
    public boolean c;
    public DataCenter d;
    public FrameLayout e;
    public View f;
    public final CompositeDisposable g = new CompositeDisposable();
    public IVoiceLiveTheme h;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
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

    public final int LIZIZ() {
        C0Q7M c0q7m = this.b;
        if (c0q7m != null) {
            return ((C0Q7K) c0q7m).LIZ.Lg();
        }
        return 5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C670590QBy.class.getName());
            LIZ(this, view);
        }
    }

    public C670590QBy(C0Q7N c0q7n, C0Q7K c0q7k) {
        this.a = c0q7n;
        this.b = c0q7k;
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.g.clear();
    }

    public static void LIZJ(C670590QBy c670590QBy, Map logMap) {
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        c670590QBy.getClass();
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (currentScene != 0) {
            if (currentScene != 12) {
                if (currentScene != 4) {
                    if (currentScene != 5) {
                        switch (currentScene) {
                            case 8:
                                logMap.put("live_type", "video_live");
                                break;
                            case 9:
                                logMap.put("live_type", "voice_live");
                                break;
                            case 10:
                                logMap.put("live_type", "voice_live");
                                break;
                        }
                        return;
                    }
                } else {
                    logMap.put("live_type", "video_live");
                    return;
                }
            } else {
                logMap.put("live_type", "video_live");
                return;
            }
        }
        logMap.put("live_type", "voice_live");
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.d = dataCenter;
        if (view instanceof ViewGroup) {
            this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        }
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
        Observable<C941030aUE<GetLatestBGResponse>> latestOfficeBg = ((VoiceLiveThemeApi) LiveClient.get().getService(VoiceLiveThemeApi.class)).getLatestOfficeBg(LIZIZ());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(latestOfficeBg.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 388), 168), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(84), 168)), this.g);
    }

    public static void LIZ(C670590QBy c670590QBy, View view) {
        Integer numValueOf;
        String str;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        c670590QBy.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("event_page", "live_take_detail");
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
        String simpleName = null;
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            numValueOf = Integer.valueOf(c312290C5wLJJIII.LIZ);
        } else {
            numValueOf = null;
        }
        DataCenter dataCenter = c670590QBy.d;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        IRoom iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        if (iRoom != null) {
            linkedHashMap.put("room_id", iRoom.getIdStr());
            if (numValueOf != null) {
                if (numValueOf.intValue() == 5) {
                    if (iRoom.getLinkInitResult() == null) {
                        linkedHashMap.put("function_type", "live");
                    } else {
                        linkedHashMap.put("function_type", "radio");
                        if (LinkMicPlayMode.isEqualOnVoice(iRoom)) {
                            linkedHashMap.put("function_type", "party");
                        }
                    }
                } else if (numValueOf.intValue() == 9) {
                    linkedHashMap.put("function_type", "ktv");
                } else if (numValueOf.intValue() == 0) {
                    linkedHashMap.put("function_type", "live");
                }
            }
        }
        if (c670590QBy.c) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("if_dot", str);
        LIZJ(c670590QBy, linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_entrance_click", linkedHashMap, IRoom.class);
        C0Q7N c0q7n = c670590QBy.a;
        if (c0q7n != null) {
            C0Q7A c0q7a = (C0Q7A) c0q7n;
            if (c0q7a.x == null) {
                C0QC0 c0qc0CreateVoiceLiveThemeDialog = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).createVoiceLiveThemeDialog(c0q7a.context, false, c0q7a.h, c0q7a.Lg());
                c0q7a.x = c0qc0CreateVoiceLiveThemeDialog;
                c0qc0CreateVoiceLiveThemeDialog.registerPanelListener(c0q7a);
            }
            c0q7a.x.updateBgType(c0q7a.Lg());
            c0q7a.x.show();
        }
        if (c670590QBy.h != null) {
            int iLIZIZ = c670590QBy.LIZIZ();
            IVoiceLiveTheme iVoiceLiveTheme = c670590QBy.h;
            Intrinsics.checkNotNull(iVoiceLiveTheme);
            ThemeRedDotUtilKt.increaseThemeRedDotCount("play", iLIZIZ, iVoiceLiveTheme.getImageUri(), 1.0d);
        }
        c670590QBy.c = false;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c670590QBy.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAudioThemeBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAudioThemeBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
