package X;

import com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesActivePlayMob;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tLM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1665890tLM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HorizonSlidesActivePlayMob a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;

    public RunnableC1665890tLM(HorizonSlidesActivePlayMob horizonSlidesActivePlayMob, String str, int i) {
        this.a = horizonSlidesActivePlayMob;
        this.b = str;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HorizonSlidesActivePlayMob horizonSlidesActivePlayMob = this.a;
        if (!horizonSlidesActivePlayMob.B) {
            return;
        }
        if (Intrinsics.areEqual(HorizonSlidesActivePlayMob.LJJIL(horizonSlidesActivePlayMob.f), Boolean.FALSE)) {
            HorizonSlidesActivePlayMob horizonSlidesActivePlayMob2 = this.a;
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NotVisibleToUser DelayCheckCount=");
            sb.append(this.c);
            horizonSlidesActivePlayMob2.LJJIZ(str, StringBuilderCache.release(sb), false);
            return;
        }
        HorizonSlidesActivePlayMob horizonSlidesActivePlayMob3 = this.a;
        String str2 = this.b;
        int i = this.c + 1;
        if (horizonSlidesActivePlayMob3.B && horizonSlidesActivePlayMob3.f != null && i <= 20) {
            RunnableC1665890tLM runnableC1665890tLM = new RunnableC1665890tLM(horizonSlidesActivePlayMob3, str2, i);
            horizonSlidesActivePlayMob3.D = runnableC1665890tLM;
            ThreadUtils.LIZJ(50L, runnableC1665890tLM);
        }
    }
}
