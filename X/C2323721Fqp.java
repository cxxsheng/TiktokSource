package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.live.core.setting.LIVE_DSL_NEW_LYNX_AIR_NO_JS;
import com.bytedance.android.livesdk.dslservice.slice.SliceViewUtilsKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323721Fqp extends AbstractC2323761Fqt {
    public static final /* synthetic */ int LJI = 0;
    public final SlcTemplateViewInfo LIZJ;
    public final C2323751Fqs LIZLLL;
    public C955860as9 LJ;
    public C1896760zLj LJFF;

    @Override // X.InterfaceC956240asl
    public final View getView() {
        return this.LIZJ.getView();
    }

    @Override // X.InterfaceC956240asl
    public final void release() {
        Function2<? super C2323751Fqs, ? super InterfaceC956240asl, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke(this.LIZLLL, this);
        }
        if (LIVE_DSL_NEW_LYNX_AIR_NO_JS.INSTANCE.getValue().booleanValue()) {
            this.LJ = null;
            this.LJFF = null;
        }
    }

    @Override // X.InterfaceC956240asl
    public final void LIZ(C956350asw c956350asw) {
        C1896760zLj c1896760zLj = this.LJFF;
        if (c1896760zLj != null) {
            c1896760zLj.LIZ = c956350asw;
        }
    }

    public C2323721Fqp(SlcTemplateViewInfo sliceView, C2323751Fqs key) {
        Intrinsics.checkNotNullParameter(sliceView, "sliceView");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZJ = sliceView;
        this.LIZLLL = key;
    }

    @Override // X.InterfaceC956240asl
    public final void LIZIZ(AbstractC2323771Fqu lifeType, boolean z) {
        Map<String, IAction> action;
        IAction iAction;
        Intrinsics.checkNotNullParameter(lifeType, "lifeType");
        C955860as9 c955860as9 = this.LJ;
        if ((c955860as9 != null && c955860as9.LIZIZ) || z) {
            String str = lifeType.LIZ;
            ISlcElement slcElement = this.LIZJ.getSlcElement();
            if (slcElement != null && (action = slcElement.getAction()) != null && (iAction = action.get(str)) != null) {
                this.LIZJ.getTemplateContext().dispatchAction(iAction, this.LIZJ.getView(), this.LIZJ.getTemplateContext().getDataCtx(), null);
            }
        }
    }

    @Override // X.InterfaceC956240asl
    public final void LIZJ(int i, String str, Map map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SliceViewUtilsKt.LIZ(this.LIZJ, str, map, i);
        if (C2323881Fr5.LIZ.getValue().booleanValue()) {
            C2323661Fqj.LIZLLL.LJIIIIZZ(System.currentTimeMillis() - jCurrentTimeMillis, this.LIZLLL.LIZ, "BindData");
        }
    }
}
