package X;

import android.view.View;
import com.bytedance.android.ec.yata.YaTaInstance;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C354010DnY implements InterfaceC352070DkQ {
    public final YaTaInstance LIZ;

    public C354010DnY(YaTaInstance yataInstance) {
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        this.LIZ = yataInstance;
    }

    @Override // X.InterfaceC352070DkQ
    public Map<String, Object> getEventFields(C0E62 eventInput) {
        Intrinsics.checkNotNullParameter(eventInput, "eventInput");
        return eventInput.LJJII();
    }

    @Override // X.InterfaceC352070DkQ
    public Map<String, Object> getFieldsFromNode(C0E6Y renderObject) {
        Intrinsics.checkNotNullParameter(renderObject, "renderObject");
        return renderObject.LJIIJ();
    }

    @Override // X.InterfaceC352070DkQ
    public List<C0E6Y> getNodeListFilterFields(Function1<? super C0E6Y, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return this.LIZ.LJIJI(predicate);
    }

    @Override // X.InterfaceC352070DkQ
    public View getTriggerView(C0E62 eventInput) {
        Intrinsics.checkNotNullParameter(eventInput, "eventInput");
        return eventInput.LJIJJLI();
    }

    @Override // X.InterfaceC352070DkQ
    public View getViewByCode(String str) {
        if (str == null) {
            return null;
        }
        return this.LIZ.LJJIJIIJIL(str);
    }

    @Override // X.InterfaceC352070DkQ
    public Map<String, Object> getNodeFields(C0E62 eventInput) {
        Intrinsics.checkNotNullParameter(eventInput, "eventInput");
        C0E6Y c0e6yLJIJI = eventInput.LJIJI();
        if (c0e6yLJIJI != null) {
            return c0e6yLJIJI.LJIILLIIL();
        }
        return null;
    }

    @Override // X.InterfaceC352070DkQ
    public String getNodeId(C0E62 eventInput) {
        Intrinsics.checkNotNullParameter(eventInput, "eventInput");
        C0E6Y c0e6yLJIJI = eventInput.LJIJI();
        if (c0e6yLJIJI != null) {
            return c0e6yLJIJI.LJIJJ();
        }
        return null;
    }

    @Override // X.InterfaceC352070DkQ
    public View getPopupView(String str) {
        C354170Dno c354170Dno;
        if (str == null || (c354170Dno = (C354170Dno) ((LinkedHashMap) this.LIZ.LJIJJLI.LIZLLL).get(str)) == null) {
            return null;
        }
        return c354170Dno.LIZ;
    }

    @Override // X.InterfaceC352070DkQ
    public Map<String, Object> getTriggerFields(C0E62 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Object objLJIILJJIL = input.LJIILJJIL();
        if (objLJIILJJIL instanceof Map) {
            return (Map) objLJIILJJIL;
        }
        return null;
    }

    @Override // X.InterfaceC352070DkQ
    public void triggerEvent(View view, String str, String str2, Map<String, ? extends Object> map) {
        this.LIZ.LJIIJJI().LJII(C0E62.LIZIZ.LIZ(this.LIZ, view, str, str2, map, "triggerEvent"));
    }
}
