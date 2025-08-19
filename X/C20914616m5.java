package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfData;

/* renamed from: X.16m5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20914616m5 extends C1627510sLS implements InterfaceC20919616mt {
    public IBattleSelfData b;
    public IBattleConfigSetting c;
    public int d;
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public int f;

    @Override // X.InterfaceC20919616mt
    public final C20914516m4 Qw0() {
        return new C20914516m4(this.b, this.d, 4);
    }

    @Override // X.InterfaceC20919616mt
    public final void reset() {
        this.b = null;
        this.c = null;
        this.e.setValue(0);
        this.f = 0;
        this.d = -1;
    }
}
