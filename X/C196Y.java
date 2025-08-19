package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commercialize.depend.CommercializeFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.196Y, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C196Y implements ICommercializeFeedDepend {
    public static final C196Y LIZIZ = new C196Y();
    public final /* synthetic */ ICommercializeFeedDepend LIZ = CommercializeFeedDependImpl.LJFF();

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LIZ(Context context, Throwable th) {
        this.LIZ.LIZ(context, th);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LIZIZ(Context context, Aweme aweme) {
        return this.LIZ.LIZIZ(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final InterfaceC879330YUu LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LIZLLL(Context context, Aweme aweme, C21615119bm adViewController, int i, InterfaceC1564960qiZ adOpenCallBack) {
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        Intrinsics.checkNotNullParameter(adOpenCallBack, "adOpenCallBack");
        return this.LIZ.LIZLLL(context, aweme, adViewController, i, adOpenCallBack);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LJ(String str) {
        return this.LIZ.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIIIIZZ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ.LJIIIIZZ(aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIIIZ(Aweme aweme) {
        this.LIZ.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIIJ(int i, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJIIJ(i, callback);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LJIIJJI(Context context, Aweme aweme, C21615119bm adViewController, int i, String str, InterfaceC1564960qiZ adOpenCallBack, C1566350qko c1566350qko) {
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        Intrinsics.checkNotNullParameter(adOpenCallBack, "adOpenCallBack");
        return this.LIZ.LJIIJJI(context, aweme, adViewController, i, str, adOpenCallBack, c1566350qko);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIIL(Aweme aweme) {
        this.LIZ.LJIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIILIIL(Aweme aweme, String str, Map map) {
        this.LIZ.LJIILIIL(aweme, str, map);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIILJJIL(Context context, Aweme aweme, C1566690qlM buttonClickEvent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
        this.LIZ.LJIILJJIL(context, aweme, buttonClickEvent);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final Bundle LJIILL(Context context, Aweme aweme) {
        return this.LIZ.LJIILL(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final InterfaceC1555710qTe LJIILLIIL(Activity activity, InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.LIZ.LJIILLIIL(activity, listener);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIJ(Aweme aweme, String str) {
        this.LIZ.LJIJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final Bundle LJIJI(Context context, Aweme aweme, boolean z) {
        return this.LIZ.LJIJI(context, aweme, true);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIJJ(boolean z) {
        this.LIZ.LJIJJ(z);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final int getDesiredTopSpaceHeight() {
        return this.LIZ.getDesiredTopSpaceHeight();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final Gson getGson() {
        return this.LIZ.getGson();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean isAwesomeSplashAd(Aweme aweme) {
        return this.LIZ.isAwesomeSplashAd(aweme);
    }
}
