package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0kVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1326270kVa extends AbstractC1331410kds<MaterialStruct> {
    public final C1326290kVc f;

    /* JADX WARN: Multi-variable type inference failed */
    public void K0() {
        float width;
        Video videoLJIILIIL;
        MaterialStruct materialStruct = (MaterialStruct) this.a;
        if (materialStruct != null && (videoLJIILIIL = materialStruct.LJIILIIL()) != null && videoLJIILIIL.getWidth() != 0 && videoLJIILIIL.getHeight() != 0) {
            width = videoLJIILIIL.getWidth() / videoLJIILIIL.getHeight();
            getClass();
            this.b.setAspectRatio(RangesKt___RangesKt.coerceAtLeast(0.6666667f, RangesKt___RangesKt.coerceAtMost(1.75f, width)));
        } else {
            getClass();
            width = 0.6666667f;
            getClass();
            this.b.setAspectRatio(RangesKt___RangesKt.coerceAtLeast(0.6666667f, RangesKt___RangesKt.coerceAtMost(1.75f, width)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j2(MaterialStruct materialStruct) {
        this.a = materialStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1326270kVa(View itemView, C1326290kVc ratio) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        this.f = ratio;
    }
}
