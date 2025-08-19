package X;

import com.bytedance.android.live.liveinteract.linkpanel.fragment.MultiLinkIntegrationPlayMethodFragment;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B3Y, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B3Y {
    public static MultiLinkIntegrationPlayMethodFragment LIZ(C0BUS dialog, IRoom room, DataCenter dataCenter, List list, String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        MultiLinkIntegrationPlayMethodFragment multiLinkIntegrationPlayMethodFragment = new MultiLinkIntegrationPlayMethodFragment();
        multiLinkIntegrationPlayMethodFragment.c = dialog;
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(room);
        Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.IRoom");
        IRoom iRoom = (IRoom) flexOriginInstance;
        Intrinsics.checkNotNullParameter(iRoom, "<set-?>");
        multiLinkIntegrationPlayMethodFragment.h = iRoom;
        multiLinkIntegrationPlayMethodFragment.j = dataCenter;
        if (list == null) {
            list = new ArrayList();
        }
        multiLinkIntegrationPlayMethodFragment.k = list;
        multiLinkIntegrationPlayMethodFragment.l = str;
        multiLinkIntegrationPlayMethodFragment.f5892m = i;
        multiLinkIntegrationPlayMethodFragment.n = z;
        return multiLinkIntegrationPlayMethodFragment;
    }
}
