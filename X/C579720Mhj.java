package X;

import X.InterfaceC558330LoK;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mhj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579720Mhj implements InterfaceC558330LoK {
    public final WeakReference<InterfaceC558330LoK> a;

    public C579720Mhj(InterfaceC558330LoK delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = new WeakReference<>(delegate);
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        InterfaceC558330LoK interfaceC558330LoK = this.a.get();
        if (interfaceC558330LoK != null) {
            interfaceC558330LoK.LIZIZ(d);
        }
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        InterfaceC558330LoK interfaceC558330LoK = this.a.get();
        if (interfaceC558330LoK != null) {
            interfaceC558330LoK.LIZJ(c558620Lon);
        }
    }

    @Override // X.InterfaceC558330LoK
    public final void LJIILL(final UrlModel urlModel, final String str, final boolean z) {
        C503630JiI.LIZLLL(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.StoryPicReadSendStatusController$InternalCallback$onComplete$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC558330LoK interfaceC558330LoK = this.this$0.a.get();
                if (interfaceC558330LoK != null) {
                    interfaceC558330LoK.LJIILL(urlModel, str, z);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
