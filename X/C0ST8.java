package X;

import Y.AUListenerS18S0500000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.editor.track.widget.ItemFrameView;
import com.ss.ugc.android.editor.track.widget.ItemTrackLayout;
import com.ss.ugc.android.editor.track.widget.MultiCustomTrackLayout;
import com.ss.ugc.android.editor.track.widget.RoundImageView;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0ST8, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0ST8 implements C0SUJ {
    public final ItemTrackLayout LIZ;
    public float LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final /* synthetic */ MultiCustomTrackLayout LJFF;

    @Override // X.C0SUJ
    public final void LIZ() {
        MultiCustomTrackLayout multiCustomTrackLayout;
        C0STD c0std;
        MultiCustomTrackLayout multiCustomTrackLayout2 = this.LJFF;
        if (!multiCustomTrackLayout2.l) {
            return;
        }
        multiCustomTrackLayout2.r.cancel();
        this.LJFF.r.removeAllUpdateListeners();
        this.LJFF.r.removeAllListeners();
        if (!this.LJFF.LIZJ(this.LIZJ)) {
            this.LIZJ = this.LIZ.getIndex();
        }
        if (((ItemTrackLayout) ((ArrayList) this.LJFF.a).get(this.LIZJ)).D) {
            this.LIZJ--;
        }
        Iterator it = ((ArrayList) this.LJFF.a).iterator();
        while (it.hasNext()) {
            ItemFrameView itemFrameView = (ItemFrameView) ((ItemTrackLayout) it.next()).LIZ(R.id.l84);
            itemFrameView.l = false;
            itemFrameView.invalidate();
        }
        this.LJFF.getClass();
        if (this.LJFF.LIZJ(this.LIZ.getIndex()) && (c0std = (multiCustomTrackLayout = this.LJFF).d) != null) {
            c0std.o1((NLETrackSlot) ((ArrayList) multiCustomTrackLayout.c).get(this.LIZ.getIndex()), this.LIZ.getIndex(), this.LIZJ);
        }
        this.LJFF.b.getLayoutParams().width = -2;
        MultiCustomTrackLayout multiCustomTrackLayout3 = this.LJFF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(multiCustomTrackLayout3, multiCustomTrackLayout3.w);
        MultiCustomTrackLayout multiCustomTrackLayout4 = this.LJFF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(multiCustomTrackLayout4, multiCustomTrackLayout4.x);
        MultiCustomTrackLayout multiCustomTrackLayout5 = this.LJFF;
        multiCustomTrackLayout5.w = null;
        multiCustomTrackLayout5.x = null;
    }

    public C0ST8(MultiCustomTrackLayout multiCustomTrackLayout, ItemTrackLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJFF = multiCustomTrackLayout;
        this.LIZ = view;
        this.LIZLLL = -1;
    }

    @Override // X.C0SUJ
    public final void LIZIZ(float f, float f2) throws Resources.NotFoundException {
        Object next;
        float width = f;
        if (this.LJFF.getSelectIndex() != this.LIZ.getIndex()) {
            this.LJFF.LJ(this.LIZ.getIndex(), TrackStyle.LINE);
        }
        MultiCustomTrackLayout multiCustomTrackLayout = this.LJFF;
        if (!multiCustomTrackLayout.l) {
            return;
        }
        C0STD c0std = multiCustomTrackLayout.d;
        if (c0std != null) {
            c0std.LIZ();
        }
        MultiCustomTrackLayout multiCustomTrackLayout2 = this.LJFF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(multiCustomTrackLayout2.b, multiCustomTrackLayout2.g);
        this.LIZJ = this.LIZ.getIndex();
        this.LIZ.LJIIJ();
        C726090STk.LIZJ(this.LIZ);
        int[] iArr = new int[((ArrayList) this.LJFF.a).size()];
        final int[] iArr2 = new int[((ArrayList) this.LJFF.a).size()];
        final int[] iArr3 = new int[((ArrayList) this.LJFF.a).size()];
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = this.LJFF.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ad7);
        int dimensionPixelSize = this.LJFF.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e9d);
        MultiCustomTrackLayout multiCustomTrackLayout3 = this.LJFF;
        Iterator it = ((ArrayList) multiCustomTrackLayout3.a).iterator();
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
            if (i < this.LIZ.getIndex()) {
                width += (itemTrackLayout.getWidth() - ((multiCustomTrackLayout3.u + multiCustomTrackLayout3.v) * 2)) - itemTrackLayout.getTransitionWidth();
            } else if (i == this.LIZ.getIndex()) {
                int left = (((View) ((ArrayList) multiCustomTrackLayout3.a).get(i)).getLeft() - multiCustomTrackLayout3.getPaddingLeft()) + multiCustomTrackLayout3.u + multiCustomTrackLayout3.v;
                iArr3[i] = left;
                iArr2[i] = (((int) width) - left) - (C726000STb.LIZIZ / 2);
                f3 = width;
            } else if (i > this.LIZ.getIndex()) {
                int i3 = C726000STb.LIZIZ;
                width += i3 + dimensionPixelSize;
                int left2 = (((View) ((ArrayList) multiCustomTrackLayout3.a).get(i)).getLeft() - multiCustomTrackLayout3.getPaddingLeft()) + multiCustomTrackLayout3.u + multiCustomTrackLayout3.v;
                iArr3[i] = left2;
                iArr2[i] = (((int) width) - left2) - (i3 / 2);
            }
            iArr[i] = (itemTrackLayout.getWidth() - ((multiCustomTrackLayout3.u + multiCustomTrackLayout3.v) * 2)) - C726000STb.LIZIZ;
            i = i2;
        }
        for (int index = this.LIZ.getIndex() - 1; -1 < index; index--) {
            int i4 = C726000STb.LIZIZ;
            f3 -= i4 + dimensionPixelSize;
            int left3 = ((View) ((ArrayList) this.LJFF.a).get(index)).getLeft() - this.LJFF.getPaddingLeft();
            MultiCustomTrackLayout multiCustomTrackLayout4 = this.LJFF;
            int i5 = left3 + multiCustomTrackLayout4.u + multiCustomTrackLayout4.v;
            iArr3[index] = i5;
            iArr2[index] = (((int) f3) - i5) - (i4 / 2);
        }
        this.LJFF.r.cancel();
        this.LJFF.r.removeAllUpdateListeners();
        this.LJFF.r.removeAllListeners();
        MultiCustomTrackLayout multiCustomTrackLayout5 = this.LJFF;
        multiCustomTrackLayout5.r.addUpdateListener(new AUListenerS18S0500000_17(multiCustomTrackLayout5, iArr, intRef, iArr3, iArr2, 0));
        this.LJFF.b.getLayoutParams().width = this.LJFF.b.getWidth();
        this.LJFF.r.start();
        ValueAnimator valueAnimator = this.LJFF.r;
        final MultiCustomTrackLayout multiCustomTrackLayout6 = this.LJFF;
        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.0STA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                boolean z;
                long duration;
                NLEResourceNode resource;
                Intrinsics.checkNotNullParameter(animation, "animation");
                int i6 = C726000STb.LIZIZ;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i6, C726000STb.LIZJ);
                MultiCustomTrackLayout multiCustomTrackLayout7 = multiCustomTrackLayout6;
                int[] iArr4 = iArr3;
                C0ST8 c0st8 = this;
                int[] iArr5 = iArr2;
                layoutParams.topMargin = multiCustomTrackLayout7.v;
                layoutParams.setMarginStart(iArr4[c0st8.LIZ.getIndex()] + iArr5[c0st8.LIZ.getIndex()] + multiCustomTrackLayout7.v);
                NLETrackSlot selectedSegment = multiCustomTrackLayout6.getSelectedSegment();
                if (selectedSegment != null) {
                    MultiCustomTrackLayout multiCustomTrackLayout8 = multiCustomTrackLayout6;
                    RoundImageView roundImageView = multiCustomTrackLayout8.w;
                    if (roundImageView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(multiCustomTrackLayout8, roundImageView);
                        multiCustomTrackLayout8.w = null;
                    }
                    int iLIZ = 0;
                    if (selectedSegment.LJJLIIIJILLIZJL().getType() == NLEResType.IMAGE) {
                        z = true;
                    } else {
                        z = false;
                    }
                    NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) selectedSegment.LJJLIIIJILLIZJL());
                    String strLIZJ = C548350LVu.LIZJ(selectedSegment);
                    if (!StringsKt__StringsKt.isBlank(strLIZJ)) {
                        if (!z) {
                            iLIZ = C548350LVu.LIZ(((int) nLESegmentVideoDynamicCast.getTimeClipStart()) / 1000);
                            long duration2 = selectedSegment.LJJLIIIJILLIZJL().getResource().getDuration() / 1000;
                            if (iLIZ > duration2) {
                                iLIZ = (int) duration2;
                            }
                        }
                        Bitmap bitmapLIZ = multiCustomTrackLayout8.B.LIZ(iLIZ, strLIZJ);
                        layoutParams.width = i6;
                        RoundImageView roundImageView2 = new RoundImageView(multiCustomTrackLayout8.getContext());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundImageView2, layoutParams);
                        roundImageView2.setMRound(roundImageView2.getResources().getDimension(R.dimen.__res_0x7f07050b));
                        roundImageView2.setMBitmap(bitmapLIZ);
                        roundImageView2.setAlpha(0.4f);
                        NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) selectedSegment.LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast2 != null && (resource = nLESegmentVideoDynamicCast2.getResource()) != null) {
                            duration = resource.getDuration();
                        } else {
                            duration = 0;
                        }
                        roundImageView2.setTimeText(C0SVR.LIZ(duration / 1000));
                        multiCustomTrackLayout8.w = roundImageView2;
                        multiCustomTrackLayout8.addView(roundImageView2);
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01be  */
    @Override // X.C0SUJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(float r15, float r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ST8.LIZJ(float, float, boolean, boolean):void");
    }
}
