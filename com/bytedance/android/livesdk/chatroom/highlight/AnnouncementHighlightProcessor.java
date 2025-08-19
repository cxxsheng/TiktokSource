package com.bytedance.android.livesdk.chatroom.highlight;

import X.AnonymousClass0600;
import X.C06A6;
import X.C06EZ;
import X.C06LK;
import X.C0ZOU;
import X.C1595500rVp;
import X.C1IDI;
import X.InterfaceC1595470rVm;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.room.IHighlightAnnouncementService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.highlight.container.HighlightPsId;
import com.bytedance.android.livesdk.interactivity.api.highlight.container.WidgetHighlightProcessor;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightDataType;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AnnouncementHighlightProcessor extends WidgetHighlightProcessor {
    public boolean f;
    public final C1595500rVp g;

    @Override // X.InterfaceC1595520rVr
    public final boolean canShow() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.highlight.container.WidgetHighlightProcessor
    public final C06LK LJIILLIIL() {
        return this.g;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rVp] */
    public AnnouncementHighlightProcessor() {
        super(HighlightPsId.Announcement.getKey());
        this.g = new C06LK() { // from class: X.0rVp
            @Override // X.C06LK
            public final /* synthetic */ Object[] getArgs() {
                return null;
            }

            @Override // X.C06LK
            public final boolean isHighPriorityAsyncLoad() {
                return false;
            }

            @Override // X.C06LK
            public final boolean isServiceWidget() {
                return false;
            }

            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final /* synthetic */ boolean needBuildContainer() {
                return true;
            }

            @Override // X.C06LK
            public final /* synthetic */ InterfaceC15965066u widgetFactory() {
                return null;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                if (DataCenterExtensionsKt.isAnchor(this.LIZ.LJIILL().getDataCenter(), false)) {
                    return ((IHighlightAnnouncementService) ServiceManager.LJIIJ(IHighlightAnnouncementService.class)).getAnchorAnnouncementHighlightWidget();
                }
                return ((IHighlightAnnouncementService) ServiceManager.LJIIJ(IHighlightAnnouncementService.class)).getAudienceAnnouncementHighlightWidget();
            }

            @Override // X.C06LK
            public final ViewGroup widgetContainer(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                View viewLIZ = this.LIZ.LJIILL().LIZ(R.layout.__res_0x7f0d37c1);
                Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
                return (ViewGroup) viewLIZ;
            }
        };
    }

    @Override // X.InterfaceC1595520rVr
    public final void LJIIL(InterfaceC1595470rVm container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.c = container;
        if (!DataCenterExtensionsKt.isAnchor(container.getDataCenter(), false)) {
            LJIIZILJ(C1IDI.class, new ALambdaS505S0200000_32(this, container, 41));
        }
    }

    @Override // X.InterfaceC1595520rVr
    public final boolean LIZIZ(HighlightItem item) {
        DataCenter dataCenter;
        Room room;
        DataCenter dataCenter2;
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.f || item.dataType != HighlightDataType.Appointment.getDataType() || item.appointmentData == null || !C06EZ.LIZ() || (dataCenter = LJIILL().getDataCenter()) == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null || (!DataCenterExtensionsKt.isAnchor(dataCenter, false) ? room.isMediaRoom() || room.isScreenshot || !LiveFlavorUtils.isDouyin || !AnonymousClass0600.LIZ.getValue().booleanValue() : room.isMediaRoom() || room.isThirdParty || room.isScreenshot || !LiveFlavorUtils.isDouyin || !C06A6.LIZ.getValue().booleanValue()) || (((dataCenter2 = LJIILL().getDataCenter()) == null || !DataCenterExtensionsKt.isAnchor(dataCenter2, false)) && C0ZOU.LIZ.getValue().booleanValue())) {
            return false;
        }
        return true;
    }
}
