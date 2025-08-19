package com.bytedance.android.bst.impl.ab;

import X.C2304401F1v;
import com.bytedance.android.bst.api.ab.IBstAbPageControl;
import com.bytedance.android.bst.impl.config.SettingsManager;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BstAbPageControlService implements IBstAbPageControl {
    @Override // com.bytedance.android.bst.api.ab.IBstAbPageControl
    public boolean isBstBindEnable(String str) {
        C2304401F1v next;
        if (SettingsManager.LJI()) {
            Iterator<C2304401F1v> it = SettingsManager.LIZLLL.LIZJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.LIZLLL(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C2304401F1v c2304401F1v = next;
            if (c2304401F1v != null) {
                return c2304401F1v.LIZ();
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.bst.api.ab.IBstAbPageControl
    public boolean isOriginReportEnable(String str) {
        C2304401F1v next;
        if (SettingsManager.LJI()) {
            Iterator<C2304401F1v> it = SettingsManager.LIZLLL.LIZJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.LIZLLL(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C2304401F1v c2304401F1v = next;
            if (c2304401F1v != null) {
                return c2304401F1v.LIZJ();
            }
            return true;
        }
        return true;
    }
}
