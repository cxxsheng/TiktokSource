package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849340y7F implements IFeedGuideShareDataFetcher {
    @Override // com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher
    public final int LIZ() {
        return IFeedGuideShareDataFetcher.DefaultImpls.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher
    public final void LIZIZ(Aweme aweme, Function1<? super List<FastShareTarget>, Unit> successCallback, Function1<? super Throwable, Unit> errorCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        IFeedGuideShareDataFetcher.DefaultImpls.LIZJ(this, successCallback, errorCallback);
    }
}
