package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1342250kvM<WidgetView extends View, Data> implements InterfaceC1342270kvO<Data> {
    public abstract C04EG LIZLLL();

    @Override // X.InterfaceC1342270kvO
    public final boolean LIZIZ(NewFaceStickerBean newFaceStickerBean) {
        return C1342040kv1.LIZIZ(newFaceStickerBean);
    }

    @Override // X.InterfaceC1342490kvk
    public final void LIZ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        container.addView(LIZLLL(), new ViewGroup.LayoutParams(-2, -2));
    }
}
