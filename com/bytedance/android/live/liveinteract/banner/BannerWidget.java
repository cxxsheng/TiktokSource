package com.bytedance.android.live.liveinteract.banner;

import X.C0BP1;
import X.C12M5;
import X.C1637570sbg;
import X.C1E6P;
import X.C945080aal;
import Y.AConsumerS136S0100000_49;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BannerWidget extends LiveWidget {
    public final IRoom a;
    public final long b;
    public final View c;
    public final C0BP1 d;
    public final CompositeDisposable e;
    public C1E6P f;
    public LabelBannerUrl g;
    public boolean h;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.e.clear();
        C1E6P c1e6p = this.f;
        if (c1e6p != null) {
            c1e6p.release();
        }
        this.f = null;
    }

    public final void Ig() {
        String str = String.format("onVisible, bannerId: %s", Arrays.copyOf(new Object[]{Long.valueOf(this.b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.d("BannerWidget", str);
        Jg();
    }

    public final void Jg() {
        String str = String.format("tryReportPageView, bannerId: %s", Arrays.copyOf(new Object[]{Long.valueOf(this.b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.d("BannerWidget", str);
        if (this.h) {
            return;
        }
        C0BP1 c0bp1 = this.d;
        if ((c0bp1 == null || c0bp1.LIZIZ()) && this.g != null) {
            String str2 = String.format("tryReportPageView success, bannerId: %s", Arrays.copyOf(new Object[]{Long.valueOf(this.b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            ALogger.d("BannerWidget", str2);
            this.h = true;
        }
    }

    public final void Kg() {
        IRoom iRoom = this.a;
        if (iRoom != null) {
            long roomId = iRoom.getRoomId();
            String str = String.format("updateBannerUrl getActivityLinks start, bannerId: %s", Arrays.copyOf(new Object[]{Long.valueOf(this.b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ALogger.i("BannerWidget", str);
            Observable<C12M5<KtvActivityLinkResponse>> activityLinks = ((BannerApi) LiveClient.get().getService(BannerApi.class)).getActivityLinks(roomId, String.valueOf(this.b), "");
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(activityLinks.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 90), 41), new AConsumerS136S0100000_49((Function1) AFLambdaS408S0000000_49.get$arr$(20), 41)), this.e);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
        }
        IRoom iRoom = this.a;
        if (iRoom != null) {
            long roomId = iRoom.getRoomId();
            String str = String.format("getActivityLinks start, bannerId: %s", Arrays.copyOf(new Object[]{Long.valueOf(this.b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ALogger.i("BannerWidget", str);
            Observable<C12M5<KtvActivityLinkResponse>> activityLinks = ((BannerApi) LiveClient.get().getService(BannerApi.class)).getActivityLinks(roomId, String.valueOf(this.b), "");
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(activityLinks.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 88), 41), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 89), 41)), this.e);
        }
    }

    public /* synthetic */ BannerWidget(IRoom iRoom) {
        this(iRoom, 23L, "connection_request_panel", null, null);
    }

    public BannerWidget(IRoom iRoom, long j, String showPage, View view, C0BP1 c0bp1) {
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        this.a = iRoom;
        this.b = j;
        this.c = view;
        this.d = c0bp1;
        this.e = new CompositeDisposable();
    }
}
