package X;

import android.app.Activity;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20727215wx implements InterfaceC20725015wb {
    public AwemeCancelableProgressDialog LIZ;
    public final /* synthetic */ DownloadMutiPicHelper LIZIZ;

    public C20727215wx(DownloadMutiPicHelper downloadMutiPicHelper) {
        this.LIZIZ = downloadMutiPicHelper;
    }

    @Override // X.InterfaceC20725015wb
    public final void onProgress(final float f) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.15wz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeCancelableProgressDialog awemeCancelableProgressDialog = this.LIZ;
                if (awemeCancelableProgressDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
                    awemeCancelableProgressDialog = null;
                }
                awemeCancelableProgressDialog.setProgress((int) (f * 100));
            }
        });
    }

    @Override // X.InterfaceC20725015wb
    public final void LIZ(Activity activity, boolean z) {
        if (activity != null) {
            DownloadMutiPicHelper downloadMutiPicHelper = this.LIZIZ;
            AwemeCancelableProgressDialog awemeCancelableProgressDialog = this.LIZ;
            if (awemeCancelableProgressDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
                awemeCancelableProgressDialog = null;
            }
            downloadMutiPicHelper.getClass();
            DownloadMutiPicHelper.LJIIIZ(awemeCancelableProgressDialog, activity);
            DownloadMutiPicHelper.LJIIJ(activity, z);
        }
    }

    @Override // X.InterfaceC20725015wb
    public final void LIZIZ(Activity activity, final Function0<Unit> cancelAction) {
        Intrinsics.checkNotNullParameter(cancelAction, "cancelAction");
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = this.LIZ;
        AwemeCancelableProgressDialog awemeCancelableProgressDialog2 = null;
        if (awemeCancelableProgressDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
            awemeCancelableProgressDialog = null;
        }
        awemeCancelableProgressDialog.setOnCancelViewListener(new C05CI() { // from class: X.15x3
            @Override // X.C05CI
            public final void LIZ() {
                cancelAction.invoke();
                AwemeCancelableProgressDialog awemeCancelableProgressDialog3 = this.LIZ;
                if (awemeCancelableProgressDialog3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
                    awemeCancelableProgressDialog3 = null;
                }
                awemeCancelableProgressDialog3.dismiss();
            }
        });
        AwemeCancelableProgressDialog awemeCancelableProgressDialog3 = this.LIZ;
        if (awemeCancelableProgressDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
        } else {
            awemeCancelableProgressDialog2 = awemeCancelableProgressDialog3;
        }
        awemeCancelableProgressDialog2.setCancelViewVisible(true, 1.0f, activity);
    }

    @Override // X.InterfaceC20725015wb
    public final void LIZJ(int i, Activity activity) throws Resources.NotFoundException {
        String string;
        Resources resources;
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = null;
        if (activity != null && (resources = activity.getResources()) != null) {
            string = resources.getString(R.string.__res_0x7f11816d);
        } else {
            string = null;
        }
        AwemeCancelableProgressDialog awemeCancelableProgressDialogShow = AwemeCancelableProgressDialog.show(activity, string);
        Intrinsics.checkNotNullExpressionValue(awemeCancelableProgressDialogShow, "show(...)");
        this.LIZ = awemeCancelableProgressDialogShow;
        awemeCancelableProgressDialogShow.setIndeterminate(false);
        AwemeCancelableProgressDialog awemeCancelableProgressDialog2 = this.LIZ;
        if (awemeCancelableProgressDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
        } else {
            awemeCancelableProgressDialog = awemeCancelableProgressDialog2;
        }
        awemeCancelableProgressDialog.setProgress(i);
    }
}
