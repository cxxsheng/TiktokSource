package X;

import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.04T3, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04T3 {
    public DataCenter LIZ;
    public final Map<Integer, Boolean> LIZIZ;

    public C04T3() {
        Boolean bool = Boolean.TRUE;
        this.LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, bool), TuplesKt.to(1, bool), TuplesKt.to(2, bool), TuplesKt.to(3, bool), TuplesKt.to(6, bool), TuplesKt.to(4, bool), TuplesKt.to(5, bool), TuplesKt.to(7, bool), TuplesKt.to(8, bool));
    }

    public final void LIZ(int i, View view, boolean z) {
        int i2;
        DataCenter dataCenter;
        float f;
        if (!this.LIZIZ.containsKey(Integer.valueOf(i))) {
            return;
        }
        int i3 = 0;
        boolean z2 = true;
        switch (i) {
            case 0:
                this.LIZIZ.put(0, Boolean.valueOf(z));
                break;
            case 1:
                this.LIZIZ.put(1, Boolean.valueOf(!z));
                break;
            case 2:
                this.LIZIZ.put(2, Boolean.valueOf(!z));
                break;
            case 3:
                this.LIZIZ.put(3, Boolean.valueOf(!z));
                break;
            case 4:
                this.LIZIZ.put(4, Boolean.valueOf(!z));
                break;
            case 5:
                this.LIZIZ.put(5, Boolean.valueOf(z));
                break;
            case 6:
                this.LIZIZ.put(6, Boolean.valueOf(!z));
                break;
            case 7:
                this.LIZIZ.put(0, Boolean.valueOf(!z));
                break;
            default:
                if (i == 8) {
                    if (view != null) {
                        if (z) {
                            f = 0.0f;
                        } else {
                            f = 1.0f;
                        }
                        view.setAlpha(f);
                        return;
                    }
                    return;
                }
                break;
        }
        Iterator<Map.Entry<Integer, Boolean>> it = this.LIZIZ.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                Map.Entry<Integer, Boolean> next = it.next();
                int iIntValue = next.getKey().intValue();
                if (!next.getValue().booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hide. key=");
                    sb.append(iIntValue);
                    ALogger.i("EnterAnimWidget", StringBuilderCache.release(sb));
                    z2 = false;
                    i2 = 8;
                }
            } else {
                i2 = 0;
            }
        }
        if (view != null && view.getVisibility() != i2 && (dataCenter = this.LIZ) != null) {
            dataCenter.lambda$put$1("data_enter_anim_visiable", Boolean.valueOf(z2));
        }
        if (!z2) {
            i3 = 8;
        }
        UIUtils.setViewVisibility(view, i3);
    }
}
