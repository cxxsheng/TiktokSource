package X;

import android.content.Context;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.11Yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19562611Yv {
    public static C19562611Yv LIZIZ;
    public final List<C11ZA> LIZ;

    public C19562611Yv() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        arrayList.add(new C19564411Zn());
        arrayList.add(new C11ZA() { // from class: X.11Z6
            @Override // X.C11ZA
            public final boolean LIZ(C11XA c11xa, int i, InterfaceC19563411Zd interfaceC19563411Zd, boolean z, Context context, DownloadInfo downloadInfo) {
                if (c11xa == null) {
                    return false;
                }
                return C19564811Zr.LIZIZ(c11xa, downloadInfo, i, interfaceC19563411Zd, false, z, context);
            }
        });
        arrayList.add(new C19564611Zp());
        arrayList.add(new C19565111Zu());
    }
}
