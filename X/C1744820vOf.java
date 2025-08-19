package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0vOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1744820vOf extends RunnableC1744890vOm {
    public CallbackRunnable _d_p;
    public long e;
    public InterfaceC558370LoO f;
    public ImageUploadLogParams g;

    public final String LJIILJJIL() {
        ImageUploadLogParams imageUploadLogParams = this.g;
        if (imageUploadLogParams != null) {
            return imageUploadLogParams.getUploadMethod();
        }
        return "pic_detail";
    }

    public static String LJIJJ(Message message) {
        if (message == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload");
        sb.append(message.getIndex());
        sb.append("_");
        sb.append(message.getUuid());
        return StringBuilderCache.release(sb);
    }
}
