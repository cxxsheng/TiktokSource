package Y;

import X.C0F8F;
import X.C0FLS;
import X.C0FYI;
import X.C389590F9e;
import androidx.compose.ui.semantics.SemanticsProperties;
import com.bytedance.kmp.play_feedback.model.UploadImageResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeManager;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes54.dex */
public class AObjectS21S1000000_8 implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public AObjectS21S1000000_8(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final Object invoke$0(AObjectS21S1000000_8 aObjectS21S1000000_8, Object obj) {
        String str = aObjectS21S1000000_8.s0;
        UploadImageResponse it = (UploadImageResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZJ, str));
    }

    public static final Object invoke$1(AObjectS21S1000000_8 aObjectS21S1000000_8, Object obj) {
        String str = aObjectS21S1000000_8.s0;
        C389590F9e it = (C389590F9e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZLLL) {
            return Unit.INSTANCE;
        }
        CommonSubscribeManager.LIZJ(str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS21S1000000_8 aObjectS21S1000000_8, Object obj) {
        String str = aObjectS21S1000000_8.s0;
        C389590F9e it = (C389590F9e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZLLL) {
            return Unit.INSTANCE;
        }
        CommonSubscribeManager.LIZJ(str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS21S1000000_8 aObjectS21S1000000_8, Object obj) {
        String str = aObjectS21S1000000_8.s0;
        C389590F9e it = (C389590F9e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZLLL) {
            return Unit.INSTANCE;
        }
        CommonSubscribeManager.LIZJ(str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS21S1000000_8 aObjectS21S1000000_8, Object obj) {
        String str = aObjectS21S1000000_8.s0;
        C389590F9e it = (C389590F9e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZLLL) {
            return Unit.INSTANCE;
        }
        CommonSubscribeManager.LIZJ(str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS21S1000000_8 aObjectS21S1000000_8, Object obj) {
        String str = aObjectS21S1000000_8.s0;
        C0FYI open = (C0FYI) obj;
        Intrinsics.checkNotNullParameter(open, "$this$open");
        open.getClass();
        open.LIZ = "aweme://common/subscribe/manage/detail";
        open.LIZ("key_detail_page_enter_param", str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS21S1000000_8 aObjectS21S1000000_8, Object obj) {
        String str = aObjectS21S1000000_8.s0;
        C0FYI open = (C0FYI) obj;
        Intrinsics.checkNotNullParameter(open, "$this$open");
        open.getClass();
        open.LIZ = "aweme://common/subscribe/manage";
        open.LIZ("key_manager_page_enter_from", str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS21S1000000_8 aObjectS21S1000000_8, Object obj) {
        String str = aObjectS21S1000000_8.s0;
        C0F8F semantics = (C0F8F) obj;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        KProperty<Object>[] kPropertyArr = C0FLS.LIZ;
        semantics.LIZ(SemanticsProperties.LIZIZ, CollectionsKt__CollectionsJVMKt.listOf(str));
        C0FLS.LIZJ(semantics, 5);
        return Unit.INSTANCE;
    }
}
