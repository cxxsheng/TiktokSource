package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.ui.UploadRecoverPopView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYF, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TYF {
    public static final List<UploadRecoverPopView> LIZ = new ArrayList();

    @JvmStatic
    public static final void LIZ(String creationId) {
        UploadRecoverPopView next;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Iterator<UploadRecoverPopView> it = LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.d, creationId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        UploadRecoverPopView uploadRecoverPopView = next;
        if (uploadRecoverPopView == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(uploadRecoverPopView);
        ((ArrayList) LIZ).remove(uploadRecoverPopView);
    }
}
