package X;

import android.content.Context;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1844300xz7 {
    public final Context LIZ;
    public SharePackage LIZIZ;
    public final ITipParams LIZJ;

    public C1844300xz7(Context context, SharePackage sharePackage, ITipParams iTipParams, int i) {
        String leaveMsg;
        if ((i & 4) != 0) {
            leaveMsg = "";
        } else {
            leaveMsg = null;
        }
        iTipParams = (i & 8) != 0 ? null : iTipParams;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(leaveMsg, "leaveMsg");
        this.LIZ = context;
        this.LIZIZ = sharePackage;
        this.LIZJ = iTipParams;
    }
}
