package X;

import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.depend.OnSettingUpdateCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DST, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DST implements ISettingDepend {
    @Override // com.bytedance.android.btm.api.depend.ISettingDepend
    public final String getSetting() {
        String str = C1DSR.LIZ;
        return C1DSR.LIZ;
    }

    @Override // com.bytedance.android.btm.api.depend.ISettingDepend
    public final void registerUpdateCallback(OnSettingUpdateCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = C1DSR.LIZ;
        C1DSR.LIZIZ = callback;
    }
}
