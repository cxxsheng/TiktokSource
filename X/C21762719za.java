package X;

import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.utils.background.BackgroundProvider;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21762719za implements BackgroundProvider.Callback {
    public final /* synthetic */ C21761519zO LIZ;

    public C21762719za(C21761519zO c21761519zO) {
        this.LIZ = c21761519zO;
    }

    @Override // com.bytedance.bdlocation.utils.background.BackgroundProvider.Callback
    public final void onAppBackgroundSwitch(final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppBackgroundSwitchTest isEnterBackground:");
        sb.append(z);
        Logger.i(StringBuilderCache.release(sb));
        if (LocationUtil.isMainThread()) {
            this.LIZ.LIZ.post(new Runnable() { // from class: X.19zu
                @Override // java.lang.Runnable
                public final void run() {
                    C21762719za c21762719za = this.a;
                    c21762719za.LIZ.LIZIZ(z);
                }
            });
        } else {
            this.LIZ.LIZIZ(z);
        }
    }
}
