package X;

import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NFJ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NFJ implements Function1<String, Unit> {
    public final /* synthetic */ MallBackViewComponent a;

    public C0NFJ(MallBackViewComponent mallBackViewComponent) {
        this.a = mallBackViewComponent;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(String str) {
        LIZ(str);
        return Unit.INSTANCE;
    }

    public final void LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.a.LJIL.containsKey(id)) {
            this.a.LJIL.remove(id);
            C0NH2 c0nh2 = this.a.LIZLLL;
            if (c0nh2 != null) {
                c0nh2.setTranslationY(0.0f);
            }
            C0NH2 c0nh22 = this.a.LJ;
            if (c0nh22 != null) {
                c0nh22.setTranslationY(0.0f);
            }
        }
    }
}
