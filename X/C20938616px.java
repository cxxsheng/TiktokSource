package X;

import android.view.TextureView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20938616px extends AbstractC20938816pz {
    public final TextureView LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextureRenderView(render=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20938616px(TextureView textureView, boolean z) {
        super(textureView, z);
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        this.LIZLLL = textureView;
    }
}
