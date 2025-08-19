package X;

import android.view.View;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616480Nzv extends C0O01<C616490Nzw> {
    public final ECWindowViewModel LIZIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Nzw, java.lang.Object] */
    @Override // X.C0O01
    public final C616490Nzw LIZIZ(String str) {
        return GsonUtil.fromJson(str, C616490Nzw.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C616480Nzv(ECWindowViewModel windowViewModel) {
        super("window_page_event");
        Intrinsics.checkNotNullParameter(windowViewModel, "windowViewModel");
        this.LIZIZ = windowViewModel;
    }

    @Override // X.C0O01
    public final void LIZ(View view, C616490Nzw c616490Nzw) {
        final String strLIZIZ;
        final Map<String, Object> mapLIZ;
        Function1<? super AbstractC281970Aue, Boolean> function1;
        C616490Nzw c616490Nzw2 = c616490Nzw;
        Intrinsics.checkNotNullParameter(view, "view");
        if (c616490Nzw2 != null && (strLIZIZ = c616490Nzw2.LIZIZ()) != null && (mapLIZ = c616490Nzw2.LIZ()) != null && (function1 = this.LIZIZ.Q) != null) {
            function1.invoke(new AbstractC281970Aue(strLIZIZ, mapLIZ) { // from class: X.0Auj
                public final String LIZIZ;
                public final Map<String, Object> LIZJ;

                @Override // X.AbstractC281970Aue
                public final Map<String, Object> LIZ() {
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("action_type", this.LIZIZ), TuplesKt.to("action_params", this.LIZJ));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("windowDynamicCardClicked");
                    Intrinsics.checkNotNullParameter(strLIZIZ, "actionType");
                    Intrinsics.checkNotNullParameter(mapLIZ, "actionParams");
                    this.LIZIZ = strLIZIZ;
                    this.LIZJ = mapLIZ;
                }
            });
        }
    }
}
