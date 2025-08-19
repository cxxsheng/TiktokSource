package X;

import android.content.Context;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ImageInterceptor;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pmG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528810pmG implements ImageInterceptor {
    public final LynxViewClient a;

    public C1528810pmG(LynxViewClient lynxViewClient) {
        Intrinsics.checkNotNullParameter(lynxViewClient, "lynxViewClient");
        this.a = lynxViewClient;
    }

    @Override // com.lynx.tasm.behavior.ImageInterceptor
    public final String shouldRedirectImageUrl(String str) {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldRedirectImageUrl: ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        hybridLogger.getClass();
        HybridLogger.LIZIZ("DefaultImageInterceptor", strRelease, null, null);
        return this.a.shouldRedirectImageUrl(str);
    }

    @Override // com.lynx.tasm.behavior.ImageInterceptor
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("DefaultImageInterceptor", "loadImage", null, null);
        this.a.loadImage(context, str, str2, f, f2, transformer, handler);
    }
}
