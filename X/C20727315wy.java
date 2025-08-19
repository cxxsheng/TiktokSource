package X;

import android.app.Activity;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20727315wy implements InterfaceC20725015wb {
    public AwemeCancelableProgressDialog LIZ;
    public final /* synthetic */ DownloadMutiPicHelper LIZIZ;

    public C20727315wy(DownloadMutiPicHelper downloadMutiPicHelper) {
        this.LIZIZ = downloadMutiPicHelper;
    }

    @Override // X.InterfaceC20725015wb
    public final void onProgress(float f) {
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = this.LIZ;
        if (awemeCancelableProgressDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
            awemeCancelableProgressDialog = null;
        }
        awemeCancelableProgressDialog.setProgress((int) f);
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
    public final void LIZJ(int i, Activity activity) throws Resources.NotFoundException {
        String string;
        Resources resources;
        if (activity != null && (resources = activity.getResources()) != null) {
            string = resources.getString(R.string.__res_0x7f11816d);
        } else {
            string = null;
        }
        AwemeCancelableProgressDialog awemeCancelableProgressDialogShow = AwemeCancelableProgressDialog.show(activity, string);
        Intrinsics.checkNotNullExpressionValue(awemeCancelableProgressDialogShow, "show(...)");
        this.LIZ = awemeCancelableProgressDialogShow;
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
        awemeCancelableProgressDialog.setCancelViewVisible(true, 1.0f, activity);
        AwemeCancelableProgressDialog awemeCancelableProgressDialog3 = this.LIZ;
        if (awemeCancelableProgressDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
        } else {
            awemeCancelableProgressDialog2 = awemeCancelableProgressDialog3;
        }
        awemeCancelableProgressDialog2.setOnCancelViewListener(new C05CI() { // from class: X.15x2
            @Override // X.C05CI
            public final void LIZ() {
                cancelAction.invoke();
                AwemeCancelableProgressDialog awemeCancelableProgressDialog4 = this.LIZ;
                if (awemeCancelableProgressDialog4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
                    awemeCancelableProgressDialog4 = null;
                }
                awemeCancelableProgressDialog4.dismiss();
            }
        });
    }
}
