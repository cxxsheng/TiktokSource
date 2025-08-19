package com.bytedance.android.gamecp.common.ui.actionsheet;

import X.C053M;
import X.C053N;
import X.C053O;
import X.C053P;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;

/* loaded from: classes23.dex */
public final class ActionSheetBuilder {
    public Context LIZ;
    public C053M LIZIZ;
    public C053P LIZJ;
    public List<C053O> LIZLLL;
    public Function2<? super Dialog, ? super View, Unit> LJ = AFLambdaS415S0000000_2.get$arr$(5);

    public final C053N LIZ() {
        return new C053N(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LIZ, this.LJ);
    }
}
