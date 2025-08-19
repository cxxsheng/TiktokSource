package X;

import X.C1271970j60;
import Y.AConsumerS114S0100000_27;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.AOTRetryExperiment;
import com.ss.android.ugc.aweme.experiment.AOTRetryOptimizeExperiment;
import com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB;
import com.ss.android.ugc.aweme.experiment.OpenDexThresholdExperiment;
import com.ss.android.ugc.aweme.legoImp.dex2oat.AdaptiveDowngradeService;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatRecorder;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils;
import com.ss.android.ugc.aweme.legoImp.dex2oat.ab.LoadDexTimeoutAB;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0j60, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271970j60 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str) {
        if (Intrinsics.areEqual(str, "key_task_retry1_")) {
            if (AOTRetryExperiment.LIZ() != null) {
                return AOTRetryExperiment.LIZ().LIZ();
            }
            return "";
        }
        if (Intrinsics.areEqual(str, "key_task_retry2_") && AOTRetryExperiment.LIZ() != null) {
            return AOTRetryExperiment.LIZ().LIZIZ();
        }
        return "";
    }

    public static boolean LIZJ(final Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        final String str = "key_task_retry2_";
        if (Build.VERSION.SDK_INT >= 24) {
            int i = Dex2oatUtils.LIZ;
            long startUptimeMillis = C997103oM.LIZ.LJJIFFI - Process.getStartUptimeMillis();
            Lazy lazy = LoadDexTimeoutAB.LIZ;
            if (startUptimeMillis >= LoadDexTimeoutAB.LIZ(((Number) OpenDexThresholdExperiment.LIZ.getValue()).longValue()) && 1 != 0) {
                if (((AOTRetryOptimizeExperiment.LIZ() & 1) != 1 || Dex2oatUtils.LIZ == 2) && AOTRetryExperiment.LIZ() != null) {
                    C1271980j61 c1271980j61LIZ = AOTRetryExperiment.LIZ();
                    Intrinsics.checkNotNull(c1271980j61LIZ);
                    if (TextUtils.isEmpty(c1271980j61LIZ.LIZ())) {
                        C1271980j61 c1271980j61LIZ2 = AOTRetryExperiment.LIZ();
                        Intrinsics.checkNotNull(c1271980j61LIZ2);
                        if (TextUtils.isEmpty(c1271980j61LIZ2.LIZIZ())) {
                            return false;
                        }
                    }
                    if (!Dex2oatUtils.LIZIZ) {
                        if ((Dex2oatUtils.LJIIIZ(context, "key_task_aot_") || (AOTRetryOptimizeExperiment.LIZ() & 2) == 2) && !Dex2oatUtils.LJIIIIZZ(context, "key_task_aot_") && !Dex2oatUtils.LJIIIIZZ(context, "key_task_retry1_") && !Dex2oatUtils.LJIIIIZZ(context, "key_task_retry2_")) {
                            if (!Dex2oatUtils.LJIIIZ(context, "key_task_retry1_")) {
                                str = "key_task_retry1_";
                            } else if (Dex2oatUtils.LJIIIZ(context, "key_task_retry2_")) {
                                str = "";
                            }
                            final String strLIZIZ = LIZIZ(str);
                            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strLIZIZ)) {
                                Intrinsics.checkNotNull(strLIZIZ);
                                if (AppMonitor.INSTANCE.isAppBackground() && (AOTRetryOptimizeExperiment.LIZ() & 4) == 4) {
                                    LIZ(context, str, strLIZIZ);
                                    return true;
                                }
                                AppBackgroundSwitchAB.LIZ().observeOn(Schedulers.io()).subscribe(new AConsumerS114S0100000_27((Function1) new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.dex2oat.AOTAsyncRetryTask$executeBackground$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
                                        if (bool.booleanValue() && !Dex2oatUtils.LIZIZ) {
                                            C1271970j60.LIZ(context, str, strLIZIZ);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, 54));
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(Context context, String str, String str2) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(context.getPackageName());
        String strRelease = StringBuilderCache.release(sb);
        Dex2oatUtils.LJIIJJI(context, str);
        int iLIZJ = Dex2oatUtils.LIZJ(strRelease);
        if (AOTRetryOptimizeExperiment.LIZIZ()) {
            iLIZJ = Dex2oatUtils.LIZLLL(iLIZJ, context);
        }
        AdaptiveDowngradeService.LIZJ(iLIZJ, context);
        Dex2oatRecorder.LIZ(iLIZJ);
        C1274630jAI.LIZ(iLIZJ, jCurrentTimeMillis, strRelease);
        Dex2oatUtils.LJIIJ(context, str);
        if (iLIZJ == 1 && AOTRetryExperiment.LIZIZ(2)) {
            String str3 = "key_task_retry1_";
            if (Dex2oatUtils.LJIIIZ(context, "key_task_retry1_")) {
                str3 = "key_task_retry2_";
                if (Dex2oatUtils.LJIIIZ(context, "key_task_retry2_")) {
                    str3 = "";
                }
            }
            String strLIZIZ = LIZIZ(str3);
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(strLIZIZ)) {
                Intrinsics.checkNotNull(strLIZIZ);
                LIZ(context, str3, strLIZIZ);
            }
        }
    }
}
