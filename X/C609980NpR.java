package X;

import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.host.api.split.IECChangeOrientationListener;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import com.bytedance.android.window.shop.home.ECWindowParam;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NpR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609980NpR {
    public static ECWindowDialogFragment LIZ(ECWindowParam shopParam, Uri uri, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(shopParam, "shopParam");
        final ECWindowDialogFragment eCWindowDialogFragment = new ECWindowDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("shop_param", shopParam);
        bundle.putSerializable("entrance_info", String.valueOf(jSONObject));
        eCWindowDialogFragment.setArguments(bundle);
        eCWindowDialogFragment.setSchema(uri);
        if (shopParam.isCroppedStyle()) {
            eCWindowDialogFragment.getLifecycle().addObserver(new LifecycleObserver(eCWindowDialogFragment) { // from class: X.0D28
                public final C610710Nqc a;

                @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                public final Unit onCreate() {
                    IECPadSplitService padSplitService = ECBaseHostService.INSTANCE.getPadSplitService();
                    if (padSplitService != null) {
                        padSplitService.addChangeOrientationListener(this.a);
                        return Unit.INSTANCE;
                    }
                    return null;
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final Unit onDestroy() {
                    IECPadSplitService padSplitService = ECBaseHostService.INSTANCE.getPadSplitService();
                    if (padSplitService != null) {
                        padSplitService.removeChangeOrientationListener(this.a);
                        return Unit.INSTANCE;
                    }
                    return null;
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [X.0Nqc] */
                {
                    this.a = new IECChangeOrientationListener() { // from class: X.0Nqc
                        @Override // com.bytedance.android.ec.host.api.split.IECChangeOrientationListener
                        public final void onchange(int i) {
                            Pair<Integer, Integer> value;
                            if (i != 0 && (value = eCWindowDialogFragment.getViewModel().w.getValue()) != null && value.getFirst().intValue() >= 0) {
                                eCWindowDialogFragment.dismissAllowingStateLoss();
                            }
                        }
                    };
                }
            });
        }
        return eCWindowDialogFragment;
    }
}
