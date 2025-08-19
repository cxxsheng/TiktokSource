package X;

import Y.AConsumerS115S0100000_28;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.ab.ChallengeCoverFallback;
import com.ss.android.ugc.aweme.challenge.ab.ChallengePreloadCover;
import com.ss.android.ugc.aweme.challenge.utils.ChallengeCoverPreloadHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kdv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1331440kdv extends DummyImageDisplayListener {
    public final /* synthetic */ C1331450kdw LIZIZ;

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
    }

    public C1331440kdv(C1331450kdw c1331450kdw) {
        this.LIZIZ = c1331450kdw;
    }

    @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onStart(Uri uri, View view) {
        super.onStart(uri, view);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (ChallengeCoverPreloadHelper.LIZLLL == 0) {
            ChallengeCoverPreloadHelper.LIZLLL = jCurrentTimeMillis;
        }
        C1331450kdw c1331450kdw = this.LIZIZ;
        if (!c1331450kdw.L) {
            c1331450kdw.M = System.currentTimeMillis();
        }
        Disposable disposable = this.LIZIZ.f3209J;
        if (disposable != null) {
            disposable.dispose();
        }
        Lazy lazy = ChallengeCoverFallback.LIZ;
        if (((Number) ChallengeCoverFallback.LIZ.getValue()).intValue() != 0) {
            this.LIZIZ.f3209J = Observable.just("").delay(ChallengeCoverPreloadHelper.LIZIZ(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28(this, 17), new C694602gf());
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        boolean z;
        boolean z2;
        Disposable disposable = this.LIZIZ.f3209J;
        if (disposable != null) {
            disposable.dispose();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ.M;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        if (jCurrentTimeMillis > timeUnit.toMillis(1L)) {
            return;
        }
        ArrayList<Long> arrayList = ChallengeCoverPreloadHelper.LIZ;
        if (arrayList.size() < 5) {
            arrayList.add(Long.valueOf(jCurrentTimeMillis));
        }
        C1331450kdw c1331450kdw = this.LIZIZ;
        int i = c1331450kdw.K;
        String name = c1331450kdw.C;
        Intrinsics.checkNotNullParameter(name, "name");
        if (i < 9) {
            ArrayList<Integer> arrayList2 = ChallengeCoverPreloadHelper.LIZJ;
            arrayList2.add(Integer.valueOf(i));
            if (arrayList2.size() == 9) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - ChallengeCoverPreloadHelper.LIZLLL;
                if (jCurrentTimeMillis2 <= timeUnit.toMillis(1L)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("load_time", jCurrentTimeMillis2);
                    Lazy lazy = ChallengeCoverFallback.LIZ;
                    if (((Number) ChallengeCoverFallback.LIZ.getValue()).intValue() != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    eventMapBuilderNewBuilder.appendParam("fallback_static", Boolean.valueOf(z2));
                    Lazy lazy2 = ChallengePreloadCover.LIZ;
                    eventMapBuilderNewBuilder.appendParam("preload_cover", Boolean.valueOf(((Boolean) ChallengePreloadCover.LIZ.getValue()).booleanValue()));
                    eventMapBuilderNewBuilder.appendParam("fallback_time", ChallengeCoverPreloadHelper.LIZIZ());
                    eventMapBuilderNewBuilder.appendParam("challenge_name", name);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_first_page_load_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.utils.ChallengeCoverPreloadHelper", "com.ss.android.ugc.aweme.challenge.utils.ChallengeCoverPreloadHelper", "addPosition", "(ILjava/lang/String;)V", ProfileManager.VERSION);
                }
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("load_time", jCurrentTimeMillis);
        Lazy lazy3 = ChallengeCoverFallback.LIZ;
        if (((Number) ChallengeCoverFallback.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        eventMapBuilderNewBuilder2.appendParam("fallback_static", Boolean.valueOf(z));
        eventMapBuilderNewBuilder2.appendParam("fallback_static_this", Boolean.valueOf(this.LIZIZ.L));
        Lazy lazy4 = ChallengePreloadCover.LIZ;
        eventMapBuilderNewBuilder2.appendParam("preload_cover", Boolean.valueOf(((Boolean) ChallengePreloadCover.LIZ.getValue()).booleanValue()));
        eventMapBuilderNewBuilder2.appendParam("position", this.LIZIZ.K);
        eventMapBuilderNewBuilder2.appendParam("fallback_time", ChallengeCoverPreloadHelper.LIZIZ());
        eventMapBuilderNewBuilder2.appendParam("challenge_name", this.LIZIZ.C);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_cover_load_finish", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailAwemeViewHolder", "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailAwemeViewHolder$3", "onComplete", "(Landroid/net/Uri;Landroid/view/View;Lcom/bytedance/lighten/core/ImageInfo;Landroid/graphics/drawable/Animatable;)V", "0");
    }
}
