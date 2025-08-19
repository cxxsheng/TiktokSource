package X;

import android.view.View;
import com.bytedance.android.live.base.model.message.IOfficialChannelForAnchorMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591080rOh extends AbstractC1588890rLA {
    public static final /* synthetic */ int b = 0;

    @Override // X.AbstractC1588890rLA
    public void h2(AbstractC1587520rIx<?> abstractC1587520rIx, int i, C1588990rLK c1588990rLK) {
        IOfficialChannelForAnchorMessage iOfficialChannelForAnchorMessage;
        Object obj = null;
        if (abstractC1587520rIx != null) {
            obj = abstractC1587520rIx.LIZIZ;
        }
        if ((obj instanceof IOfficialChannelForAnchorMessage) && (iOfficialChannelForAnchorMessage = (IOfficialChannelForAnchorMessage) obj) != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C1591280rP1.LIZ(iOfficialChannelForAnchorMessage, itemView);
        }
    }
}
