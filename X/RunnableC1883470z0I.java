package X;

import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animation.tasklet.PathEffectAnimationTasklet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0z0I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1883470z0I implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PathEffectAnimationTasklet a;

    public RunnableC1883470z0I(PathEffectAnimationTasklet pathEffectAnimationTasklet) {
        this.a = pathEffectAnimationTasklet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<HSImageView> list = this.a.LJIIIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<HSImageView> it = list.iterator();
        while (it.hasNext()) {
            it.next().setController(null);
            arrayList.add(Unit.INSTANCE);
        }
        PathEffectAnimationTasklet pathEffectAnimationTasklet = this.a;
        for (HSImageView hSImageView : pathEffectAnimationTasklet.LJIIIZ) {
            FrameLayout frameLayout = pathEffectAnimationTasklet.LJIILIIL;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, hSImageView);
            }
            pathEffectAnimationTasklet.LJ.LIZIZ(hSImageView);
        }
        ((ArrayList) this.a.LJIIIZ).clear();
    }
}
