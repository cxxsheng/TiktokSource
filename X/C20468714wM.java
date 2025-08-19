package X;

import android.text.TextUtils;
import com.bytedance.applog.monitor.v3.StageEventType;

/* renamed from: X.14wM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20468714wM {
    public String LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public StageEventType LIZLLL;
    public String LJ;
    public int LJFF;

    public final void LIZ(C20468714wM c20468714wM) {
        StageEventType stageEventType;
        int i;
        if (!TextUtils.equals(this.LIZIZ, c20468714wM.LIZIZ)) {
            return;
        }
        if (TextUtils.isEmpty(this.LJ) && !TextUtils.isEmpty(c20468714wM.LJ)) {
            this.LJ = c20468714wM.LJ;
        }
        if (this.LJFF < 0 && (i = c20468714wM.LJFF) >= 0) {
            this.LJFF = i;
        }
        if (TextUtils.isEmpty(this.LIZ) && !TextUtils.isEmpty(c20468714wM.LIZ)) {
            this.LIZ = c20468714wM.LIZ;
        }
        if (this.LIZJ <= 0) {
            long j = c20468714wM.LIZJ;
            if (j > 0) {
                this.LIZJ = j;
            }
        }
        if (this.LIZLLL == null && (stageEventType = c20468714wM.LIZLLL) != null) {
            this.LIZLLL = stageEventType;
        }
    }

    public C20468714wM(long j, StageEventType stageEventType, String str, String str2) {
        this(null, -1, str, str2, j, stageEventType);
    }

    public C20468714wM(String str, int i, String str2, String str3, long j, StageEventType stageEventType) {
        this.LJ = str;
        this.LJFF = i;
        this.LIZ = str2;
        this.LIZIZ = str3;
        this.LIZJ = j;
        this.LIZLLL = stageEventType;
    }
}
