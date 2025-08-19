package X;

import com.bytedance.android.livesdk.unify.business.UnifyLiveMessageManagerProvider;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.ss.ugc.live.sdk.msg.unify.business.UnifyLiveMessageDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rvi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611550rvi extends UnifyLiveMessageManagerProvider.UnifyMessageManager implements IWRDSManager {
    public final WRDSManager e;

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final void addDataSyncListener(String key, OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.addDataSyncListener(key, listener);
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final long getChannelId() {
        return this.e.getChannelId();
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final RoomDataSync getDataSync(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.e.getDataSync(key);
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final long getRoomId() {
        return this.e.getRoomId();
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final void removeDataSyncListener(OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.removeDataSyncListener(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1611550rvi(C2257331DGu unifyBusinessConfig, UnifyLiveMessageDispatcher dispatcher, WRDSManager wrdsManager) {
        super(unifyBusinessConfig, dispatcher);
        Intrinsics.checkNotNullParameter(unifyBusinessConfig, "unifyBusinessConfig");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(wrdsManager, "wrdsManager");
        this.e = wrdsManager;
    }
}
