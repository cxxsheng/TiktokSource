package X;

import android.content.Context;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oL5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473520oL5 {
    public final SharedPrefHelper LIZ;

    public C1473520oL5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = SharedPrefHelper.LIZJ(context, "openplatform_audience_high_intention_sp");
    }

    public final C034O LIZ(String str) {
        try {
            C034O c034o = (C034O) GsonHelper.get().fromJson(this.LIZ.LJII(str, ""), C034O.class);
            if (c034o == null) {
                return new C034O(new LinkedHashMap());
            }
            return c034o;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.int35.kv.hig", "finlocrec", "java/lang/Exception", ProfileManager.VERSION);
            return new C034O(new LinkedHashMap());
        }
    }

    public final C1473560oL9 LIZIZ(String recordKey, String recordId) {
        Intrinsics.checkNotNullParameter(recordKey, "recordKey");
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        return LIZ(recordKey).LIZ().get(recordId);
    }

    public final void LIZJ(long j, String recordKey, String recordId) {
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(recordKey, "recordKey");
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        C1473560oL9 c1473560oL9LIZIZ = LIZIZ(recordKey, recordId);
        if (c1473560oL9LIZIZ != null) {
            jLIZIZ = c1473560oL9LIZIZ.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        LIZLLL(j + jLIZIZ, recordKey, recordId);
    }

    public final void LIZLLL(long j, String recordKey, String recordId) {
        String json;
        Intrinsics.checkNotNullParameter(recordKey, "recordKey");
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        C034O c034oLIZ = LIZ(recordKey);
        C1473560oL9 c1473560oL9 = c034oLIZ.LIZ().get(recordId);
        if (c1473560oL9 == null) {
            c1473560oL9 = new C1473560oL9(0L, 0L);
        }
        c1473560oL9.LIZLLL(j);
        c1473560oL9.LJ(System.currentTimeMillis());
        c034oLIZ.LIZ().put(recordId, c1473560oL9);
        try {
            json = GsonHelper.get().toJson(c034oLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.int35.kv.hig", "ulocrec", "java/lang/Exception", ProfileManager.VERSION);
            json = "";
        }
        this.LIZ.LJIIJ(json, recordKey);
    }
}
