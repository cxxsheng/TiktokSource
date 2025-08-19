package X;

import Y.AUListenerS18S0500000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.editor.track.widget.ItemFrameView;
import com.ss.ugc.android.editor.track.widget.ItemTrackLayout;
import com.ss.ugc.android.editor.track.widget.MultiTrackLayout;
import com.ss.ugc.android.editor.track.widget.RoundImageView;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0ST6, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0ST6 implements C0SUJ {
    public final ItemTrackLayout LIZ;
    public float LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final /* synthetic */ MultiTrackLayout LJFF;

    @Override // X.C0SUJ
    public final void LIZ() {
        ViewGroup viewGroup;
        MultiTrackLayout multiTrackLayout;
        C0STD c0std;
        MultiTrackLayout multiTrackLayout2 = this.LJFF;
        if (!multiTrackLayout2.n) {
            return;
        }
        multiTrackLayout2.s.cancel();
        this.LJFF.s.removeAllUpdateListeners();
        this.LJFF.s.removeAllListeners();
        if (!this.LJFF.LIZIZ(this.LIZJ)) {
            this.LIZJ = this.LIZ.getIndex();
        }
        if (((ItemTrackLayout) ((ArrayList) this.LJFF.a).get(this.LIZJ)).D) {
            this.LIZJ--;
        }
        Iterator it = ((ArrayList) this.LJFF.a).iterator();
        while (it.hasNext()) {
            ItemTrackLayout itemTrackLayout = (ItemTrackLayout) it.next();
            itemTrackLayout.setEnableDragMode(true);
            ItemFrameView itemFrameView = (ItemFrameView) itemTrackLayout.LIZ(R.id.l84);
            itemFrameView.l = false;
            itemFrameView.invalidate();
            itemTrackLayout.setInDrag(false);
        }
        this.LJFF.getClass();
        if (this.LJFF.LIZIZ(this.LIZ.getIndex()) && (c0std = (multiTrackLayout = this.LJFF).e) != null) {
            c0std.o1((NLETrackSlot) ((ArrayList) multiTrackLayout.c).get(this.LIZ.getIndex()), this.LIZ.getIndex(), this.LIZJ);
        }
        this.LJFF.b.getLayoutParams().width = -2;
        MultiTrackLayout multiTrackLayout3 = this.LJFF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(multiTrackLayout3, multiTrackLayout3.x);
        ViewParent parent = this.LJFF.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LJFF.y);
        }
        MultiTrackLayout multiTrackLayout4 = this.LJFF;
        multiTrackLayout4.x = null;
        multiTrackLayout4.y = null;
    }

    public C0ST6(MultiTrackLayout multiTrackLayout, ItemTrackLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJFF = multiTrackLayout;
        this.LIZ = view;
        this.LIZLLL = -1;
    }

    @Override // X.C0SUJ
    public final void LIZIZ(float f, float f2) throws Resources.NotFoundException {
        Object next;
        float width = f;
        if (this.LJFF.getSelectIndex() != this.LIZ.getIndex() || this.LJFF.f14172m != TrackStyle.LINE) {
            this.LJFF.LJFF(this.LIZ.getIndex(), TrackStyle.LINE);
        }
        MultiTrackLayout multiTrackLayout = this.LJFF;
        if (!multiTrackLayout.n) {
            return;
        }
        C0STD c0std = multiTrackLayout.e;
        if (c0std != null) {
            c0std.LIZ();
        }
        MultiTrackLayout multiTrackLayout2 = this.LJFF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(multiTrackLayout2.b, multiTrackLayout2.h);
        this.LIZJ = this.LIZ.getIndex();
        this.LIZ.LJIIJ();
        C726090STk.LIZJ(this.LIZ);
        int[] iArr = new int[((ArrayList) this.LJFF.a).size()];
        final int[] iArr2 = new int[((ArrayList) this.LJFF.a).size()];
        final int[] iArr3 = new int[((ArrayList) this.LJFF.a).size()];
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = this.LJFF.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ad7);
        int dimensionPixelSize = this.LJFF.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e9d);
        MultiTrackLayout multiTrackLayout3 = this.LJFF;
        Iterator it = ((ArrayList) multiTrackLayout3.a).iterator();
        boolean z = false;
        int i = 0;
        float f3 = 0.0f;
        while (it.hasNext()) {
            Object next2 = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ItemTrackLayout itemTrackLayout = (ItemTrackLayout) next2;
            itemTrackLayout.LJ();
            if (i != this.LIZ.getIndex()) {
                itemTrackLayout.setEnableDragMode(z);
                itemTrackLayout.setInDrag(true);
            }
            if (i < this.LIZ.getIndex()) {
                width += (itemTrackLayout.getWidth() - ((multiTrackLayout3.v + multiTrackLayout3.w) * 2)) - itemTrackLayout.getTransitionWidth();
            } else if (i == this.LIZ.getIndex()) {
                int left = (((View) ((ArrayList) multiTrackLayout3.a).get(i)).getLeft() - multiTrackLayout3.getPaddingLeft()) + multiTrackLayout3.v + multiTrackLayout3.w;
                iArr3[i] = left;
                iArr2[i] = (((int) width) - left) - (C726000STb.LIZIZ / 2);
                f3 = width;
            } else if (i > this.LIZ.getIndex()) {
                int i3 = C726000STb.LIZIZ;
                width += i3 + dimensionPixelSize;
                int left2 = (((View) ((ArrayList) multiTrackLayout3.a).get(i)).getLeft() - multiTrackLayout3.getPaddingLeft()) + multiTrackLayout3.v + multiTrackLayout3.w;
                iArr3[i] = left2;
                iArr2[i] = (((int) width) - left2) - (i3 / 2);
            }
            iArr[i] = (itemTrackLayout.getWidth() - ((multiTrackLayout3.v + multiTrackLayout3.w) * 2)) - C726000STb.LIZIZ;
            i = i2;
            z = false;
        }
        for (int index = this.LIZ.getIndex() - 1; -1 < index; index--) {
            int i4 = C726000STb.LIZIZ;
            f3 -= i4 + dimensionPixelSize;
            int left3 = ((View) ((ArrayList) this.LJFF.a).get(index)).getLeft() - this.LJFF.getPaddingLeft();
            MultiTrackLayout multiTrackLayout4 = this.LJFF;
            int i5 = left3 + multiTrackLayout4.v + multiTrackLayout4.w;
            iArr3[index] = i5;
            iArr2[index] = (((int) f3) - i5) - (i4 / 2);
        }
        this.LJFF.s.cancel();
        this.LJFF.s.removeAllUpdateListeners();
        this.LJFF.s.removeAllListeners();
        MultiTrackLayout multiTrackLayout5 = this.LJFF;
        multiTrackLayout5.s.addUpdateListener(new AUListenerS18S0500000_17(multiTrackLayout5, iArr, intRef, iArr3, iArr2, 1));
        this.LJFF.b.getLayoutParams().width = this.LJFF.b.getWidth();
        this.LJFF.s.start();
        ValueAnimator valueAnimator = this.LJFF.s;
        final MultiTrackLayout multiTrackLayout6 = this.LJFF;
        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.0ST9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                boolean z2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Iterator it2 = ((ArrayList) multiTrackLayout6.a).iterator();
                while (it2.hasNext()) {
                    ((ItemTrackLayout) it2.next()).LIZIZ();
                }
                int i6 = C726000STb.LIZIZ;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i6, C726000STb.LIZJ);
                MultiTrackLayout multiTrackLayout7 = multiTrackLayout6;
                int[] iArr4 = iArr3;
                C0ST6 c0st6 = this;
                int[] iArr5 = iArr2;
                layoutParams.topMargin = multiTrackLayout7.w;
                layoutParams.setMarginStart(iArr4[c0st6.LIZ.getIndex()] + iArr5[c0st6.LIZ.getIndex()] + multiTrackLayout7.w);
                NLETrackSlot selectedSegment = multiTrackLayout6.getSelectedSegment();
                if (selectedSegment != null) {
                    MultiTrackLayout multiTrackLayout8 = multiTrackLayout6;
                    RoundImageView roundImageView = multiTrackLayout8.x;
                    if (roundImageView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(multiTrackLayout8, roundImageView);
                        multiTrackLayout8.x = null;
                    }
                    int iLIZ = 0;
                    if (selectedSegment.LJJLIIIJILLIZJL().getType() == NLEResType.IMAGE) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) selectedSegment.LJJLIIIJILLIZJL());
                    String strLIZJ = C548350LVu.LIZJ(selectedSegment);
                    if (!StringsKt__StringsKt.isBlank(strLIZJ)) {
                        if (!z2) {
                            iLIZ = C548350LVu.LIZ(((int) nLESegmentVideoDynamicCast.getTimeClipStart()) / 1000);
                            long duration = selectedSegment.LJJLIIIJILLIZJL().getResource().getDuration() / 1000;
                            if (iLIZ > duration) {
                                iLIZ = (int) duration;
                            }
                        }
                        Bitmap bitmapLIZ = multiTrackLayout8.F.LIZ(iLIZ, strLIZJ);
                        layoutParams.width = i6;
                        RoundImageView roundImageView2 = new RoundImageView(multiTrackLayout8.getContext());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundImageView2, layoutParams);
                        roundImageView2.setMRound(roundImageView2.getResources().getDimension(R.dimen.__res_0x7f07050b));
                        roundImageView2.setMBitmap(bitmapLIZ);
                        roundImageView2.setAlpha(0.4f);
                        roundImageView2.setTimeText(C0SVR.LIZ(selectedSegment.getDuration() / 1000));
                        multiTrackLayout8.x = roundImageView2;
                        multiTrackLayout8.addView(roundImageView2);
                    }
                }
                this.LIZ.bringToFront();
            }
        });
        Iterator it2 = ((ArrayList) this.LJFF.a).iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((ItemTrackLayout) next).D) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        View view = (View) next;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0198  */
    @Override // X.C0SUJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(float r15, float r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ST6.LIZJ(float, float, boolean, boolean):void");
    }
}
