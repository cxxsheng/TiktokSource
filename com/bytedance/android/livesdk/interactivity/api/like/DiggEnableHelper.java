package com.bytedance.android.livesdk.interactivity.api.like;

import X.C07GC;
import X.C07GL;
import X.C1873007Fd;
import X.InterfaceC1608350rqY;
import X.InterfaceC1608830rrK;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DiggEnableHelper implements InterfaceC1608830rrK {
    public final IMessageManager LIZ;
    public final InterfaceC1608350rqY LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final Disposable LJFF;

    @Override // X.InterfaceC1608830rrK
    public final boolean LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1608830rrK
    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1608830rrK
    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1608830rrK
    public final void clear() {
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1608830rrK
    public final void LIZIZ(boolean z) {
        this.LJ = z;
    }

    public final void LJ(Integer num) {
        boolean z;
        if (num == null) {
            return;
        }
        boolean z2 = true;
        if ((num.intValue() & 1) == 1) {
            if ((num.intValue() & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.LIZLLL = z;
            if ((num.intValue() & 4) == 0) {
                z2 = false;
            }
            this.LJ = z2;
        }
    }

    public DiggEnableHelper(Room room, IMessageManager iMessageManager, InterfaceC1608350rqY interfaceC1608350rqY, DataCenter dataCenter) {
        boolean z;
        Integer numValueOf;
        RoomAuthStatus roomAuthStatus;
        RoomAuthStatus.RoomAuthSpecialStyle roomAuthSpecialStyle;
        RoomAuthStatus.Style style;
        RoomAuthStatus roomAuthStatus2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = iMessageManager;
        this.LIZIZ = interfaceC1608350rqY;
        boolean z2 = false;
        if (room != null && (roomAuthStatus2 = room.getRoomAuthStatus()) != null && !roomAuthStatus2.isEnableDigg()) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = !z;
        this.LIZLLL = true;
        this.LJ = true;
        if (room != null && room.isMediaRoom()) {
            if (this.LIZJ && DataCenterExtensionsKt.common(dataCenter).isPortrait()) {
                z2 = true;
            }
            this.LIZJ = z2;
        }
        if (room != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && (roomAuthSpecialStyle = roomAuthStatus.roomAuthSpecialStyle) != null && (style = roomAuthSpecialStyle.likeStyle) != null) {
            numValueOf = Integer.valueOf(style.unableStyle);
        } else {
            numValueOf = null;
        }
        LJ(numValueOf);
        C07GC.B2.getClass();
        Property<C1873007Fd> propertyDB = C07GL.LIZ(dataCenter).dB("room_auth_digg");
        this.LJFF = propertyDB != null ? propertyDB.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 489), 263)) : null;
    }
}
