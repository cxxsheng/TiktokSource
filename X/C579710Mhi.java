package X;

import X.InterfaceC579730Mhk;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mhi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579710Mhi implements InterfaceC579730Mhk {
    public final WeakReference<InterfaceC579730Mhk> a;

    public C579710Mhi(InterfaceC579730Mhk delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = new WeakReference<>(delegate);
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        InterfaceC579730Mhk interfaceC579730Mhk = this.a.get();
        if (interfaceC579730Mhk != null) {
            interfaceC579730Mhk.LIZIZ(d);
        }
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        InterfaceC579730Mhk interfaceC579730Mhk = this.a.get();
        if (interfaceC579730Mhk != null) {
            interfaceC579730Mhk.LIZJ(c558620Lon);
        }
    }

    @Override // X.InterfaceC579730Mhk
    public final void LJIIJ(final EncryptUrlModel encryptUrlModel, final EncryptedVideoContent encryptedVideoContent, final String str, final boolean z) {
        C503630JiI.LIZLLL(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.StoryVideoReadSendStatusController$InternalCallback$onComplete$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC579730Mhk interfaceC579730Mhk = this.this$0.a.get();
                if (interfaceC579730Mhk != null) {
                    String str2 = str;
                    interfaceC579730Mhk.LJIIJ(encryptUrlModel, encryptedVideoContent, str2, z);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
