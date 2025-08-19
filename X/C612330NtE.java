package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NtE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612330NtE implements InterfaceC20216313wk {
    public static final C612330NtE LIZ = new C612330NtE();

    @Override // X.InterfaceC20216313wk
    public final boolean LIZ(int i, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (ECAppInfoService.INSTANCE.isAweme()) {
            if (i != 3) {
                return false;
            }
            return true;
        }
        if (i < 2 || i >= 5) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20216313wk
    public final void LIZIZ(int i, String tag, String msg) {
        int iMin;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.length() < 4000) {
            return;
        }
        int length = msg.length();
        int i2 = 0;
        while (i2 < length) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) msg, '\n', i2, false, 4, (Object) null);
            if (iIndexOf$default == -1) {
                iIndexOf$default = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf$default, i2 + ReportExperiment.REPORT_RANDOM_MAX);
                Intrinsics.checkNotNullExpressionValue(msg.substring(i2, iMin), "substring(...)");
                if (iMin >= iIndexOf$default) {
                    break;
                } else {
                    i2 = iMin;
                }
            }
            i2 = iMin + 1;
        }
    }
}
