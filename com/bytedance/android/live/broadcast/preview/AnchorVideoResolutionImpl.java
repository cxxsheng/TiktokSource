package com.bytedance.android.live.broadcast.preview;

import X.C0ACJ;
import X.C0PM4;
import X.C279740Ar3;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.IResolutionInfoService;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.ui.ProbeResult;
import com.bytedance.android.livesdk.chatroom.ui.ProbeState;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AnchorVideoResolutionImpl implements IResolutionInfoService {
    public static volatile AnchorVideoResolutionImpl j;
    public WeakReference<RoomCreateInfo> a = new WeakReference<>(null);
    public final NextLiveData<Boolean> b = new NextLiveData<>();
    public List<C0ACJ> c = CollectionsKt__CollectionsKt.emptyList();
    public LiveMode d = LiveMode.VIDEO;
    public String e = "";
    public String f = "";
    public ProbeResult g;
    public ProbeResult h;
    public boolean i;

    public static AnchorVideoResolutionImpl LIZIZ() {
        if (j == null) {
            synchronized (AnchorVideoResolutionImpl.class) {
                if (j == null) {
                    j = new AnchorVideoResolutionImpl();
                }
            }
        }
        return j;
    }

    @Override // com.bytedance.android.live.broadcast.api.model.IResolutionInfoService
    public final ProbeResult J0() {
        return this.g;
    }

    @Override // com.bytedance.android.live.broadcast.api.model.IResolutionInfoService
    public final String LJJJJZI() {
        return this.f;
    }

    @Override // com.bytedance.android.live.broadcast.api.model.IResolutionInfoService
    public final String LJJLIIIJJI() {
        return this.e;
    }

    @Override // com.bytedance.android.live.broadcast.api.model.IResolutionInfoService
    public final List<C0ACJ> LLJI() {
        return this.c;
    }

    @Override // com.bytedance.android.live.broadcast.api.model.IResolutionInfoService
    public final WeakReference<RoomCreateInfo> LLJJJ() {
        return this.a;
    }

    @Override // com.bytedance.android.live.broadcast.api.model.IResolutionInfoService
    public final LiveMode i0() {
        return this.d;
    }

    @Override // com.bytedance.android.live.broadcast.api.model.IResolutionInfoService
    public final ProbeResult k() {
        return this.h;
    }

    @Override // com.bytedance.android.live.broadcast.api.model.IResolutionInfoService
    public final boolean u1() {
        return this.i;
    }

    public AnchorVideoResolutionImpl() {
        ProbeState probeState = ProbeState.NONE;
        this.g = new ProbeResult(probeState, "");
        this.h = new ProbeResult(probeState, "");
    }

    public final boolean enable() {
        if (!C0PM4.LIZ.getValue().getLive_anchor_guide_clarity_open() || !C279740Ar3.LIZ(this.d, LiveMode.VIDEO, LiveMode.SCREEN_RECORD, LiveMode.MEDIA)) {
            return false;
        }
        return true;
    }

    public final void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("anchor_resolution", msg);
    }

    public final void LIZJ(LiveMode liveMode) {
        RoomCreateInfo.PushStreamInfo pushStreamInfoLJI;
        if (liveMode == null) {
            LJ("loadResolutionList live mode is null");
            return;
        }
        this.d = liveMode;
        if (new SSettingKey<Boolean>() { // from class: X.0Or5
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            AnchorVideoResolutionManager.LIZ.getClass();
            AnchorVideoResolutionManager.LJIL(AnchorVideoResolutionManager.LJI(liveMode));
        }
        if (!enable()) {
            LJ("loadResolutionList function disable");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadResolutionList : live mode -> ");
        sb.append(this.d.name());
        LJ(StringBuilderCache.release(sb));
        RoomCreateInfo roomCreateInfo = this.a.get();
        if (roomCreateInfo != null && (pushStreamInfoLJI = roomCreateInfo.LJI(this.d)) != null) {
            AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load ");
            sb2.append(this.d.name());
            sb2.append(" push stream info");
            String strRelease = StringBuilderCache.release(sb2);
            anchorVideoResolutionManager.getClass();
            AnchorVideoResolutionManager.LJIIZILJ(strRelease);
            List<C0ACJ> value = pushStreamInfoLJI.c;
            CollectionsKt__MutableCollectionsKt.removeAll((List) value, (Function1) AFLambdaS388S0000000_30.get$arr$(45));
            Intrinsics.checkNotNullParameter(value, "value");
            this.c = value;
            this.b.setValue(Boolean.valueOf(!value.isEmpty()));
            this.e = pushStreamInfoLJI.a;
            AnchorVideoResolutionManager.LJIL(AnchorVideoResolutionManager.LJI(this.d));
        }
    }
}
