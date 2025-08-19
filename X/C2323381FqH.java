package X;

import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323381FqH implements InterfaceC1095170eUq {
    public final BulletContainerWithData LIZ = new BulletContainerWithData();

    @Override // X.InterfaceC1095170eUq
    public final HashMap<String, Object> getData() {
        return this.LIZ.LIZIZ.getData();
    }

    @Override // X.InterfaceC1095170eUq
    public final void bindView(Object bulletContainerView) {
        Intrinsics.checkNotNullParameter(bulletContainerView, "bulletContainerView");
        this.LIZ.bindView((BulletContainerView) bulletContainerView, null);
    }
}
