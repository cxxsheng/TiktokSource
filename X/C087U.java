package X;

import android.os.SystemClock;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087U, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087U extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public boolean a;
    public long b;
    public String c = "";

    public final void Yk1() {
        if (!this.a && this.b > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            String enterFrom = this.c;
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("qr_code_new_style", 1);
            eventMapBuilderNewBuilder.appendParam("load_from_cache", 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_first_frame", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.logic.QRCodeMonitor", "com.ss.android.ugc.aweme.qrcode.logic.QRCodeMonitor", "mobQRCodeFirstFrame", "(Ljava/lang/String;JI)V", ProfileManager.VERSION);
        }
        this.a = true;
    }
}
