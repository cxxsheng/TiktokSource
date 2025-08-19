package X;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.livesdk.config.LiveTemplateSwitchConfig;
import com.bytedance.android.livesdk.widgetdescriptor.template.utils.TemplateDataOperator;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06La, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1633506La {
    public final C1612406Cx LIZ;
    public final TemplateDataOperator LIZIZ;
    public final Map<ElementType, C1634506Lk> LIZJ;
    public final LiveTemplateSwitchConfig LIZLLL;

    public final boolean LIZIZ(String str) {
        Boolean bool;
        Map<String, Boolean> componentSwitch = this.LIZLLL.getComponentSwitch();
        if (componentSwitch == null || !componentSwitch.containsKey(str) || (bool = componentSwitch.get(str)) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final boolean LIZJ(String funcId) {
        C1633606Lb c1633606Lb;
        C1633606Lb c1633606Lb2;
        Intrinsics.checkNotNullParameter(funcId, "funcId");
        TemplateDataOperator templateDataOperator = this.LIZIZ;
        templateDataOperator.getClass();
        if (templateDataOperator.LIZ) {
            c1633606Lb = (C1633606Lb) templateDataOperator.LIZIZ.getValue();
        } else {
            c1633606Lb = (C1633606Lb) templateDataOperator.LIZJ.getValue();
        }
        if (c1633606Lb.LIZIZ.contains(funcId)) {
            TemplateDataOperator templateDataOperator2 = this.LIZIZ;
            templateDataOperator2.getClass();
            if (templateDataOperator2.LIZ) {
                c1633606Lb2 = (C1633606Lb) templateDataOperator2.LIZIZ.getValue();
            } else {
                c1633606Lb2 = (C1633606Lb) templateDataOperator2.LIZJ.getValue();
            }
            Boolean bool = c1633606Lb2.LIZJ.get(funcId);
            if (bool == null || !bool.booleanValue() || !LIZIZ(funcId)) {
                return false;
            }
            return true;
        }
        return LIZIZ(funcId);
    }

    public final C1634506Lk LIZ(ElementType elementType) {
        boolean zAreEqual;
        List<String> list;
        List<String> list2;
        C1633606Lb c1633606Lb;
        C1634506Lk c1634506Lk = (C1634506Lk) ((LinkedHashMap) this.LIZJ).get(elementType);
        if (c1634506Lk != null) {
            return c1634506Lk;
        }
        C1612506Cy c1612506Cy = this.LIZ.LJ.get(elementType);
        if (c1612506Cy != null) {
            zAreEqual = Intrinsics.areEqual(c1612506Cy.LIZJ, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            if (c1612506Cy != null && (list2 = c1612506Cy.LIZ) != null) {
                boolean z = false;
                for (String funcId : list2) {
                    Intrinsics.checkNotNullParameter(funcId, "funcId");
                    TemplateDataOperator templateDataOperator = this.LIZIZ;
                    templateDataOperator.getClass();
                    if (templateDataOperator.LIZ) {
                        c1633606Lb = (C1633606Lb) templateDataOperator.LIZIZ.getValue();
                    } else {
                        c1633606Lb = (C1633606Lb) templateDataOperator.LIZJ.getValue();
                    }
                    if (c1633606Lb.LIZIZ.contains(funcId)) {
                        if (LIZJ(funcId)) {
                            C1634506Lk c1634506Lk2 = new C1634506Lk();
                            c1634506Lk2.LIZ = true;
                            c1634506Lk2.LIZIZ = c1612506Cy.LIZIZ;
                            this.LIZJ.put(elementType, c1634506Lk2);
                            return c1634506Lk2;
                        }
                        z = true;
                    }
                }
                if (z) {
                    C1634506Lk c1634506Lk3 = new C1634506Lk();
                    c1634506Lk3.LIZ = false;
                    c1634506Lk3.LIZIZ = null;
                    this.LIZJ.put(elementType, c1634506Lk3);
                    return c1634506Lk3;
                }
            }
            C1634506Lk c1634506Lk4 = new C1634506Lk();
            c1634506Lk4.LIZ = true;
            c1634506Lk4.LIZIZ = c1612506Cy.LIZIZ;
            this.LIZJ.put(elementType, c1634506Lk4);
            return c1634506Lk4;
        }
        if (c1612506Cy != null && (list = c1612506Cy.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (LIZJ((String) it.next())) {
                    C1634506Lk c1634506Lk5 = new C1634506Lk();
                    c1634506Lk5.LIZ = true;
                    c1634506Lk5.LIZIZ = c1612506Cy.LIZIZ;
                    this.LIZJ.put(elementType, c1634506Lk5);
                    return c1634506Lk5;
                }
            }
        }
        C1634506Lk c1634506Lk6 = new C1634506Lk();
        c1634506Lk6.LIZ = false;
        c1634506Lk6.LIZIZ = null;
        this.LIZJ.put(elementType, c1634506Lk6);
        return c1634506Lk6;
    }

    public C1633506La(boolean z, Room room, C1612406Cx templateConfig) {
        Intrinsics.checkNotNullParameter(templateConfig, "templateConfig");
        this.LIZ = templateConfig;
        this.LIZIZ = new TemplateDataOperator(room, z);
        this.LIZJ = new LinkedHashMap();
        LiveTemplateSwitchConfig value = C1634006Lf.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LIZLLL = value;
    }
}
