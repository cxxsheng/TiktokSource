package X;

import android.view.View;
import com.bytedance.android.live.base.model.message.IRoomNoticeMessage;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rLF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588940rLF extends AbstractC1588890rLA {
    public static final /* synthetic */ int d = 0;
    public final boolean b;
    public final InterfaceC1588880rL9 c;

    @Override // X.AbstractC1588890rLA
    public final void attachToWindow() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_announcement_show", new HashMap(), IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1588940rLF(View itemView, boolean z, C1589640rMN c1589640rMN) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = z;
        this.c = c1589640rMN;
    }

    @Override // X.AbstractC1588890rLA
    public final void h2(AbstractC1587520rIx<?> abstractC1587520rIx, int i, C1588990rLK c1588990rLK) {
        T t2;
        if ((abstractC1587520rIx instanceof C1587740rJJ) && (t2 = abstractC1587520rIx.LIZIZ) != 0) {
            IRoomNoticeMessage iRoomNoticeMessage = (IRoomNoticeMessage) t2;
            Intrinsics.checkNotNull(iRoomNoticeMessage);
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C1589000rLL.LIZ(iRoomNoticeMessage, itemView, this.b, c1588990rLK, iRoomNoticeMessage.isUpdate());
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            C1588470rKU.LJFF(C1588470rKU.LIZ(false, abstractC1587520rIx, this.c), itemView2);
        }
    }
}
