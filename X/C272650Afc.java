package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Afc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272650Afc extends C0BC0<C1161304Zk, C271670Ae2> {
    public final C272640Afb LJI;

    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "RoomSessionTaskConst_CheckLiveRefreshRoomInitTask";
    }

    @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        C276200AlL c276200AlL;
        MutableLiveData<Map<String, C276210AlM>> mutableLiveData;
        Fragment fragment;
        C272640Afb c272640Afb = this.LJI;
        Fragment fragment2 = null;
        if (c272640Afb != null) {
            C1161304Zk c1161304ZkLJI = LJI();
            if (c1161304ZkLJI != null) {
                fragment = c1161304ZkLJI.LJIIL;
            } else {
                fragment = null;
            }
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            c272640Afb.LIZJ = (C276200AlL) ViewModelProviders.of(fragment, new C0BMB()).get(C276200AlL.class);
        }
        C272640Afb c272640Afb2 = this.LJI;
        if (c272640Afb2 != null && (c276200AlL = c272640Afb2.LIZJ) != null && (mutableLiveData = c276200AlL.d) != null) {
            C1161304Zk c1161304ZkLJI2 = LJI();
            if (c1161304ZkLJI2 != null) {
                fragment2 = c1161304ZkLJI2.LJIIL;
            }
            Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe(fragment2, new C284620Ayv(new ALambdaS890S0100000_6(this, 551)));
        }
    }

    public C272650Afc(C272640Afb c272640Afb) {
        this.LJI = c272640Afb;
    }
}
