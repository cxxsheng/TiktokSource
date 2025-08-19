package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ocn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484500ocn extends C1449260nhx<IHostCommerceServiceLive> implements C0BZZ {
    public C1484500ocn() {
        super(ServiceManager.getService(IHostCommerceServiceLive.class));
    }

    @Override // X.C0BZZ
    public final JSONObject LJI() {
        IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) this.LIZ;
        if (iHostCommerceServiceLive != null) {
            return iHostCommerceServiceLive.getLiveShoppingData(20);
        }
        return null;
    }

    @Override // X.C0BZZ
    public final void tryShowLiveFlashFragment(Context context, Bundle bundle, Function1<? super DialogFragment, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) this.LIZ;
        if (iHostCommerceServiceLive != null) {
            iHostCommerceServiceLive.tryShowLiveFlashFragment(context, bundle, function1);
        }
    }
}
