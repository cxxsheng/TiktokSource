package X;

import com.ss.android.ugc.aweme.adjust.ui.ImageCutRatioChooseAdapter;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AOX, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AOX implements C1AOV {
    @Override // X.C1AOV
    public final C1AOY LIZ() {
        return new C1AOY();
    }

    @Override // X.C1AOV
    public final ImageCutRatioChooseAdapter LIZIZ(List data, Function2 clickRatioChangeListener) {
        Intrinsics.checkNotNullParameter(clickRatioChangeListener, "clickRatioChangeListener");
        Intrinsics.checkNotNullParameter(data, "data");
        return new ImageCutRatioChooseAdapter(clickRatioChangeListener, data);
    }
}
