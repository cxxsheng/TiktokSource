package X;

import android.widget.SeekBar;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0lXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366150lXu {
    public static final /* synthetic */ int LJIIL = 0;
    public final SeekBar LIZ;
    public final C2337208z1 LIZIZ;
    public boolean LIZJ;
    public final OSeekbarBean LIZLLL;
    public final int LJ;
    public boolean LJFF;
    public final ArrayList<C1366160lXv> LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;

    public final void LIZJ(int i) {
        NextLiveData<C1365970lXc> nextLiveData;
        if (this.LJIIJJI != i) {
            this.LJIIJJI = i;
            C2337208z1 c2337208z1 = this.LIZIZ;
            if (c2337208z1 != null && (nextLiveData = c2337208z1.b) != null) {
                C1365970lXc c1365970lXc = new C1365970lXc();
                c1365970lXc.LIZ = i;
                c1365970lXc.LIZIZ = LIZ(this);
                nextLiveData.setValue(c1365970lXc);
            }
        }
    }

    public static int LIZ(C1366150lXu c1366150lXu) {
        int progress = c1366150lXu.LIZ.getProgress();
        if (progress >= 0) {
            if (progress <= c1366150lXu.LIZ.getMax()) {
                Iterator<C1366160lXv> it = c1366150lXu.LJI.iterator();
                int i = 0;
                while (it.hasNext()) {
                    C1366160lXv next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1366160lXv c1366160lXv = next;
                    if (progress != c1366160lXv.LIZJ) {
                        if (progress < c1366160lXv.LIZLLL) {
                            break;
                        }
                        i = i2;
                    } else {
                        return i2;
                    }
                }
            }
        } else {
            c1366150lXu.getClass();
        }
        return -1;
    }

    public final Pair<Integer, Integer> LIZIZ(int i, int i2) {
        int i3;
        int i4 = (i2 - i) - this.LJIIIIZZ;
        if (i4 <= 0) {
            i3 = 0;
        } else {
            int i5 = this.LJII;
            if (i4 < i5 / 2) {
                i3 = i4 / 2;
            } else {
                i3 = i5 / 2;
            }
        }
        if (i == 0 && i3 > 0) {
            return new Pair<>(-1, Integer.valueOf(i2 - i3));
        }
        if (i2 == this.LJ) {
            if (i3 > 0) {
                return new Pair<>(Integer.valueOf(i + i3), -1);
            }
        } else if (i3 > 0) {
            return new Pair<>(Integer.valueOf(i + i3), Integer.valueOf(i2 - i3));
        }
        return new Pair<>(-1, -1);
    }

    public C1366150lXu(OSeekBar seekBar, FragmentActivity activity, OSeekbarBean seekbarBean, C2337208z1 c2337208z1) {
        int iRoundToInt;
        int i;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(seekbarBean, "seekbarBean");
        this.LIZ = seekBar;
        int max = seekBar.getMax();
        this.LJ = max;
        ArrayList<C1366160lXv> arrayList = new ArrayList<>();
        this.LJI = arrayList;
        float f = max * 0.0625f;
        this.LJII = MathKt__MathJVMKt.roundToInt(f);
        this.LJIIIIZZ = MathKt__MathJVMKt.roundToInt(f);
        this.LJIIIZ = -1;
        this.LJIIJJI = -1;
        this.LIZIZ = c2337208z1;
        this.LIZLLL = seekbarBean;
        arrayList.clear();
        List<? extends ChapterInfo> list = seekbarBean.LIZIZ;
        int i2 = 0;
        if (list != null && !list.isEmpty()) {
            this.LIZJ = true;
            Long lValueOf = Long.valueOf(seekbarBean.LIZ);
            if (lValueOf.longValue() > 0) {
                long jLongValue = lValueOf.longValue();
                List<? extends ChapterInfo> list2 = seekbarBean.LIZIZ;
                if (list2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list2) {
                        ChapterInfo chapterInfo = (ChapterInfo) obj;
                        if (chapterInfo != null && (i = chapterInfo.timestamp) >= 0 && i < jLongValue) {
                            arrayList2.add(obj);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        float f2 = jLongValue;
                        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt((((ChapterInfo) arrayList2.get(0)).timestamp / f2) * this.LJ);
                        Iterator it = arrayList2.iterator();
                        int i3 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            ChapterInfo chapterInfo2 = (ChapterInfo) next;
                            if (i3 == 0 && chapterInfo2.timestamp != 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("First chapter's timestamp is ");
                                sb.append(chapterInfo2.timestamp);
                                sb.append(" while expected to be 0");
                                CrashlyticsWrapper.log("chapter/ChapterSeekBarMapper", StringBuilderCache.release(sb));
                                Pair<Integer, Integer> pairLIZIZ = LIZIZ(i2, iRoundToInt2);
                                this.LJI.add(new C1366160lXv(-1, iRoundToInt2, 0, iRoundToInt2, pairLIZIZ.getFirst().intValue(), pairLIZIZ.getSecond().intValue()));
                            }
                            if (i3 == arrayList2.size() - 1) {
                                iRoundToInt = this.LJ;
                            } else {
                                iRoundToInt = MathKt__MathJVMKt.roundToInt((((ChapterInfo) arrayList2.get(i4)).timestamp / f2) * this.LJ);
                            }
                            Pair<Integer, Integer> pairLIZIZ2 = LIZIZ(iRoundToInt2, iRoundToInt);
                            this.LJI.add(new C1366160lXv(i3, iRoundToInt - iRoundToInt2, iRoundToInt2, iRoundToInt, pairLIZIZ2.getFirst().intValue(), pairLIZIZ2.getSecond().intValue()));
                            iRoundToInt2 = iRoundToInt;
                            i3 = i4;
                            i2 = 0;
                        }
                    }
                }
            }
        }
    }
}
