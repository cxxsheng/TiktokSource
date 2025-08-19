package Y;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class AObjectS33S0210000_32 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS33S0210000_32 aObjectS33S0210000_32, Object obj) throws JSONException {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            LiveInteractiveHelper liveInteractiveHelper = (LiveInteractiveHelper) aObjectS33S0210000_32.l0;
            liveInteractiveHelper.LJIIJ((IBannerInfo) aObjectS33S0210000_32.l1, aObjectS33S0210000_32.z2, liveInteractiveHelper.j);
            LiveInteractiveHelper liveInteractiveHelper2 = (LiveInteractiveHelper) aObjectS33S0210000_32.l0;
            liveInteractiveHelper2.e.removeObservers((LifecycleOwner) liveInteractiveHelper2.c);
        }
    }

    public static final void onChanged$1(AObjectS33S0210000_32 aObjectS33S0210000_32, Object obj) throws JSONException {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = (LiveInteractiveAnnieXHelper) aObjectS33S0210000_32.l0;
            liveInteractiveAnnieXHelper.LJIIJ((IBannerInfo) aObjectS33S0210000_32.l1, aObjectS33S0210000_32.z2, liveInteractiveAnnieXHelper.l);
            LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper2 = (LiveInteractiveAnnieXHelper) aObjectS33S0210000_32.l0;
            liveInteractiveAnnieXHelper2.e.removeObservers((LifecycleOwner) liveInteractiveAnnieXHelper2.c);
        }
    }

    public AObjectS33S0210000_32(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z2 = z;
    }
}
