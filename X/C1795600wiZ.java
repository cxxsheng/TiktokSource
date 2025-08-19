package X;

import android.content.Context;
import com.lynx.canvas.KryptonVideoPlayer;
import com.lynx.canvas.KryptonVideoPlayerService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wiZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795600wiZ extends KryptonVideoPlayerService {
    public final Context LIZ;

    @Override // com.lynx.canvas.KryptonVideoPlayerService
    public final KryptonVideoPlayer createVideoPlayer(Map<String, String> map) {
        return new C1795590wiY(this.LIZ, map);
    }

    public C1795600wiZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.LIZ = applicationContext;
    }
}
