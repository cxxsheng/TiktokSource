package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790220wZt implements InterfaceC1790230wZu {
    public AnonymousClass0399 LIZ;

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC1790230wZu
    public final boolean LJ(InterfaceC1790950wb4 component) {
        boolean z;
        List<C1790020wZZ> listLIZ;
        Intrinsics.checkNotNullParameter(component, "component");
        PzComponent pzComponent = (PzComponent) component;
        C1790490waK c1790490waK = pzComponent.LIZJ;
        if (c1790490waK == null) {
            return true;
        }
        AnonymousClass0399 anonymousClass0399 = this.LIZ;
        if (anonymousClass0399 != null && (listLIZ = anonymousClass0399.LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (C1790360wa7.LIZ(pzComponent, c1790490waK, (C1790020wZZ) next)) {
                    if (next != null) {
                        z = true;
                    }
                }
            }
            z = false;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Map<Object, Object> mapLIZ;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.LIZ == null && (mapLIZ = model.LIZ()) != null && !mapLIZ.isEmpty()) {
            try {
                Map<Object, Object> mapLIZ2 = model.LIZ();
                if (mapLIZ2 != null) {
                    String json = GsonUtil.getGson().toJson(mapLIZ2);
                    if (!TextUtils.isEmpty(json)) {
                        this.LIZ = (AnonymousClass0399) GsonUtil.fromJson(json, AnonymousClass0399.class);
                    }
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.str.com.pzb", "in", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1790600waV.LIZ.LIZIZ("PzBlackListStrategy", O.C("process data error. ", thM1869exceptionOrNullimpl.getMessage()), thM1869exceptionOrNullimpl);
            }
        }
    }
}
