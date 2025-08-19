package X;

import android.content.Context;
import com.bytedance.android.live.profit.player.OpenAssetUtils;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0rkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1604640rkZ extends InterfaceC1458510nws {
    Class<? extends Widget> Ce1();

    void Ri1(AbstractC955140aqz abstractC955140aqz);

    InterfaceC955150ar0 UO0(Context context);

    void WN0(C1608060rq5 c1608060rq5);

    Disposable b11(long j, C1605880rmZ c1605880rmZ);

    AbstractC955140aqz dU0();

    void go0(IAssetsManager iAssetsManager, long j, int i, Function2 function2);

    AbstractC1597450rYy<C1605750rmM> qb(String str);

    PublishSubject so0();

    OpenAssetUtils uk();

    InterfaceC1605670rmE x21();
}
