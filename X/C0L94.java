package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.experiment.StyleItem;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0L94, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L94 {
    public static final StyleItem[] LIZ;

    static {
        Object objCreateFailure;
        try {
            objCreateFailure = (StyleItem[]) GsonUtil.fromJson("[{\"index\":4,\"needParams\":[1]},{\"index\":3,\"needParams\":[1,2]},{\"index\":10,\"needParams\":[1]},{\"index\":9,\"needParams\":[1,2]}]", new TypeToken<StyleItem[]>() { // from class: X.0L95
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.sha102", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        StyleItem[] styleItemArr = (StyleItem[]) objCreateFailure;
        if (styleItemArr == null) {
            styleItemArr = new StyleItem[0];
        }
        LIZ = styleItemArr;
    }
}
