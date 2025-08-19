package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;

/* renamed from: X.12kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19887112kk implements InterfaceC19884712kM<C15ZO> {
    public final /* synthetic */ String LIZ;

    @Override // X.InterfaceC19884712kM
    public final C21386718g2<C15ZO> execute() {
        FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
        filterNullArrayList.add(C19884912kO.LIZ("biz_params", this.LIZ));
        return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(C0OYD.LJJJJ, filterNullArrayList), C15ZO.class), C19884412kJ.LIZ(filterNullArrayList), null);
    }

    public C19887112kk(String str) {
        this.LIZ = str;
    }
}
