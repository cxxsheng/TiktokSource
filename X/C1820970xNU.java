package X;

import com.bytedance.android.xr.fusion.business.XrEffectGameView;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xNU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820970xNU {
    public final Effect LIZ;
    public XrEffectGameView.XrEffectGameResourceState LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;

    public C1820970xNU(Effect effect) {
        XrEffectGameView.XrEffectGameResourceState resourceState = XrEffectGameView.XrEffectGameResourceState.STATE_DOWNLOAD;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(resourceState, "resourceState");
        this.LIZ = effect;
        this.LIZIZ = resourceState;
        this.LIZJ = true;
    }

    public final void LIZ(XrEffectGameView.XrEffectGameResourceState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setResourceState state = ");
        sb.append(state.getValue());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb), 1);
        this.LIZIZ = state;
    }
}
