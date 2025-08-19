package X;

import android.view.View;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.lynx.tasm.TemplateData;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Fqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323711Fqo extends AbstractC2323761Fqt {
    public static final /* synthetic */ int LJ = 0;
    public final AnnieXLynxView LIZJ;
    public C955860as9 LIZLLL;

    @Override // X.InterfaceC956240asl
    public final void LIZ(C956350asw c956350asw) {
    }

    @Override // X.InterfaceC956240asl
    public final View getView() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC956240asl
    public final void release() {
        this.LIZJ.destroy();
    }

    public C2323711Fqo(AnnieXLynxView lynxView, C2323751Fqs key) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZJ = lynxView;
    }

    @Override // X.InterfaceC956240asl
    public final void LIZIZ(AbstractC2323771Fqu lifeType, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(lifeType, "lifeType");
        C955860as9 c955860as9 = this.LIZLLL;
        if (((c955860as9 != null && c955860as9.LIZIZ) || z) && !Intrinsics.areEqual(lifeType, C2323901Fr7.LIZIZ)) {
            if (Intrinsics.areEqual(lifeType, C2323691Fqm.LIZIZ)) {
                this.LIZJ.onShow();
            } else {
                if (Intrinsics.areEqual(lifeType, C2323841Fr1.LIZIZ)) {
                    this.LIZJ.onHide();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // X.InterfaceC956240asl
    public final void LIZJ(int i, String str, Map map) {
        this.LIZJ.updateData(TemplateData.fromMap(map));
    }
}
