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
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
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
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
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
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0l2K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346570l2K extends BaseCommonJavaMethod {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public boolean i;
    public boolean j;
    public String k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f3247m;
    public Disposable n;
    public String o;
    public String p;
    public String q;
    public NationalTask r;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0l2J] */
    public final void LJIIIIZZ() {
        Context context;
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        final Activity activity = ViewUtils.getActivity(context);
        final ?? r2 = new Runnable() { // from class: X.0l2J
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
                C1346570l2K c1346570l2K = this.a;
                if (c1346570l2K.h.length() > 0 && !c1346570l2K.i) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    String str3 = this.a.h;
                    if (str3.length() > 0) {
                        Activity activity2 = activity;
                        C2249061Cth.LIZLLL();
                        C2249061Cth.LJFF.LJI(activity2, str3);
                    }
                } else {
                    C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://openRecord");
                    c1440650nU4.LIZLLL("enter_from", this.a.a);
                    c1440650nU4.LIZLLL("shoot_way", "task_platform");
                    c1440650nU4.LIZLLL("recordParam", "task_platform");
                    c1440650nU4.LIZLLL("task_id", this.a.q);
                    c1440650nU4.LIZLLL("has_shopping_cart_authority", this.a.o);
                    c1440650nU4.LIZLLL("is_limited", this.a.p);
                    c1440650nU4.LIZLLL("group", ProfileManager.VERSION);
                    c1440650nU4.LIZLLL("recordOrigin", "jsBridge");
                    NationalTask nationalTask2 = this.a.r;
                    if (nationalTask2 != null && (mvType3 = nationalTask2.getMvType()) != null && mvType3.intValue() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        NationalTask nationalTask3 = this.a.r;
                        if (nationalTask3 != null) {
                            mvType2 = nationalTask3.getMvType();
                        } else {
                            mvType2 = null;
                        }
                        c1440650nU4.LIZLLL("mv_type", String.valueOf(mvType2));
                        NationalTask nationalTask4 = this.a.r;
                        if (nationalTask4 != null && nationalTask4.getMvIds() != null && ((nationalTask = this.a.r) == null || (mvIds4 = nationalTask.getMvIds()) == null || mvIds4.size() != 0)) {
                            NationalTask nationalTask5 = this.a.r;
                            if (nationalTask5 != null && (mvIds3 = nationalTask5.getMvIds()) != null) {
                                str2 = mvIds3.get(0);
                            } else {
                                str2 = null;
                            }
                            c1440650nU4.LIZLLL("mv_id", str2);
                        }
                    } else {
                        NationalTask nationalTask6 = this.a.r;
                        if (nationalTask6 != null && (mvType = nationalTask6.getMvType()) != null) {
                            c1440650nU4.LIZLLL("mv_type", String.valueOf(mvType.intValue()));
                        }
                        NationalTask nationalTask7 = this.a.r;
                        if (nationalTask7 != null) {
                            mvIds = nationalTask7.getMvIds();
                        } else {
                            mvIds = null;
                        }
                        if (!C410370FwG.LIZ(mvIds)) {
                            NationalTask nationalTask8 = this.a.r;
                            if (nationalTask8 != null && (mvIds2 = nationalTask8.getMvIds()) != null) {
                                str = mvIds2.get(0);
                            } else {
                                str = null;
                            }
                            c1440650nU4.LIZLLL("mv_id", str);
                        }
                    }
                    if (this.a.i) {
                        c1440650nU4.LIZLLL("enter_choose_type", ProfileManager.VERSION);
                    }
                    NationalTask nationalTask9 = this.a.r;
                    if (nationalTask9 != null && (dynamicCommerceCameraLynxChannel = nationalTask9.getDynamicCommerceCameraLynxChannel()) != null && !TextUtils.isEmpty(dynamicCommerceCameraLynxChannel)) {
                        c1440650nU4.LIZLLL("dynamic_recorder_lynx_channel", dynamicCommerceCameraLynxChannel);
                    }
                    NationalTask nationalTask10 = this.a.r;
                    if (nationalTask10 != null && (flashId = nationalTask10.getFlashId()) != null && flashId.length() > 0) {
                        c1440650nU4.LIZIZ("is_quick_flash", 1);
                        c1440650nU4.LIZLLL("flash_mob_id", flashId);
                    }
                    c1440650nU4.LIZLLL("shoot_enter_from", this.a.b);
                    c1440650nU4.LIZLLL("type", "use_challenge");
                    C1346570l2K c1346570l2K2 = this.a;
                    String strLJ = c1440650nU4.LJ();
                    Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
                    c1346570l2K2.LJIIIZ(strLJ);
                }
                C1346570l2K c1346570l2K3 = this.a;
                String str4 = c1346570l2K3.q;
                String str5 = c1346570l2K3.a;
                NationalTask nationalTask11 = c1346570l2K3.r;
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
                eventMapBuilderNewBuilder.appendParam("shoot_way", c1346570l2K3.b);
                eventMapBuilderNewBuilder.appendParam("enter_from", str5);
                eventMapBuilderNewBuilder.appendParam("creation_id", string);
                eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilderNewBuilder.builder());
                C1346570l2K c1346570l2K4 = this.a;
                c1346570l2K4.getClass();
                ICommercializeGlueService iCommercializeGlueServiceLJJIFFI = CommercializeGlueService.LJJIFFI();
                if (iCommercializeGlueServiceLJJIFFI != null) {
                    iCommercializeGlueServiceLJJIFFI.LJI(c1346570l2K4.r, null);
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StartMissionMethod_goToShoot");
        transmitHandler.post(new Runnable() { // from class: X.0l2N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r2.run();
            }
        });
    }

    public C1346570l2K(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.k = "";
        this.o = ProfileManager.VERSION;
        this.p = "0";
        this.q = "";
    }

    public final void LJIIIZ(String openUrl) {
        Context context;
        Activity activity;
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        try {
            WeakReference<Context> weakReference = this.mContextRef;
            Context applicationContext = null;
            if (weakReference != null) {
                context = weakReference.get();
            } else {
                context = null;
            }
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                if ((activity instanceof AbsActivity) && !((AbsActivity) activity).isActive()) {
                    return;
                }
                if (this.j) {
                    String string = activity.getResources().getString(R.string.__res_0x7f116146);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Context context2 = this.mContextRef.get();
                    if (context2 != null) {
                        applicationContext = context2.getApplicationContext();
                    }
                    DmtToast.makeNegativeToast(applicationContext, string).show();
                }
                Logger.debug();
                C811950VmQ.LIZ().startAdsAppActivity(activity, openUrl);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.sta62", "opsc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws NumberFormatException {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        boolean z;
        String str;
        boolean z2;
        LiveRecord liveRecord;
        long j;
        long j2;
        String str2;
        AVMusic aVMusic;
        Context context;
        String str3;
        List<String> stickerIds;
        NationalTask nationalTask;
        String dynamicActivityInfo;
        String dynamicCameraSchema;
        if (jSONObject == null || (strOptString = jSONObject.optString("enter_from", "")) == null) {
            strOptString = "";
        }
        this.a = strOptString;
        if (jSONObject == null || (strOptString2 = jSONObject.optString("shoot_way", "")) == null) {
            strOptString2 = "";
        }
        this.b = strOptString2;
        if (jSONObject == null || (strOptString3 = jSONObject.optString("mission", "")) == null) {
            strOptString3 = "";
        }
        this.c = strOptString3;
        if (jSONObject == null || (strOptString4 = jSONObject.optString("mission_id", "")) == null) {
            strOptString4 = "";
        }
        this.d = strOptString4;
        if (jSONObject == null || (strOptString5 = jSONObject.optString("mission_type", "")) == null) {
            strOptString5 = "";
        }
        this.e = strOptString5;
        if (jSONObject == null || (strOptString6 = jSONObject.optString("mission_name", "")) == null) {
            strOptString6 = "";
        }
        this.f = strOptString6;
        if (jSONObject == null || (strOptString7 = jSONObject.optString("star_atlas_extra", "")) == null) {
            strOptString7 = "";
        }
        this.g = strOptString7;
        if (jSONObject == null || (strOptString8 = jSONObject.optString("dynamic_camera_schema", "")) == null) {
            strOptString8 = "";
        }
        this.h = strOptString8;
        boolean z3 = false;
        if (jSONObject != null && jSONObject.optBoolean("has_shopping_cart_authority", true)) {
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
        this.o = str;
        if (jSONObject == null || !jSONObject.optBoolean("is_limited", false)) {
            str4 = "0";
        }
        this.p = str4;
        if (!TextUtils.isEmpty(this.c)) {
            NationalTask nationalTask2 = (NationalTask) C1564560qhv.LJ(this.c, NationalTask.class);
            this.r = nationalTask2;
            if (nationalTask2 == null) {
                return;
            }
            nationalTask2.setMissionId(this.d);
            NationalTask nationalTask3 = this.r;
            if (nationalTask3 != null) {
                nationalTask3.setMissionType(this.e);
            }
            NationalTask nationalTask4 = this.r;
            if (nationalTask4 != null) {
                nationalTask4.setMissionName(this.f);
            }
            NationalTask nationalTask5 = this.r;
            if (nationalTask5 != null) {
                nationalTask5.setHasShoppingCartAuthority(this.o);
            }
            NationalTask nationalTask6 = this.r;
            if (nationalTask6 != null) {
                nationalTask6.setLimited(this.p);
            }
            NationalTask nationalTask7 = this.r;
            if (nationalTask7 != null) {
                nationalTask7.setStarAtlasExtra(this.g);
            }
            if (this.h.length() == 0) {
                NationalTask nationalTask8 = this.r;
                if (nationalTask8 == null || (dynamicCameraSchema = nationalTask8.getDynamicCameraSchema()) == null) {
                    dynamicCameraSchema = "";
                }
                this.h = dynamicCameraSchema;
            }
            String id = nationalTask2.getId();
            if (id == null) {
                id = "";
            }
            this.q = id;
            NationalTask nationalTask9 = this.r;
            C701360RWh c701360RWh = null;
            String str5 = null;
            if (nationalTask9 != null && nationalTask9.getLiveRecord() != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.i = z2;
            List<Aweme> duetAwemes = nationalTask2.getDuetAwemes();
            if (!this.i && ((this.h.length() <= 0 || this.i) && (nationalTask = this.r) != null && (dynamicActivityInfo = nationalTask.getDynamicActivityInfo()) != null)) {
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).dynamicRecordService().fetchActivityInfo(dynamicActivityInfo);
            }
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
                    WeakReference<Context> weakReference = this.mContextRef;
                    if (weakReference != null && (context = weakReference.get()) != null) {
                        ICommerceChallengeService iCommerceChallengeServiceLJJ = CommerceChallengeServiceImpl.LJJ();
                        List<Integer> optionalMaterials = nationalTask2.getOptionalMaterials();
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
                        String str6 = this.a;
                        String str7 = this.q;
                        NationalTask nationalTask10 = this.r;
                        if (nationalTask10 != null && (stickerIds = nationalTask10.getStickerIds()) != null) {
                            str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) stickerIds);
                        } else {
                            str3 = null;
                        }
                        iCommerceChallengeServiceLJJ.LJII(boolValueOf, arrayList, "task_platform", str6, null, str7, str3, null, this.r);
                        iCommerceChallengeServiceLJJ.LIZ(context);
                    } else {
                        return;
                    }
                } else {
                    LJIIIIZZ();
                }
            } else if (this.i) {
                NationalTask nationalTask11 = this.r;
                if (nationalTask11 != null && (liveRecord = nationalTask11.getLiveRecord()) != null) {
                    String liveUserId = liveRecord.getLiveUserId();
                    if (liveUserId == null) {
                        liveUserId = "";
                    }
                    this.k = liveUserId;
                    String liveStartTime = liveRecord.getLiveStartTime();
                    if (liveStartTime != null) {
                        j = Long.parseLong(liveStartTime);
                    } else {
                        j = 0;
                    }
                    this.l = j;
                    String liveEndTime = liveRecord.getLiveEndTime();
                    if (liveEndTime != null) {
                        j2 = Long.parseLong(liveEndTime);
                    } else {
                        j2 = 0;
                    }
                    this.f3247m = j2;
                    this.n = LiveOuterService.LLLLLLIL().getLive().fetchRoomInfo(0L, this.k, "").subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 106), 39), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(323), 39));
                }
            } else {
                LJIIIIZZ();
            }
            IExternalService.Companion companion = IExternalService.Companion;
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().addNationalTask(C1346810l2i.LIZIZ(this.r));
            IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService();
            AVNationalTask aVNationalTaskLIZIZ = C1346810l2i.LIZIZ(this.r);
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
