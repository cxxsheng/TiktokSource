package Y;

import X.C19317810b7;
import X.C1G59;
import X.C429190GlW;
import X.C433190Gry;
import X.C750150TNy;
import X.InterfaceC433860Gt3;
import com.ss.android.ugc.aweme.contact.api.ContactApi;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxActivity;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class AObjectS491S0100000_9 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS491S0100000_9 aObjectS491S0100000_9) {
        InterfaceC433860Gt3 interfaceC433860Gt3 = (InterfaceC433860Gt3) aObjectS491S0100000_9.l0;
        C1G59.LIZJ(C433190Gry.LIZIZ, "reuse mv get permission succ");
        interfaceC433860Gt3.LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS491S0100000_9 aObjectS491S0100000_9) {
        DraftBoxActivity draftBoxActivity = (DraftBoxActivity) aObjectS491S0100000_9.l0;
        draftBoxActivity.getClass();
        C429190GlW.LIZ(draftBoxActivity, InfiniProjectData.class, C750150TNy.class);
        return null;
    }

    public static final Object invoke$0(AObjectS491S0100000_9 aObjectS491S0100000_9) {
        C19317810b7 c19317810b7 = (C19317810b7) aObjectS491S0100000_9.l0;
        c19317810b7.getClass();
        ContactApi.CC.instance().removeContactFriend(c19317810b7.c.getUid()).subscribeOn(Schedulers.io()).subscribe();
        return null;
    }

    public AObjectS491S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
