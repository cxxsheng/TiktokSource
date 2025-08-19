package X;

import com.bytedance.crash.Npth;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import org.json.JSONException;

/* renamed from: X.0il3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258980il3 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final String LJFF;
    public int LJI;
    public int LJII;

    public final void LIZ() throws JSONException {
        if (!Npth.isInit()) {
            return;
        }
        EventBody eventBodyWrapEnsure = EventBody.wrapEnsure(new StackTraceElement(C1258980il3.class.getName(), "report", "BitmapEvent", 0), this.LIZ, this.LJFF, ThreadMethodProxy.currentThread().getName(), false, "EnsureNotNull", "BitmapWarning");
        eventBodyWrapEnsure.addCustom("CreateThread", this.LIZIZ);
        eventBodyWrapEnsure.addCustom("CreateTime", String.valueOf(this.LJ));
        eventBodyWrapEnsure.addCustom("BitmapWidth", String.valueOf(this.LIZJ));
        eventBodyWrapEnsure.addCustom("BitmapHeigth", String.valueOf(this.LIZLLL));
        if ("BitmapOverViewEvent".equals(this.LJFF)) {
            eventBodyWrapEnsure.addCustom("ImageViewHeigth", String.valueOf(this.LJI));
            eventBodyWrapEnsure.addCustom("ImageViewWidth", String.valueOf(this.LJII));
        }
        EventUploadQueue.enqueue(eventBodyWrapEnsure);
    }

    public C1258980il3(int i, long j, int i2, String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = j;
        this.LJFF = str3;
    }
}
