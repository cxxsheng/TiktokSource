package X;

import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.120v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C197290120v extends AudienceReverseBtnConfig.BtnUIStyle {
    public final Function1<AudienceReverseBtnConfig.State, Integer> LJIIJJI;

    @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
    public Function1<AudienceReverseBtnConfig.State, Integer> LIZ() {
        return this.LJIIJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197290120v(Object obj) {
        super(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        AFLambdaS397S0000000_39 getBackground = AFLambdaS397S0000000_39.get$arr$(32);
        Intrinsics.checkNotNullParameter(getBackground, "getBackground");
        this.LJIIJJI = getBackground;
    }
}
