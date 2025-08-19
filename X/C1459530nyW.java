package X;

import X.C1459560nyZ;
import X.InterfaceC1459550nyY;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459530nyW {
    public final Map<String, C1459560nyZ> LIZ = new LinkedHashMap();

    public final void LIZ(final String pluginId, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.live.broadcast.utils.LiveCardManager$updateCardView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C1459560nyZ c1459560nyZ = (C1459560nyZ) ((LinkedHashMap) this.this$0.LIZ).get(pluginId);
                if (c1459560nyZ != null) {
                    int i3 = i;
                    int i4 = i2;
                    InterfaceC1459550nyY interfaceC1459550nyY = c1459560nyZ.LIZIZ;
                    if (interfaceC1459550nyY != null) {
                        interfaceC1459550nyY.updateSize(i3, i4);
                    }
                    View view = c1459560nyZ.LIZ;
                    if (view != null) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
