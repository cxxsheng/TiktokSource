package X;

import android.app.Activity;
import android.content.res.Resources;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15x6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20728115x6 implements InterfaceC20725015wb {
    public AwemeCancelableProgressDialog LIZ;
    public boolean LIZIZ;

    @Override // X.InterfaceC20725015wb
    public final void onProgress(final float f) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.15x9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20728115x6 c20728115x6 = this.a;
                AwemeCancelableProgressDialog awemeCancelableProgressDialog = null;
                if (c20728115x6.LIZIZ) {
                    AwemeCancelableProgressDialog awemeCancelableProgressDialog2 = c20728115x6.LIZ;
                    if (awemeCancelableProgressDialog2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
                    } else {
                        awemeCancelableProgressDialog = awemeCancelableProgressDialog2;
                    }
                    awemeCancelableProgressDialog.setProgress((int) f);
                    return;
                }
                AwemeCancelableProgressDialog awemeCancelableProgressDialog3 = c20728115x6.LIZ;
                if (awemeCancelableProgressDialog3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
                } else {
                    awemeCancelableProgressDialog = awemeCancelableProgressDialog3;
                }
                awemeCancelableProgressDialog.setProgress((int) (f * 100));
            }
        });
    }

    @Override // X.InterfaceC20725015wb
    public final void LIZ(final Activity activity, final boolean z) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.15x7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity2 = activity;
                if (activity2 != null) {
                    C20728115x6 c20728115x6 = this;
                    if (!activity2.isFinishing()) {
                        AwemeCancelableProgressDialog awemeCancelableProgressDialog = c20728115x6.LIZ;
                        AwemeCancelableProgressDialog awemeCancelableProgressDialog2 = null;
                        if (awemeCancelableProgressDialog == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
                            awemeCancelableProgressDialog = null;
                        }
                        if (awemeCancelableProgressDialog.isShowing()) {
                            AwemeCancelableProgressDialog awemeCancelableProgressDialog3 = c20728115x6.LIZ;
                            if (awemeCancelableProgressDialog3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
                            } else {
                                awemeCancelableProgressDialog2 = awemeCancelableProgressDialog3;
                            }
                            awemeCancelableProgressDialog2.dismiss();
                        }
                    }
                }
                if (z) {
                    DuxToast.showToast(ActivityStack.getTopActivity(), R.string.__res_0x7f1188b0, 0);
                } else {
                    DuxToast.showToast(ActivityStack.getTopActivity(), R.string.__res_0x7f1188ae, 0);
                }
            }
        });
    }

    @Override // X.InterfaceC20725015wb
    public final void LIZIZ(final Activity activity, final Function0<Unit> cancelAction) {
        Intrinsics.checkNotNullParameter(cancelAction, "cancelAction");
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = this.LIZ;
        AwemeCancelableProgressDialog awemeCancelableProgressDialog2 = null;
        if (awemeCancelableProgressDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
            awemeCancelableProgressDialog = null;
        }
        awemeCancelableProgressDialog.setOnCancelViewListener(new C05CI() { // from class: X.15x8
            @Override // X.C05CI
            public final void LIZ() {
                cancelAction.invoke();
                AwemeCancelableProgressDialog awemeCancelableProgressDialog3 = this.LIZ;
                if (awemeCancelableProgressDialog3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
                    awemeCancelableProgressDialog3 = null;
                }
                awemeCancelableProgressDialog3.dismiss();
                if (this.LIZIZ) {
                    DuxToast.showToast(activity, R.string.__res_0x7f1188ae, 0);
                }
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
            string = resources.getString(R.string.__res_0x7f1188af);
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
            awemeCancelableProgressDialog2 = null;
        }
        awemeCancelableProgressDialog2.setProgress(i);
        AwemeCancelableProgressDialog awemeCancelableProgressDialog3 = this.LIZ;
        if (awemeCancelableProgressDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressDialog");
        } else {
            awemeCancelableProgressDialog = awemeCancelableProgressDialog3;
        }
        C05PQ.LIZ(awemeCancelableProgressDialog);
    }
}
