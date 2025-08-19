package X;

import Y.AConsumerS129S0100000_42;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListManagerV1Impl;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListManagerV2Impl;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListTip;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.BaseAnchorListManager;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16b1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20846016b1 implements IAnchorListManager {
    public static final C20846016b1 LIZIZ = new C20846016b1();
    public final /* synthetic */ BaseAnchorListManager LIZ;

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final AnchorListTip LIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return this.LIZ.LIZ(userId);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LIZJ(ICommonFeedService.ItemSignature itemSignature, String zipUri, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        Intrinsics.checkNotNullParameter(zipUri, "zipUri");
        this.LIZ.LIZJ(itemSignature, zipUri, c765490Ttg);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LIZLLL(Function1<? super Boolean, Unit> function1) {
        this.LIZ.LIZLLL(function1);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final List<AnchorPublishStruct> LJ(ExtensionMisc extensionMisc) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        return this.LIZ.LJ(extensionMisc);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LJFF() {
        this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LJI(BDNetworkTagContextProviderAdapter provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ.LJI(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LJII(ICommonFeedService.ItemSignature itemSignature, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        this.LIZ.LJII(itemSignature, c765490Ttg);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final List<AnchorPublishStruct> getAnchorList() {
        return this.LIZ.getAnchorList();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final List<AnchorPublishStruct> LIZIZ() {
        return this.LIZ.LJIIIZ();
    }

    public C20846016b1() {
        BaseAnchorListManager anchorListManagerV1Impl;
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            anchorListManagerV1Impl = new AnchorListManagerV2Impl();
        } else {
            anchorListManagerV1Impl = new AnchorListManagerV1Impl();
        }
        this.LIZ = anchorListManagerV1Impl;
    }

    public final void LJIIIIZZ(String str, String str2, String str3, String str4, Function1<? super List<C1032070cr4>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BaseAnchorListManager baseAnchorListManager = this.LIZ;
        baseAnchorListManager.getClass();
        baseAnchorListManager.LIZ.getRecommendAnchors(str, str2, str3, str4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS888S0100000_4((Function1) callback, 163), 44), new AConsumerS129S0100000_42((Function1) new ALambdaS888S0100000_4((Function1) callback, 164), 44));
    }
}
