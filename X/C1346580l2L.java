package X;

import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.discover.model.LiveRecord;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0l2L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346580l2L extends AbstractC1506330pC0 {
    public final String a;
    public IBridgeMethod.Access b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f3248m;
    public long n;
    public long o;
    public Disposable p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public NationalTask f3249t;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0l2I] */
    public final void LIZIZ() {
        final Activity activity = ViewUtils.getActivity(getContext());
        final ?? r2 = new Runnable() { // from class: X.0l2I
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                boolean z2;
                List<String> mvIds;
                String str;
                List<String> mvIds2;
                Integer mvType;
                String flashId;
                String dynamicCommerceCameraLynxChannel;
                Integer mvType2;
                NationalTask nationalTask;
                String str2;
                List<String> mvIds3;
                List<String> mvIds4;
                Integer mvType3;
                int iIntValue;
                Integer taskType;
                C1346580l2L c1346580l2L = this.a;
                if (c1346580l2L.j.length() > 0 && !c1346580l2L.k) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    String str3 = this.a.j;
                    if (str3.length() > 0) {
                        Activity activity2 = activity;
                        C2249061Cth.LIZLLL();
                        C2249061Cth.LJFF.LJI(activity2, str3);
                    }
                } else {
                    C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://openRecord");
                    c1440650nU4.LIZLLL("enter_from", this.a.c);
                    c1440650nU4.LIZLLL("shoot_way", "task_platform");
                    c1440650nU4.LIZLLL("recordParam", "task_platform");
                    c1440650nU4.LIZLLL("task_id", this.a.s);
                    c1440650nU4.LIZLLL("has_shopping_cart_authority", this.a.q);
                    c1440650nU4.LIZLLL("is_limited", this.a.r);
                    c1440650nU4.LIZLLL("group", ProfileManager.VERSION);
                    c1440650nU4.LIZLLL("recordOrigin", "jsBridge");
                    NationalTask nationalTask2 = this.a.f3249t;
                    if (nationalTask2 != null && (mvType3 = nationalTask2.getMvType()) != null && mvType3.intValue() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        NationalTask nationalTask3 = this.a.f3249t;
                        if (nationalTask3 != null) {
                            mvType2 = nationalTask3.getMvType();
                        } else {
                            mvType2 = null;
                        }
                        c1440650nU4.LIZLLL("mv_type", String.valueOf(mvType2));
                        NationalTask nationalTask4 = this.a.f3249t;
                        if (nationalTask4 != null && nationalTask4.getMvIds() != null && ((nationalTask = this.a.f3249t) == null || (mvIds4 = nationalTask.getMvIds()) == null || mvIds4.size() != 0)) {
                            NationalTask nationalTask5 = this.a.f3249t;
                            if (nationalTask5 != null && (mvIds3 = nationalTask5.getMvIds()) != null) {
                                str2 = mvIds3.get(0);
                            } else {
                                str2 = null;
                            }
                            c1440650nU4.LIZLLL("mv_id", str2);
                        }
                    } else {
                        NationalTask nationalTask6 = this.a.f3249t;
                        if (nationalTask6 != null && (mvType = nationalTask6.getMvType()) != null) {
                            c1440650nU4.LIZLLL("mv_type", String.valueOf(mvType.intValue()));
                        }
                        NationalTask nationalTask7 = this.a.f3249t;
                        if (nationalTask7 != null) {
                            mvIds = nationalTask7.getMvIds();
                        } else {
                            mvIds = null;
                        }
                        if (!C410370FwG.LIZ(mvIds)) {
                            NationalTask nationalTask8 = this.a.f3249t;
                            if (nationalTask8 != null && (mvIds2 = nationalTask8.getMvIds()) != null) {
                                str = mvIds2.get(0);
                            } else {
                                str = null;
                            }
                            c1440650nU4.LIZLLL("mv_id", str);
                        }
                    }
                    if (this.a.k) {
                        c1440650nU4.LIZLLL("enter_choose_type", ProfileManager.VERSION);
                    }
                    NationalTask nationalTask9 = this.a.f3249t;
                    if (nationalTask9 != null && (dynamicCommerceCameraLynxChannel = nationalTask9.getDynamicCommerceCameraLynxChannel()) != null && !TextUtils.isEmpty(dynamicCommerceCameraLynxChannel)) {
                        c1440650nU4.LIZLLL("dynamic_recorder_lynx_channel", dynamicCommerceCameraLynxChannel);
                    }
                    NationalTask nationalTask10 = this.a.f3249t;
                    if (nationalTask10 != null && (flashId = nationalTask10.getFlashId()) != null && flashId.length() > 0) {
                        c1440650nU4.LIZIZ("is_quick_flash", 1);
                        c1440650nU4.LIZLLL("flash_mob_id", flashId);
                    }
                    c1440650nU4.LIZLLL("shoot_enter_from", this.a.d);
                    c1440650nU4.LIZLLL("type", "use_challenge");
                    C1346580l2L c1346580l2L2 = this.a;
                    String strLJ = c1440650nU4.LJ();
                    Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
                    c1346580l2L2.LIZJ(strLJ);
                }
                C1346580l2L c1346580l2L3 = this.a;
                String str4 = c1346580l2L3.s;
                String str5 = c1346580l2L3.c;
                NationalTask nationalTask11 = c1346580l2L3.f3249t;
                if (nationalTask11 != null && (taskType = nationalTask11.getTaskType()) != null) {
                    iIntValue = taskType.intValue();
                } else {
                    iIntValue = 0;
                }
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("task_id", str4);
                eventMapBuilderNewBuilder.appendParam("all_task_type", iIntValue);
                eventMapBuilderNewBuilder.appendParam("shoot_way", c1346580l2L3.d);
                eventMapBuilderNewBuilder.appendParam("enter_from", str5);
                eventMapBuilderNewBuilder.appendParam("creation_id", string);
                eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilderNewBuilder.builder());
                C1346580l2L c1346580l2L4 = this.a;
                c1346580l2L4.getClass();
                ICommercializeGlueService iCommercializeGlueServiceLJJIFFI = CommercializeGlueService.LJJIFFI();
                if (iCommercializeGlueServiceLJJIFFI != null) {
                    iCommercializeGlueServiceLJJIFFI.LJI(c1346580l2L4.f3249t, null);
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StartMissionMethodV3_goToShoot");
        transmitHandler.post(new Runnable() { // from class: X.0l2O
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r2.run();
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1346580l2L(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "startMission";
        this.b = IBridgeMethod.Access.PROTECT;
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.f3248m = "";
        this.q = ProfileManager.VERSION;
        this.r = "0";
        this.s = "";
    }

    public final void LIZJ(String openUrl) {
        Activity activity;
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        try {
            Context context = getContext();
            Context applicationContext = null;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                if ((activity instanceof AbsActivity) && !((AbsActivity) activity).isActive()) {
                    return;
                }
                if (this.l) {
                    String string = activity.getResources().getString(R.string.__res_0x7f116146);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Context context2 = getContext();
                    if (context2 != null) {
                        applicationContext = context2.getApplicationContext();
                    }
                    DmtToast.makeNegativeToast(applicationContext, string).show();
                }
                Logger.debug();
                C811950VmQ.LIZ().startAdsAppActivity(activity, openUrl);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.sta90", "opsc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws NumberFormatException {
        boolean z;
        String str;
        boolean z2;
        LiveRecord liveRecord;
        long j;
        long j2;
        String str2;
        AVMusic aVMusic;
        String str3;
        List<String> stickerIds;
        String dynamicCameraSchema;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("enter_from", "");
        if (strOptString == null) {
            strOptString = "";
        }
        this.c = strOptString;
        String strOptString2 = params.optString("shoot_way", "");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        this.d = strOptString2;
        String strOptString3 = params.optString("mission", "");
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        this.e = strOptString3;
        String strOptString4 = params.optString("mission_id", "");
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        this.f = strOptString4;
        String strOptString5 = params.optString("mission_type", "");
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        this.g = strOptString5;
        String strOptString6 = params.optString("mission_name", "");
        if (strOptString6 == null) {
            strOptString6 = "";
        }
        this.h = strOptString6;
        String strOptString7 = params.optString("star_atlas_extra", "");
        if (strOptString7 == null) {
            strOptString7 = "";
        }
        this.i = strOptString7;
        String strOptString8 = params.optString("dynamic_camera_schema", "");
        if (strOptString8 == null) {
            strOptString8 = "";
        }
        this.j = strOptString8;
        boolean z3 = false;
        if (params.optBoolean("has_shopping_cart_authority", true)) {
            z = true;
        } else {
            z = false;
        }
        String str4 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        this.q = str;
        if (!params.optBoolean("is_limited", false)) {
            str4 = "0";
        }
        this.r = str4;
        if (!TextUtils.isEmpty(this.e)) {
            NationalTask nationalTask = (NationalTask) C1564560qhv.LJ(this.e, NationalTask.class);
            this.f3249t = nationalTask;
            if (nationalTask == null) {
                return;
            }
            nationalTask.setMissionId(this.f);
            NationalTask nationalTask2 = this.f3249t;
            if (nationalTask2 != null) {
                nationalTask2.setMissionType(this.g);
            }
            NationalTask nationalTask3 = this.f3249t;
            if (nationalTask3 != null) {
                nationalTask3.setMissionName(this.h);
            }
            NationalTask nationalTask4 = this.f3249t;
            if (nationalTask4 != null) {
                nationalTask4.setHasShoppingCartAuthority(this.q);
            }
            NationalTask nationalTask5 = this.f3249t;
            if (nationalTask5 != null) {
                nationalTask5.setLimited(this.r);
            }
            NationalTask nationalTask6 = this.f3249t;
            if (nationalTask6 != null) {
                nationalTask6.setStarAtlasExtra(this.i);
            }
            if (this.j.length() == 0) {
                NationalTask nationalTask7 = this.f3249t;
                if (nationalTask7 == null || (dynamicCameraSchema = nationalTask7.getDynamicCameraSchema()) == null) {
                    dynamicCameraSchema = "";
                }
                this.j = dynamicCameraSchema;
            }
            String id = nationalTask.getId();
            if (id == null) {
                id = "";
            }
            this.s = id;
            NationalTask nationalTask8 = this.f3249t;
            C701360RWh c701360RWh = null;
            String str5 = null;
            if (nationalTask8 != null && nationalTask8.getLiveRecord() != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.k = z2;
            List<Aweme> duetAwemes = nationalTask.getDuetAwemes();
            if (!C619602Nb.LIZ(duetAwemes)) {
                ArrayList arrayList = new ArrayList();
                if (duetAwemes != null) {
                    for (Aweme aweme : duetAwemes) {
                        if (C20722815wF.LIZIZ.LJFF(new C20690415r1(aweme, "创作者中心"))) {
                            arrayList.add(aweme);
                        }
                    }
                }
                if (!C619602Nb.LIZ(arrayList)) {
                    Context context = getContext();
                    if (context != null) {
                        ICommerceChallengeService iCommerceChallengeServiceLJJ = CommerceChallengeServiceImpl.LJJ();
                        List<Integer> optionalMaterials = nationalTask.getOptionalMaterials();
                        if (optionalMaterials != null) {
                            int size = optionalMaterials.size();
                            int i = 0;
                            while (true) {
                                if (i >= size) {
                                    break;
                                }
                                if (optionalMaterials.get(i).intValue() == 8) {
                                    z3 = true;
                                    break;
                                }
                                i++;
                            }
                        }
                        Boolean boolValueOf = Boolean.valueOf(z3);
                        String str6 = this.c;
                        String str7 = this.s;
                        NationalTask nationalTask9 = this.f3249t;
                        if (nationalTask9 != null && (stickerIds = nationalTask9.getStickerIds()) != null) {
                            str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) stickerIds);
                        } else {
                            str3 = null;
                        }
                        iCommerceChallengeServiceLJJ.LJII(boolValueOf, arrayList, "task_platform", str6, null, str7, str3, null, this.f3249t);
                        iCommerceChallengeServiceLJJ.LIZ(context);
                    }
                } else {
                    LIZIZ();
                }
            } else if (this.k) {
                NationalTask nationalTask10 = this.f3249t;
                if (nationalTask10 != null && (liveRecord = nationalTask10.getLiveRecord()) != null) {
                    String liveUserId = liveRecord.getLiveUserId();
                    if (liveUserId == null) {
                        liveUserId = "";
                    }
                    this.f3248m = liveUserId;
                    String liveStartTime = liveRecord.getLiveStartTime();
                    if (liveStartTime != null) {
                        j = Long.parseLong(liveStartTime);
                    } else {
                        j = 0;
                    }
                    this.n = j;
                    String liveEndTime = liveRecord.getLiveEndTime();
                    if (liveEndTime != null) {
                        j2 = Long.parseLong(liveEndTime);
                    } else {
                        j2 = 0;
                    }
                    this.o = j2;
                    this.p = LiveOuterService.LLLLLLIL().getLive().fetchRoomInfo(0L, this.f3248m, "").subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 107), 39), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(324), 39));
                }
            } else {
                LIZIZ();
            }
            IExternalService.Companion companion = IExternalService.Companion;
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().addNationalTask(C1346810l2i.LIZIZ(this.f3249t));
            IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService();
            AVNationalTask aVNationalTaskLIZIZ = C1346810l2i.LIZIZ(this.f3249t);
            if (aVNationalTaskLIZIZ != null) {
                String id2 = aVNationalTaskLIZIZ.getId();
                List<String> stickerIds2 = aVNationalTaskLIZIZ.getStickerIds();
                if (stickerIds2 != null) {
                    str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) stickerIds2);
                } else {
                    str2 = null;
                }
                List<AVMusic> connectMusic = aVNationalTaskLIZIZ.getConnectMusic();
                if (connectMusic != null) {
                    aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull((List) connectMusic);
                } else {
                    aVMusic = null;
                }
                List<String> mvIds = aVNationalTaskLIZIZ.getMvIds();
                if (mvIds != null) {
                    str5 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) mvIds);
                }
                c701360RWh = new C701360RWh(id2, str2, null, aVMusic, str5, aVNationalTaskLIZIZ.getStickerText(), aVNationalTaskLIZIZ.getChallengeNames(), aVNationalTaskLIZIZ.getMentionedUsers(), aVNationalTaskLIZIZ.getOptionalMaterials());
            }
            iAVPublishServicePublishService.addAVNationalTaskTips(c701360RWh);
        }
    }
}
