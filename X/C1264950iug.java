package X;

import com.bytedance.crash.CrashType;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0iug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1264950iug {
    public final String LIZ;
    public final List<Long> LIZIZ;
    public boolean LIZJ;

    public C1264950iug(long j, CrashType crashType, String str) {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZ = str;
        arrayList.add(Long.valueOf(j));
        if (crashType == CrashType.LAUNCH) {
            this.LIZJ = true;
        }
    }
}
