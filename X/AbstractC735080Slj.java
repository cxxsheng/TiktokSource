package X;

import android.graphics.Point;
import com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Slj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC735080Slj<T> extends BaseSticker {
    public final InterfaceC733730SjY<T> K;

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    /* renamed from: LLIIL, reason: merged with bridge method [inline-methods] */
    public abstract BaseInteractStickerRender<T> LJJJJJL();

    public boolean LLIILII() {
        return this instanceof C735090Slk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC735080Slj(C733290Siq config, InterfaceC733730SjY<T> interfaceC733730SjY) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.K = interfaceC733730SjY;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public void LJLL(float f, float f2) {
        LJJJJJL().LJI(false);
        super.LJLL(f, f2);
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LIZLLL(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public void LJZI(float f, float f2) {
        ((Point) LJJJJJL().LJJII().LJIIJ.getValue()).set(((int) f) - C736350Snm.LJIIIZ(C736350Snm.LIZ), (int) f2);
        super.LJZI(f, f2);
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIIJ(this);
        }
    }
}
