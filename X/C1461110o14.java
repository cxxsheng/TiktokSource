package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceSettingConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0o14, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461110o14 extends BaseStatefulMethod<C0G03, JSONObject> {
    public final String a = "announcement_id";
    public Disposable b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public final void LJIIIIZZ(String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timeText", str);
        jSONObject.put("masterSwitch", z ? 1 : 0);
        finishWithResult(jSONObject);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r9v9, types: [X.0o19] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C0G03 c0g03, final CallContext p1) throws NumberFormatException {
        int feTrendHomePage;
        boolean z;
        boolean z2;
        String str;
        int feTrendHomePage2;
        int feTrendHomePage3;
        String str2;
        C0G03 p0 = c0g03;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        IAnnouncementService iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
        String strLJFF = p0.LJFF();
        boolean z3 = false;
        Disposable disposableOpenSharePanel = null;
        switch (strLJFF.hashCode()) {
            case -1352294148:
                if (strLJFF.equals("create")) {
                    IAnnouncementService iAnnouncementService2 = (IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class);
                    Context context = p1.getContext();
                    Integer numLIZJ = p0.LIZJ();
                    if (numLIZJ != null) {
                        feTrendHomePage = numLIZJ.intValue();
                    } else {
                        feTrendHomePage = OpenAnnounceBaseConfig.LIZLLL.getFeTrendHomePage();
                    }
                    iAnnouncementService2.openAnnouncementCreateDialogOpt(new OpenAnnounceSettingConfig(context, feTrendHomePage, new AnonymousClass1890() { // from class: X.0o15
                        @Override // X.AnonymousClass1890
                        public final void LIZ() {
                        }

                        @Override // X.AnonymousClass1890
                        public final void LIZIZ() {
                        }

                        @Override // X.AnonymousClass1890
                        public final void LIZJ(IAnnouncementService.CloseAction closeAction) {
                            Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                        }

                        @Override // X.AnonymousClass1890
                        public final void LIZLLL(Map<String, String> returnsInfo) {
                            Intrinsics.checkNotNullParameter(returnsInfo, "returnsInfo");
                        }

                        @Override // X.AnonymousClass1890
                        public final void LJFF(IAnnouncementService.CloseAction closeAction) {
                            Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                        }

                        @Override // X.AnonymousClass1890
                        public final void LJI(IAnnouncementService.CloseAction closeAction) {
                            Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                        }

                        @Override // X.AnonymousClass1890
                        public final void LJ(IAnnouncementService.CloseAction closeAction) throws JSONException {
                            Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                            if (closeAction.equals(IAnnouncementService.CloseAction.CREATE_SUCCESS)) {
                                C1461110o14 c1461110o14 = this.LIZ;
                                CallContext callContext = p1;
                                c1461110o14.getClass();
                                C1461110o14.LJIIIZ(callContext, "", true);
                                this.LIZ.LJIIIIZZ("", true);
                            }
                        }
                    }, null, null, false, false, null, 232));
                    break;
                }
                break;
            case -347231239:
                if (strLJFF.equals("switchView")) {
                    Intrinsics.checkNotNull(iAnnouncementService);
                    if (iAnnouncementService.enable()) {
                        Context context2 = p1.getContext();
                        if (p0.LJ() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String strLIZIZ = p0.LIZIZ();
                        if (p0.LIZ() == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        iAnnouncementService.openAnnouncementSettingDialog(context2, z, false, strLIZIZ, "center", z2, new InterfaceC1488050oiW() { // from class: X.0o16
                            @Override // X.InterfaceC1488050oiW
                            public final void LIZIZ() {
                            }

                            @Override // X.InterfaceC1488050oiW
                            public final void onDismiss() {
                            }

                            /* JADX WARN: Removed duplicated region for block: B:11:0x001d A[PHI: r3
                              0x001d: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:7:0x000a, B:5:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
                            @Override // X.InterfaceC1488050oiW
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZ(boolean r5, com.bytedance.android.livesdk.announce.AnnouncementInfo r6, X.C182W r7) throws org.json.JSONException {
                                /*
                                    r4 = this;
                                    if (r5 == 0) goto L1c
                                    if (r6 == 0) goto L8
                                    java.lang.String r3 = r6.content
                                    if (r3 != 0) goto L1d
                                L8:
                                    java.lang.String r3 = ""
                                    if (r6 != 0) goto L1d
                                    r2 = 0
                                Ld:
                                    X.0o14 r1 = r4.LIZ
                                    com.bytedance.ies.web.jsbridge2.CallContext r0 = r2
                                    r1.getClass()
                                    X.C1461110o14.LJIIIZ(r0, r3, r2)
                                    X.0o14 r0 = r4.LIZ
                                    r0.LJIIIIZZ(r3, r2)
                                L1c:
                                    return
                                L1d:
                                    java.lang.Boolean r1 = r6.switchStatus
                                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                                    boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                    goto Ld
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1461130o16.LIZ(boolean, com.bytedance.android.livesdk.announce.AnnouncementInfo, X.182W):void");
                            }
                        });
                        break;
                    } else {
                        ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).openForenoticeDialog(p1.getContext(), false, true, null, new InterfaceC1448630ngw() { // from class: X.0o11
                            @Override // X.InterfaceC1448630ngw
                            public final void onCancel() {
                                this.LIZ.finishWithResult(null);
                            }

                            @Override // X.InterfaceC1448630ngw
                            public final void LIZ(ScheduledSettingInfo scheduledInfo) throws JSONException {
                                Intrinsics.checkNotNullParameter(scheduledInfo, "scheduledInfo");
                                C1461110o14 c1461110o14 = this.LIZ;
                                CallContext callContext = p1;
                                String scheduledTimeWords = scheduledInfo.getScheduledTimeWords();
                                if (scheduledTimeWords == null) {
                                    scheduledTimeWords = "";
                                }
                                boolean masterSwitch = scheduledInfo.getMasterSwitch();
                                c1461110o14.getClass();
                                C1461110o14.LJIIIZ(callContext, scheduledTimeWords, masterSwitch);
                            }

                            @Override // X.InterfaceC1448630ngw
                            public final void LIZIZ(ScheduledSettingInfo scheduledInfo) throws JSONException {
                                Intrinsics.checkNotNullParameter(scheduledInfo, "scheduledInfo");
                                C1461110o14 c1461110o14 = this.LIZ;
                                String scheduledTimeWords = scheduledInfo.getScheduledTimeWords();
                                if (scheduledTimeWords == null) {
                                    scheduledTimeWords = "";
                                }
                                c1461110o14.LJIIIIZZ(scheduledTimeWords, scheduledInfo.getMasterSwitch());
                            }
                        }, 1, p0.LIZIZ());
                        break;
                    }
                }
                break;
            case -122153707:
                if (strLJFF.equals("settingView")) {
                    Intrinsics.checkNotNull(iAnnouncementService);
                    if (iAnnouncementService.enable()) {
                        Context context3 = p1.getContext();
                        if (p0.LJ() == 1) {
                            z3 = true;
                        }
                        iAnnouncementService.openAnnouncementSettingDialog(context3, z3, false, "", p0.LIZIZ(), false, new InterfaceC1488050oiW() { // from class: X.0o17
                            @Override // X.InterfaceC1488050oiW
                            public final void LIZIZ() {
                            }

                            @Override // X.InterfaceC1488050oiW
                            public final void onDismiss() {
                            }

                            /* JADX WARN: Removed duplicated region for block: B:11:0x001d A[PHI: r3
                              0x001d: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:7:0x000a, B:5:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
                            @Override // X.InterfaceC1488050oiW
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZ(boolean r5, com.bytedance.android.livesdk.announce.AnnouncementInfo r6, X.C182W r7) throws org.json.JSONException {
                                /*
                                    r4 = this;
                                    if (r5 == 0) goto L1c
                                    if (r6 == 0) goto L8
                                    java.lang.String r3 = r6.content
                                    if (r3 != 0) goto L1d
                                L8:
                                    java.lang.String r3 = ""
                                    if (r6 != 0) goto L1d
                                    r2 = 0
                                Ld:
                                    X.0o14 r1 = r4.LIZ
                                    com.bytedance.ies.web.jsbridge2.CallContext r0 = r2
                                    r1.getClass()
                                    X.C1461110o14.LJIIIZ(r0, r3, r2)
                                    X.0o14 r0 = r4.LIZ
                                    r0.LJIIIIZZ(r3, r2)
                                L1c:
                                    return
                                L1d:
                                    java.lang.Boolean r1 = r6.switchStatus
                                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                                    boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                    goto Ld
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1461140o17.LIZ(boolean, com.bytedance.android.livesdk.announce.AnnouncementInfo, X.182W):void");
                            }
                        });
                        break;
                    } else {
                        ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).openForenoticeDialog(p1.getContext(), false, false, null, new InterfaceC1448630ngw() { // from class: X.0o12
                            @Override // X.InterfaceC1448630ngw
                            public final void onCancel() {
                                this.LIZ.finishWithResult(null);
                            }

                            @Override // X.InterfaceC1448630ngw
                            public final void LIZ(ScheduledSettingInfo scheduledInfo) throws JSONException {
                                Intrinsics.checkNotNullParameter(scheduledInfo, "scheduledInfo");
                                C1461110o14 c1461110o14 = this.LIZ;
                                CallContext callContext = p1;
                                String scheduledTimeWords = scheduledInfo.getScheduledTimeWords();
                                if (scheduledTimeWords == null) {
                                    scheduledTimeWords = "";
                                }
                                boolean masterSwitch = scheduledInfo.getMasterSwitch();
                                c1461110o14.getClass();
                                C1461110o14.LJIIIZ(callContext, scheduledTimeWords, masterSwitch);
                            }

                            @Override // X.InterfaceC1448630ngw
                            public final void LIZIZ(ScheduledSettingInfo scheduledInfo) throws JSONException {
                                Intrinsics.checkNotNullParameter(scheduledInfo, "scheduledInfo");
                                C1461110o14 c1461110o14 = this.LIZ;
                                String scheduledTimeWords = scheduledInfo.getScheduledTimeWords();
                                if (scheduledTimeWords == null) {
                                    scheduledTimeWords = "";
                                }
                                c1461110o14.LJIIIIZZ(scheduledTimeWords, scheduledInfo.getMasterSwitch());
                            }
                        }, 1, p0.LIZIZ());
                        break;
                    }
                }
                break;
            case -121879484:
                if (strLJFF.equals("setting_opt")) {
                    Map<String, String> mapLIZLLL = p0.LIZLLL();
                    if (mapLIZLLL != null && (str = mapLIZLLL.get(this.a)) != null) {
                        try {
                            long j = Long.parseLong(str);
                            if (j != 0) {
                                IAnnouncementService iAnnouncementService3 = (IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class);
                                Context context4 = p1.getContext();
                                Integer numLIZJ2 = p0.LIZJ();
                                if (numLIZJ2 != null) {
                                    feTrendHomePage2 = numLIZJ2.intValue();
                                } else {
                                    feTrendHomePage2 = OpenAnnounceBaseConfig.LIZLLL.getFeTrendHomePage();
                                }
                                iAnnouncementService3.openAnnouncementCreateDialogOpt(new OpenAnnounceSettingConfig(context4, feTrendHomePage2, new AnonymousClass1890() { // from class: X.0o13
                                    @Override // X.AnonymousClass1890
                                    public final void LIZ() {
                                    }

                                    @Override // X.AnonymousClass1890
                                    public final void LIZIZ() {
                                    }

                                    @Override // X.AnonymousClass1890
                                    public final void LIZJ(IAnnouncementService.CloseAction closeAction) {
                                        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                                    }

                                    @Override // X.AnonymousClass1890
                                    public final void LIZLLL(Map<String, String> returnsInfo) {
                                        Intrinsics.checkNotNullParameter(returnsInfo, "returnsInfo");
                                    }

                                    @Override // X.AnonymousClass1890
                                    public final void LJFF(IAnnouncementService.CloseAction closeAction) {
                                        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                                    }

                                    @Override // X.AnonymousClass1890
                                    public final void LJI(IAnnouncementService.CloseAction closeAction) {
                                        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                                    }

                                    @Override // X.AnonymousClass1890
                                    public final void LJ(IAnnouncementService.CloseAction closeAction) throws JSONException {
                                        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                                        C1461110o14 c1461110o14 = this.LIZ;
                                        CallContext callContext = p1;
                                        c1461110o14.getClass();
                                        C1461110o14.LJIIIZ(callContext, "", true);
                                        this.LIZ.LJIIIIZZ("", true);
                                    }
                                }, null, Long.valueOf(j), false, false, null, 232));
                                break;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.ope103", "tlon", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    ToastUtil.centerToast("打开失败");
                    break;
                }
                break;
            case 3322014:
                if (strLJFF.equals("list")) {
                    IAnnouncementService iAnnouncementService4 = (IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class);
                    Context context5 = p1.getContext();
                    Integer numLIZJ3 = p0.LIZJ();
                    if (numLIZJ3 != null) {
                        feTrendHomePage3 = numLIZJ3.intValue();
                    } else {
                        feTrendHomePage3 = OpenAnnounceBaseConfig.LIZLLL.getFeTrendHomePage();
                    }
                    iAnnouncementService4.openAnnouncementChooseDialogOpt(new OpenAnnounceChooseConfig(context5, feTrendHomePage3, null, new C189C() { // from class: X.0o19
                        @Override // X.C189C
                        public final void LIZ(InterfaceC1461210o1E command) throws JSONException {
                            Intrinsics.checkNotNullParameter(command, "command");
                            if (command instanceof C1461170o1A) {
                                C1461110o14 c1461110o14 = this.LIZ;
                                C1461170o1A c1461170o1A = (C1461170o1A) command;
                                String strValueOf = String.valueOf(c1461170o1A.LIZ);
                                String strValueOf2 = String.valueOf(c1461170o1A.LIZIZ);
                                c1461110o14.getClass();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("announcementID", strValueOf);
                                jSONObject.put("latestLiveTimestamp", strValueOf2);
                                c1461110o14.finishWithResult(jSONObject);
                            } else if (command instanceof C1461190o1C) {
                                C1461110o14 c1461110o142 = this.LIZ;
                                c1461110o142.getClass();
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("announcementID", "");
                                c1461110o142.finishWithResult(jSONObject2);
                            } else if (command instanceof C1461220o1F) {
                                C1461110o14 c1461110o143 = this.LIZ;
                                C1461220o1F c1461220o1F = (C1461220o1F) command;
                                String str3 = c1461220o1F.LIZ;
                                String str4 = c1461220o1F.LIZIZ;
                                c1461110o143.getClass();
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("announcementID", str3);
                                jSONObject3.put("latestLiveTimestamp", str4);
                                c1461110o143.finishWithResult(jSONObject3);
                            } else if (command instanceof C1461200o1D) {
                                C1461110o14 c1461110o144 = this.LIZ;
                                c1461110o144.getClass();
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("result", "create_failed");
                                c1461110o144.finishWithResult(jSONObject4);
                            }
                            C1461110o14 c1461110o145 = this.LIZ;
                            CallContext callContext = p1;
                            c1461110o145.getClass();
                            C1461110o14.LJIIIZ(callContext, "", true);
                            this.LIZ.LJIIIIZZ("", true);
                        }
                    }, null, null, null, p0.LIZLLL(), 68));
                    break;
                }
                break;
            case 403708324:
                if (strLJFF.equals("share_panel")) {
                    Map<String, String> mapLIZLLL2 = p0.LIZLLL();
                    if (mapLIZLLL2 != null) {
                        str2 = mapLIZLLL2.get(this.a);
                    } else {
                        str2 = null;
                    }
                    IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
                    if (str2 != null) {
                        if (iBroadcastAnnounceService != null) {
                            Context context6 = p1.getContext();
                            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                            disposableOpenSharePanel = iBroadcastAnnounceService.openSharePanel(new C1461150o18(str2, context6));
                        }
                        this.b = disposableOpenSharePanel;
                        break;
                    }
                }
                break;
        }
    }

    public static void LJIIIZ(CallContext callContext, String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timeText", str);
        jSONObject.put("masterSwitch", z ? 1 : 0);
        callContext.sendJsEvent("H5_openTimeSchedule", jSONObject);
    }
}
