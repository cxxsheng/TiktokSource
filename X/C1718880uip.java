package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718880uip {
    public static DisplayTiming LIZ(InterfaceC1728110uxi ripsContext) {
        MutableLiveData<C1711310uWc> mutableLiveData;
        C1711310uWc value;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SilentServiceManager silentServiceManager = (SilentServiceManager) ripsContext.LJI().LIZ(SilentServiceManager.class, null);
        if (silentServiceManager != null && (mutableLiveData = silentServiceManager.d) != null && (value = mutableLiveData.getValue()) != null && value.LIZ) {
            return DisplayTiming.Lazy;
        }
        return DisplayTiming.WithFirstFrame;
    }
}
