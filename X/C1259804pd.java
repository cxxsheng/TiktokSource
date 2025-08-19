package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1259804pd extends RecyclerView.ViewHolder {
    public final Function1<PoiTagRateGradeStruct, Unit> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1259804pd(View itemView, Function1<? super PoiTagRateGradeStruct, Unit> clickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = clickListener;
    }
}
