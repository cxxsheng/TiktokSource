package X;

import android.content.Context;
import android.net.Uri;
import android.os.IBinder;
import android.widget.ImageView;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.cut_ui.AbsServiceClient;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lqb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377740lqb extends AbsServiceClient<InterfaceC1377780lqf> implements InterfaceC1377780lqf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1377740lqb(Context context) {
        super(context, "com.ss.android.ugc.cut_ui.image.LOADER", null, new InterfaceC1377800lqh<InterfaceC1377780lqf>() { // from class: X.0lqc
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1377800lqh
            public final InterfaceC1377780lqf LIZ(IBinder iBinder) {
                Intrinsics.checkNotNullParameter(iBinder, "iBinder");
                if (!(iBinder instanceof InterfaceC1377780lqf)) {
                    return null;
                }
                return iBinder;
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1377780lqf
    public final boolean LIZ(Context context, Uri uri, ImageView view, int i, int i2) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(view, "view");
        ServiceConnectionC1377790lqg<INTERFACE> serviceConnectionC1377790lqg = this.e;
        Object value = null;
        if (serviceConnectionC1377790lqg != 0 && (liveData = serviceConnectionC1377790lqg.a) != null) {
            value = liveData.getValue();
        }
        InterfaceC1377780lqf interfaceC1377780lqf = (InterfaceC1377780lqf) value;
        if (interfaceC1377780lqf != null) {
            interfaceC1377780lqf.LIZ(context, uri, view, i, i2);
            Boolean bool = Boolean.TRUE;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return false;
    }
}
