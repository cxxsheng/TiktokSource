package X;

import android.content.Context;
import com.ss.android.ugc.aweme.emoji.experiment.FixZoomsModeEmojiExp;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741200vIp {
    public static final Context LIZ(Context context) {
        Context contextLIZJ;
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (((Boolean) FixZoomsModeEmojiExp.LIZ.getValue()).booleanValue() && (contextLIZJ = IMInternalProxy.get().getUtilService().LIZJ(context)) != null) {
            return contextLIZJ;
        }
        return context;
    }
}
