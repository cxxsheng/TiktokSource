package X;

import com.bytedance.bdp.app.interactgame.biz.control.InteractControlViewManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS419S0000000_6;

/* renamed from: X.0BL6, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BL6<T> {
    public final InteractControlViewManager.DialogType LIZ;
    public Function2<? super T, Object, Unit> LIZIZ;
    public Function2<? super T, Object, Unit> LIZJ;

    public C0BL6(InteractControlViewManager.DialogType dialogType) {
        AFLambdaS419S0000000_6 aFLambdaS419S0000000_6 = AFLambdaS419S0000000_6.get$arr$(6);
        AFLambdaS419S0000000_6 aFLambdaS419S0000000_62 = AFLambdaS419S0000000_6.get$arr$(7);
        this.LIZ = dialogType;
        this.LIZIZ = aFLambdaS419S0000000_6;
        this.LIZJ = aFLambdaS419S0000000_62;
    }
}
