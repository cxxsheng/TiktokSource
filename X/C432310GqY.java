package X;

import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.BaseImuseResp;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432310GqY implements Observer<Object> {
    @Override // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof CronetIOException) {
            C433190Gry c433190Gry = C433190Gry.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request fail e = ");
            sb.append(((CronetIOException) e).getStatusCode());
            ToolsLogUtil.e(c433190Gry, "ImuseUtilsExt", StringBuilderCache.release(sb));
            return;
        }
        C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request fail e = ");
        sb2.append(e);
        ToolsLogUtil.e(c433190Gry2, "ImuseUtilsExt", StringBuilderCache.release(sb2));
    }

    @Override // io.reactivex.Observer
    public final void onNext(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        if (t2 instanceof BaseImuseResp) {
            BaseNetResponse baseNetResponse = (BaseNetResponse) t2;
            if (baseNetResponse.getStatus_code() == 0) {
                C433190Gry c433190Gry = C433190Gry.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request success data = ");
                sb.append(t2);
                ToolsLogUtil.i(c433190Gry, "ImuseUtilsExt", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("code != 0, msg = ");
            sb2.append(baseNetResponse.getMessage());
            onError(new Throwable(StringBuilderCache.release(sb2)));
        }
    }
}
