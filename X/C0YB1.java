package X;

import android.view.MotionEvent;
import android.widget.SeekBar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.SeekBarMapperPriority;
import java.util.ArrayList;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0YB1, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YB1 extends AbstractC1366260lY5 {
    public final SeekBar LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final List<Triple<Integer, Integer, Integer>> LJI;
    public final List<Triple<Integer, Integer, Integer>> LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;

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

    public static final void LJFF(MotionEvent motionEvent, C0YB1 c0yb1) {
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            c0yb1.LIZLLL = false;
            c0yb1.LJIIIIZZ = -1;
            c0yb1.LJIIIZ = -1;
        }
    }

    public C0YB1(CustomizedUISeekBar seekBar, FragmentActivity activity) {
        MutableLiveData<Aweme> mutableLiveData;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = seekBar;
        int screenWidth = ScreenUtils.getScreenWidth(seekBar.getContext());
        int max = seekBar.getMax();
        this.LIZIZ = max;
        this.LIZJ = seekBar.getMax();
        float f = screenWidth;
        float f2 = max;
        this.LJ = (int) ((C085A.LIZIZ(10) / f) * f2);
        this.LJFF = (int) ((C085A.LIZIZ(20) / f) * f2);
        this.LJI = new ArrayList();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
        C1679780thl c1679780thl = (C1679780thl) ViewModelProviders.of(activity).get(C1679780thl.class);
        if (c1679780thl != null && (mutableLiveData = c1679780thl.a) != null) {
            mutableLiveData.observeForever(new C1170504bE(new ALambdaS905S0100000_21(this, 125)));
        }
    }

    @Override // X.AbstractC1366260lY5
    public final int LIZJ(float f, MotionEvent event) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!((ArrayList) this.LJI).isEmpty() && ((ArrayList) this.LJI).size() == ((ArrayList) this.LJII).size()) {
            SeekBar seekBar = this.LIZ;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt((f / ((seekBar.getWidth() - seekBar.getPaddingLeft()) - seekBar.getPaddingRight())) * this.LIZIZ);
            int i = 0;
            if (!this.LIZLLL) {
                this.LIZLLL = true;
                int progress = this.LIZ.getProgress();
                this.LJIIIZ = -1;
                int size = this.LJII.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (progress >= ((Number) ((Triple) ((ArrayList) this.LJII).get(i2)).getFirst()).intValue() && progress <= ((Number) ((Triple) ((ArrayList) this.LJII).get(i2)).getSecond()).intValue()) {
                            this.LJIIIZ = i2;
                            break;
                        }
                        i2++;
                    } else {
                        break;
                    }
                }
                int i3 = this.LJIIIZ;
                if (i3 == -1) {
                    LJFF(event, this);
                    return -1;
                }
                Triple triple = (Triple) ((ArrayList) this.LJI).get(i3);
                if (((Number) triple.getThird()).intValue() == 1) {
                    iIntValue3 = ((Number) triple.getFirst()).intValue();
                } else {
                    iIntValue3 = (progress - ((Number) ((Triple) ((ArrayList) this.LJII).get(this.LJIIIZ)).getFirst()).intValue()) + ((Number) triple.getFirst()).intValue();
                }
                this.LJIIIIZZ = iIntValue3;
                int iMin = Math.min(Math.max(iIntValue3 + iRoundToInt, 0), this.LIZJ);
                int size2 = this.LJI.size();
                while (true) {
                    if (i >= size2) {
                        break;
                    }
                    if (iMin >= ((Number) ((Triple) ((ArrayList) this.LJI).get(i)).getFirst()).intValue() && iMin <= ((Number) ((Triple) ((ArrayList) this.LJI).get(i)).getSecond()).intValue()) {
                        if (i != -1) {
                            if (i != this.LJIIIZ) {
                                this.LIZ.performHapticFeedback(3);
                            }
                            if (((Number) ((Triple) ((ArrayList) this.LJI).get(i)).getThird()).intValue() == 1) {
                                LJFF(event, this);
                                return ((Number) ((Triple) ((ArrayList) this.LJII).get(i)).getFirst()).intValue();
                            }
                            iIntValue = this.LJIIIIZZ - ((Number) ((Triple) ((ArrayList) this.LJI).get(i)).getFirst()).intValue();
                            LJFF(event, this);
                            iIntValue2 = ((Number) ((Triple) ((ArrayList) this.LJII).get(i)).getFirst()).intValue();
                        }
                    } else {
                        i++;
                    }
                }
                LJFF(event, this);
                return -1;
            }
            int i4 = this.LJIIIIZZ;
            if (i4 != -1 && this.LJIIIZ != -1) {
                int iMin2 = Math.min(Math.max(i4 + iRoundToInt, 0), this.LIZJ);
                int size3 = this.LJI.size();
                while (true) {
                    if (i >= size3) {
                        break;
                    }
                    if (iMin2 >= ((Number) ((Triple) ((ArrayList) this.LJI).get(i)).getFirst()).intValue() && iMin2 <= ((Number) ((Triple) ((ArrayList) this.LJI).get(i)).getSecond()).intValue()) {
                        if (i != -1) {
                            if (i != this.LJIIIZ) {
                                this.LJIIIZ = i;
                                this.LIZ.performHapticFeedback(3);
                            }
                            this.LJIIIIZZ = iMin2;
                            if (((Number) ((Triple) ((ArrayList) this.LJI).get(i)).getThird()).intValue() == 1) {
                                LJFF(event, this);
                                return ((Number) ((Triple) ((ArrayList) this.LJII).get(i)).getFirst()).intValue();
                            }
                            iIntValue = this.LJIIIIZZ - ((Number) ((Triple) ((ArrayList) this.LJI).get(i)).getFirst()).intValue();
                            LJFF(event, this);
                            iIntValue2 = ((Number) ((Triple) ((ArrayList) this.LJII).get(i)).getFirst()).intValue();
                        }
                    } else {
                        i++;
                    }
                }
                LJFF(event, this);
                return -1;
            }
            LJFF(event, this);
            return iIntValue2 + iIntValue;
        }
        return -1;
    }
}
