package X;

import android.widget.SeekBar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.SeekBarMapperPriority;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0lXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366200lXz extends AbstractC1366260lY5 {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final SeekBar LIZ;
    public final C1679780thl LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final ArrayList<C1366210lY0> LJFF;
    public final int LJI;
    public final int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;

    @Override // X.AbstractC1366260lY5
    public final void LIZ(Aweme aweme) {
    }

    @Override // X.AbstractC1366260lY5
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.AbstractC1366260lY5
    public final void LJ() {
        this.LIZLLL = false;
    }

    @Override // X.AbstractC1366260lY5
    public final int LIZLLL() {
        return SeekBarMapperPriority.CHAPTER_AND_ABSTRACT.ordinal();
    }

    public C1366200lXz(CustomizedUISeekBar seekBar, FragmentActivity activity) {
        MutableLiveData<Aweme> mutableLiveData;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = seekBar;
        ScreenUtils.getScreenWidth(seekBar.getContext());
        int max = seekBar.getMax();
        this.LIZJ = max;
        this.LJFF = new ArrayList<>();
        float f = max * 0.0625f;
        this.LJI = MathKt__MathJVMKt.roundToInt(f);
        this.LJII = MathKt__MathJVMKt.roundToInt(f);
        this.LJIIIIZZ = -1;
        this.LJIIJ = -1;
        C1679780thl c1679780thl = (C1679780thl) ViewModelProviders.of(activity).get(C1679780thl.class);
        this.LIZIZ = c1679780thl;
        if (c1679780thl != null && (mutableLiveData = c1679780thl.a) != null) {
            mutableLiveData.observeForever(new C509290JrQ(new ALambdaS904S0100000_20(this, 167)));
        }
    }

    public final Pair<Integer, Integer> LJFF(int i, int i2) {
        int i3;
        int i4 = (i2 - i) - this.LJII;
        if (i4 <= 0) {
            i3 = 0;
        } else {
            int i5 = this.LJI;
            if (i4 < i5 / 2) {
                i3 = i4 / 2;
            } else {
                i3 = i5 / 2;
            }
        }
        if (i == 0 && i3 > 0) {
            return new Pair<>(-1, Integer.valueOf(i2 - i3));
        }
        if (i2 == this.LIZJ) {
            if (i3 > 0) {
                return new Pair<>(Integer.valueOf(i + i3), -1);
            }
        } else if (i3 > 0) {
            return new Pair<>(Integer.valueOf(i + i3), Integer.valueOf(i2 - i3));
        }
        return new Pair<>(-1, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0142 A[RETURN] */
    @Override // X.AbstractC1366260lY5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZJ(float r16, android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1366200lXz.LIZJ(float, android.view.MotionEvent):int");
    }
}
