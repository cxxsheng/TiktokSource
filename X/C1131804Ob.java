package X;

import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1131804Ob implements IRoomLifecycleObserver {
    public final List<InterfaceC1131904Oc> a;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "VSRoomLifeCycleObserver";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
        List<InterfaceC1131904Oc> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1131904Oc) it.next()).onRoomBackgroundV2();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
        List<InterfaceC1131904Oc> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1131904Oc) it.next()).onRoomPrepareV2();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1131804Ob(List<? extends InterfaceC1131904Oc> list) {
        this.a = list;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
        List<InterfaceC1131904Oc> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1131904Oc) it.next()).onOrientationChangeV2(i);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        List<InterfaceC1131904Oc> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1131904Oc) it.next()).LIZ(room);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        List<InterfaceC1131904Oc> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1131904Oc) it.next()).LIZIZ(room, enterExtra);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        List<InterfaceC1131904Oc> list = this.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1131904Oc) it.next()).LIZJ(j, z, room, error);
            }
        }
    }
}
