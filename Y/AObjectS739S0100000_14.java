package Y;

import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.android.window.shop.holder.WindowExtensionLynxModule;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class AObjectS739S0100000_14 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS739S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$2(AObjectS739S0100000_14 aObjectS739S0100000_14, Object obj, Object obj2) {
        WindowManager windowManager = (WindowManager) obj2;
        if (TextUtils.equals((String) obj, "topTabMall")) {
            MallBackViewComponent mallBackViewComponent = (MallBackViewComponent) aObjectS739S0100000_14.l0;
            mallBackViewComponent.LJII = 0;
            mallBackViewComponent.LIZIZ(windowManager);
            ((MallBackViewComponent) aObjectS739S0100000_14.l0).LJIL();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS739S0100000_14 aObjectS739S0100000_14, Object p1, Object p2) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Iterator<T> it = ViewKt.getChildren(((WindowExtensionLynxModule) aObjectS739S0100000_14.l0).b).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$1(Y.AObjectS739S0100000_14 r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS739S0100000_14.invoke$1(Y.AObjectS739S0100000_14, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
