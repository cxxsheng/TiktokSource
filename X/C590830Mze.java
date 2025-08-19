package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.mall.model.SkinConfig;
import com.bytedance.android.shopping.api.mall.model.SkinConfigStyle;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.BtmData;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* renamed from: X.0Mze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590830Mze extends C590840Mzf {
    public BtmData j;
    public final String k;
    public HeaderCardData l;

    /* renamed from: m, reason: collision with root package name */
    public View f1816m;
    public SkinConfig n;
    public CoroutineScope o;

    @Override // X.C590840Mzf, X.InterfaceC590870Mzi
    public final void onRelease() {
        super.onRelease();
        CoroutineScope coroutineScope = this.o;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
    }

    public final SkinConfigStyle LIZIZ() {
        if (this.f) {
            SkinConfig skinConfig = this.n;
            if (skinConfig == null) {
                return null;
            }
            return skinConfig.getDark();
        }
        SkinConfig skinConfig2 = this.n;
        if (skinConfig2 == null) {
            return null;
        }
        return skinConfig2.getLight();
    }

    @Override // X.C590840Mzf, X.InterfaceC590870Mzi
    public final void G1(View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        this.f1816m = cardView;
        this.o = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)));
        super.G1(cardView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C590830Mze(Context context, ECMallFeed mallFeed, String sceneID) {
        super(context, mallFeed, sceneID);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mallFeed, "mallFeed");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        this.k = "ec_na_mall_header";
    }
}
