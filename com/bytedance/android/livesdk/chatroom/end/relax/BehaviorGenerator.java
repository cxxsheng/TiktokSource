package com.bytedance.android.livesdk.chatroom.end.relax;

import com.bytedance.android.livesdk.chatroom.end.relax.LynxLiveLightRadius;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes16.dex */
public class BehaviorGenerator {
    public static List<Behavior> getBehaviors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Behavior() { // from class: X.0aYq
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxLiveLightRadius(lynxContext);
            }
        });
        return arrayList;
    }
}
