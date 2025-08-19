package X;

import android.content.res.Configuration;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Use NearbyC2BackFromSecondPageComponent")
/* renamed from: X.0bX8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981270bX8 implements InterfaceC989020bjd {
    public boolean LIZ;

    @Override // X.InterfaceC989020bjd
    public final void LIZ(C987560bhH event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC989020bjd
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC989020bjd
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC989020bjd
    public final void onDestroy() {
    }

    @Override // X.InterfaceC989020bjd
    public final void onInitEnd() {
    }

    @Override // X.InterfaceC989020bjd
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause");
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        log.d("NearbyC2Recognition", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC989020bjd
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume:");
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        log.d("NearbyC2Recognition", StringBuilderCache.release(sb));
        if (this.LIZ && c1690660tzJ != null && (c1690660tzJ.LIZ == -1 || c1690660tzJ.LIZ == 1)) {
            log.d("NearbyC2Recognition", "mob back");
            C1002310c54.LIZJ("life_back_to_homepage", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page", "homepage_life")));
        }
        this.LIZ = false;
    }
}
