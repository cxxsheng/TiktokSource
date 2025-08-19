package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.aweme.evil.NativeCard;
import com.bytedance.ies.ugc.aweme.script.core.jni.JData;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868210ybg {
    public Object LIZ;
    public View LIZIZ;
    public JData LIZJ;
    public final Context LIZLLL;
    public final Map<String, ? extends Object> LJ;
    public final Object LJFF;
    public final C1868610ycK LJI;
    public final LogMonitor LJII;

    public C1868210ybg(Context context, Map globalProps, NativeCard nativeCard, C1868610ycK c1868610ycK, LogMonitor logMonitor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        this.LIZLLL = context;
        this.LJ = globalProps;
        this.LJFF = nativeCard;
        this.LJI = c1868610ycK;
        this.LJII = logMonitor;
    }
}
