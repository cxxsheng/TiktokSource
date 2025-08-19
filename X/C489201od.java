package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.01od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C489201od {

    @SerializedName("path_list")
    public final List<String> LIZ;

    @SerializedName("path_pattern_list")
    public final List<String> LIZIZ;
    public final HashSet<String> LIZJ = new HashSet<>();

    public final boolean LIZ(String path) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(path, "path");
        List<String> list = this.LIZ;
        if (list != null && !list.isEmpty()) {
            if (this.LIZJ.isEmpty()) {
                this.LIZJ.addAll(this.LIZ);
            }
            return this.LIZJ.contains(path);
        }
        List<String> list2 = this.LIZIZ;
        if (list2 == null || list2.isEmpty()) {
            return true;
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                objCreateFailure = Boolean.valueOf(new Regex((String) it.next()).matches(path));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ope5.h5.set1.DomainConfig", "ismat", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
