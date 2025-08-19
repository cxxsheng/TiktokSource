package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751310TSk implements InterfaceC751350TSo {
    public final /* synthetic */ InterfaceC750720TQd LIZ;
    public final /* synthetic */ AwemeDraft LIZIZ;

    @Override // X.InterfaceC751350TSo
    public final void LIZ() {
        InterfaceC750720TQd interfaceC750720TQd = this.LIZ;
        if (interfaceC750720TQd instanceof InterfaceC751350TSo) {
            ((InterfaceC751350TSo) interfaceC750720TQd).LIZ();
        }
    }

    @Override // X.InterfaceC750720TQd
    public final void LIZIZ(C427880GjP coverResult) {
        Intrinsics.checkNotNullParameter(coverResult, "coverResult");
        this.LIZ.LIZIZ(coverResult);
    }

    @Override // X.InterfaceC750720TQd
    public final void onGetVideoCoverFailed(int i) {
        AwemeDraft awemeDraft = this.LIZIZ;
        final InterfaceC750720TQd interfaceC750720TQd = this.LIZ;
        InterfaceC751350TSo interfaceC751350TSo = new InterfaceC751350TSo() { // from class: X.0TSm
            @Override // X.InterfaceC751350TSo
            public final void LIZ() {
                InterfaceC750720TQd interfaceC750720TQd2 = interfaceC750720TQd;
                if (interfaceC750720TQd2 instanceof InterfaceC751350TSo) {
                    ((InterfaceC751350TSo) interfaceC750720TQd2).LIZ();
                }
            }

            @Override // X.InterfaceC750720TQd
            public final void onGetVideoCoverFailed(int i2) {
                interfaceC750720TQd.onGetVideoCoverFailed(i2);
            }

            @Override // X.InterfaceC750720TQd
            public final void LIZIZ(C427880GjP coverResult) {
                Intrinsics.checkNotNullParameter(coverResult, "coverResult");
                interfaceC750720TQd.LIZIZ(coverResult);
            }
        };
        if (awemeDraft.LLJILLL()) {
            AwemeDraftExtension.LJJ(awemeDraft, interfaceC751350TSo);
        } else {
            interfaceC751350TSo.LIZ();
            AwemeDraftExtension.LJJII(awemeDraft, new C750760TQh(interfaceC750720TQd));
        }
    }

    public C751310TSk(InterfaceC750720TQd interfaceC750720TQd, AwemeDraft awemeDraft) {
        this.LIZ = interfaceC750720TQd;
        this.LIZIZ = awemeDraft;
    }
}
