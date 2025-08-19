package X;

import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuEmptySceneOpt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0X9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848350X9q implements InterfaceC893503Uk {
    public static final ArrayList<Integer> LIZIZ = new ArrayList<>(3);
    public int LIZ;

    @Override // X.InterfaceC893503Uk
    public final void unBind() {
    }

    @Override // X.InterfaceC893503Uk
    public final void bind() {
        int iIntValue;
        Integer num = (Integer) CollectionsKt___CollectionsKt.lastOrNull((List) LIZIZ);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.LIZ = iIntValue;
    }

    @Override // X.InterfaceC893503Uk
    public final boolean LIZ() {
        int iIntValue;
        if (((Boolean) DanmakuEmptySceneOpt.LIZ.getValue()).booleanValue()) {
            if (!LIZIZ.contains(Integer.valueOf(this.LIZ)) && this.LIZ != 0) {
                return false;
            }
        } else {
            Integer num = (Integer) CollectionsKt___CollectionsKt.lastOrNull((List) LIZIZ);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue != this.LIZ) {
                return false;
            }
        }
        return true;
    }
}
