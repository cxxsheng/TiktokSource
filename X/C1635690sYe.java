package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.profit.vote.transfer.IVoteListModel;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import io.reactivex.Observable;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635690sYe {
    public static final C1635690sYe LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1635690sYe.class, "LIVE_GIFT_VOTE_PB_ENABLE", "getLIVE_GIFT_VOTE_PB_ENABLE()Z", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        LIZ = new C1635690sYe();
        C0Q60 c0q60 = new C0Q60("live_gift_vote_pb_enable", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }

    public static Observable LIZ(long j, String str) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("request_source", str);
        C1635690sYe c1635690sYe = LIZ;
        c1635690sYe.getClass();
        C21068417Pz.LIZ(c1643180skj, ((Boolean) LIZJ.getValue(c1635690sYe, LIZIZ[0])).booleanValue());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/gift/vote/list/", TypesJVMKt.getJavaType(Reflection.typeOf(IVoteListModel.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }
}
