package X;

import android.text.TextUtils;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECReplayScrollProductCardViewModel;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEQ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OEQ {
    public static final /* synthetic */ int LIZ = 0;

    public static ECLogService.ECLogger LIZJ() {
        return ECLogService.INSTANCE.tag("EC_LIVE_REPLAY");
    }

    public static boolean LIZIZ(String str) {
        return TextUtils.equals(str, "live_fragment_replay");
    }

    public static AbsECScrollProductCardBaseVideModel LIZ(QContext qContext, String str, ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (LIZIZ(str)) {
            return (AbsECScrollProductCardBaseVideModel) C616560O0d.LIZ(qContext, ECReplayScrollProductCardViewModel.class, factory);
        }
        return (AbsECScrollProductCardBaseVideModel) C616560O0d.LIZ(qContext, ECScrollProductCardViewModel.class, factory);
    }
}
