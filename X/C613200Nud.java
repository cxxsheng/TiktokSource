package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Nud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C613200Nud implements QModel {
    public static final /* synthetic */ int e = 0;
    public final ECUrlModel a;
    public final ECUrlModel b;
    public final long c;
    public final String d;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 0;
    }

    public final float LIZ() {
        float width;
        float fCoerceAtLeast;
        ECUrlModel eCUrlModel = this.a;
        if (eCUrlModel != null) {
            width = eCUrlModel.getWidth();
            fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.a.getHeight(), 0.01f);
        } else {
            width = this.b.getWidth();
            fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.b.getHeight(), 0.01f);
        }
        return RangesKt___RangesKt.coerceIn(width / fCoerceAtLeast, 0.01f, 100.0f);
    }

    public C613200Nud(ECUrlModel eCUrlModel, ECUrlModel cover, long j, String str) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        this.a = eCUrlModel;
        this.b = cover;
        this.c = j;
        this.d = str;
    }
}
