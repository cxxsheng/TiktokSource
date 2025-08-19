package X;

import com.bytedance.gamecp.cloudgame_impl.bussiness.debug.XplayDebugComponent;
import com.bytedance.gamecp.cloudgame_impl.bussiness.debug.XplayDebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.128h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197484128h {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C12AC LIZ;

    public C197484128h(XplayDebugComponent observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ = observer;
    }

    public static AnonymousClass1275 LIZ(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        int i = XplayDebugUtil.LIZIZ().getInt(XplayDebugUtil.LIZ(gameId, "bitrate"), -1);
        int i2 = XplayDebugUtil.LIZIZ().getInt(XplayDebugUtil.LIZ(gameId, "fps"), -1);
        Integer num = null;
        String string = XplayDebugUtil.LIZIZ().getString(XplayDebugUtil.LIZ(gameId, "resolution"), null);
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        Integer numValueOf2 = Integer.valueOf(i2);
        if (numValueOf2.intValue() > 0) {
            num = numValueOf2;
        }
        AnonymousClass1275 anonymousClass1275 = new AnonymousClass1275(numValueOf, num, string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read, gameId=");
        sb.append(gameId);
        sb.append(", streamInfo=");
        sb.append(anonymousClass1275);
        C197347123a.LIZLLL("StreamPlugin", StringBuilderCache.release(sb));
        return anonymousClass1275;
    }
}
