package X;

import android.view.MotionEvent;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.EpisodeHighlight;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1366120lXr implements InterfaceC1366170lXw {
    public final SeekBar LIZ;
    public boolean LIZIZ;
    public final ArrayList<C1366130lXs> LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public int LJFF;
    public boolean LJI;
    public Aweme LJII;
    public long LJIIIIZZ;
    public int LJIIIZ;

    public abstract void LJFF(int i);

    public int LIZJ() {
        return this.LIZ.getMax();
    }

    @Override // X.InterfaceC1366170lXw
    public final void LIZ() {
        int i;
        int i2;
        if (this.LIZJ.isEmpty()) {
            return;
        }
        int progress = this.LIZ.getProgress();
        Iterator<C1366130lXs> it = this.LIZJ.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            C1366130lXs next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1366130lXs c1366130lXs = next;
            if (progress >= c1366130lXs.LIZJ && ((progress < (i = c1366130lXs.LJ) || i == LIZJ()) && i3 != (i2 = this.LJIIIZ))) {
                if (i2 != i3) {
                    this.LJIIIZ = i3;
                    LJFF(i3);
                }
                this.LIZ.performHapticFeedback(3);
            }
            i3 = i4;
        }
    }

    public AbstractC1366120lXr(AppCompatSeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.LIZ = seekBar;
        ScreenUtils.getScreenWidth(seekBar.getContext());
        this.LIZJ = new ArrayList<>();
        this.LJFF = -1;
        this.LJIIIZ = -1;
    }

    public final void LJI(long j) {
        Pair<List<EpisodeHighlight>, Long> pairLIZIZ = AnonymousClass1454.LIZIZ.LIZIZ(this.LJII, this.LJIIIIZZ, j);
        if (pairLIZIZ != null) {
            LJ(Integer.valueOf((int) pairLIZIZ.getSecond().longValue()), pairLIZIZ.getFirst());
            this.LJIIIIZZ = pairLIZIZ.getSecond().longValue();
        }
    }

    public final Pair<Integer, Integer> LIZLLL(int i, int i2) {
        int iLJFF;
        int iLJFF2 = (i2 - i) - FeedDescExternalKt.LJFF(LIZJ() * 0.055555556f);
        if (iLJFF2 <= 0) {
            iLJFF = 0;
        } else if (iLJFF2 < FeedDescExternalKt.LJFF(LIZJ() * 0.055555556f) / 2) {
            iLJFF = iLJFF2 / 2;
        } else {
            iLJFF = FeedDescExternalKt.LJFF(LIZJ() * 0.055555556f) / 2;
        }
        if (i == 0 && iLJFF > 0) {
            return new Pair<>(-1, Integer.valueOf(i2 - iLJFF));
        }
        if (i2 == LIZJ()) {
            if (iLJFF > 0) {
                return new Pair<>(Integer.valueOf(i + iLJFF), -1);
            }
        } else if (iLJFF > 0) {
            return new Pair<>(Integer.valueOf(i + iLJFF), Integer.valueOf(i2 - iLJFF));
        }
        return new Pair<>(-1, -1);
    }

    @Override // X.InterfaceC1366170lXw
    public final int LIZIZ(float f, MotionEvent event) {
        int progress;
        boolean z;
        Pair pair;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.LJ) {
            return -1;
        }
        SeekBar seekBar = this.LIZ;
        int iLJFF = FeedDescExternalKt.LJFF((f / ((seekBar.getWidth() - seekBar.getPaddingLeft()) - seekBar.getPaddingRight())) * LIZJ());
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            this.LIZLLL = this.LIZ.getProgress();
        }
        int i7 = 0;
        if (event.getActionMasked() == 1 || event.getActionMasked() == 3) {
            this.LIZIZ = false;
        }
        int iMin = Math.min(Math.max(this.LIZLLL + iLJFF, 0), LIZJ());
        Iterator<C1366130lXs> it = this.LIZJ.iterator();
        int i8 = -1;
        int i9 = -1;
        int i10 = 0;
        while (it.hasNext()) {
            C1366130lXs next = it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1366130lXs c1366130lXs = next;
            int i12 = this.LIZLLL;
            if (i12 >= c1366130lXs.LIZJ && (i12 < (i6 = c1366130lXs.LJ) || i6 == LIZJ())) {
                i8 = i10;
            }
            if (iMin >= c1366130lXs.LIZJ && (iMin < (i5 = c1366130lXs.LJ) || i5 == LIZJ())) {
                i9 = i10;
            }
            i10 = i11;
        }
        this.LIZLLL = iMin;
        if (i8 >= 0 && i9 >= 0) {
            if (i8 != i9) {
                z = true;
            } else {
                z = false;
            }
            C1366130lXs c1366130lXs2 = this.LIZJ.get(i9);
            Intrinsics.checkNotNullExpressionValue(c1366130lXs2, "get(...)");
            C1366130lXs c = c1366130lXs2;
            Intrinsics.checkNotNullParameter(c, "c");
            if (iMin >= c.LIZJ && (iMin < (i4 = c.LJ) || i4 == LIZJ())) {
                int i13 = c.LIZJ;
                if (iMin <= c.LJFF && i13 <= iMin) {
                    if (this.LJFF != i13) {
                        this.LIZ.performHapticFeedback(3);
                        this.LJFF = i13;
                    }
                    pair = TuplesKt.to(Integer.valueOf(i13), Boolean.FALSE);
                } else {
                    int i14 = c.LJI;
                    int i15 = c.LJ;
                    if (iMin <= i15 && i14 <= iMin && i14 > 0) {
                        if (this.LJFF != i15) {
                            this.LIZ.performHapticFeedback(3);
                            this.LJFF = i15;
                        }
                        pair = TuplesKt.to(Integer.valueOf(i15), Boolean.FALSE);
                    } else {
                        this.LJFF = -1;
                        if (z) {
                            this.LIZ.performHapticFeedback(3);
                        }
                        int i16 = c.LIZJ;
                        int i17 = iMin - i16;
                        int i18 = c.LJFF;
                        if (i18 > 0) {
                            i17 -= i18 - i16;
                        }
                        pair = TuplesKt.to(Integer.valueOf(i16 + FeedDescExternalKt.LJFF(i17 * c.LJII)), Boolean.TRUE);
                    }
                }
            } else {
                pair = TuplesKt.to(-1, Boolean.FALSE);
            }
            int iIntValue = ((Number) pair.getFirst()).intValue();
            boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
            if (iIntValue < 0) {
                progress = this.LIZ.getProgress();
            } else {
                int progress2 = this.LIZ.getProgress();
                Iterator<C1366130lXs> it2 = this.LIZJ.iterator();
                int i19 = -1;
                int i20 = -1;
                while (it2.hasNext()) {
                    C1366130lXs next2 = it2.next();
                    int i21 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1366130lXs c1366130lXs3 = next2;
                    if (progress2 >= c1366130lXs3.LIZJ && (progress2 < (i3 = c1366130lXs3.LJ) || i3 == LIZJ())) {
                        i19 = i7;
                    }
                    if (iIntValue >= c1366130lXs3.LIZJ && (iIntValue < (i2 = c1366130lXs3.LJ) || i2 == LIZJ())) {
                        i20 = i7;
                    }
                    i7 = i21;
                }
                if (i19 >= 0 && i20 >= 0) {
                    C1366130lXs c1366130lXs4 = this.LIZJ.get(i20);
                    Intrinsics.checkNotNullExpressionValue(c1366130lXs4, "get(...)");
                    C1366130lXs c1366130lXs5 = c1366130lXs4;
                    if (iIntValue >= c1366130lXs5.LIZJ && (iIntValue < (i = c1366130lXs5.LIZLLL) || i == LIZJ())) {
                        int i22 = this.LIZJ.get(i20).LIZ;
                        int i23 = this.LJIIIZ;
                        if (i22 != i23 && i23 != i22) {
                            this.LJIIIZ = i22;
                            LJFF(i22);
                        }
                    } else if (this.LJIIIZ != -1) {
                        this.LJIIIZ = -1;
                        LJFF(-1);
                    }
                    if (zBooleanValue && this.LJI) {
                        progress = this.LIZ.getProgress();
                    }
                }
                return iIntValue;
            }
        } else {
            progress = this.LIZ.getProgress();
        }
        return progress + iLJFF;
    }

    public final void LJ(Integer num, List list) {
        long j;
        int iLJFF;
        this.LIZJ.clear();
        int i = 0;
        this.LJ = false;
        if (list != null && !list.isEmpty() && num != null && num.intValue() > 0) {
            num.intValue();
            this.LJIIIIZZ = num.intValue();
            this.LJ = true;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    j = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    EpisodeHighlight episodeHighlight = (EpisodeHighlight) next;
                    if (episodeHighlight != null) {
                        long j2 = episodeHighlight.startTimeMillis;
                        if (j2 >= 0 && j2 < num.intValue()) {
                            arrayList.add(next);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                int iLJFF2 = FeedDescExternalKt.LJFF((((EpisodeHighlight) arrayList.get(0)).startTimeMillis / num.intValue()) * LIZJ());
                int iLJFF3 = FeedDescExternalKt.LJFF((((EpisodeHighlight) arrayList.get(0)).endTimeMillis / num.intValue()) * LIZJ());
                Iterator it2 = arrayList.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    EpisodeHighlight episodeHighlight2 = (EpisodeHighlight) next2;
                    if (i2 == 0 && episodeHighlight2.startTimeMillis != j) {
                        Pair<Integer, Integer> pairLIZLLL = LIZLLL(i, iLJFF2);
                        ArrayList<C1366130lXs> arrayList2 = this.LIZJ;
                        int iIntValue = pairLIZLLL.getFirst().intValue();
                        int iIntValue2 = pairLIZLLL.getSecond().intValue();
                        i2 = 0;
                        arrayList2.add(new C1366130lXs(-1, iLJFF2, 0, iLJFF2, iLJFF2, iIntValue, iIntValue2));
                    }
                    if (i2 == arrayList.size() - 1) {
                        iLJFF = LIZJ();
                    } else {
                        iLJFF = FeedDescExternalKt.LJFF((((EpisodeHighlight) arrayList.get(i3)).startTimeMillis / num.intValue()) * LIZJ());
                    }
                    Pair<Integer, Integer> pairLIZLLL2 = LIZLLL(iLJFF2, iLJFF);
                    this.LIZJ.add(new C1366130lXs(i2, iLJFF - iLJFF2, iLJFF2, iLJFF3, iLJFF, pairLIZLLL2.getFirst().intValue(), pairLIZLLL2.getSecond().intValue()));
                    if (i2 == arrayList.size() - 1) {
                        iLJFF3 = LIZJ();
                    } else {
                        iLJFF3 = FeedDescExternalKt.LJFF((((EpisodeHighlight) arrayList.get(i3)).endTimeMillis / num.intValue()) * LIZJ());
                    }
                    iLJFF2 = iLJFF;
                    i2 = i3;
                    i = 0;
                    j = 0;
                }
            }
        }
    }
}
