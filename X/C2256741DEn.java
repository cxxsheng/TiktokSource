package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256741DEn {
    public final String LIZ;
    public final String LIZIZ;
    public final C2256751DEo LIZJ;

    public final int LIZ() {
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        }
        int iFloor = (int) Math.floor(((28800 + serverTime) - this.LIZJ.LIZJ()) / this.LIZJ.LIZLLL());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentPeriod() config:");
        sb.append(this.LIZJ);
        sb.append(", period:");
        sb.append(iFloor);
        sb.append(", currentTime:");
        sb.append(serverTime);
        C1BSE.LIZ("LandingFrequencyManager", StringBuilderCache.release(sb));
        return iFloor;
    }

    public C2256741DEn(String uid, String landingInfoId, C2256751DEo frequencyConfig) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(landingInfoId, "landingInfoId");
        Intrinsics.checkNotNullParameter(frequencyConfig, "frequencyConfig");
        this.LIZ = uid;
        this.LIZIZ = landingInfoId;
        this.LIZJ = frequencyConfig;
    }
}
