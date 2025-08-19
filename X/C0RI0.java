package X;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RI0, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RI0 implements InterfaceC697440RHf, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C0RIC b;
    public final Function0<C700010RRc> c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC697440RHf
    public final C0RHQ LIZ(RecordStickerLogicComponent stickerApiComponent) {
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        Function0<C700010RRc> function0 = this.c;
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.a.LJII(null, AppCompatActivity.class);
        ObjectContainer objectContainer = this.a;
        return new C0RRX(function0, appCompatActivity, objectContainer, (Intent) objectContainer.LJII(null, Intent.class), stickerApiComponent, (ShortVideoContext) this.a.LJII(null, ShortVideoContext.class), this.b);
    }

    public C0RI0(ObjectContainer diContainer, C0RIC challengeStickerListener, Function0<C700010RRc> stateSupplier) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(challengeStickerListener, "challengeStickerListener");
        Intrinsics.checkNotNullParameter(stateSupplier, "stateSupplier");
        this.a = diContainer;
        this.b = challengeStickerListener;
        this.c = stateSupplier;
    }
}
