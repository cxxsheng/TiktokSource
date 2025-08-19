package X;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681230Qh4 implements InterfaceC1112330ewW {
    public Function0<Unit> LIZ;
    public final InterfaceC679930Qey LIZIZ;

    @Override // X.InterfaceC1112330ewW
    public final void hide() {
        this.LIZIZ.dismiss();
    }

    @Override // X.InterfaceC1112330ewW
    public final void show() {
        this.LIZIZ.show();
    }

    @Override // X.InterfaceC1112330ewW
    public final void LIZ(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
    }

    public C681230Qh4(C708690RkG c708690RkG) {
        FragmentActivity fragmentActivity = c708690RkG.a;
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZLLL = true;
        c1883160yzn.LJI = new DialogInterface.OnCancelListener() { // from class: X.0Qh5
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                Function0<Unit> function0 = this.a.LIZ;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f115421);
        this.LIZIZ = CreativeStyleProgressFactory.LIZ(fragmentActivity, 1515, creativeStyleProgressBuilder);
    }
}
