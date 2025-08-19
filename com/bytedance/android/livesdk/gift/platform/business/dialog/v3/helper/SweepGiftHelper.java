package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper;

import X.C1603160riB;
import X.C1637570sbg;
import X.C1651860syj;
import X.C945080aal;
import Y.AConsumerS120S0100000_33;
import android.graphics.Bitmap;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SweepGiftHelper {
    public static final /* synthetic */ int LJ = 0;
    public final C1603160riB LIZ;
    public final GiftIconMaskView LIZIZ;
    public C1651860syj LIZJ;
    public Disposable LIZLLL;

    public final void LIZ(Function0<Unit> function0) {
        IImageModel iImageModel;
        C1651860syj c1651860syj = this.LIZJ;
        if (c1651860syj != null) {
            iImageModel = c1651860syj.LJIILJJIL;
        } else {
            iImageModel = null;
        }
        Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LIZLLL = observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS506S0200000_33(this, (SweepGiftHelper) function0, (Function0<Unit>) 0), 8), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 21), 8));
    }

    public SweepGiftHelper(C1603160riB giftImageMaskHelper, GiftIconMaskView giftImageMaskView) {
        Intrinsics.checkNotNullParameter(giftImageMaskHelper, "giftImageMaskHelper");
        Intrinsics.checkNotNullParameter(giftImageMaskView, "giftImageMaskView");
        this.LIZ = giftImageMaskHelper;
        this.LIZIZ = giftImageMaskView;
    }
}
