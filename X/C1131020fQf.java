package X;

import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rewarded_ad.pendant.RealApi;
import com.ss.android.ugc.aweme.rewarded_ad.pendant.ShoppingPendantApi;
import com.ss.android.ugc.aweme.rewarded_ad.pendant.ShoppingPendantManager;
import com.ss.android.ugc.pendant.IPendant;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131020fQf extends C1131780fRt implements InterfaceC1129580fOL {
    public final /* synthetic */ ShoppingPendantManager c;
    public final /* synthetic */ Activity d;

    @Override // X.InterfaceC1129580fOL
    public final void LJII() {
        this.c.LIZ(this.d);
    }

    @Override // X.C1131780fRt, X.InterfaceC1102320egN
    public final void uT() {
        String strLJI;
        ShoppingPendantManager shoppingPendantManager = this.c;
        Activity activity = this.d;
        shoppingPendantManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postShoppingPendantResult activity=");
        sb.append(activity);
        C1131050fQi.LIZIZ(StringBuilderCache.release(sb));
        RealApi realApi = ShoppingPendantApi.LIZ;
        C1131030fQg value = shoppingPendantManager.h.getValue();
        if (value != null) {
            strLJI = value.LJI();
        } else {
            strLJI = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("postShoppingPendantResult: sessionId=");
        sb2.append(strLJI);
        C1131050fQi.LIZIZ(StringBuilderCache.release(sb2));
        Observable<R> map = ShoppingPendantApi.LIZ.getShoppingBonus("done", null, strLJI).map(new AFunctionS458S0100000_25(AFLambdaS383S0000000_25.get$arr$(517), 12));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        map.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(shoppingPendantManager, activity, 43), 103), new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(activity, shoppingPendantManager, 44), 103));
    }

    @Override // X.C1131780fRt, X.InterfaceC1102320egN
    public final void onProgressUpdate(float f) {
        super.onProgressUpdate(f);
        this.c.f = (int) Math.ceil((1 - f) * r3.e);
        ShoppingPendantManager shoppingPendantManager = this.c;
        IPendant iPendant = shoppingPendantManager.g;
        if (iPendant != null) {
            String string = this.d.getString(R.string.__res_0x7f1182d9, Integer.valueOf(shoppingPendantManager.f));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iPendant.updateText(string);
        }
    }

    public C1131020fQf(ShoppingPendantManager shoppingPendantManager, Activity activity) {
        this.c = shoppingPendantManager;
        this.d = activity;
    }
}
