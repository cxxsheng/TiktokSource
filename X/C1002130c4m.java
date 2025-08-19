package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0c4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002130c4m implements InterfaceC1001910c4Q {
    public final /* synthetic */ Ref.ObjectRef<View> a;
    public final /* synthetic */ Activity b;

    @Override // X.InterfaceC1001910c4Q
    public final View getContainer() {
        return null;
    }

    @Override // X.InterfaceC1001910c4Q
    public final View getContentView() {
        return null;
    }

    @Override // X.InterfaceC1001910c4Q
    public final boolean needPreCapture() {
        return false;
    }

    @Override // X.InterfaceC1001910c4Q
    public final NearbyHalfType getHalfType() {
        return NearbyHalfType.OTHER;
    }

    @Override // X.InterfaceC1001910c4Q
    public final View getAnimView() {
        return this.a.element;
    }

    @Override // X.InterfaceC1001910c4Q
    public final void actualClose() {
        this.b.finish();
        EventBusWrapper.post(new C1002140c4n());
    }

    public C1002130c4m(Ref.ObjectRef<View> objectRef, Activity activity) {
        this.a = objectRef;
        this.b = activity;
    }
}
