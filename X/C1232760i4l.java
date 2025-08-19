package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;

/* renamed from: X.0i4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1232760i4l extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public boolean c;
    public long d;
    public boolean e;

    public final void Yk1(boolean z) {
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIntercept: ");
        sb.append(z);
        splashAdLogger.i("InterceptVideoPlay", StringBuilderCache.release(sb));
        this.a.setValue(Boolean.valueOf(z));
        if (this.e != z) {
            if (z) {
                this.d = System.currentTimeMillis();
                C997103oM.LIZ.LIZIZ("InterceptVideoPlay", Boolean.TRUE);
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("intercept_duration", Long.valueOf(System.currentTimeMillis() - this.d));
                linkedHashMap.put("should_intercept", Boolean.valueOf(this.c));
                this.d = 0L;
                this.c = false;
            }
            this.e = z;
        }
    }
}
