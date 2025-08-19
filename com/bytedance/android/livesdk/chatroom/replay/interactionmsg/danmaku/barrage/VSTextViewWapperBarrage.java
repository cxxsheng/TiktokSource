package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage;

import X.C07T7;
import X.C1607110roY;
import X.C1607120roZ;
import X.RunnableC1607090roW;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.view.VSGifDanmuTextView;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class VSTextViewWapperBarrage extends C1607120roZ implements C07T7 {
    public final List<Drawable> LJIJJLI;
    public final Lazy LJIL;
    public Bitmap LJJ;
    public boolean LJJI;
    public int LJJIFFI;

    @Override // X.C1607120roZ, com.ss.ugc.live.barrage.barrage.AbsBarrage
    public final void LJIIIZ() {
        Bitmap bitmap = this.LJJ;
        if (bitmap != null) {
            this.LJIIL.LIZLLL.LIZIZ(bitmap);
        }
        ((ArrayList) this.LJIJJLI).clear();
    }

    public final void LJIJ(View view) {
        if ((view instanceof ViewGroup) && this.LJJI) {
            for (View view2 : UtilityKotlinExtentionsKt.LIZ((ViewGroup) view)) {
                if (view2 instanceof VSGifDanmuTextView) {
                    for (Map.Entry<View, Drawable> entry : ((VSGifDanmuTextView) view2).getDanmuImageDrawable().entrySet()) {
                        View key = entry.getKey();
                        Drawable value = entry.getValue();
                        if (key instanceof HSImageView) {
                            ((ArrayList) this.LJIJJLI).add(value);
                        }
                    }
                } else if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0) {
                    LJIJ(view2);
                }
            }
        }
        View view3 = this.LJIJI;
        if (view3 != null) {
            ALambdaS999S0100000_12 aLambdaS999S0100000_12 = new ALambdaS999S0100000_12(this, 0);
            C1607110roY c1607110roY = this.LJIIL;
            c1607110roY.LJ.execute(new RunnableC1607090roW(view3, c1607110roY.LIZLLL, aLambdaS999S0100000_12));
        }
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public final void LJI(Canvas canvas) {
        int width;
        View view;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        View view2 = this.LJIJI;
        if (view2 != null) {
            LJIJ(view2);
        }
        float f = this.LJFF.left;
        View view3 = this.LJIJI;
        if (view3 != null) {
            width = view3.getWidth();
        } else {
            width = 0;
        }
        if (f <= width) {
            this.LJFF.offset(0.0f, 0.0f);
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getWidth(), null, 31);
        Bitmap bitmap = this.LJJ;
        if (bitmap == null) {
            return;
        }
        RectF rectF = this.LJFF;
        float f2 = rectF.left;
        canvas.drawBitmap(bitmap, f2, (rectF.top + (rectF.height() * 0.5f)) - (bitmap.getHeight() * 0.5f), (Paint) this.LJIL.getValue());
        canvas.save();
        RectF rectF2 = this.LJFF;
        canvas.translate(f2, rectF2.top + (rectF2.height() * 0.25f));
        canvas.scale(1.0f, 1.0f);
        for (Drawable drawable : this.LJIJJLI) {
            if (this.LJJI && (view = this.LJIJI) != null) {
                LJIIZILJ(view);
            }
            this.LJJI = false;
            drawable.draw(canvas);
        }
        canvas.restore();
        canvas.restoreToCount(iSaveLayer);
    }

    public final void LJIIZILJ(View view) {
        int height;
        if (view instanceof ViewGroup) {
            for (View view2 : UtilityKotlinExtentionsKt.LIZ((ViewGroup) view)) {
                if (view2 instanceof VSGifDanmuTextView) {
                    for (Map.Entry<View, Drawable> entry : ((VSGifDanmuTextView) view2).getDanmuImageDrawable().entrySet()) {
                        View key = entry.getKey();
                        Drawable value = entry.getValue();
                        if (key instanceof HSImageView) {
                            if (this.LJJIFFI <= 0) {
                                Bitmap bitmap = this.LJJ;
                                if (bitmap != null) {
                                    height = bitmap.getHeight();
                                } else {
                                    height = -key.getHeight();
                                }
                                this.LJJIFFI = (int) ((height / 4) * 1.0f);
                            }
                            value.setBounds((int) ((key.getLeft() + r5.getLeft()) / 1.0f), (-this.LJJIFFI) - 3, (int) ((key.getRight() + r5.getLeft()) / 1.0f), key.getHeight() - this.LJJIFFI);
                        }
                    }
                } else if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0) {
                    LJIIZILJ(view2);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSTextViewWapperBarrage(View view, C1607110roY config) {
        super(view, config);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIJJLI = new ArrayList();
        this.LJIL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS863S0100000_32(config, 86));
        this.LJJI = true;
    }
}
