package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import android.app.Activity;
import android.content.Context;
import com.android.ttcjpaysdk.base.service.IHostApi;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Single;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17oO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21183717oO implements IHostApi {
    public final C21157217k7 LIZ;
    public final Context LIZIZ;

    @Override // com.android.ttcjpaysdk.base.service.IHostApi
    public final Activity getContext() {
        Context context = this.LIZIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return (Activity) context;
    }

    @Override // com.android.ttcjpaysdk.base.service.IHostApi
    public final int getPageHeight() {
        return (int) C1621630sBy.LJJIJ(this.LIZ.o);
    }

    @Override // com.android.ttcjpaysdk.base.service.IHostApi
    public final void clickConfirmBtn() {
        this.LIZ.g.onNext(Boolean.FALSE);
        this.LIZ.f4439t.onNext(Unit.INSTANCE);
    }

    @Override // com.android.ttcjpaysdk.base.service.IHostApi
    public final void fetchRenderData() {
        C21157217k7 c21157217k7 = this.LIZ;
        AbstractC21156117jw abstractC21156117jw = c21157217k7.f4438m;
        if (abstractC21156117jw == null) {
            return;
        }
        c21157217k7.f.LJJJJ.onNext(11);
        this.LIZ.d.LIZJ(Boolean.TRUE);
        Single singleDl1 = this.LIZ.dl1(2, CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(abstractC21156117jw.LJI())));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleDl1.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(abstractC21156117jw, this, 47), 564), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 303), 569)), this.LIZ.b);
    }

    public C21183717oO(Context context, C21157217k7 dialogContext) {
        Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = dialogContext;
        this.LIZIZ = context;
    }
}
