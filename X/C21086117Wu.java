package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17Wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21086117Wu {
    public static final void LIZ(C1651970syu<C17ZF> c1651970syu, C17ZF c17zf) {
        Object iconOnDoubleEntrance;
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return;
        }
        IAnchorCommonVipInfo iAnchorCommonVipInfoLIZJ = entranceDataSourceLIZ.LIZJ();
        if (iAnchorCommonVipInfoLIZJ == null || (iconOnDoubleEntrance = iAnchorCommonVipInfoLIZJ.getIconOnDoubleEntrance()) == null) {
            iconOnDoubleEntrance = (FlexModel) C21248617yr.LIZLLL(IImageModel.class);
        }
        ReadOnlyProperty readOnlyProperty = c17zf.LIZ;
        KProperty<?>[] kPropertyArr = C17ZF.LIZJ;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) readOnlyProperty.getValue(c17zf, kPropertyArr[0]);
        Boolean boolValueOf = Boolean.valueOf(entranceDataSourceLIZ.LJIJI());
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, boolValueOf);
        C1651970syu.LJIIIZ((InterfaceC21118517ds) c17zf.LIZIZ.getValue(c17zf, kPropertyArr[1]), iconOnDoubleEntrance);
    }
}
