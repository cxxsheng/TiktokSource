package X;

import bolts.Task;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cIZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010680cIZ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Callable<?> callable) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Task.call(callable, Task.BACKGROUND_EXECUTOR);
    }

    @JvmStatic
    public static final void LIZIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        MainThreadExecutor.INSTANCE.LIZ(0L, runnable);
    }

    @JvmStatic
    public static final void LIZJ(SmartImageView smartImageView, UrlModel urlModel) {
        List<String> urlList;
        if (smartImageView == null) {
            return;
        }
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && urlList.size() > 0) {
            FrescoHelper.LIZJ(smartImageView, urlModel);
        } else {
            FrescoHelper.bindDrawableResource(smartImageView, R.drawable.__res_0x7f084a66);
        }
    }

    @JvmStatic
    public static final void LJ(DmtTextView dmtTextView, String str) {
        if (dmtTextView == null) {
            return;
        }
        if (str != null && str.length() != 0) {
            dmtTextView.setText(str);
            dmtTextView.setVisibility(0);
        } else {
            dmtTextView.setText("");
            dmtTextView.setVisibility(8);
        }
    }

    @JvmStatic
    public static final void LIZLLL(SmartImageView smartImageView, UrlModel urlModel, Function0<Unit> invalidAction) {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(invalidAction, "invalidAction");
        if (smartImageView == null) {
            return;
        }
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && urlList.size() > 0) {
            FrescoHelper.LIZJ(smartImageView, urlModel);
        } else {
            invalidAction.invoke();
        }
    }
}
