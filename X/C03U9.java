package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.router.SmartRouter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03U9, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03U9 implements InterfaceC498060JYj {
    public final Function2<View, String, Unit> LIZ;

    @Override // X.InterfaceC498060JYj
    public final InterfaceC2297551Epi LIZ() {
        return null;
    }

    @Override // X.InterfaceC498060JYj
    public final TextView getTextView() {
        return null;
    }

    @Override // X.InterfaceC498060JYj
    public final InterfaceC498000JYd LIZIZ() {
        return new InterfaceC498000JYd() { // from class: X.03U8
            @Override // X.InterfaceC498000JYd
            public final void LIZ(View view, String link, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(link, "link");
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (Intrinsics.areEqual(extra.get("type"), "search")) {
                    Function2<View, String, Unit> function2 = this.LIZ.LIZ;
                    String str = extra.get(MiPushMessage.KEY_CONTENT);
                    if (str == null) {
                        str = "";
                    }
                    function2.invoke(view, str);
                    return;
                }
                if (link.length() == 0) {
                    return;
                }
                SmartRouter.buildRoute(view.getContext(), link).open();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C03U9(Function2<? super View, ? super String, Unit> onClickSearch) {
        Intrinsics.checkNotNullParameter(onClickSearch, "onClickSearch");
        this.LIZ = onClickSearch;
    }
}
