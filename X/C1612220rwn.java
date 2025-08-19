package X;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rwn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612220rwn extends CommonTabHolder implements Observer<KVData> {
    public static final /* synthetic */ int j = 0;
    public String h;
    public C1613010ry4 i;

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIJ() {
        this.b.observe("data_anchor_online_count_str", this);
        LJIILL("avg_concurrent_users");
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        this.i = null;
        this.h = "";
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIIZ(C1613010ry4 c1613010ry4) {
        this.i = c1613010ry4;
        LJIILLIIL(this.h);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 1325275850 && key.equals("data_anchor_online_count_str")) {
                String str = (String) kVData.getData();
                if (str == null) {
                    str = "";
                }
                LJIILLIIL(str);
            }
        }
    }

    public final void LJIILLIIL(String str) {
        String strLJJIII;
        C1612200rwl c1612200rwlPZ;
        C1612200rwl c1612200rwlPZ2;
        C1613010ry4 c1613010ry4 = this.i;
        boolean z = false;
        if ((c1613010ry4 == null || c1613010ry4.LIZJ) && !TextUtils.isEmpty(str)) {
            this.h = str;
            C1613010ry4 c1613010ry42 = this.i;
            if (c1613010ry42 != null && c1613010ry42.LIZLLL == 1) {
                z = true;
            }
            if (z) {
                InterfaceC1612580rxN interfaceC1612580rxNLIZ = C1612440rx9.LIZ();
                if (interfaceC1612580rxNLIZ != null && (c1612200rwlPZ2 = interfaceC1612580rxNLIZ.pZ()) != null) {
                    C1612200rwl.Zk1(c1612200rwlPZ2, this.h, null, 2);
                }
                strLJJIII = this.h;
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11534b);
                InterfaceC1612580rxN interfaceC1612580rxNLIZ2 = C1612440rx9.LIZ();
                if (interfaceC1612580rxNLIZ2 != null && (c1612200rwlPZ = interfaceC1612580rxNLIZ2.pZ()) != null) {
                    C1612200rwl.Zk1(c1612200rwlPZ, null, strLJJIII, 1);
                }
            }
            C1613840rzP.LJ(this, strLJJIII);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612220rwn(DataCenter dataCenter, View itemView, IRoom iRoom) {
        super(dataCenter, itemView, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = "";
    }
}
