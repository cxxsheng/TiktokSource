package com.bytedance.android.ec.hybrid.ui;

import com.bytedance.android.ec.hybrid.ui.ECMallBolderViewForLynx;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class BehaviorGenerator {
    public static List<Behavior> getBehaviors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Behavior() { // from class: X.0N3t
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new ECMallBolderViewForLynx(lynxContext);
            }
        });
        return arrayList;
    }
}
