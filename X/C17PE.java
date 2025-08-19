package X;

import android.widget.Switch;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.GiftEffectSwitchConfigType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17PE, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17PE {
    public final String LIZ;
    public final Function1<Switch, Unit> LIZIZ;
    public final Function1<Switch, Unit> LIZJ;
    public final boolean LIZLLL;
    public final Function0<Unit> LJ;
    public final String LJFF;

    public /* synthetic */ C17PE(GiftEffectSwitchConfigType giftEffectSwitchConfigType, String str, Function1 function1, Function1 function12) {
        this(giftEffectSwitchConfigType, str, function1, function12, false, null, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C17PE(GiftEffectSwitchConfigType type, String title, Function1<? super Switch, Unit> initialCheckStatus, Function1<? super Switch, Unit> onCheckStateChanged, boolean z, Function0<Unit> function0, String hintAccessibilityTag) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(initialCheckStatus, "initialCheckStatus");
        Intrinsics.checkNotNullParameter(onCheckStateChanged, "onCheckStateChanged");
        Intrinsics.checkNotNullParameter(hintAccessibilityTag, "hintAccessibilityTag");
        this.LIZ = title;
        this.LIZIZ = initialCheckStatus;
        this.LIZJ = onCheckStateChanged;
        this.LIZLLL = z;
        this.LJ = function0;
        this.LJFF = hintAccessibilityTag;
    }
}
