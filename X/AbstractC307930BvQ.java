package X;

import Y.AObjectS146S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;

/* renamed from: X.0BvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC307930BvQ extends C0C8D implements InterfaceC307520Bul {
    public Observer<KVData> mGetEnterInfoObserver;
    public Disposable mGetPlayModeInfoDisposable;
    public final InterfaceC307540Bun mStore = createPlayModeStore();

    @Override // X.InterfaceC307520Bul
    public boolean beforeOpen() {
        return true;
    }

    @Override // X.InterfaceC307520Bul
    public ArrayList<Integer> getOverlayWhiteList() {
        return null;
    }

    public void onPreGetEnterInfo(EnterRoomInfoResult enterRoomInfoResult, boolean z) {
    }

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Disposable getMGetPlayModeInfoDisposable() {
        return this.mGetPlayModeInfoDisposable;
    }

    public final InterfaceC307540Bun getMStore() {
        return this.mStore;
    }

    public final InterfaceC307540Bun getStore() {
        return this.mStore;
    }

    public InterfaceC307540Bun createPlayModeStore() {
        return new C307950BvS(this);
    }

    public final int getPlayModeKey() {
        return getPlayModeInfo().LIZ;
    }

    @Override // X.C0C8F
    public int getScene() {
        return C309430Bxq.LJ();
    }

    public final void removePreGetEnterInfoObserver() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver("data_room_enter_info", this.mGetEnterInfoObserver);
        }
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        super.onCreate();
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ != null) {
            c0c5oLJ.LJIIIIZZ(this);
        }
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ != null) {
            c0c5oLJ.LJFF(this);
        }
    }

    public final void setMGetPlayModeInfoDisposable(Disposable disposable) {
        this.mGetPlayModeInfoDisposable = disposable;
    }

    @Override // X.InterfaceC307520Bul
    public C307460Buf isCanOpen(HashMap<String, Object> map) {
        return new C307460Buf(IncompatibleTag.PLAY_MODE, getPlayModeKey(), true, (String) null, 24);
    }

    @Override // X.InterfaceC307520Bul
    public Pair<Boolean, String> isSupportSceneChange(int i) {
        return new Pair<>(Boolean.TRUE, "");
    }

    @Override // X.InterfaceC307520Bul
    public Pair<Boolean, String> isSupportUiLayoutChang(int i) {
        return new Pair<>(Boolean.TRUE, "");
    }

    public final void onPreEnterConsume(EnterRoomInfoResult enterRoomInfoResult) {
        if (enterRoomInfoResult != null) {
            onPreGetEnterInfo(enterRoomInfoResult, false);
            return;
        }
        if (this.mGetEnterInfoObserver != null) {
            return;
        }
        AObjectS146S0100000_6 aObjectS146S0100000_6 = new AObjectS146S0100000_6(this, 140);
        this.mGetEnterInfoObserver = aObjectS146S0100000_6;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        dataCenter.observe("data_room_enter_info", aObjectS146S0100000_6);
    }

    public final void onPreGetEnterInfoUniversal(int i) {
        Disposable disposable = this.mGetPlayModeInfoDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJIILIIL(i, true);
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ2 = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ2 != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ2.LJIILJJIL(i, true);
        }
    }

    public void notifyPlayModeStatus(boolean z, HashMap<String, Object> map) {
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ != null) {
            c0c5oLJ.LJ(z, getPlayModeKey(), map);
        }
    }

    public final void onAsyncGetPlayModeInfo(int i, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAsyncGetPlayModeInfo--未命中预加载：");
            sb.append(C297540Bef.LJIIIZ(i));
            ALogger.i("PlayMode_PreEnter_Listen", StringBuilderCache.release(sb));
            removePreGetEnterInfoObserver();
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
            if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                multiSceneEnterRoomStatisticsUtilsLIZ.LJIILIIL(i, false);
            }
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ2 = C307960BvT.LIZ();
            if (multiSceneEnterRoomStatisticsUtilsLIZ2 != null) {
                multiSceneEnterRoomStatisticsUtilsLIZ2.LJIILJJIL(i, false);
            }
        }
    }
}
