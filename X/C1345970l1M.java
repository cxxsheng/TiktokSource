package X;

import O.O;
import Y.AObjectS12S2200000_28;
import Y.AObjectS319S0100000_28;
import Y.ARunnableS11S0100100_28;
import Y.ARunnableS49S1100000_28;
import android.app.Activity;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CustomScene;
import android.ss.com.vboost.Status;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0l1M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345970l1M {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public DoubleBallLoadingDialog LIZLLL;
    public Activity LJ;
    public List<String> LJFF;
    public final TransmitHandler LJI;
    public Aweme LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public Challenge LJIILL;
    public JSONObject LJIILLIIL;
    public String LJIIZILJ;
    public Boolean LJIJ;
    public Boolean LJIJI;
    public Integer LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public final HashMap<Long, Boolean> LJJIFFI;
    public int LJJII;
    public long LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public int LJJIIZ;
    public int LJJIIZI;
    public int LJJIJ;
    public int LJJIJIIJI;
    public String LJJIJIIJIL;
    public int LJJIJIL;

    public final void LJIIJJI() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJJIFFI.put(Long.valueOf(jCurrentTimeMillis), Boolean.FALSE);
        LJIIIIZZ(new ARunnableS11S0100100_28(this, jCurrentTimeMillis, 1));
    }

    public C1345970l1M() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DuetWithMovieHelper_<init>_mHandler");
        this.LJI = transmitHandler;
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = "";
        this.LJIJJ = null;
        this.LJIJJLI = null;
        this.LJIL = null;
        this.LJJ = null;
        this.LJJI = null;
        this.LJJIFFI = new HashMap<>();
        this.LJJIIZI = -1;
        this.LJJIJIL = -1;
    }

    public final void LJIIIIZZ(Runnable runnable) {
        Activity activity = this.LJ;
        if (activity == null) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(activity, runnable);
    }

    public final void LIZ(String str) {
        ToolsLogUtil.i(C423330Gc4.LIZIZ, O.C("dismissDialog msg=", str));
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.LIZLLL;
        if (doubleBallLoadingDialog != null) {
            try {
                doubleBallLoadingDialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.due.due2", "disdi", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LIZLLL = null;
        }
    }

    public final void LJIIJ(final long j) {
        Activity activity;
        if (this.LIZLLL == null && (activity = this.LJ) != null) {
            DoubleBallLoadingDialog doubleBallLoadingDialogShow = DoubleBallLoadingDialog.show(activity, DoubleBallLoadingDialog.CancelType.VISIBLE, new InterfaceC1655406Tl() { // from class: X.0l0e
                @Override // X.InterfaceC1655406Tl
                public final void LIZ() {
                    String aid;
                    C1345970l1M c1345970l1M = this.LIZ;
                    long j2 = j;
                    long j3 = c1345970l1M.LJJIII;
                    IExternalService orDefault = IExternalService.Companion.getOrDefault();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("creation_id", c1345970l1M.LJIILIIL);
                    eventMapBuilderNewBuilder.appendParam("enter_from", c1345970l1M.LJIIJ);
                    eventMapBuilderNewBuilder.appendParam("enter_method", c1345970l1M.LJIIJJI);
                    eventMapBuilderNewBuilder.appendParam("shoot_way", c1345970l1M.LJIIL);
                    eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j3);
                    eventMapBuilderNewBuilder.appendParam("duet_from_type", c1345970l1M.LJJIIZI);
                    if (c1345970l1M.LJII != null) {
                        if (TextUtils.isEmpty(c1345970l1M.LJIIIIZZ)) {
                            aid = c1345970l1M.LJII.getAid();
                        } else {
                            aid = c1345970l1M.LJIIIIZZ;
                        }
                        eventMapBuilderNewBuilder.appendParam("duet_original_group_id", aid);
                        eventMapBuilderNewBuilder.appendParam("duet_group_id", c1345970l1M.LJII.getAid());
                    }
                    orDefault.monitorService().provideMobService().onEventV3("quit_duet_entrance", eventMapBuilderNewBuilder.builder());
                    c1345970l1M.LJJIFFI.put(Long.valueOf(j2), Boolean.TRUE);
                }
            });
            this.LIZLLL = doubleBallLoadingDialogShow;
            doubleBallLoadingDialogShow.setMessage(this.LJ.getResources().getString(R.string.__res_0x7f1126bd));
        }
    }

    public final void LIZJ(DuetRecordShortcutConfig duetRecordShortcutConfig) {
        if (duetRecordShortcutConfig == null) {
            return;
        }
        if (duetRecordShortcutConfig.LJII() != null) {
            this.LJIILIIL = duetRecordShortcutConfig.LJII();
        }
        if (duetRecordShortcutConfig.LJIILLIIL() != null) {
            this.LJIIJJI = duetRecordShortcutConfig.LJIILLIIL();
        }
        if (duetRecordShortcutConfig.LJIIIIZZ() != null) {
            this.LJIIIZ = duetRecordShortcutConfig.LJIIIIZZ();
        }
        if (duetRecordShortcutConfig.LJIJI() != null) {
            this.LJIIL = duetRecordShortcutConfig.LJIJI();
        }
        if (duetRecordShortcutConfig.LJIJJ() != null) {
            this.LJIILJJIL = duetRecordShortcutConfig.LJIJJ();
        }
        if (duetRecordShortcutConfig.LIZLLL() != null) {
            this.LJIIZILJ = duetRecordShortcutConfig.LIZLLL();
        }
        if (duetRecordShortcutConfig.LIZJ() != null) {
            this.LJIJJ = duetRecordShortcutConfig.LIZJ();
        }
        if (duetRecordShortcutConfig.LIZ() != null) {
            this.LJIJJLI = duetRecordShortcutConfig.LIZ();
        }
        if (duetRecordShortcutConfig.LIZIZ() != null) {
            this.LJIL = duetRecordShortcutConfig.LIZIZ();
        }
        if (duetRecordShortcutConfig.LJFF() != null) {
            this.LJJ = duetRecordShortcutConfig.LJFF();
        }
        if (duetRecordShortcutConfig.LJ() != null) {
            this.LJJI = duetRecordShortcutConfig.LJ();
        }
        this.LJIJ = duetRecordShortcutConfig.LJIILJJIL();
        this.LJIJI = duetRecordShortcutConfig.LJIL();
        if (duetRecordShortcutConfig.LJIIJJI() != null) {
            this.LJJIIJZLJL = duetRecordShortcutConfig.LJIIJJI();
        }
        if (duetRecordShortcutConfig.LJIILIIL() != null) {
            this.LJJIIZ = duetRecordShortcutConfig.LJIILIIL().intValue();
        }
        if (duetRecordShortcutConfig.LJIIL() != null) {
            this.LJJIIJ = duetRecordShortcutConfig.LJIIL();
        }
        if (duetRecordShortcutConfig.LJIIZILJ() != null) {
            this.LJJIJIL = duetRecordShortcutConfig.LJIIZILJ().intValue();
        }
        if (duetRecordShortcutConfig.LJIIJ() != null) {
            this.LJJIJIIJIL = duetRecordShortcutConfig.LJIJ();
            String strLJIIJ = duetRecordShortcutConfig.LJIIJ();
            Activity activityLJI = duetRecordShortcutConfig.LJI();
            String strLJIILL = duetRecordShortcutConfig.LJIILL();
            LJIIIZ(activityLJI, strLJIILL, new AObjectS12S2200000_28(this, strLJIIJ, activityLJI, strLJIILL, 0));
            return;
        }
        if (duetRecordShortcutConfig.LJIIIZ() == null) {
            return;
        }
        Aweme awemeLJIIIZ = duetRecordShortcutConfig.LJIIIZ();
        String str = awemeLJIIIZ.duetOriginItemId;
        if (C21629519e6.LJJIJIIJI(awemeLJIIIZ)) {
            if (!TextUtils.isEmpty(str) && IExternalService.Companion.getOrDefault().publishService().duetWithOriginImageProfile()) {
                this.LJJIJIIJIL = awemeLJIIIZ.originDuetResourceUri;
                Activity activityLJI2 = duetRecordShortcutConfig.LJI();
                String strLJIILL2 = duetRecordShortcutConfig.LJIILL();
                LJIIIZ(activityLJI2, strLJIILL2, new AObjectS12S2200000_28(this, str, activityLJI2, strLJIILL2, 0));
                return;
            }
            LIZIZ(duetRecordShortcutConfig.LJIIIZ(), duetRecordShortcutConfig.LJI(), duetRecordShortcutConfig.LJIILL(), duetRecordShortcutConfig.LJIJI(), this.LJIILJJIL, null, null);
            return;
        }
        if (!TextUtils.isEmpty(str) && IExternalService.Companion.getOrDefault().publishService().duetWithOriginVideoProfile()) {
            this.LJJIJIIJIL = awemeLJIIIZ.originDuetResourceUri;
            Activity activityLJI3 = duetRecordShortcutConfig.LJI();
            String strLJIILL3 = duetRecordShortcutConfig.LJIILL();
            LJIIIZ(activityLJI3, strLJIILL3, new AObjectS12S2200000_28(this, str, activityLJI3, strLJIILL3, 0));
            return;
        }
        LIZIZ(duetRecordShortcutConfig.LJIIIZ(), duetRecordShortcutConfig.LJI(), duetRecordShortcutConfig.LJIILL(), duetRecordShortcutConfig.LJIJI(), this.LJIILJJIL, null, null);
    }

    public final void LIZLLL(long j, String str) {
        LJ(j, this.LJ.getString(R.string.__res_0x7f112620), str);
    }

    public final void LJ(final long j, final String str, final String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("error_msg", str2);
        eventMapBuilderNewBuilder.appendParam("status", "fail");
        eventMapBuilderNewBuilder.appendParam("times", System.currentTimeMillis() - this.LJJIII);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tools_duet_loading_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieHelper", "com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieHelper", "handleFailedInMain", "(JLjava/lang/String;Ljava/lang/String;)V", "0");
        LJIIIIZZ(new Runnable() { // from class: X.0l0M
            @Override // java.lang.Runnable
            public final void run() {
                C1345970l1M c1345970l1M = this.a;
                long j2 = j;
                String str3 = str;
                String str4 = str2;
                if (c1345970l1M.LJ != null) {
                    c1345970l1M.LIZ(str4);
                    if (c1345970l1M.LJJIFFI.containsKey(Long.valueOf(j2)) && c1345970l1M.LJJIFFI.get(Long.valueOf(j2)).booleanValue()) {
                        return;
                    }
                    DmtToast.makeNegativeToast(c1345970l1M.LJ.getApplicationContext(), str3).show();
                }
            }
        });
    }

    public final void LJIIIZ(Activity activity, String str, Function1<IExternalService, Unit> function1) {
        this.LJ = activity;
        if (!AccountProxyService.userService().isLogin() && AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord()) {
            LJIIIIZZ(new ARunnableS49S1100000_28(this, str, 0));
            return;
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new AObjectS319S0100000_28(function1, 6));
    }

    public final void LJII(Aweme aweme, long j, int i) {
        String aid;
        IExternalService orDefault = IExternalService.Companion.getOrDefault();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", this.LJIILIIL);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LJIIJ);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.LJIIJJI);
        eventMapBuilderNewBuilder.appendParam("shoot_way", this.LJIIL);
        if (TextUtils.isEmpty(this.LJIIIIZZ)) {
            aid = aweme.getAid();
        } else {
            aid = this.LJIIIIZZ;
        }
        eventMapBuilderNewBuilder.appendParam("duet_original_group_id", aid);
        eventMapBuilderNewBuilder.appendParam("duet_group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("duet_from_type", this.LJJIIZI);
        orDefault.monitorService().provideMobService().onEventV3("duet_request_permission_duration", eventMapBuilderNewBuilder.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x04b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.ss.android.ugc.aweme.services.AsyncAVService r31, java.lang.Long r32, final long r33) {
        /*
            Method dump skipped, instructions count: 1467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1345970l1M.LJI(com.ss.android.ugc.aweme.services.AsyncAVService, java.lang.Long, long):void");
    }

    public final void LIZIZ(final Aweme aweme, final Activity activity, final String str, final String str2, final String str3, final Challenge challenge, final JSONObject jSONObject) {
        String aid;
        this.LJJIII = System.currentTimeMillis();
        CapabilityScheduler.requestOptimizedScene(CustomScene.DY_GO_DUET, Status.BEGIN);
        if (aweme != null) {
            if (TextUtils.isEmpty(aweme.duetOriginItemId)) {
                aid = aweme.getAid();
            } else {
                aid = aweme.duetOriginItemId;
            }
            this.LJIIIIZZ = aid;
        }
        LJIIIZ(activity, str, new Function1() { // from class: X.0l0J
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                final C1345970l1M c1345970l1M = this.a;
                final Aweme aweme2 = aweme;
                final Activity activity2 = activity;
                final String str4 = str;
                final String str5 = str2;
                final String str6 = str3;
                final Challenge challenge2 = challenge;
                final JSONObject jSONObject2 = jSONObject;
                c1345970l1M.getClass();
                if (aweme2 != null && !TextUtils.isEmpty(aweme2.getAid())) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    FamiliarFeedService.INSTANCE.getShootGuideService().LIZ(aweme2.getAid(), new Function1() { // from class: X.0l0K
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            C1345970l1M c1345970l1M2 = c1345970l1M;
                            Aweme aweme3 = aweme2;
                            long j = jCurrentTimeMillis;
                            Activity activity3 = activity2;
                            String str7 = str4;
                            String str8 = str5;
                            String str9 = str6;
                            Challenge challenge3 = challenge2;
                            JSONObject jSONObject3 = jSONObject2;
                            Boolean bool = (Boolean) obj2;
                            c1345970l1M2.getClass();
                            C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkIsAllowDuet: ");
                            sb.append(bool);
                            ToolsLogUtil.i(c423330Gc4, "DuetWithMovieHelper", StringBuilderCache.release(sb));
                            if (bool.booleanValue()) {
                                c1345970l1M2.LJII(aweme3, j, 1);
                                c1345970l1M2.LJFF(aweme3, activity3, str7, str8, str9, challenge3, jSONObject3);
                            } else {
                                c1345970l1M2.LJII(aweme3, j, 0);
                                String string = c1345970l1M2.LJ.getString(R.string.__res_0x7f1126c1);
                                c1345970l1M2.LJ(0L, string, string);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                } else {
                    ToolsLogUtil.i(C423330Gc4.LIZIZ, "DuetWithMovieHelper", "internalGoDuetWithMovie directly");
                    c1345970l1M.LJFF(aweme2, activity2, str4, str5, str6, challenge2, jSONObject2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ad A[EDGE_INSN: B:56:0x0196->B:57:0x01ad BREAK  A[LOOP:0: B:50:0x017a->B:99:0x039c], PHI: r10
      0x01ad: PHI (r10v16 com.ss.ugc.aweme.ImageUrlStruct) = (r10v15 com.ss.ugc.aweme.ImageUrlStruct), (r10v18 com.ss.ugc.aweme.ImageUrlStruct) binds: [B:106:0x03c7, B:56:0x0196] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final com.ss.android.ugc.aweme.feed.model.Aweme r26, android.app.Activity r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, com.ss.android.ugc.aweme.discover.model.Challenge r31, org.json.JSONObject r32) {
        /*
            Method dump skipped, instructions count: 1271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1345970l1M.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme, android.app.Activity, java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.discover.model.Challenge, org.json.JSONObject):void");
    }
}
