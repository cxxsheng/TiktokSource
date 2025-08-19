package com.bytedance.android.ec.hybrid.xelement.ecomfoldview;

import com.bytedance.android.ec.hybrid.xelement.ecomfoldview.ECLynxFoldSlot;
import com.bytedance.android.ec.hybrid.xelement.ecomfoldview.ECLynxFoldView;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes19.dex */
public class BehaviorGenerator {
    public static List<Behavior> getBehaviors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Behavior() { // from class: X.1EaX
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new ECLynxFoldSlot(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1Eb2
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new ECLynxFoldView(lynxContext);
            }
        });
        return arrayList;
    }
}
