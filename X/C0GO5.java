package X;

import android.app.Activity;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;
import com.ss.android.ugc.aweme.setting.UnifyLoadingTimeConsumingModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0GO5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GO5 {
    public static final /* synthetic */ int LIZ = 0;

    public static CharSequence LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!AigcUgcFusionMainConfig.LIZ()) {
            return msg;
        }
        SpannableString spannableString = new SpannableString(msg);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) msg, "|", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0 || iIndexOf$default > StringsKt__StringsKt.getLastIndex(msg)) {
            return msg;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new RelativeSizeSpan(1.2f), iIndexOf$default, iIndexOf$default + 1, 33);
        return spannableString;
    }

    public static String LIZJ(int i) {
        long j = i;
        if (j >= 60000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((int) (j / 60000));
            sb.append(" 分钟");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(j / 1000);
        sb2.append(" 秒");
        return StringBuilderCache.release(sb2);
    }

    public static void LJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = activity.getString(R.string.__res_0x7f11b489);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
    }

    public static void LIZIZ(Activity activity) {
        Class<? extends Activity> mvChoosePhotoActivityClass;
        Class<? extends Activity> aICreationCreateLoraActivity;
        Class<? extends Activity> aICreationLoraUploadResultActivity;
        Class<? extends Activity> aICreationCreateActivity;
        IActivityNameService iActivityNameServiceClassnameService;
        IActivityNameService iActivityNameServiceClassnameService2;
        IActivityNameService iActivityNameServiceClassnameService3;
        IActivityNameService iActivityNameServiceClassnameService4;
        IActivityNameService iActivityNameServiceClassnameService5;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Activity previousActivity = ActivityStack.getPreviousActivity(activity);
        if (previousActivity == null) {
            return;
        }
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orNull = companion.getOrNull();
        Class<? extends Activity> aICreationMultiLoraChooseActivity = null;
        if (orNull != null && (iActivityNameServiceClassnameService5 = orNull.classnameService()) != null) {
            mvChoosePhotoActivityClass = iActivityNameServiceClassnameService5.getMvChoosePhotoActivityClass();
        } else {
            mvChoosePhotoActivityClass = null;
        }
        IExternalService orNull2 = companion.getOrNull();
        if (orNull2 != null && (iActivityNameServiceClassnameService4 = orNull2.classnameService()) != null) {
            aICreationCreateLoraActivity = iActivityNameServiceClassnameService4.getAICreationCreateLoraActivity();
        } else {
            aICreationCreateLoraActivity = null;
        }
        IExternalService orNull3 = companion.getOrNull();
        if (orNull3 != null && (iActivityNameServiceClassnameService3 = orNull3.classnameService()) != null) {
            aICreationLoraUploadResultActivity = iActivityNameServiceClassnameService3.getAICreationLoraUploadResultActivity();
        } else {
            aICreationLoraUploadResultActivity = null;
        }
        IExternalService orNull4 = companion.getOrNull();
        if (orNull4 != null && (iActivityNameServiceClassnameService2 = orNull4.classnameService()) != null) {
            aICreationCreateActivity = iActivityNameServiceClassnameService2.getAICreationCreateActivity();
        } else {
            aICreationCreateActivity = null;
        }
        IExternalService orNull5 = companion.getOrNull();
        if (orNull5 != null && (iActivityNameServiceClassnameService = orNull5.classnameService()) != null) {
            aICreationMultiLoraChooseActivity = iActivityNameServiceClassnameService.getAICreationMultiLoraChooseActivity();
        }
        Class<?> cls = previousActivity.getClass();
        if (Intrinsics.areEqual(cls, mvChoosePhotoActivityClass)) {
            previousActivity.finish();
            Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
            while (it.hasNext()) {
                Activity activity2 = (Activity) it.next();
                if (Intrinsics.areEqual(activity2.getClass(), aICreationCreateLoraActivity)) {
                    activity2.finish();
                    return;
                }
            }
            return;
        }
        if (Intrinsics.areEqual(cls, aICreationCreateLoraActivity)) {
            previousActivity.finish();
            return;
        }
        if (Intrinsics.areEqual(cls, aICreationLoraUploadResultActivity)) {
            previousActivity.finish();
            Iterator it2 = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
            while (it2.hasNext()) {
                Activity activity3 = (Activity) it2.next();
                if (Intrinsics.areEqual(activity3.getClass(), aICreationLoraUploadResultActivity) || Intrinsics.areEqual(activity3.getClass(), mvChoosePhotoActivityClass) || Intrinsics.areEqual(activity3.getClass(), aICreationCreateLoraActivity)) {
                    activity3.finish();
                    return;
                }
            }
            return;
        }
        if (Intrinsics.areEqual(cls, aICreationCreateActivity)) {
            previousActivity.finish();
        } else {
            if (!Intrinsics.areEqual(cls, aICreationMultiLoraChooseActivity)) {
                return;
            }
            previousActivity.finish();
        }
    }

    public static int LJFF(AigcLivePhotoInfo aigcLivePhotoInfo, Integer num) {
        if (aigcLivePhotoInfo != null && aigcLivePhotoInfo.taskCanGenerateLive()) {
            return aigcLivePhotoInfo.getTaskStatus();
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static UnifyAIGCEditLoadingState LJ(long j, UnifyLoadingTimeConsumingModel loadingConfig) {
        Intrinsics.checkNotNullParameter(loadingConfig, "loadingConfig");
        if (j == -1) {
            return UnifyAIGCEditLoadingState.LOADING_LONG;
        }
        if (0 <= j && j <= loadingConfig.getLowConsuming()) {
            return UnifyAIGCEditLoadingState.LOADING_SHORT;
        }
        long lowConsuming = loadingConfig.getLowConsuming();
        if (j < loadingConfig.getHighConsuming() && lowConsuming <= j) {
            return UnifyAIGCEditLoadingState.LOADING_MEDIUM;
        }
        return UnifyAIGCEditLoadingState.LOADING_LONG;
    }

    public static String LIZLLL(Activity activity, String timeString, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(timeString, "timeString");
        if (!z) {
            i = R.string.__res_0x7f11b4e8;
        } else {
            i = R.string.__res_0x7f11b4e7;
        }
        String string = activity.getString(i, timeString);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
