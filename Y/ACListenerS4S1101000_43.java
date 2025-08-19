package Y;

import X.C1486800ogV;
import X.C17AI;
import X.C17MJ;
import X.C21105217bj;
import X.C21142817hn;
import X.C21146617iP;
import X.C21155417jp;
import X.C21166017lX;
import X.InterfaceC210086172z;
import X.ViewOnClickListenerC21148017id;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ACListenerS4S1101000_43 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S1101000_43 aCListenerS4S1101000_43, View view) {
        ViewOnClickListenerC21148017id viewOnClickListenerC21148017id = (ViewOnClickListenerC21148017id) aCListenerS4S1101000_43.l1;
        String str = aCListenerS4S1101000_43.s0;
        int i = aCListenerS4S1101000_43.i2;
        viewOnClickListenerC21148017id.getClass();
        String str2 = (String) C21146617iP.LJFF.getValue(null, C21146617iP.LIZ[4]);
        if (viewOnClickListenerC21148017id.isAlive() && !TextUtils.isEmpty(str2)) {
            InterfaceC210086172z interfaceC210086172z = (InterfaceC210086172z) C1486800ogV.LIZ(C17AI.class);
            Context context = viewOnClickListenerC21148017id.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C21142817hn c21142817hnW7 = interfaceC210086172z.W7(context, Uri.parse(str2), null);
            if (c21142817hnW7 != null) {
                viewOnClickListenerC21148017id.a.g.onNext(Boolean.TRUE);
                c21142817hnW7.Z41(new AObjectS332S0100000_43(viewOnClickListenerC21148017id, 299));
            }
        }
        C21155417jp.LJII("livesdk_exchange_diamond_click", viewOnClickListenerC21148017id.h, str, i);
    }

    public static final void onClick$1(ACListenerS4S1101000_43 aCListenerS4S1101000_43, View view) {
        ViewOnClickListenerC21148017id viewOnClickListenerC21148017id = (ViewOnClickListenerC21148017id) aCListenerS4S1101000_43.l1;
        String str = aCListenerS4S1101000_43.s0;
        int i = aCListenerS4S1101000_43.i2;
        if (viewOnClickListenerC21148017id.isAlive()) {
            Context context = viewOnClickListenerC21148017id.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Uri uri = Uri.parse((String) C21105217bj.LIZLLL.getValue(null, C21105217bj.LIZ[2]));
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            C17MJ c17mjLIZ = C21166017lX.LIZ(context, uri);
            if (c17mjLIZ != null) {
                viewOnClickListenerC21148017id.a.g.onNext(Boolean.TRUE);
                ((C21142817hn) c17mjLIZ).Z41(new AObjectS332S0100000_43(viewOnClickListenerC21148017id, 297));
                C21155417jp.LJII("livesdk_exchange_diamond_click", viewOnClickListenerC21148017id.h, str, i);
            }
        }
    }

    public ACListenerS4S1101000_43(ViewOnClickListenerC21148017id viewOnClickListenerC21148017id, String str, int i, int i2) {
        this.$t = i2;
        this.l1 = viewOnClickListenerC21148017id;
        this.s0 = str;
        this.i2 = i;
    }
}
