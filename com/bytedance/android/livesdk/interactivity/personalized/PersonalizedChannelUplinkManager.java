package com.bytedance.android.livesdk.interactivity.personalized;

import X.C1594080rTX;
import X.C1611380rvR;
import X.C944870aaQ;
import X.InterfaceC1585620rFt;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes27.dex */
public final class PersonalizedChannelUplinkManager implements InterfaceC1585620rFt {
    public final RoomContext LIZ;
    public PropertyOwner<C1594080rTX> LIZIZ;
    public CompositeDisposable LIZJ;
    public long LIZLLL;
    public C1594080rTX LJ;
    public boolean LJFF;

    public final void LIZ() {
        this.LIZJ = new CompositeDisposable();
        this.LIZ.Cl1().LIZ(new ALambdaS916S0100000_32(this, 805));
    }

    @Override // X.InterfaceC1585620rFt
    public final void destroy() {
        IMessageWSDelegate iMessageWSDelegate;
        CompositeDisposable compositeDisposable = this.LIZJ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.LIZJ = null;
        IMessageManager value = this.LIZ.LJIIL().getValue();
        if ((value instanceof IMessageWSDelegate) && (iMessageWSDelegate = (IMessageWSDelegate) value) != null) {
            iMessageWSDelegate.setOnWSPayloadListener(null);
        }
        AFLambdaS330S0000000_32 log = AFLambdaS330S0000000_32.get$arr$(339);
        Intrinsics.checkNotNullParameter(log, "log");
    }

    public PersonalizedChannelUplinkManager(RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LIZ = roomContext;
        this.LIZLLL = -1L;
    }

    public final void LIZIZ(IMessageManager iMessageManager, String str) {
        long jCurrentTimeMillis;
        IMessageWSDelegate iMessageWSDelegate;
        if (str.length() == 0) {
            return;
        }
        new ALambdaS105S1000000_7(str, 55);
        long j = this.LIZLLL;
        if (j < 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
            this.LIZLLL = jCurrentTimeMillis;
        } else {
            jCurrentTimeMillis = j + 1;
            this.LIZLLL = jCurrentTimeMillis;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        PayloadItem payloadItem = new PayloadItem(8889, 2, "upstream", "pb", bytes, arrayList, jCurrentTimeMillis, jCurrentTimeMillis);
        if ((iMessageManager instanceof IMessageWSDelegate) && (iMessageWSDelegate = (IMessageWSDelegate) iMessageManager) != null) {
            iMessageWSDelegate.sendWSPayload(payloadItem);
        }
        C1611380rvR.LJI(iMessageManager, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("channel_tags", str)));
        C944870aaQ.LIZ(InteractivityMonitor.Event.PersonalizedChannelUplinkNotify, this.LIZ.getRoom().getValue(), 0, null);
    }
}
