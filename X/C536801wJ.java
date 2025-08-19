package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.01wJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C536801wJ {

    @SerializedName("task_id")
    public Long LIZ;

    @SerializedName("task_key")
    public String LIZIZ;

    @SerializedName("token")
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZLLL;
    public transient boolean LJ = true;
    public transient List<Long> LJFF;

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final List<Long> LIZ() {
        Object objCreateFailure;
        List<Long> list = this.LJFF;
        if (list != null) {
            return list;
        }
        try {
            objCreateFailure = (C01LK) GsonUtil.getGson().fromJson(this.LIZLLL, C01LK.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.se.mo.inc.IncentiveTask", "getFeedShareTaskCompletedChatIdList", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        List<Long> listLIZ = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C01LK c01lk = (C01LK) objCreateFailure;
        if (c01lk != null) {
            listLIZ = c01lk.LIZ();
        }
        this.LJFF = listLIZ;
        if (listLIZ == null) {
            return new ArrayList();
        }
        return listLIZ;
    }
}
