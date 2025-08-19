package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.LinkedHashMap;

/* renamed from: X.0d53, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040740d53 extends BaseRequestListener {
    public final String LIZ;

    public C1040740d53(String str) {
        this.LIZ = str;
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentImage#onRequestSuccess: cid=");
        sb.append(this.LIZ);
        sb.append(", request=");
        sb.append(imageRequest);
        sb.append(", requestId=");
        sb.append(str);
        sb.append(", isPrefetch=");
        sb.append(z);
        C1053000dOp.LJ(StringBuilderCache.release(sb));
        C1040630d4s c1040630d4s = (C1040630d4s) ((LinkedHashMap) C1040620d4r.LIZ).get(this.LIZ);
        if (c1040630d4s != null && c1040630d4s.LIZJ == 0) {
            c1040630d4s.LIZJ = System.currentTimeMillis();
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentImage#onRequestFailure: cid=");
        sb.append(this.LIZ);
        sb.append(", request=");
        sb.append(imageRequest);
        sb.append(", requestId=");
        sb.append(str);
        sb.append(", throwable=");
        sb.append(th);
        sb.append(", isPrefetch=");
        sb.append(z);
        C1053000dOp.LJ(StringBuilderCache.release(sb));
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentImage#onRequestStart: cid=");
        sb.append(this.LIZ);
        sb.append(", request=");
        sb.append(imageRequest);
        sb.append(", callerContext=");
        sb.append(obj);
        sb.append(", requestId=");
        sb.append(str);
        sb.append(", isPrefetch=");
        sb.append(z);
        C1053000dOp.LJ(StringBuilderCache.release(sb));
    }
}
