package X;

import android.content.Context;
import com.bytedance.android.live.base.model.ShortTouchArea;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0sKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627020sKf implements InterfaceC1627420sLJ {
    public final ShortTouchArea a;
    public final DataCenter b;
    public final C1627010sKe c;
    public InterfaceC1614920s19 d;
    public Disposable e;
    public boolean f;

    @Override // X.InterfaceC1627420sLJ
    public final void onPause() throws JSONException {
        this.c.onPause();
    }

    @Override // X.InterfaceC1627420sLJ
    public final void onResume() throws JSONException {
        this.c.onResume();
    }

    public C1627020sKf(Context context, ShortTouchArea info, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = info;
        this.b = dataCenter;
        this.c = new C1627010sKe(context, info.LIZ);
    }
}
