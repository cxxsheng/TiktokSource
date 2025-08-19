package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0NFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595030NFi implements Function1<String, Unit> {
    public final /* synthetic */ MallBackViewComponent a;

    public C595030NFi(MallBackViewComponent mallBackViewComponent) {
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
            C0NH2 c0nh2 = mallBackViewComponent.LJ;
            if (c0nh2 != null) {
                c0nh2.setVisibility(4);
            }
            this.a.LJIJJLI();
            this.a.LJIIZILJ();
            MallBackViewComponent mallBackViewComponent2 = this.a;
            mallBackViewComponent2.LIZ.t9(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("close_type", Integer.valueOf(mallBackViewComponent2.LJFF))));
        }
    }
}
