package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim;
import com.facebook.cache.common.CacheKey;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0zDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891890zDs extends AbstractC1895190zJC {
    public final AbstractC1895050zIy LIZJ;
    public final InterfaceC1891990zE2 LIZLLL;
    public final InterfaceC1883490z0K LJ;
    public final Map<String, Integer> LJFF;
    public final boolean LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Function2<InterfaceC1895210zJE, Boolean, Unit> LJIIJ;
    public final List<String> LJIIJJI;
    public final List<HSImageView> LJIIL;
    public final Set<Animatable> LJIILIIL;
    public final Set<Animatable> LJIILJJIL;
    public boolean LJIILL;
    public ImageRequest LJIILLIIL;

    public final void LIZIZ() {
        CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache;
        Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = this.LJIIJ;
        if (function2 != null) {
            function2.invoke(this, Boolean.FALSE);
        }
        this.LIZJ.LJIIIZ();
        stop();
        if (C0Q6W.LJJIJLIJ() && (countingMemoryCache = C1889550zA6.LIZ) != null) {
            countingMemoryCache.removeAll(new InterfaceC1885200z35() { // from class: X.0z01
                @Override // X.InterfaceC1885200z35
                public final boolean apply(Object obj) {
                    Uri sourceUri;
                    String string;
                    String string2;
                    CacheKey cacheKey = (CacheKey) obj;
                    ImageRequest imageRequest = this.LIZ.LJIILLIIL;
                    if (imageRequest != null && (sourceUri = imageRequest.getSourceUri()) != null && (string = sourceUri.toString()) != null && (string2 = Integer.valueOf(string.hashCode()).toString()) != null && !TextUtils.isEmpty(string2) && StringsKt__StringsKt.indexOf$default((CharSequence) cacheKey.toString(), string2, 0, false, 6, (Object) null) != -1) {
                        return true;
                    }
                    return false;
                }
            });
        }
        this.LJIILL = true;
    }

    @Override // X.InterfaceC1895210zJE
    public final void stop() {
        Iterator it = ((ArrayList) this.LJIIL).iterator();
        while (it.hasNext()) {
            ((DraweeView) it.next()).setController(null);
        }
        final FrameLayout frameLayoutI4 = this.LIZLLL.I4();
        TimonTransmit.android_view_View_post(frameLayoutI4, new Runnable() { // from class: X.0z0A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1891890zDs c1891890zDs = this.a;
                List<HSImageView> list = c1891890zDs.LJIIL;
                FrameLayout frameLayout = frameLayoutI4;
                for (HSImageView hSImageView : list) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, hSImageView);
                    c1891890zDs.LJ.LIZIZ(hSImageView);
                }
                ((ArrayList) this.a.LJIIL).clear();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0107  */
    @Override // X.InterfaceC1895210zJE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void start() {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1891890zDs.start():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1891890zDs(C671890QGy revenueData, AbstractC1895050zIy mTask, InterfaceC1891990zE2 mSeatInfoProvider, IInteractEmojiAnim animationData, C1891980zE1 mViewProvider, Map mDelayMap, boolean z, String mTaskID, int i, boolean z2, Function2 function2) {
        super(revenueData, animationData);
        Intrinsics.checkNotNullParameter(revenueData, "revenueData");
        Intrinsics.checkNotNullParameter(mTask, "mTask");
        Intrinsics.checkNotNullParameter(mSeatInfoProvider, "mSeatInfoProvider");
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        Intrinsics.checkNotNullParameter(mViewProvider, "mViewProvider");
        Intrinsics.checkNotNullParameter(mDelayMap, "mDelayMap");
        Intrinsics.checkNotNullParameter(mTaskID, "mTaskID");
        this.LIZJ = mTask;
        this.LIZLLL = mSeatInfoProvider;
        this.LJ = mViewProvider;
        this.LJFF = mDelayMap;
        this.LJI = z;
        this.LJII = mTaskID;
        this.LJIIIIZZ = i;
        this.LJIIIZ = z2;
        this.LJIIJ = function2;
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
        this.LJIILIIL = new LinkedHashSet();
        this.LJIILJJIL = new LinkedHashSet();
    }
}
