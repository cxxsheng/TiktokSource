package X;

import com.bytedance.ies.abmock.SettingsManager;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T5H, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T5H {
    public final ConcurrentLinkedQueue<String> LIZ;
    public final int LIZIZ;

    public C0T5H(String publishId, String shootWay) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.LIZ = new ConcurrentLinkedQueue<>();
        this.LIZIZ = SettingsManager.getInstance().getIntValue("upload_status_report_gap_s_setting", 15);
    }
}
