package X;

import android.text.TextUtils;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.util.concurrent.Callable;

/* renamed from: X.15xI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class CallableC20729315xI implements Callable<Void> {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ C20728915xE c;

    @Override // java.util.concurrent.Callable
    public final Void call() {
        String fileType = UGFileUtilsKt.getFileType(this.a, true);
        long jFileLength = UGFileUtilsKt.fileLength(this.a, true);
        boolean zEquals = TextUtils.equals(fileType, "20");
        this.c.LJJIJ.event("download_success");
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        long j = this.b;
        long j2 = 0;
        if (j != 0) {
            j2 = jFileLength / j;
        }
        eventJsonBuilder.addValuePair("Download_Rate", Long.valueOf(j2));
        eventJsonBuilder.addValuePair("Download_duration", Long.valueOf(this.b));
        eventJsonBuilder.addValuePair("file_size", Long.valueOf(jFileLength));
        eventJsonBuilder.addValuePair("errorDesc", "success");
        eventJsonBuilder.addValuePair("errorCode", (Integer) (-1));
        eventJsonBuilder.addValuePair("url", this.c.LJJJ);
        eventJsonBuilder.addValuePair("isMp4", Boolean.valueOf(zEquals));
        TerminalMonitor.monitorStatusRate("aweme_download_error_rate", 0, eventJsonBuilder.build());
        this.c.LJIIZILJ(0, "", jFileLength, this.b, false);
        return null;
    }

    public CallableC20729315xI(C20728915xE c20728915xE, String str, long j) {
        this.c = c20728915xE;
        this.a = str;
        this.b = j;
    }
}
