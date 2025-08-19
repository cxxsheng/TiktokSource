package X;

import Y.AComparatorS67S0000000_13;
import Y.AUListenerS202S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0STX, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0STX {
    public final TrackGroup LIZ;
    public final C0STW LIZIZ;
    public final Function0<C0SSB> LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final View LJI;
    public final View LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public HorizontallyState LJIIL;
    public final int[] LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;
    public NLETrackSlot LJIJ;
    public long LJIJI;
    public final ValueAnimator LJIJJ;
    public int LJIJJLI;
    public final int LJIL;
    public HorizontallyState LJJ;

    public final C0SSB LIZLLL() {
        return this.LIZJ.invoke();
    }

    public final void LJFF() {
        float left;
        float videosLength$davinci_editor_trackpanel_release;
        int right;
        int i = TrackGroup.P;
        int i2 = TrackGroup.R;
        float f = i2;
        if (this.LIZLLL.getLeft() + this.LJIIJJI < f) {
            left = i2 - this.LIZLLL.getLeft();
        } else if (!this.LIZ.getCanMoveOutOfMainVideo$davinci_editor_trackpanel_release()) {
            videosLength$davinci_editor_trackpanel_release = f + this.LIZ.getMainVideoLength$davinci_editor_trackpanel_release();
            if (this.LIZLLL.getRight() + this.LJIIJJI > videosLength$davinci_editor_trackpanel_release) {
                right = this.LIZLLL.getRight();
                left = videosLength$davinci_editor_trackpanel_release - right;
            } else {
                left = this.LJIIIZ;
            }
        } else if (!this.LIZ.getCanMoveOutOfVideos$davinci_editor_trackpanel_release()) {
            videosLength$davinci_editor_trackpanel_release = f + this.LIZ.getVideosLength$davinci_editor_trackpanel_release();
            if (this.LIZLLL.getRight() + this.LJIIJJI > videosLength$davinci_editor_trackpanel_release) {
                right = this.LIZLLL.getRight();
                left = videosLength$davinci_editor_trackpanel_release - right;
            } else {
                left = this.LJIIIZ;
            }
        } else {
            left = this.LJIIIZ;
        }
        this.LJIIIIZZ = left;
        this.LIZLLL.setTranslationX(left);
        this.LJII.setTranslationX(this.LJIIIIZZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r7 = this;
            r4 = 0
            r7.LJIIZILJ = r4
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r7.LIZ
            long r2 = r0.getMainVideoDuration()
            float r1 = (float) r2
            float r0 = X.C726000STb.LIZIZ()
            float r1 = r1 * r0
            double r0 = (double) r1
            double r1 = java.lang.Math.rint(r0)
            float r0 = (float) r1
            int r3 = (int) r0
            float r1 = r7.LJIIJ
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r2 = 1073741824(0x40000000, float:2.0)
            r6 = 1056964608(0x3f000000, float:0.5)
            if (r0 < 0) goto L6c
            int r0 = r7.LJIILLIIL
            int r5 = r0 + 1
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r7.LIZ
            int r0 = r0.getItemHeight$davinci_editor_trackpanel_release()
            int r5 = r5 * r0
            int r1 = r7.LJIILLIIL
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r7.LIZ
            int r0 = r0.getItemMargin$davinci_editor_trackpanel_release()
            int r1 = r1 * r0
            int r5 = r5 + r1
            float r1 = (float) r5
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r7.LIZ
            int r0 = r0.getItemMargin$davinci_editor_trackpanel_release()
            float r0 = (float) r0
            float r0 = r0 * r6
            float r1 = r1 + r0
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r7.LIZ
            int r0 = r0.getPaddingTop()
        L46:
            float r0 = (float) r0
            float r1 = r1 + r0
        L48:
            android.view.View r5 = r7.LJFF
            r5.setVisibility(r4)
            X.0STc r0 = com.ss.ugc.android.editor.base.theme.ThemeStore.LJIIJ()
            java.lang.Integer r0 = r0.LJIIIIZZ
            if (r0 == 0) goto L5d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            float r2 = (float) r0
        L5d:
            int r0 = com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup.P
            int r4 = com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup.R
            int r1 = (int) r1
            int r3 = r3 + r4
            int r0 = X.C0SW1.LIZ(r2)
            int r0 = r0 + r1
            r5.layout(r4, r1, r3, r0)
            return
        L6c:
            int r5 = r7.LJIILLIIL
            if (r5 != 0) goto L79
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r7.LIZ
            int r0 = r0.getPaddingTop()
            float r1 = (float) r0
            float r1 = r1 / r2
            goto L48
        L79:
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r7.LIZ
            int r0 = r0.getItemHeight$davinci_editor_trackpanel_release()
            int r5 = r5 * r0
            int r0 = r7.LJIILLIIL
            int r1 = r0 + (-1)
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r7.LIZ
            int r0 = r0.getItemMargin$davinci_editor_trackpanel_release()
            int r1 = r1 * r0
            int r5 = r5 + r1
            float r1 = (float) r5
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r7.LIZ
            int r0 = r0.getItemMargin$davinci_editor_trackpanel_release()
            float r0 = (float) r0
            float r0 = r0 * r6
            float r1 = r1 + r0
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r7.LIZ
            int r0 = r0.getPaddingTop()
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0STX.LIZJ():void");
    }

    public final void LJ(HorizontallyState horizontallyState) {
        C0SSB c0ssbLIZLLL;
        if (this.LJJ == horizontallyState) {
            return;
        }
        this.LJJ = horizontallyState;
        if (horizontallyState == HorizontallyState.NULL) {
            this.LJIJJ.cancel();
            NLETrackSlot nLETrackSlot = this.LJIJ;
            if (nLETrackSlot != null && (c0ssbLIZLLL = LIZLLL()) != null) {
                c0ssbLIZLLL.LJI(nLETrackSlot);
                return;
            }
            return;
        }
        this.LJIJJ.start();
        C0SSB c0ssbLIZLLL2 = LIZLLL();
        if (c0ssbLIZLLL2 == null) {
            return;
        }
        c0ssbLIZLLL2.LJ();
    }

    public final int LIZ(int i, int i2) {
        int itemHeight$davinci_editor_trackpanel_release = ((this.LIZ.getItemHeight$davinci_editor_trackpanel_release() + this.LIZ.getItemMargin$davinci_editor_trackpanel_release()) * i) - i2;
        if (itemHeight$davinci_editor_trackpanel_release >= 0) {
            int paddingTop = ((this.LIZ.getPaddingTop() + ((i + 1) * (this.LIZ.getItemHeight$davinci_editor_trackpanel_release() + this.LIZ.getItemMargin$davinci_editor_trackpanel_release()))) - i2) - this.LIZ.getMeasuredHeight();
            if (paddingTop <= 0) {
                return 0;
            }
            return paddingTop;
        }
        return itemHeight$davinci_editor_trackpanel_release;
    }

    public final void LIZIZ(float f, Map<NLETrackSlot, C0SSS> map) {
        long j;
        boolean z;
        float fMin;
        float fMin2;
        long mainVideoDuration;
        long jLIZIZ;
        int left = this.LIZLLL.getLeft() + ((int) Math.ceil(this.LJIIIIZZ));
        int right = this.LIZLLL.getRight() + ((int) this.LJIIIIZZ);
        Rect rect = new Rect(left, this.LIZLLL.getTop() + ((int) this.LJIIJ), right, this.LIZLLL.getBottom() + ((int) this.LJIIJ));
        Set setEntrySet = ((LinkedHashMap) map).entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (((C0SSS) ((Map.Entry) obj).getValue()).LIZ == this.LJIILLIIL) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Map.Entry) it.next()).getKey());
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS67S0000000_13(26));
        ArrayList arrayList3 = new ArrayList();
        long mainVideoDuration2 = 0;
        long j2 = 0;
        int i = 0;
        while (true) {
            j = 1000;
            if (mainVideoDuration2 >= this.LIZ.getMainVideoDuration() * j) {
                break;
            }
            if (i >= 0 && i < listSortedWith.size()) {
                NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) listSortedWith.get(i);
                if (Intrinsics.areEqual(nLETimeSpaceNode, this.LJIJ)) {
                    i++;
                } else {
                    if (nLETimeSpaceNode.LJIIJJI() > j2) {
                        mainVideoDuration = nLETimeSpaceNode.LIZIZ();
                        jLIZIZ = nLETimeSpaceNode.LIZIZ();
                        mainVideoDuration2 = nLETimeSpaceNode.LJIIJJI();
                        i++;
                    } else {
                        if (((int) nLETimeSpaceNode.LIZIZ()) == -2) {
                            mainVideoDuration = this.LIZ.getMainVideoDuration() * j;
                        } else {
                            mainVideoDuration = nLETimeSpaceNode.LIZIZ();
                        }
                        if (((int) nLETimeSpaceNode.LIZIZ()) == -2) {
                            jLIZIZ = this.LIZ.getMainVideoDuration() * j;
                        } else {
                            jLIZIZ = nLETimeSpaceNode.LIZIZ();
                        }
                        i++;
                    }
                    if (mainVideoDuration2 != j2) {
                        int i2 = TrackGroup.P;
                        int iCeil = TrackGroup.R + ((int) Math.ceil((j2 / j) * C726000STb.LIZIZ()));
                        int iFloor = TrackGroup.R + ((int) Math.floor((mainVideoDuration2 / j) * C726000STb.LIZIZ()));
                        int itemHeight$davinci_editor_trackpanel_release = (this.LJIILLIIL * (this.LIZ.getItemHeight$davinci_editor_trackpanel_release() + this.LIZ.getItemMargin$davinci_editor_trackpanel_release())) + this.LIZ.getPaddingTop();
                        arrayList3.add(new Rect(iCeil, itemHeight$davinci_editor_trackpanel_release, iFloor, this.LIZ.getItemHeight$davinci_editor_trackpanel_release() + itemHeight$davinci_editor_trackpanel_release));
                    }
                    j2 = jLIZIZ;
                    mainVideoDuration2 = mainVideoDuration;
                }
            } else {
                mainVideoDuration2 = this.LIZ.getMainVideoDuration() * j;
                mainVideoDuration = this.LIZ.getMainVideoDuration() * j;
                jLIZIZ = j2;
                if (mainVideoDuration2 != j2 && mainVideoDuration2 - j2 >= 100000) {
                    int i22 = TrackGroup.P;
                    int iCeil2 = TrackGroup.R + ((int) Math.ceil((j2 / j) * C726000STb.LIZIZ()));
                    int iFloor2 = TrackGroup.R + ((int) Math.floor((mainVideoDuration2 / j) * C726000STb.LIZIZ()));
                    int itemHeight$davinci_editor_trackpanel_release2 = (this.LJIILLIIL * (this.LIZ.getItemHeight$davinci_editor_trackpanel_release() + this.LIZ.getItemMargin$davinci_editor_trackpanel_release())) + this.LIZ.getPaddingTop();
                    arrayList3.add(new Rect(iCeil2, itemHeight$davinci_editor_trackpanel_release2, iFloor2, this.LIZ.getItemHeight$davinci_editor_trackpanel_release() + itemHeight$davinci_editor_trackpanel_release2));
                }
                j2 = jLIZIZ;
                mainVideoDuration2 = mainVideoDuration;
            }
        }
        if (arrayList3.isEmpty()) {
            this.LJIIZILJ = true;
            return;
        }
        this.LJIIZILJ = false;
        Rect rect2 = new Rect();
        if (!arrayList3.isEmpty()) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (Rect.intersects(rect, (Rect) it2.next())) {
                    z = false;
                    break;
                }
            }
            z = true;
        } else {
            z = true;
        }
        if (z) {
            Iterator it3 = arrayList3.iterator();
            float f2 = 0.0f;
            int i3 = 0;
            while (it3.hasNext()) {
                Object next = it3.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Rect rect3 = (Rect) next;
                float f3 = rect3.left;
                float f4 = rect3.right;
                float f5 = f + rect.left;
                if (f3 <= f5 && f5 <= f4) {
                    fMin2 = 0.0f;
                } else {
                    fMin2 = Math.min(Math.abs(f5 - f3), Math.abs((f + rect.left) - rect3.right));
                }
                if (fMin2 <= f2 || i3 == 0) {
                    rect2.set(rect3);
                    f2 = fMin2;
                }
                i3 = i4;
            }
        } else {
            ArrayList arrayList4 = new ArrayList();
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object next2 = it4.next();
                if (Rect.intersects(rect, (Rect) next2)) {
                    arrayList4.add(next2);
                }
            }
            Iterator it5 = arrayList4.iterator();
            float f6 = 0.0f;
            int i5 = 0;
            while (it5.hasNext()) {
                Object next3 = it5.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Rect rect4 = (Rect) next3;
                float f7 = rect4.left;
                float f8 = rect4.right;
                float f9 = f + rect.left;
                if (f7 <= f9 && f9 <= f8) {
                    fMin = 0.0f;
                } else {
                    fMin = Math.min(Math.abs(f9 - f7), Math.abs((f + rect.left) - rect4.right));
                }
                if (fMin <= f6 || i5 == 0) {
                    rect2.set(rect4);
                    f6 = fMin;
                }
                i5 = i6;
            }
        }
        View view = this.LJ;
        view.setVisibility(0);
        view.setZ(0.0f);
        if (this.LJIJ == null) {
            return;
        }
        int iRint = (int) Math.rint((r6.getDuration() / j) * C726000STb.LIZIZ());
        if ((rect2.right - rect2.left) / C726000STb.LIZIZ() > r6.getDuration() / j) {
            int i7 = rect2.right;
            if (i7 - left < iRint) {
                this.LJ.layout(i7 - iRint, rect2.top, i7, rect2.bottom);
                return;
            }
            int i8 = rect2.left;
            if (right - i8 < iRint) {
                this.LJ.layout(i8, rect2.top, iRint + i8, rect2.bottom);
                return;
            } else {
                this.LJ.layout(left, rect2.top, iRint + left, rect2.bottom);
                return;
            }
        }
        this.LJ.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0STX(TrackGroup trackGroup, C0STW itemHolder, Function0<? extends C0SSB> callbackFetcher) {
        Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
        Intrinsics.checkNotNullParameter(itemHolder, "itemHolder");
        Intrinsics.checkNotNullParameter(callbackFetcher, "callbackFetcher");
        this.LIZ = trackGroup;
        this.LIZIZ = itemHolder;
        this.LIZJ = callbackFetcher;
        this.LIZLLL = itemHolder.getView();
        this.LJ = trackGroup.getPlaceHolderView$davinci_editor_trackpanel_release();
        this.LJFF = trackGroup.getPlugInLine$davinci_editor_trackpanel_release();
        this.LJI = trackGroup.getTrackGroupDragMask$davinci_editor_trackpanel_release();
        this.LJII = trackGroup.getSegmentDragDecorateView$davinci_editor_trackpanel_release();
        this.LJIIL = HorizontallyState.NULL;
        int[] iArr = new int[2];
        int i = 0;
        do {
            iArr[i] = 0;
            i++;
        } while (i < 2);
        this.LJIILIIL = iArr;
        this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#03B1BE");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
        this.LJIJJ = valueAnimatorOfFloat;
        this.LJIL = C0SUF.LIZ / 10;
        this.LJJ = HorizontallyState.NULL;
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS202S0100000_17(this, 20));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0SUC
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIJJLI = 0;
            }
        });
    }
}
