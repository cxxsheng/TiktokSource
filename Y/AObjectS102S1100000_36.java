package Y;

import X.C06S0;
import X.C1859740yO1;
import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.view.NotDisplayConfirmBottomSheetDialog;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AObjectS102S1100000_36 implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    public static final Object invoke$1(AObjectS102S1100000_36 aObjectS102S1100000_36) {
        return super/*android.app.Activity*/.getSystemService(aObjectS102S1100000_36.s0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS102S1100000_36 aObjectS102S1100000_36) {
        final Context context = (Context) aObjectS102S1100000_36.l1;
        final String str = aObjectS102S1100000_36.s0;
        C1859740yO1 c1859740yO1 = NotDisplayConfirmBottomSheetDialog.Companion;
        C06S0 c06s0 = new C06S0() { // from class: X.0yNw
            @Override // X.C06S0
            public final void LIZIZ(NotDisplayConfirmBottomSheetDialog notDisplayConfirmBottomSheetDialog) {
                notDisplayConfirmBottomSheetDialog.dismiss();
            }

            @Override // X.C06S0
            public final void LIZ(NotDisplayConfirmBottomSheetDialog notDisplayConfirmBottomSheetDialog) {
                InterfaceC1754870ves interfaceC1754870vesLJL;
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                if (conversationLJII != null) {
                    HashMap map = new HashMap();
                    C1708180uRZ.LIZJ(map, conversationLJII);
                    C1859610yNo.LIZJ(new C1859620yNp("chat_disappear_click", "long_press", "private", conversationLJII.getConversationId(), "", "message", "", conversationLJII.isStranger(), true, false, map));
                }
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                String conversationId = str;
                c20433414qfLIZ.getClass();
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                C20433614qh.LJ().e2(conversationId);
                if (C1754270vdu.LJI().LIZ() && (interfaceC1754870vesLJL = C1754270vdu.LIZIZ().LJL(context)) != null) {
                    interfaceC1754870vesLJL.Ar(str);
                }
                notDisplayConfirmBottomSheetDialog.dismiss();
            }
        };
        c1859740yO1.getClass();
        C1859740yO1.LIZ(context, c06s0);
        return null;
    }

    public AObjectS102S1100000_36(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
