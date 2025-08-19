package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795400V1z {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final Drawable LIZ(Context context, Aweme aweme) {
        T drawable;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C814680Vqp.LIZ(aweme)) {
            return ContextCompat.getDrawable(context, R.drawable.__res_0x7f08149d);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (C192240102p.LIZ(aweme)) {
                drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0812d3);
            } else {
                drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0841eb);
            }
            callResult.value = drawable;
        }
        return (Drawable) callScope.getCallResult().value;
    }
}
