package X;

import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1689106cg extends C1627510sLS implements InterfaceC1674506aK, InterfaceC1689306ci {
    public final PropertyOwner<Long> b;
    public final PropertyOwner<Long> c;
    public String d;

    @Override // X.InterfaceC1674506aK
    public final String EM() {
        return this.d;
    }

    @Override // X.InterfaceC1674506aK
    public final PropertyOwner P41() {
        PropertyOwner<Long> propertyOwner = this.c;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // X.InterfaceC1674506aK
    public final PropertyOwner ej1() {
        PropertyOwner<Long> propertyOwner = this.b;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // X.InterfaceC1689306ci
    public final void Us(String str) {
        this.d = str;
    }

    @Override // X.InterfaceC1689306ci
    public final void Y11(long j) {
        this.b.LIZJ(Long.valueOf(j));
    }

    @Override // X.InterfaceC1689306ci
    public final void gT(long j) {
        this.c.LIZJ(Long.valueOf(j));
    }

    public C1689106cg(DataCenter dataCenter) {
        String displayLong;
        RoomViewStats viewStats;
        RoomViewStats viewStats2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        long displayValue = 0;
        this.b = new PropertyOwner<>(0L);
        IRoom iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        if (iRoomMiddlewareRoom != null && (viewStats2 = iRoomMiddlewareRoom.getViewStats()) != null) {
            displayValue = viewStats2.getDisplayValue();
        }
        this.c = new PropertyOwner<>(Long.valueOf(displayValue));
        IRoom iRoomMiddlewareRoom2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        if (iRoomMiddlewareRoom2 != null && (viewStats = iRoomMiddlewareRoom2.getViewStats()) != null) {
            displayLong = viewStats.getDisplayLong();
        } else {
            displayLong = null;
        }
        this.d = displayLong;
    }
}
