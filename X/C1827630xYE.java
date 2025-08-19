package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xferrari.toast.IXQToast;
import com.bytedance.android.xr.utils.XrDebugUtils;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xYE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827630xYE implements IXQToast, ByteXGenericLifecycleObserver {
    public final Context a;
    public IDuxToastOperation b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZJ() {
        IDuxToastOperation iDuxToastOperation = this.b;
        if (iDuxToastOperation != null) {
            iDuxToastOperation.dismiss();
        }
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void onDestory() {
        IDuxToastOperation iDuxToastOperation = this.b;
        if (iDuxToastOperation != null) {
            iDuxToastOperation.dismiss();
        }
    }

    public C1827630xYE(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZLLL(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (XrDebugUtils.LIZ()) {
            LIZ(text, z, true);
        }
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZ(String text, boolean z, boolean z2) {
        int i;
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = this.a;
        if (context instanceof Activity) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Activity activity = (Activity) context;
            if (z) {
                i = 3500;
            } else {
                i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            this.b = duxToastV2.LJFF(activity, new DuxToastContent.DuxToastTextContent(text), null, new DuxToastCenterLocation(0, 0), i, false, false, false);
            return;
        }
        this.b = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.a, text, null, null, z ? 1 : 0, false, null, false, 236, null);
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZIZ(Integer num, String text, boolean z) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = this.a;
        if (context instanceof Activity) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Activity activity = (Activity) context;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 3500;
            }
            this.b = duxToastV2.LJFF(activity, new DuxToastContent.DuxToastTextContent(text), null, new DuxToastCenterLocation(0, 0), iIntValue, false, false, false);
            return;
        }
        this.b = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.a, text, null, null, 1, false, null, false, 236, null);
    }
}
