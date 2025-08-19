package X;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieResult;
import com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.live.zdanmaku.render.canvas.RenderEngineView;
import com.facebook.drawee.generic.RootDrawable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601760rfv<T> extends C1601640rfj<T> implements InterfaceC1602510rh8 {
    public final boolean LJI;
    public final RectF LJII;
    public final LinearGradient LJIIIIZZ;
    public final Matrix LJIIIZ;
    public float LJIIJ;
    public final Paint LJIIJJI;
    public View LJIIL;
    public boolean LJIILIIL;
    public final LottieDrawable LJIILJJIL;
    public RootDrawable LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;

    @Override // X.C1601650rfk, X.AbstractC1601660rfl
    public final void LIZLLL() {
        super.LIZLLL();
        this.LJIIL = null;
        MainThreadPostUtils.LIZIZ(new Runnable(this) { // from class: X.0rg7
            public CallbackRunnable _d_p;
            public final /* synthetic */ C1601760rfv<Object> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIILJJIL.endAnimation();
                this.a.LJIILJJIL.clearComposition();
                this.a.LJIILJJIL.setCallback(null);
            }
        });
        this.LJIILIIL = false;
    }

    @Override // X.C1601650rfk, X.AbstractC1601660rfl
    public final void LJ() {
        C1598160ra7 c1598160ra7;
        IPrivilegeScreenChatMessage iPrivilegeScreenChatMessage;
        RootDrawable rootDrawable;
        Context context;
        LottieComposition value;
        super.LJ();
        RootDrawable rootDrawable2 = null;
        if (this.LJI) {
            View view = this.LJIIL;
            if (view != null && (context = view.getContext()) != null) {
                LottieResult<LottieComposition> lottieResultFromAssetSync = LottieCompositionFactory.fromAssetSync(context, "supreme/data.json");
                if (lottieResultFromAssetSync != null && (value = lottieResultFromAssetSync.getValue()) != null) {
                    this.LJIILJJIL.setComposition(value);
                    this.LJIILJJIL.setImagesAssetsFolder("supreme/images");
                    this.LJIILJJIL.setRepeatCount(-1);
                    this.LJIILJJIL.setCallback(this.LJIIL);
                    this.LJIILJJIL.getImageAsset("image_0");
                }
            } else {
                return;
            }
        }
        T t2 = this.LIZLLL;
        if ((t2 instanceof C1598160ra7) && (c1598160ra7 = (C1598160ra7) t2) != null && (iPrivilegeScreenChatMessage = c1598160ra7.LIZ) != null && iPrivilegeScreenChatMessage.getBadgeDrawable() != null) {
            Drawable badgeDrawable = iPrivilegeScreenChatMessage.getBadgeDrawable();
            if ((badgeDrawable instanceof RootDrawable) && (rootDrawable = (RootDrawable) badgeDrawable) != null) {
                rootDrawable.setBounds(0, 0, iPrivilegeScreenChatMessage.getBadgeWidth(), iPrivilegeScreenChatMessage.getBadgeHeight());
                rootDrawable.setCallback(this.LJIIL);
                rootDrawable2 = rootDrawable;
            }
            this.LJIILL = rootDrawable2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e6 A[PHI: r3
      0x00e6: PHI (r3v1 float) = (r3v0 float), (r3v6 float) binds: [B:24:0x00e2, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // X.C1601650rfk, X.AbstractC1601660rfl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1601760rfv.LJFF():void");
    }

    @Override // X.InterfaceC1602510rh8
    public final void LIZIZ(RenderEngineView renderEngineView) {
        this.LJIIL = renderEngineView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1601760rfv(Object obj, AbstractC1601810rg0 template, boolean z) {
        super(obj, template);
        Intrinsics.checkNotNullParameter(template, "template");
        this.LJI = z;
        this.LJII = new RectF();
        this.LJIIIIZZ = new LinearGradient(0.0f, 1.0f, 1.0f, 1.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.1f, 0.9f, 1.0f}, Shader.TileMode.CLAMP);
        this.LJIIIZ = new Matrix();
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.LJIIJJI = paint;
        this.LJIILJJIL = new LottieDrawable();
        this.LJIILLIIL = C1621630sBy.LIZJ(16.0f);
        this.LJIIZILJ = C1621630sBy.LIZJ(4.0f);
    }
}
