package X;

import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271280AdP {
    public final Map<String, C270860Acj> LIZ;
    public int LIZIZ;
    public String LIZJ;
    public int LIZLLL;

    public C271280AdP() {
        this(0, 15);
    }

    public C271280AdP(int i, int i2) {
        LinkedHashMap secondLevelTabDataMap;
        int value;
        if ((i2 & 1) != 0) {
            secondLevelTabDataMap = new LinkedHashMap();
        } else {
            secondLevelTabDataMap = null;
        }
        if ((i2 & 2) != 0) {
            value = FirstLevelTab.Unknown.getValue();
        } else {
            value = 0;
        }
        String defaultSecondLevelTab = (i2 & 4) != 0 ? "" : null;
        i = (i2 & 8) != 0 ? FirstLevelTab.Unknown.getValue() : i;
        Intrinsics.checkNotNullParameter(secondLevelTabDataMap, "secondLevelTabDataMap");
        Intrinsics.checkNotNullParameter(defaultSecondLevelTab, "defaultSecondLevelTab");
        this.LIZ = secondLevelTabDataMap;
        this.LIZIZ = value;
        this.LIZJ = defaultSecondLevelTab;
        this.LIZLLL = i;
    }
}
