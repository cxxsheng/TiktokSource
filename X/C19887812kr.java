package X;

import Y.AConsumerS126S0100000_39;
import Y.AFunctionS471S0100000_39;
import Y.AOSubscribeS376S0200000_39;
import android.content.Context;
import com.bytedance.android.livesdk.livecommerce.model.LiveCommonMessage;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19887812kr extends C0OYK {
    public Context LJ;
    public String LJFF;
    public C0OWP LJI;

    public C19887812kr() {
        super(false);
    }

    @Override // X.C0OYK
    public final boolean LIZLLL(C0OTH message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(message instanceof LiveCommonMessage)) {
            return false;
        }
        LiveCommonMessage liveCommonMessage = (LiveCommonMessage) message;
        if (liveCommonMessage.b != 0) {
            return false;
        }
        Observable.create(new AOSubscribeS376S0200000_39(this, this.LJ, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).flatMap(new AFunctionS471S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(BalanceExecutionNormalLow.ID), 11)).flatMap(new AFunctionS471S0100000_39((Function1) new ALambdaS164S1100000_39(this, String.valueOf(liveCommonMessage.c), 10), 11)).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(161), 96), new AConsumerS126S0100000_39((Function1) AFLambdaS383S0000000_25.get$arr$(173), 96));
        return true;
    }

    @Override // X.C0OYK
    public final void LJFF(String str, boolean z) {
        this.LJ = LIZIZ();
        this.LJFF = str;
        this.LJI = (C0OWP) LIZJ(C0OWP.class, null);
    }
}
