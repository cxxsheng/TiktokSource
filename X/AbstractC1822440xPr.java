package X;

import android.view.View;
import com.bytedance.android.xr.floating.XrFloatingWindowParam;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1822440xPr extends AbstractC1821840xOt {
    public final XrFloatingWindowParam LJIIIZ;
    public InterfaceC1822520xPz LJIIJ;
    public boolean LJIIJJI;

    public void LJIILL() {
    }

    public abstract void LJIILLIIL(Float f, boolean z);

    public abstract void LJIJ();

    public abstract void LJIJI();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1822440xPr(View host, XrFloatingWindowParam params) {
        super(host, XrSceneEnum.INTERACT, true, true);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LJIIIZ = params;
        this.LJIIJJI = true;
    }
}
