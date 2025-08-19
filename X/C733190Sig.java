package X;

import android.content.Context;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxAction;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.gesture.StickerGestureHelper;
import com.ss.android.ugc.tools.sticker.info.VEStickerRender;
import com.ss.android.ugc.tools.sticker.ui.StickerHelpBoxView;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733190Sig extends C733480Sj9 {
    public final int V;
    public final boolean W;

    /* renamed from: X, reason: collision with root package name */
    public final InterfaceC733950Sju f2228X;

    /* renamed from: Y, reason: collision with root package name */
    public final C733360Six f2229Y;
    public boolean Z;

    @Override // X.C733480Sj9, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIJJ() {
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIJL() {
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final StickerGestureHelper LJJIJIL() {
        return this.f2229Y;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJIL() {
        return this.V;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLIL() {
        if (C0S4R.LIZ()) {
            return this.Z;
        }
        return super.LJLIL();
    }

    @Override // X.C733480Sj9, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJJLL() {
        Boolean boolValueOf;
        boolean z;
        if (this.f2231O.LJIIIIZZ()) {
            return false;
        }
        if (!C0S4R.LIZ()) {
            InterfaceC733950Sju interfaceC733950Sju = this.f2228X;
            if (interfaceC733950Sju != null) {
                boolValueOf = Boolean.valueOf(interfaceC733950Sju.LJIIL());
            } else {
                boolValueOf = null;
            }
            boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
            StickerHelpBoxView helpBoxView = this.f2231O.LJJIIZ().getHelpBoxView();
            if (!C759160TjT.LIZLLL(Boolean.valueOf(this.L.LIZIZ.isAigcSlot())) && !zLIZLLL) {
                z = false;
            } else {
                z = true;
            }
            helpBoxView.LJIJI(z);
        }
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIJI(this, false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLFF(boolean z) {
        this.Z = z;
    }

    @Override // X.C733480Sj9, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJL(RectF rectF) {
        if (this.f2231O.LJIIIIZZ()) {
            return false;
        }
        this.f2231O.LJJIIZ().getHelpBoxView().LJIJI(C759160TjT.LIZLLL(Boolean.valueOf(this.L.LIZIZ.isAigcSlot())));
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIJI(this, false);
            return true;
        }
        return true;
    }

    @Override // X.C733480Sj9, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIIJL(BoundingBoxAction action, BoundingBoxScene boundingBoxScene) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (C733200Sih.LIZ[action.ordinal()] == 1) {
            InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
            if (interfaceC733730SjY != null) {
                interfaceC733730SjY.LJIJJLI(this);
                return;
            }
            return;
        }
        super.LJJLIIIJL(action, boundingBoxScene);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJII(float f, float f2) {
        C734940SlV c734940SlV;
        if (this.l && LJLJI() && this.f2231O.LJIIIIZZ()) {
            VEStickerRender<C733480Sj9> vEStickerRender = this.f2231O;
            Boolean boolValueOf = null;
            if ((vEStickerRender instanceof C734940SlV) && (c734940SlV = (C734940SlV) vEStickerRender) != null) {
                boolValueOf = Boolean.valueOf(c734940SlV.LJJIJIIJI(f, f2));
            }
            return C759160TjT.LIZLLL(boolValueOf);
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJLJLI(float f, float f2, RectF rect) {
        C734940SlV c734940SlV;
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (this.l && LJLJI() && this.f2231O.LJIIIIZZ()) {
            VEStickerRender<C733480Sj9> vEStickerRender = this.f2231O;
            Boolean boolValueOf = null;
            if ((vEStickerRender instanceof C734940SlV) && (c734940SlV = (C734940SlV) vEStickerRender) != null) {
                boolValueOf = Boolean.valueOf(c734940SlV.LJJIJIIJI(f, f2));
            }
            if (C759160TjT.LIZLLL(boolValueOf)) {
                InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIJJLI(this);
                    return true;
                }
                return true;
            }
            return super.LJJLJLI(f, f2, rect);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Six] */
    public C733190Sig(int i, boolean z, InterfaceC733950Sju interfaceC733950Sju, Context context, C0SFO model, InterfaceC735020Sld editor, C733110SiY c733110SiY) {
        super(context, 29, model, editor, c733110SiY, 32);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.V = i;
        this.W = z;
        this.f2228X = interfaceC733950Sju;
        this.f2229Y = new StickerGestureHelper(this) { // from class: X.0Six
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "slot");
            }

            @Override // com.ss.android.ugc.tools.sticker.gesture.StickerGestureHelper
            public final void LJ(float f, float f2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[StickerGestureHelper:onMove] deltaXInPixel: ");
                String str = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append(", deltaYInPixel: ");
                String str2 = String.format("%.6f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb.append(str2);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                this.LIZ.LJJJJJL().LJIIIZ(f, f2);
            }
        };
    }
}
