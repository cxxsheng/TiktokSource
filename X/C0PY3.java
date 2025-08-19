package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PY3, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PY3 implements InterfaceC656760Pih {
    public final C0PPV LIZ = new C0PPV();
    public final HashMap<Long, C0PY8> LIZIZ;
    public final C0PY6 LIZJ;

    @Override // X.InterfaceC656760Pih
    public final void clear() {
        this.LIZIZ.clear();
    }

    public C0PY3() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            iMiddlewareUserCenterUser.getCurrentUserIdStr();
        }
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new C0PY6(this);
    }

    public static C0PYK LIZJ(long j, C0PYA c0pya) {
        if (c0pya.LIZJ.isEmpty()) {
            return new C0PYH(j);
        }
        return new C0PYL(c0pya.LIZJ, c0pya.LIZIZ, j);
    }

    @Override // X.InterfaceC656760Pih
    public final C0PYK LIZIZ(int i, long j, String savePath) {
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        C0PYB.LIZ.getClass();
        C0PYA c0pyaLIZ = C0PYB.LIZ(i, j, savePath, "");
        return LIZJ(c0pyaLIZ.LIZ, c0pyaLIZ);
    }

    @Override // X.InterfaceC656760Pih
    public final void LIZ(int i, String url, long j, Function1 callBack) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadAndParse：");
        sb.append(j);
        sb.append(", type:");
        sb.append(i);
        ALogger.i("CommonLyricResourceManager", StringBuilderCache.release(sb));
        if (this.LIZIZ.containsKey(Long.valueOf(j))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j);
            sb2.append(" is download or already parse");
            ALogger.i("downAndParse", StringBuilderCache.release(sb2));
            C0PY8 c0py8 = this.LIZIZ.get(Long.valueOf(j));
            if (c0py8 != null && !c0py8.LIZ.contains(callBack)) {
                c0py8.LIZ.add(callBack);
                return;
            }
            return;
        }
        C648750PPy c648750PPy = new C648750PPy(i, j, url, C648540PPd.LJFF(j, url));
        HashMap<Long, C0PY8> map = this.LIZIZ;
        Long lValueOf = Long.valueOf(j);
        C0PY8 c0py82 = new C0PY8();
        if (!c0py82.LIZ.contains(callBack)) {
            c0py82.LIZ.add(callBack);
        }
        map.put(lValueOf, c0py82);
        if (new File(c648750PPy.LIZLLL).exists()) {
            this.LIZJ.LIZ(c648750PPy);
        } else {
            this.LIZ.LIZ(c648750PPy, this.LIZJ);
        }
    }
}
