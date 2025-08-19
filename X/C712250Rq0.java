package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712250Rq0 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static boolean LIZJ(FragmentActivity fragmentActivity) {
        String string;
        Intent intent;
        Bundle extras;
        if (!LIZLLL(fragmentActivity)) {
            if (LIZ()) {
                if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (extras = intent.getExtras()) != null) {
                    string = extras.getString("individual_page");
                } else {
                    string = null;
                }
                if (!Intrinsics.areEqual(string, "true")) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZLLL(FragmentActivity fragmentActivity) {
        String string;
        Intent intent;
        Bundle extras;
        if (LIZIZ()) {
            if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (extras = intent.getExtras()) != null) {
                string = extras.getString("individual_page");
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "true")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
