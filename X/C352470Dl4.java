package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.yata.YaTaInstance;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0Dl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352470Dl4 {
    public final YaTaInstance LIZ;
    public final View LIZIZ;
    public final RecyclerView LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public final boolean LJFF;

    public static Float LIZ(Object obj) {
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof String) {
            return StringsKt__StringNumberConversionsJVMKt.toFloatOrNull((String) obj);
        }
        return StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(obj.toString());
    }

    public C352470Dl4(YaTaInstance yaTaInstance, View ceilingContainer, RecyclerView bodyContainer) {
        Intrinsics.checkNotNullParameter(ceilingContainer, "ceilingContainer");
        Intrinsics.checkNotNullParameter(bodyContainer, "bodyContainer");
        this.LIZ = yaTaInstance;
        this.LIZIZ = ceilingContainer;
        this.LIZJ = bodyContainer;
        this.LJFF = ECSettingKeys.getECOM_BUYNOW_CEILING_ADDRESS_CARD_OPT();
    }
}
