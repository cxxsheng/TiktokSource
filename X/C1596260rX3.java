package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.utility.UIUtils;
import io.reactivex.disposables.Disposable;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rX3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596260rX3 implements Disposable {
    public static final int e = (int) UIUtils.dip2Px(C1621630sBy.LJI(), 16.0f);
    public final List<C1596330rXA> a;
    public final PriorityQueue<C916503bM> b;
    public InterfaceC1596440rXL c;
    public boolean d;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d = true;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d;
    }

    public C1596260rX3(List<C1596330rXA> asyncInfos) {
        Intrinsics.checkNotNullParameter(asyncInfos, "asyncInfos");
        this.a = asyncInfos;
        this.b = new PriorityQueue<>(10, new Comparator<C916503bM>() { // from class: X.0rXM
            @Override // java.util.Comparator
            public final int compare(C916503bM c916503bM, C916503bM c916503bM2) {
                C916503bM c916503bM3 = c916503bM;
                C916503bM c916503bM4 = c916503bM2;
                if (c916503bM3 != null && c916503bM4 != null) {
                    return c916503bM3.LIZIZ - c916503bM4.LIZIZ;
                }
                return 0;
            }
        });
    }

    public final void LIZ(C1596240rX1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.isEmpty()) {
            return;
        }
        this.c = listener;
        int size = this.a.size();
        for (final int i = 0; i < size; i++) {
            int type = this.a.get(i).LIZJ.getType();
            if (type == PieceType.GIFT.getPieceType()) {
                final C1596330rXA c1596330rXA = this.a.get(i);
                if (this.a.get(i).LIZJ.getGiftValue() != null && c1596330rXA.LIZLLL != null) {
                    ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(c1596330rXA.LIZLLL, new InterfaceC915670ZpK() { // from class: X.0rXC
                        @Override // X.InterfaceC915670ZpK
                        public final void LIZ(Bitmap bitmap) {
                            C1596260rX3 c1596260rX3 = this.LIZ;
                            if (c1596260rX3.d) {
                                return;
                            }
                            if (bitmap == null) {
                                c1596260rX3.LIZIZ(i, null);
                                return;
                            }
                            Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                            if (bitmapCopy == null) {
                                this.LIZ.LIZIZ(i, null);
                                return;
                            }
                            int i2 = C1596260rX3.e;
                            int i3 = C1596260rX3.e;
                            int iLIZ = (int) C1589320rLr.LIZ(i3, c1596330rXA.LJI);
                            int iLIZ2 = (int) C1589320rLr.LIZ(i3, c1596330rXA.LJI);
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(C1621630sBy.LJIJI(), bitmapCopy);
                            bitmapDrawable.setBounds(0, 0, iLIZ, iLIZ2);
                            this.LIZ.LIZIZ(i, bitmapDrawable);
                        }
                    });
                } else {
                    LIZIZ(i, null);
                }
            } else if (type == PieceType.IMAGE.getPieceType()) {
                C1596330rXA c1596330rXA2 = this.a.get(i);
                ITextPieceImage imageValue = this.a.get(i).LIZJ.getImageValue();
                if (imageValue == null) {
                    LIZIZ(i, null);
                } else {
                    C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
                    InterfaceC1596400rXH interfaceC1596400rXHLIZJ = C1596210rWy.LIZJ(imageValue);
                    if (interfaceC1596400rXHLIZJ == null) {
                        LIZIZ(i, null);
                    } else {
                        interfaceC1596400rXHLIZJ.LIZIZ(imageValue, c1596330rXA2.LJI, new ALambdaS132S0101000_32(this, i, 19));
                    }
                }
            } else {
                LIZIZ(i, null);
            }
        }
    }

    public final void LIZIZ(int i, Drawable drawable) {
        InterfaceC1596440rXL interfaceC1596440rXL;
        InterfaceC1596440rXL interfaceC1596440rXL2;
        if (this.d) {
            return;
        }
        if (drawable == null && (interfaceC1596440rXL2 = this.c) != null) {
            interfaceC1596440rXL2.LIZIZ(this.a.get(i).LIZLLL);
        }
        this.b.add(new C916503bM(drawable, i));
        if (this.b.size() == this.a.size() && !this.d && (interfaceC1596440rXL = this.c) != null) {
            interfaceC1596440rXL.LIZ(this.b);
        }
    }
}
