package X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0ssP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647940ssP extends ViewModel {
    public DataCenter a;
    public IRoom b;
    public boolean c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a = null;
        super.onCleared();
    }

    public final boolean Yk1() {
        if (!((Boolean) C1646450sq0.LJIIIIZZ.getValue(null, C1646450sq0.LIZ[7])).booleanValue() && !GiftUtilsKt.LJIILLIIL()) {
            return false;
        }
        return true;
    }

    public static boolean Zk1(IBaseUser receiver) {
        Object objLJFF;
        KProperty<Object>[] kPropertyArr = C1641900sif.LIZ;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            if (ScopeManager.LJFF(giftScopeLIZIZ, C1646400spv.class) != null) {
                GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ2 != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ2, C1646400spv.class);
                } else {
                    objLJFF = null;
                }
                C1646400spv c1646400spv = (C1646400spv) objLJFF;
                c1646400spv.getClass();
                Intrinsics.checkNotNullParameter(receiver, "receiver");
                if (c1646400spv.LIZJ(receiver, null, null) != 0) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void al1(Context context, DataCenter dataCenter) {
        if (context != null && dataCenter != null) {
            this.a = dataCenter;
            this.b = GiftUtilsKt.LJIIIIZZ();
            ((Boolean) this.a.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
            this.c = ((Boolean) this.a.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue();
        }
    }
}
