package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956740atZ {
    public final InterfaceC956700atV LIZ;
    public boolean LIZIZ;
    public final MutableLiveData<Boolean> LIZJ;

    public C956740atZ(InterfaceC956700atV profileViewModel) {
        Intrinsics.checkNotNullParameter(profileViewModel, "profileViewModel");
        this.LIZ = profileViewModel;
        this.LIZJ = new MutableLiveData<>();
    }

    public final void LIZ(String str) {
        String str2;
        HashMap map = new HashMap();
        if (this.LIZIZ) {
            str2 = "unmute";
        } else {
            str2 = "mute";
        }
        map.put("mute_type", str2);
        map.put("click_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_mute_toast_click", map, IRoom.class);
    }
}
