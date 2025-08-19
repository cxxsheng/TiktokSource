package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0NFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595060NFl implements Function1<String, Unit> {
    public final /* synthetic */ MallBackViewComponent a;

    public C595060NFl(MallBackViewComponent mallBackViewComponent) {
        this.a = mallBackViewComponent;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(String str) {
        LIZ(str);
        return Unit.INSTANCE;
    }

    public final void LIZ(String str) {
        if (TextUtils.equals(str, "topTabMall")) {
            MallBackViewComponent mallBackViewComponent = this.a;
            mallBackViewComponent.LJII = 0;
            mallBackViewComponent.LIZIZ(null);
            this.a.LJIL();
        }
    }
}
