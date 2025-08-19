package X;

import Y.ACListenerS545S0100000_18;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.PublishPreCheckResult;
import com.ss.android.ugc.aweme.shortvideo.UploaderService;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDialogType;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEW, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEW {
    public static final void LIZIZ(String str) {
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckServerPrePost ");
        sb.append(str);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }

    public static final void LIZ(final Context context, final Function0 goon, Function0 showLoading, final Function0 hideLoading, final Function0 saveDraft) {
        C0TKF publishDialogManager = C0TKF.LIZ;
        Intrinsics.checkNotNullParameter(publishDialogManager, "publishDialogManager");
        Intrinsics.checkNotNullParameter(goon, "goon");
        Intrinsics.checkNotNullParameter(showLoading, "showLoading");
        Intrinsics.checkNotNullParameter(hideLoading, "hideLoading");
        Intrinsics.checkNotNullParameter(saveDraft, "saveDraft");
        if (context == null) {
            LIZIZ("null context");
            goon.invoke();
            return;
        }
        final int intValue = SettingsManager.getInstance().getIntValue("pre_post_check_type", 0);
        final int intValue2 = SettingsManager.getInstance().getIntValue("pre_post_check_freq_limit", -1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Setting prePostCheckType:");
        sb.append(intValue);
        sb.append(" prePostCheckFreqLimit:");
        sb.append(intValue2);
        LIZIZ(StringBuilderCache.release(sb));
        if (intValue == 0) {
            goon.invoke();
        } else {
            showLoading.invoke();
            Futures.addCallback(UploaderService.LIZIZ(intValue, intValue2), new FutureCallback<PublishPreCheckResult>() { // from class: X.0TEV
                public final /* synthetic */ C0TKF LIZLLL = C0TKF.LIZ;

                @Override // com.google.common.util.concurrent.FutureCallback
                public final void onFailure(Throwable th) {
                    C0TEW.LIZIZ("request Failed");
                    hideLoading.invoke();
                    goon.invoke();
                }

                @Override // com.google.common.util.concurrent.FutureCallback
                public final void onSuccess(PublishPreCheckResult publishPreCheckResult) {
                    PublishPreCheckResult publishPreCheckResult2 = publishPreCheckResult;
                    hideLoading.invoke();
                    if (publishPreCheckResult2 == null) {
                        C0TEW.LIZIZ("null result");
                        goon.invoke();
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Success isPass:");
                    sb2.append(publishPreCheckResult2.isPassed());
                    sb2.append(" status_code:");
                    sb2.append(publishPreCheckResult2.status_code);
                    C0TEW.LIZIZ(StringBuilderCache.release(sb2));
                    if (publishPreCheckResult2.status_code == 0 && Intrinsics.areEqual(publishPreCheckResult2.isPassed(), Boolean.FALSE)) {
                        Context context2 = context;
                        String reasonBody = publishPreCheckResult2.getReasonBody();
                        if (reasonBody == null || reasonBody.length() == 0) {
                            reasonBody = context2.getString(R.string.__res_0x7f116b70);
                            Intrinsics.checkNotNull(reasonBody);
                        }
                        Context context3 = context;
                        String reasonTitle = publishPreCheckResult2.getReasonTitle();
                        if (reasonTitle == null || reasonTitle.length() == 0) {
                            reasonTitle = context3.getString(R.string.__res_0x7f116b71);
                            Intrinsics.checkNotNull(reasonTitle);
                        }
                        if (!TextUtils.isEmpty(reasonBody) && !TextUtils.isEmpty(reasonTitle)) {
                            Context context4 = context;
                            C1DRD c1drd = new C1DRD();
                            Context context5 = context;
                            Function0<Unit> function0 = saveDraft;
                            final int i = intValue;
                            final int i2 = intValue2;
                            C2260271DSc c2260271DSc = c1drd.LIZ;
                            c2260271DSc.LIZ = reasonBody;
                            c2260271DSc.LIZIZ = reasonTitle;
                            c1drd.LIZIZ(context5.getString(R.string.__res_0x7f116b6e), new ACListenerS545S0100000_18(function0, 7));
                            c1drd.LIZ(context5.getString(R.string.__res_0x7f116b6f), new DialogInterface.OnClickListener() { // from class: X.0TCV
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i3) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("SC T:");
                                    sb3.append(i);
                                    sb3.append(" L:");
                                    sb3.append(i2);
                                    RuntimeBehaviorManager.LIZ(StringBuilderCache.release(sb3));
                                }
                            });
                            C2260271DSc c2260271DSc2 = c1drd.LIZ;
                            c2260271DSc2.LJIILL = true;
                            c2260271DSc2.LJIILLIIL = false;
                            CreativeStyleDialogFactory.LIZ(context4, 1801, c1drd).show();
                            C0TKF c0tkf = this.LIZLLL;
                            PublishDialogType publishDialogType = PublishDialogType.POST_FREQUENCY_LIMIT_DIALOG;
                            c0tkf.getClass();
                            C0TKF.LIZIZ = publishDialogType;
                            return;
                        }
                        goon.invoke();
                        return;
                    }
                    goon.invoke();
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }
}
