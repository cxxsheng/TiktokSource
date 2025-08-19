package com.bytedance.android.ec.core.toolbox.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;

/* loaded from: classes47.dex */
public interface SpannableStringBuilderEnv {
    SpannableStringBuilderEnvImpl LIZ(Function1 function1);

    SpannableStringBuilderEnvImpl LIZIZ(Object obj, Function1 function1);

    SpannableStringBuilderEnvImpl LIZJ(int i, int i2, Function1 function1);

    SpannableStringBuilderEnvImpl LIZLLL();

    SpannableStringBuilderEnv append(CharSequence charSequence);

    SpannableStringBuilderEnv color(int i, Function1<? super SpannableStringBuilderEnv, Unit> function1);

    public static final class DefaultImpls {
        public static /* synthetic */ SpannableStringBuilderEnv space$default(SpannableStringBuilderEnv spannableStringBuilderEnv, int i, int i2, Function1 function1, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 2) != 0) {
                    i2 = 0;
                }
                if ((i3 & 4) != 0) {
                    function1 = AFLambdaS410S0000000_50.get$arr$(5);
                }
                return spannableStringBuilderEnv.LIZJ(i, i2, function1);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: space");
        }
    }
}
