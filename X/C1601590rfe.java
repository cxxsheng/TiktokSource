package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.live.artist.render.RenderEntity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601590rfe<T> extends C1601640rfj<T> {
    public static final C1601550rfa LJIIJ = new C1601550rfa(0);
    public final Lazy LJI;
    public final Matrix LJII;
    public C1601550rfa LJIIIIZZ;
    public Bitmap LJIIIZ;

    @Override // X.C1601650rfk, X.AbstractC1601660rfl
    public final void LIZLLL() {
        C1599120rbf c1599120rbf;
        Bitmap bitmap;
        C1594030rTS c1594030rTS;
        Bitmap bitmap2;
        C1594030rTS c1594030rTS2;
        Bitmap bitmap3;
        C1599120rbf c1599120rbf2;
        C1594030rTS c1594030rTS3;
        super.LIZLLL();
        if (new SettingKey<Boolean>() { // from class: X.081i
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            T t2 = this.LIZLLL;
            boolean z = t2 instanceof C1594030rTS;
            if (z) {
                C1594030rTS c1594030rTS4 = (C1594030rTS) t2;
                if (c1594030rTS4 != null) {
                    c1594030rTS4.d = null;
                }
                if (z && (c1594030rTS3 = (C1594030rTS) t2) != null) {
                    c1594030rTS3.c = null;
                }
            }
            if ((t2 instanceof C1599120rbf) && (c1599120rbf2 = (C1599120rbf) t2) != null) {
                c1599120rbf2.LJI = null;
                return;
            }
            return;
        }
        T t3 = this.LIZLLL;
        if ((t3 instanceof C1594030rTS) && (c1594030rTS2 = (C1594030rTS) t3) != null && (bitmap3 = c1594030rTS2.d) != null) {
            bitmap3.recycle();
        }
        T t4 = this.LIZLLL;
        if ((t4 instanceof C1594030rTS) && (c1594030rTS = (C1594030rTS) t4) != null && (bitmap2 = c1594030rTS.c) != null) {
            bitmap2.recycle();
        }
        T t5 = this.LIZLLL;
        if (!(t5 instanceof C1599120rbf) || (c1599120rbf = (C1599120rbf) t5) == null || (bitmap = c1599120rbf.LJI) == null) {
            return;
        }
        bitmap.recycle();
    }

    @Override // X.C1601650rfk, X.AbstractC1601660rfl
    public final void LJ() {
        int i;
        C1601770rfw c1601770rfw;
        super.LJ();
        AbstractC1601740rft abstractC1601740rft = this.LIZJ;
        Intrinsics.checkNotNull(abstractC1601740rft, "null cannot be cast to non-null type com.bytedance.live.zdanmaku.render.canvas.template.BitmapRenderSnapshot");
        this.LJIIIZ = ((C1601770rfw) abstractC1601740rft).LJIIIIZZ;
        AbstractC1601740rft abstractC1601740rft2 = this.LIZJ;
        boolean z = abstractC1601740rft2 instanceof C1601770rfw;
        C1601770rfw c1601770rfw2 = null;
        if (z) {
            c1601770rfw2 = (C1601770rfw) abstractC1601740rft2;
        }
        int i2 = 0;
        if (c1601770rfw2 != null) {
            i = c1601770rfw2.LJI;
        } else {
            i = 0;
        }
        if (z && (c1601770rfw = (C1601770rfw) abstractC1601740rft2) != null) {
            i2 = c1601770rfw.LJII;
        }
        float f = i;
        float f2 = i2;
        RenderEntity renderEntity = this.LIZ;
        if (renderEntity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entity");
        }
        C1601790rfy c1601790rfy = renderEntity.LIZJ;
        c1601790rfy.a = f;
        c1601790rfy.b = f2;
        RenderEntity renderEntity2 = this.LIZ;
        if (renderEntity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entity");
        }
        C1601550rfa c1601550rfa = (C1601550rfa) renderEntity2.LJ(C1601550rfa.class);
        if (c1601550rfa == null) {
            c1601550rfa = LJIIJ;
        }
        this.LJIIIIZZ = c1601550rfa;
    }

    @Override // X.C1601650rfk, X.AbstractC1601660rfl
    public final void LJFF() {
        if (LIZJ().LJIIIIZZ == null) {
            super.LJFF();
            return;
        }
        C1601550rfa c1601550rfa = this.LJIIIIZZ;
        Bitmap bitmap = null;
        if (c1601550rfa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("danmakuAttributes");
            c1601550rfa = null;
        }
        float f = c1601550rfa.c.a;
        C1601550rfa c1601550rfa2 = this.LJIIIIZZ;
        if (c1601550rfa2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("danmakuAttributes");
            c1601550rfa2 = null;
        }
        float f2 = c1601550rfa2.c.b;
        RenderEntity renderEntityLIZJ = LIZJ();
        C1601840rg3 c1601840rg3 = renderEntityLIZJ.LJ;
        c1601840rg3.a = f;
        c1601840rg3.b = f2;
        C1601790rfy c1601790rfy = renderEntityLIZJ.LIZJ;
        float f3 = f - (c1601790rfy.a / 2.0f);
        float f4 = f2 - (c1601790rfy.b / 2.0f);
        C1601840rg3 c1601840rg32 = renderEntityLIZJ.LIZLLL;
        c1601840rg32.a = f3;
        c1601840rg32.b = f4;
        this.LJII.reset();
        Matrix matrix = this.LJII;
        C1601550rfa c1601550rfa3 = this.LJIIIIZZ;
        if (c1601550rfa3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("danmakuAttributes");
            c1601550rfa3 = null;
        }
        float f5 = c1601550rfa3.b.a;
        C1601550rfa c1601550rfa4 = this.LJIIIIZZ;
        if (c1601550rfa4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("danmakuAttributes");
            c1601550rfa4 = null;
        }
        matrix.setScale(f5, c1601550rfa4.b.b, LIZJ().LIZJ.a * 0.5f, LIZJ().LIZJ.b * 0.5f);
        this.LJII.postTranslate(LIZJ().LIZLLL.a, LIZJ().LIZLLL.b);
        Paint paint = (Paint) this.LJI.getValue();
        C1601550rfa c1601550rfa5 = this.LJIIIIZZ;
        if (c1601550rfa5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("danmakuAttributes");
            c1601550rfa5 = null;
        }
        paint.setAlpha(c1601550rfa5.a.a);
        Canvas canvas = this.LJFF;
        if (canvas == null) {
            return;
        }
        Bitmap bitmap2 = this.LJIIIZ;
        if (bitmap2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmap");
        } else {
            bitmap = bitmap2;
        }
        canvas.drawBitmap(bitmap, this.LJII, (Paint) this.LJI.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1601590rfe(Object obj, AbstractC1601810rg0 template) {
        super(obj, template);
        Intrinsics.checkNotNullParameter(template, "template");
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(391));
        this.LJII = new Matrix();
    }
}
