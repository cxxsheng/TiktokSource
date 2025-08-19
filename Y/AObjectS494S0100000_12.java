package Y;

import O.O;
import X.C1751100vYn;
import X.C1754050vdY;
import X.C1859560yNj;
import X.C2317371Fga;
import X.C535150Ks2;
import X.C540020Kzt;
import X.C756900Tfp;
import Y.AObjectS327S0200000_12;
import Y.AObjectS494S0100000_12;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.reflect.TypeToken;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.dynamic.network.api.PreloadImageApi;
import com.ss.android.ugc.dynamic.preload.ResourcePreloader;
import com.ss.android.ugc.dynamic.ui.DynamicRecordPermissionActivity;
import com.ss.android.ugc.dynamic.utils.DynamicToolsHelperKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class AObjectS494S0100000_12 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            default:
                return null;
        }
    }

    public static final Object invoke$11(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        ((DynamicRecordPermissionActivity) aObjectS494S0100000_12.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        ((DynamicRecordPermissionActivity) aObjectS494S0100000_12.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        ((DynamicRecordPermissionActivity) aObjectS494S0100000_12.l0).w4(null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$16(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        ((DynamicRecordPermissionActivity) aObjectS494S0100000_12.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        MobClickCombiner.onEvent(((C540020Kzt) aObjectS494S0100000_12.l0).LIZJ, "live_image_popup", "cancel");
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        MobClickCombiner.onEvent(((C540020Kzt) aObjectS494S0100000_12.l0).LIZJ, "live_image_popup", "cancel");
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        MobClickCombiner.onEvent(((C540020Kzt) aObjectS494S0100000_12.l0).LIZJ, "live_image_popup", "cancel");
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        ((Runnable) aObjectS494S0100000_12.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        ((C1751100vYn) aObjectS494S0100000_12.l0).LJIIIZ = true;
        IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "onAudioKitPluginLoaded", null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        DynamicRecordPermissionActivity dynamicRecordPermissionActivity = (DynamicRecordPermissionActivity) aObjectS494S0100000_12.l0;
        CreativeMonitorExperiment.LJII("ic_permission_apply_android", new AObjectS303S0100000_12(dynamicRecordPermissionActivity.getIntent(), 26));
        dynamicRecordPermissionActivity.finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        DynamicRecordPermissionActivity dynamicRecordPermissionActivity = (DynamicRecordPermissionActivity) aObjectS494S0100000_12.l0;
        DynamicToolsHelperKt.LIZIZ(false, dynamicRecordPermissionActivity, dynamicRecordPermissionActivity.getIntent(), new AObjectS303S0100000_12(dynamicRecordPermissionActivity, 25), new AObjectS494S0100000_12(dynamicRecordPermissionActivity, 11));
        return Unit.INSTANCE;
    }

    public static final Object invoke$17(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        Pair pair = (Pair) aObjectS494S0100000_12.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("文件被删除，草稿无法恢复，文件路径：");
        sb.append((String) pair.getSecond());
        StringBuilderCache.release(sb);
        Lazy lazy = DraftMonitorLog.LJ;
        return null;
    }

    public static final Object invoke$1(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel = (RipsSessionListMsgReadStateViewModel) aObjectS494S0100000_12.l0;
        try {
            String strLJIIJJI = GsonUtil.LJIIJJI(ripsSessionListMsgReadStateViewModel.b);
            IMLog.LIZ(O.C("yyyyyyyyyyy set cacheStr ", strLJIIJJI));
            C1754050vdY.LJ().LIZ.storeString("SessionReadStateCache", strLJIIJJI);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.RipsSessionListMsgReadStateViewModel", "lambda$onSessionListFragmentStop$1", "java/lang/Exception", ProfileManager.VERSION);
            ripsSessionListMsgReadStateViewModel.l = false;
            return null;
        }
    }

    public static final Object invoke$2(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        final RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel = (RipsSessionListMsgReadStateViewModel) aObjectS494S0100000_12.l0;
        ripsSessionListMsgReadStateViewModel.getClass();
        try {
            ConcurrentHashMap<String, C1859560yNj> concurrentHashMap = (ConcurrentHashMap) GsonUtil.LJIIIIZZ(C1754050vdY.LJ().LIZ.getString("SessionReadStateCache", ""), new TypeToken<ConcurrentHashMap<String, C1859560yNj>>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel.1
            }.getType());
            if (concurrentHashMap != null && ripsSessionListMsgReadStateViewModel.l) {
                ripsSessionListMsgReadStateViewModel.b = concurrentHashMap;
                return null;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.RipsSessionListMsgReadStateViewModel", "lambda$onSessionListFragmentCreate$0", "java/lang/Exception", ProfileManager.VERSION);
            ripsSessionListMsgReadStateViewModel.l = false;
            return null;
        }
    }

    public static final Object invoke$4(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        C540020Kzt c540020Kzt = (C540020Kzt) aObjectS494S0100000_12.l0;
        if (TextUtils.isEmpty(c540020Kzt.LJFF)) {
            DmtToast.makeNegativeToast(c540020Kzt.LIZJ, R.string.__res_0x7f1177ce).show();
            CrashlyticsWrapper.logException(new Exception("SD card 不可用"));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        C540020Kzt c540020Kzt = (C540020Kzt) aObjectS494S0100000_12.l0;
        if (TextUtils.isEmpty(c540020Kzt.LJFF)) {
            DmtToast.makeNegativeToast(c540020Kzt.LIZJ, R.string.__res_0x7f1177ce).show();
            CrashlyticsWrapper.logException(new Exception("SD card 不可用"));
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        C540020Kzt c540020Kzt = (C540020Kzt) aObjectS494S0100000_12.l0;
        if (TextUtils.isEmpty(c540020Kzt.LJFF)) {
            DmtToast.makeNegativeToast(c540020Kzt.LIZJ, R.string.__res_0x7f1177ce).show();
            CrashlyticsWrapper.logException(new Exception("SD card 不可用"));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS494S0100000_12 aObjectS494S0100000_12) {
        final DynamicRecordPermissionActivity dynamicRecordPermissionActivity = (DynamicRecordPermissionActivity) aObjectS494S0100000_12.l0;
        int i = dynamicRecordPermissionActivity.k;
        if (i == 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("storage");
            arrayList.add("android.permission.RECORD_AUDIO");
            arrayList.add("android.permission.CAMERA");
            C535150Ks2.LIZ(new AObjectS494S0100000_12(dynamicRecordPermissionActivity, 13), dynamicRecordPermissionActivity, arrayList, 6, new AObjectS494S0100000_12(dynamicRecordPermissionActivity, 14));
        } else if (i == 1) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("storage");
            arrayList2.add("android.permission.CAMERA");
            C535150Ks2.LIZ(new AObjectS494S0100000_12(dynamicRecordPermissionActivity, 15), dynamicRecordPermissionActivity, arrayList2, 5, new AObjectS494S0100000_12(dynamicRecordPermissionActivity, 16));
        } else if (i == 2) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            DynamicToolsHelperKt.LIZIZ(true, dynamicRecordPermissionActivity, dynamicRecordPermissionActivity.getIntent(), new Function1() { // from class: X.0Ks4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    PreloadImageApi.Resource resource;
                    DynamicRecordPermissionActivity dynamicRecordPermissionActivity2 = dynamicRecordPermissionActivity;
                    long j = jElapsedRealtime;
                    List list = (List) obj;
                    dynamicRecordPermissionActivity2.getClass();
                    CreativeMonitorExperiment.LJII("ic_activity_info_request", new C535190Ks6(SystemClock.elapsedRealtime() - j, 0, dynamicRecordPermissionActivity2.getIntent()));
                    Iterator it = list.iterator();
                    String str = null;
                    ActivityInfoApi.ActivityInfo activityInfo = null;
                    while (true) {
                        if (it.hasNext()) {
                            Bundle bundle = (Bundle) it.next();
                            if (activityInfo != null) {
                                break;
                            }
                            activityInfo = (ActivityInfoApi.ActivityInfo) bundle.getParcelable("activity_info");
                        } else if (activityInfo != null) {
                            break;
                        }
                    }
                    ActivityInfoApi.CommonConfig commonConfig = activityInfo.getCommonConfig();
                    if (commonConfig != null) {
                        resource = commonConfig.getResource();
                        List<String> urlPrefixList = commonConfig.getUrlPrefixList();
                        if (urlPrefixList != null) {
                            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlPrefixList);
                        }
                    } else {
                        resource = null;
                    }
                    ResourcePreloader.LIZ(resource, str);
                    C535150Ks2.LIZ(new AObjectS327S0200000_12(list, dynamicRecordPermissionActivity2, 1), dynamicRecordPermissionActivity2, C535150Ks2.LIZLLL(activityInfo), 10, new AObjectS494S0100000_12(dynamicRecordPermissionActivity2, 10));
                    return Unit.INSTANCE;
                }
            }, new Function0() { // from class: X.0Ks5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    DynamicRecordPermissionActivity dynamicRecordPermissionActivity2 = dynamicRecordPermissionActivity;
                    long j = jElapsedRealtime;
                    dynamicRecordPermissionActivity2.getClass();
                    CreativeMonitorExperiment.LJII("ic_activity_info_request", new C535190Ks6(SystemClock.elapsedRealtime() - j, 1, dynamicRecordPermissionActivity2.getIntent()));
                    dynamicRecordPermissionActivity2.finish();
                    return Unit.INSTANCE;
                }
            });
        } else if (i == 3) {
            String stringExtra = dynamicRecordPermissionActivity.getIntent().getStringExtra("dynamic_router_schema");
            C2317371Fga.LJJI.fetchActivityInfo(stringExtra);
            dynamicRecordPermissionActivity.getIntent().putExtra("dynamic_record_activity_info", stringExtra);
            C756900Tfp.LIZ().LJIL(dynamicRecordPermissionActivity, dynamicRecordPermissionActivity.getIntent());
            C756900Tfp.LIZ().LJJIJIIJI(dynamicRecordPermissionActivity, dynamicRecordPermissionActivity.getIntent());
        }
        return Unit.INSTANCE;
    }

    public AObjectS494S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AObjectS494S0100000_12(Context context, Pair pair, int i) {
        this.$t = i;
        this.l0 = pair;
    }
}
