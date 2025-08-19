package X;

import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478790oTa extends C1449260nhx<IRoomService> implements InterfaceC957800avH {
    public C1478790oTa() {
        super(ServiceManager.LJIIJ(IRoomService.class));
    }

    @Override // X.InterfaceC957800avH
    public final C1478780oTZ getRecordService() {
        ILiveRecordService recordService = ((IRoomService) this.LIZ).getRecordService();
        Intrinsics.checkNotNullExpressionValue(recordService, "getRecordService(...)");
        return new C1478780oTZ(recordService);
    }
}
