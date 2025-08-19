package com.bytedance.android.livesdk.gift.platform.core.download;

import X.C1640280sg3;
import X.C1641790siU;
import X.C1642800sk7;
import X.InterfaceC1641440shv;
import android.content.Context;
import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class RoomStateService implements IRoomStateService {
    public int roomId = -1;
    public List<InterfaceC1641440shv> mListeners = new ArrayList();

    public final List<InterfaceC1641440shv> getMListeners() {
        return this.mListeners;
    }

    public final int getRoomId() {
        return this.roomId;
    }

    @Override // com.bytedance.android.live.gift.IRoomStateService
    public void onExitRoom() throws Throwable {
        this.roomId = -1;
        Iterator<InterfaceC1641440shv> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onExitRoom();
        }
        try {
            C1641790siU.LJI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.do.RoomStateService", "oexiro", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1642800sk7.LIZLLL.clear();
        C1640280sg3.LIZ.clear();
    }

    public final void setRoomId(int i) {
        this.roomId = i;
    }

    public final void setMListeners(List<InterfaceC1641440shv> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mListeners = list;
    }

    @Override // com.bytedance.android.live.gift.IRoomStateService
    public void onEnterRoom(Context context) {
        this.roomId = this.roomId;
        Iterator<InterfaceC1641440shv> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onEnterRoom();
        }
    }

    @Override // com.bytedance.android.live.gift.IRoomStateService
    public void registRoomStateListner(InterfaceC1641440shv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.mListeners.contains(listener)) {
            this.mListeners.add(listener);
        }
    }

    @Override // com.bytedance.android.live.gift.IRoomStateService
    public void unregistRoomStateListner(InterfaceC1641440shv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<InterfaceC1641440shv> it = this.mListeners.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(listener, it.next())) {
                it.remove();
            }
        }
    }
}
