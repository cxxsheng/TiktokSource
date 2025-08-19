package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c0E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999310c0E extends NearbyDiamondVM {
    public static final /* synthetic */ int L1 = 0;
    public final MutableLiveData<C998620bz7> C1;
    public final MutableLiveData<Boolean> H0;
    public Function1<? super NearbySettingResponse, Unit> H1;
    public NearbyFullScreenFragmentPanel L0;
    public final MutableLiveData<C999260c09> P0;
    public boolean U;
    public boolean V;
    public final MutableLiveData<Float> V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public long f2779X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f2780Y;
    public final boolean Z;
    public final MutableLiveData<Integer> b1;
    public final MutableLiveData<String> g1;
    public final MutableLiveData<Integer> p1;
    public final MutableLiveData<Integer> u1;
    public final MutableLiveData<Boolean> v1;
    public final MutableLiveData<Boolean> x1;
    public final MutableLiveData<C998630bz8> y1;

    public final Aweme getCurrentAweme() {
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = this.L0;
        if (nearbyFullScreenFragmentPanel != null) {
            Aweme awemeLIZJ = C21621719cq.LIZJ(nearbyFullScreenFragmentPanel.getCurViewHolder());
            if (awemeLIZJ == null && nearbyFullScreenFragmentPanel.getCurIndex() < nearbyFullScreenFragmentPanel.getAdapter().getCount()) {
                return nearbyFullScreenFragmentPanel.getAdapter().getItem(nearbyFullScreenFragmentPanel.getCurrentIndex());
            }
            return awemeLIZJ;
        }
        return null;
    }

    public C999310c0E() {
        new MutableLiveData();
        this.Z = true;
        this.H0 = new MutableLiveData<>();
        this.P0 = new MutableLiveData<>();
        new MutableLiveData();
        this.V0 = new MutableLiveData<>();
        new MutableLiveData().postValue(new Object() { // from class: X.07jk
            public final boolean LIZ = false;
            public final float LIZIZ = 0.0f;

            public final Object[] LIZ() {
                return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C1987707jk) {
                    return CheckNpe.checkEqual(((C1987707jk) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("NearbySkylightViewModel$SkylightHeightChangeEvent:%s,%s", LIZ());
            }
        });
        this.b1 = new MutableLiveData<>();
        this.g1 = new MutableLiveData<>();
        this.p1 = new MutableLiveData<>();
        this.u1 = new MutableLiveData<>();
        this.v1 = new MutableLiveData<>();
        new MutableLiveData();
        this.x1 = new MutableLiveData<>(Boolean.FALSE);
        this.y1 = new MutableLiveData<>();
        this.C1 = new MutableLiveData<>();
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM, X.InterfaceC989220bjx
    public final void Ls0(NearbySettingResponse response) {
        Function1<? super NearbySettingResponse, Unit> function1;
        Intrinsics.checkNotNullParameter(response, "response");
        if (C1003150c6Q.LJFF && (function1 = this.H1) != null) {
            function1.invoke(response);
        }
        super.Ls0(response);
    }
}
