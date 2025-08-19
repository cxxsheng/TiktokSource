package X;

import android.app.Activity;
import android.graphics.Rect;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JA6, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JA6 {
    public static final /* synthetic */ int LJFF = 0;
    public final BdpAppContext LIZ;
    public final int LIZIZ;
    public final C0JA8 LIZJ;
    public final Object LIZLLL;
    public boolean LJ;

    public abstract Chain<Throwable> LIZ();

    public abstract Chain<Throwable> LIZIZ(Activity activity, Rect rect, int i, int i2);

    public abstract Chain<Throwable> LIZJ();

    public C0JA6(BdpAppContext context, String appId, C0JA8 frameReader) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(frameReader, "frameReader");
        this.LIZ = context;
        this.LIZIZ = 4;
        this.LIZJ = frameReader;
        this.LIZLLL = new Object();
    }
}
