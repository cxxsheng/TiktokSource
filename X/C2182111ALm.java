package X;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.widget.SeekBar;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.editSticker.text.view.TextSizeHelper$setTextView$1;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1ALm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182111ALm {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final SeekBar LIZ;
    public C2182101ALl<?> LIZIZ;
    public InterfaceC2182161ALr LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public float LJFF;
    public boolean LJI;
    public boolean LJII;
    public final TransmitHandler LJIIIIZZ;

    public C2182111ALm(SeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.LIZ = seekBar;
        this.LIZLLL = 0.5f;
        this.LJ = 2.6666667f;
        this.LJFF = 1.0f;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.1ALn
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message it) {
                Intrinsics.checkNotNullParameter(it, "it");
                float fLIZ = this.a.LIZ(it.arg1);
                if (C734840SlL.LIZ()) {
                    C2182111ALm c2182111ALm = this.a;
                    C2182101ALl<?> c2182101ALl = c2182111ALm.LIZIZ;
                    if (c2182101ALl != null) {
                        c2182101ALl.LJI(c2182101ALl.LIZIZ() * c2182111ALm.LJFF * fLIZ);
                    }
                    InterfaceC2182161ALr interfaceC2182161ALr = this.a.LIZJ;
                    if (interfaceC2182161ALr != null) {
                        interfaceC2182161ALr.LIZ(fLIZ);
                        return;
                    }
                    return;
                }
                C2182111ALm c2182111ALm2 = this.a;
                C2182101ALl<?> c2182101ALl2 = c2182111ALm2.LIZIZ;
                if (c2182101ALl2 == null) {
                    return;
                }
                c2182101ALl2.LJI(c2182101ALl2.LIZIZ() * c2182111ALm2.LIZ(it.arg1));
            }
        });
        QmiHandler.setName2(transmitHandler, "TextSizeHelper_<init>_mainHandler");
        this.LJIIIIZZ = transmitHandler;
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.1ALo
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar2) {
                Intrinsics.checkNotNullParameter(seekBar2, "seekBar");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar2) {
                Intrinsics.checkNotNullParameter(seekBar2, "seekBar");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                Intrinsics.checkNotNullParameter(seekBar2, "seekBar");
                C2182111ALm c2182111ALm = this.a;
                if (!c2182111ALm.LJII && c2182111ALm.LIZIZ != null) {
                    TransmitHandler transmitHandler2 = c2182111ALm.LJIIIIZZ;
                    transmitHandler2.sendMessage(transmitHandler2.obtainMessage(0, i, 0));
                }
            }
        });
    }

    public final float LIZ(int i) {
        int min;
        float f = i;
        if (Build.VERSION.SDK_INT >= 26) {
            min = this.LIZ.getMin();
        } else {
            min = 0;
        }
        float f2 = min;
        float max = this.LIZ.getMax();
        float f3 = this.LIZLLL;
        float f4 = this.LJ;
        if (f > f2) {
            if (f >= max) {
                return f4;
            }
            return ((f3 * (max - f)) + (f4 * (f - f2))) / (max - f2);
        }
        return f3;
    }

    public final void LIZIZ(int i, TextStickerEditText textStickerEditText, boolean z) {
        Object obj;
        int min;
        C2182101ALl<?> c2182101ALl;
        this.LJI = z;
        C2182101ALl<?> c2182101ALl2 = this.LIZIZ;
        C2182091ALk c2182091ALk = null;
        if (c2182101ALl2 != null) {
            obj = c2182101ALl2.LIZ;
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, textStickerEditText)) {
            C2182101ALl<?> c2182101ALl3 = this.LIZIZ;
            if (c2182101ALl3 != null) {
                c2182101ALl3.LJ();
            }
            TextSizeHelper$setTextView$1 textSizeHelper$setTextView$1 = new TextSizeHelper$setTextView$1(this);
            if (textStickerEditText != null) {
                c2182091ALk = new C2182091ALk(textStickerEditText, this, textSizeHelper$setTextView$1);
                c2182091ALk.LIZLLL();
            }
            this.LIZIZ = c2182091ALk;
            if (i != 0 && c2182091ALk != null) {
                c2182091ALk.LJFF(i);
                return;
            }
            return;
        }
        if (!this.LJI) {
            return;
        }
        if (i != 0 && (c2182101ALl = this.LIZIZ) != null) {
            c2182101ALl.LJFF(i);
        }
        C2182101ALl<?> c2182101ALl4 = this.LIZIZ;
        if (c2182101ALl4 == null) {
            return;
        }
        float fLIZJ = c2182101ALl4.LIZJ() / c2182101ALl4.LIZIZ();
        if (!this.LJI) {
            return;
        }
        SeekBar seekBar = this.LIZ;
        float f = this.LIZLLL;
        float f2 = this.LJ;
        if (Build.VERSION.SDK_INT >= 26) {
            min = seekBar.getMin();
        } else {
            min = 0;
        }
        float f3 = min;
        float max = this.LIZ.getMax();
        if (fLIZJ > f) {
            if (fLIZJ >= f2) {
                f3 = max;
            } else {
                f3 = ((f3 * (f2 - fLIZJ)) + (max * (fLIZJ - f))) / (f2 - f);
            }
        }
        seekBar.setProgress(MathKt__MathJVMKt.roundToInt(f3));
        this.LJI = false;
    }
}
