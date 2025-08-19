package X;

import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sG1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624140sG1 extends AbstractC1625090sHY {

    /* renamed from: m, reason: collision with root package name */
    public final DataCenter f3509m;

    @Override // X.AbstractC1625090sHY, X.InterfaceC1625110sHa
    public final DataCenter getDataCenter() {
        return this.f3509m;
    }

    @Override // X.InterfaceC1625070sHW
    public final InterfaceC1624110sFy<?, ?> content() {
        InterfaceC1624110sFy.LIZ.getClass();
        return C1624200sG7.LIZIZ;
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIJZLJL() {
        LJIIIIZZ(new C1625550sII(null));
        LJIILJJIL(new InterfaceC1625680sIV() { // from class: X.0sG3
            @Override // X.InterfaceC1625680sIV
            public final Single<Boolean> LIZ() {
                return null;
            }

            @Override // X.InterfaceC1625680sIV
            public final Object getIdentity() {
                return null;
            }

            @Override // X.InterfaceC1625680sIV
            public final void onIntercept() {
            }

            @Override // X.InterfaceC1625680sIV
            public final boolean LIZIZ(AbstractC1625090sHY msgWindow) {
                IRoom iRoomMiddlewareRoom;
                IRoomAuthStatus roomAuthStatus;
                Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
                DataCenter dataCenter = this.LIZ.f3509m;
                if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null && (roomAuthStatus = iRoomMiddlewareRoom.getRoomAuthStatus()) != null && !roomAuthStatus.enableBanner()) {
                    return true;
                }
                return false;
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1624140sG1(DataCenter dataCenter) {
        CardTypeAndPriority cardTypeAndPriority = CardTypeAndPriority.Banner;
        super(dataCenter, cardTypeAndPriority.getType(), cardTypeAndPriority.getPriority());
        this.f3509m = dataCenter;
    }
}
