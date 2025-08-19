package X;

import android.content.Context;
import com.lynx.canvas.KryptonVideoPlayer;
import com.lynx.canvas.KryptonVideoPlayerService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18lH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21419218lH extends KryptonVideoPlayerService {
    public final Context LIZ;
    public final Map<String, String> LIZIZ;
    public final InterfaceC21538919Ay LIZJ;

    @Override // com.lynx.canvas.KryptonVideoPlayerService
    public final KryptonVideoPlayer createVideoPlayer(Map<String, String> map) {
        return new C2351031Gtm(this.LIZ, map, this.LIZIZ, this.LIZJ);
    }

    public C21419218lH(Context context, Map<String, String> map, InterfaceC21538919Ay interfaceC21538919Ay) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = map;
        this.LIZJ = interfaceC21538919Ay;
    }
}
