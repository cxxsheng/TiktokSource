package X;

import Y.ACListenerS40S0100000_2;
import Y.ADListenerS705S0100000_16;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RZt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702260RZt implements C0RQD {
    public InterfaceC679930Qey LIZ;

    @Override // X.C0RQD
    public final void LIZ() {
    }

    @Override // X.C0RQD
    public final void hide() {
    }

    @Override // X.C0RQD
    public final void show() {
    }

    @Override // X.C0RQD
    public final void startAnimation() {
    }

    @Override // X.C0RQD
    public final void stopAnimation() {
    }

    @Override // X.C0RQD
    public final void dismissLoading() {
        InterfaceC679930Qey interfaceC679930Qey = this.LIZ;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
    }

    public final void LIZJ(int i) {
        InterfaceC679930Qey interfaceC679930Qey = this.LIZ;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.T1(i);
        }
    }

    @Override // X.C0RQD
    public final void LIZIZ(AppCompatActivity activity, Function0 onDialogCancel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onDialogCancel, "onDialogCancel");
        if (activity.isFinishing() || activity.isDestroyed() || ((activity instanceof AbsActivityAdaptationActivity) && ((AbsActivityAdaptationActivity) activity).c)) {
            onDialogCancel.invoke();
            return;
        }
        if (this.LIZ == null) {
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            String strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f118c43);
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZJ = strLIZJ;
            c1883160yzn.LIZIZ = false;
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 4049);
            C1883160yzn c1883160yzn2 = creativeStyleProgressBuilder.LIZ;
            c1883160yzn2.LJII = aCListenerS40S0100000_2;
            c1883160yzn2.LJ = new ADListenerS705S0100000_16(onDialogCancel, 3);
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1519, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            this.LIZ = interfaceC679930QeyLIZ;
        }
        InterfaceC679930Qey interfaceC679930Qey = this.LIZ;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.show();
        }
    }
}
