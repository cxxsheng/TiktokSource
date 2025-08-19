package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;

/* renamed from: X.0Kbr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class CallableC525120Kbr<V> implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ EncryptedVideoContent b;
    public final /* synthetic */ EncryptUrlModel c;
    public final /* synthetic */ boolean d;

    public CallableC525120Kbr(EncryptUrlModel encryptUrlModel, EncryptedVideoContent encryptedVideoContent, String str, boolean z) {
        this.a = str;
        this.b = encryptedVideoContent;
        this.c = encryptUrlModel;
        this.d = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveToDB localPath = ");
        sb.append(this.a);
        sb.append(", encryptedVideoContent = ");
        sb.append(this.b);
        sb.append(", encryptedPosterContent = ");
        sb.append(this.c);
        IMLog.i("ImResCacheManager-im-media", StringBuilderCache.release(sb));
        ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
        String strLIZIZ = C525130Kbs.LIZIZ(Boolean.valueOf(this.d), this.a);
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            ImResCacheModel imResCacheModel = new ImResCacheModel();
            imResCacheModel.setMd5(strLIZIZ);
            imResCacheModel.setType(2);
            imResCacheModel.setEncryptUrlModel(this.c);
            imResCacheModel.setEncryptedVideoContent(this.b);
            C525130Kbs.LIZLLL(strLIZIZ, imResCacheModel, 2);
            C1729970v0i.LJ(imResCacheModel);
        }
        return Unit.INSTANCE;
    }
}
