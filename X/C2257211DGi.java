package X;

import android.text.TextUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DGi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257211DGi implements C1DGR {
    public final C1DGR a;
    public final List<C1DHV> b;

    @Override // X.C1DGR
    public final IMessage decode(SdkMessage sdkMessage) {
        Object next;
        Intrinsics.checkNotNullParameter(sdkMessage, "sdkMessage");
        Iterator<T> it = this.b.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (TextUtils.equals(sdkMessage.method, ((C1DHV) next).pluginMessageMethod())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1DGR c1dgr = (C1DGR) next;
        if (c1dgr != null) {
            return c1dgr.decode(sdkMessage);
        }
        return this.a.decode(sdkMessage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2257211DGi(C1DGR defaultDecoder, List<? extends C1DHV> messagePlugins) {
        Intrinsics.checkNotNullParameter(defaultDecoder, "defaultDecoder");
        Intrinsics.checkNotNullParameter(messagePlugins, "messagePlugins");
        this.a = defaultDecoder;
        this.b = messagePlugins;
    }
}
