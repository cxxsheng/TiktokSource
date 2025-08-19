package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0rny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606750rny {
    public static final /* synthetic */ int LIZJ = 0;
    public final Rect LIZ = new Rect(0, 0, 0, 0);
    public String LIZIZ;

    static {
        new C1606740rnx();
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorMsg: ");
        sb.append(str);
        sb.append(", image_url: ");
        sb.append(this.LIZIZ);
        CrashlyticsWrapper.log("ResizableImageLoader", StringBuilderCache.release(sb));
    }
}
