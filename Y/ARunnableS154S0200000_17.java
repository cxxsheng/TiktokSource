package Y;

import X.C0SBA;
import X.C0SBE;
import X.C0SBJ;
import X.C0SE9;
import X.C0SVY;
import X.C0SWB;
import X.C0SWE;
import X.C0SWH;
import X.C0SWU;
import X.C0SXG;
import X.C0SXH;
import X.C0T0X;
import X.C706770RhA;
import X.C728420Saz;
import X.C728550SbC;
import X.C728670SbO;
import X.InterfaceC726820SWf;
import X.InterfaceC726900SWn;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ChooseCoverActivity;
import com.ss.android.ugc.aweme.shortvideo.widget.ChooseVideoCoverView;
import com.ss.android.vesdk.VESize;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ARunnableS154S0200000_17 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS154S0200000_17 aRunnableS154S0200000_17) {
        C0SWU c0swu = (C0SWU) aRunnableS154S0200000_17.l0;
        C0SVY c0svy = (C0SVY) aRunnableS154S0200000_17.l1;
        c0swu.LIZ.T.LIZIZ();
        c0swu.LIZ.c.i.LJII(c0svy);
    }

    public static final void run$3(ARunnableS154S0200000_17 aRunnableS154S0200000_17) {
        C0SBJ c0sbj = (C0SBJ) aRunnableS154S0200000_17.l0;
        Bitmap bitmap = (Bitmap) aRunnableS154S0200000_17.l1;
        ChooseVideoCoverView chooseVideoCoverView = c0sbj.c;
        if (chooseVideoCoverView != null) {
            chooseVideoCoverView.setVideoCoverFrameView(bitmap);
            bitmap.recycle();
        }
    }

    public static final void run$0(ARunnableS154S0200000_17 aRunnableS154S0200000_17) {
        int i;
        C0SWH c0swh = (C0SWH) aRunnableS154S0200000_17.l0;
        FrameLayout frameLayout = (FrameLayout) aRunnableS154S0200000_17.l1;
        VESize vESizeLJJ = c0swh.u.LJJ();
        int i2 = vESizeLJJ.width;
        if (i2 != 0 && (i = vESizeLJJ.height) != 0) {
            int[] iArrLIZ = C0SWE.LIZ(i2, i, frameLayout);
            c0swh.H = iArrLIZ[0];
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int i3 = layoutParams.topMargin;
            c0swh.f2200J = new Rect(0, i3, layoutParams.width, layoutParams.height + i3);
            c0swh.L = c0swh.x.LJIIL.invoke(c0swh.b, iArrLIZ);
            C0SXH c0sxh = C728670SbO.LIZJ.LIZLLL;
            if (c0sxh != null) {
                C0SXG c0sxgLIZ = c0sxh.LIZ(c0swh.H, c0swh.b);
                c0swh.K = c0sxgLIZ;
                frameLayout.addView(c0sxgLIZ.getContentView());
            }
        }
    }

    public static final void run$2(ARunnableS154S0200000_17 aRunnableS154S0200000_17) throws Resources.NotFoundException {
        int i;
        final C0SBE c0sbe = (C0SBE) aRunnableS154S0200000_17.l0;
        C0SBJ c0sbj = (C0SBJ) aRunnableS154S0200000_17.l1;
        c0sbe.getClass();
        FragmentActivity activity = c0sbj.getActivity();
        if (!c0sbj.isDetached() && activity != null && !activity.isFinishing()) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0sbe.a.getResources(), R.color.__res_0x7f061bc8);
            int measuredHeight = c0sbj.g.getMeasuredHeight();
            int measuredHeight2 = c0sbj.k.getMeasuredHeight();
            int measuredHeight3 = c0sbj.h.getMeasuredHeight();
            int iLJFF = C706770RhA.LJFF(activity);
            c0sbe.a.c.LJIJJ.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            int iLIZJ = C706770RhA.LIZJ(c0sbj.getActivity());
            int width = c0sbe.a.f.getWidth();
            VESize vESizeLJJ = c0sbe.a.c.LJIJJ.LJJ();
            float f = vESizeLJJ.width / vESizeLJJ.height;
            float f2 = width;
            float f3 = measuredHeight3;
            if (f > f2 / f3) {
                int i2 = (int) (f2 / f);
                int i3 = (int) (i2 * f);
                int i4 = (((((iLIZJ - iLJFF) - measuredHeight2) - measuredHeight) - i2) / 2) + measuredHeight;
                c0sbe.a.c.LJIJJ.LJLLJ(0, i4, i3, i2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c0sbe.a.g.getLayoutParams();
                layoutParams.topMargin = i4;
                layoutParams.width = i3;
                layoutParams.height = i2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0sbe.a.g, layoutParams);
            } else {
                int i5 = (int) (f3 * f);
                c0sbe.a.c.LJIJJ.LJLLJ((width - i5) / 2, measuredHeight, i5, measuredHeight3);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) c0sbe.a.g.getLayoutParams();
                layoutParams2.topMargin = measuredHeight;
                layoutParams2.width = i5;
                layoutParams2.height = measuredHeight3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0sbe.a.g, layoutParams2);
            }
            boolean z = true;
            c0sbe.a.c.LJIJJ.LJIIL(true);
            float f4 = vESizeLJJ.width / vESizeLJJ.height;
            int width2 = c0sbj.j.getWidth();
            int height = c0sbj.j.getHeight();
            float f5 = width2;
            float f6 = height;
            float f7 = f5 / f6;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) c0sbj.j.getLayoutParams();
            float f8 = 1.0f;
            if (f4 > f7) {
                layoutParams3.width = width2;
                layoutParams3.height = ((int) (f5 / f4)) + 2;
                i = (height * 9) / 16;
                z = false;
            } else {
                float f9 = ((int) (f4 * f6)) / f5;
                if (f9 != 0.0f && !Float.isNaN(f9) && !Float.isInfinite(f9)) {
                    f8 = f9;
                }
                layoutParams3.height = (int) (f6 / f8);
                i = -1;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0sbj.j, layoutParams3);
            c0sbj.j.setScaleX(f8);
            c0sbj.j.setScaleY(f8);
            c0sbj.j.setTag(new C0T0X(i, z, f8, 8));
            VideoPublishEditModel model = c0sbj.q.getModel();
            if (model != null && model.isEnableOptimizedRatioMask()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0sbj.n, layoutParams3);
                C0SBA.LIZ(c0sbj.n, layoutParams3.topMargin, width2, layoutParams3.height);
                c0sbj.n.setScaleX(f8);
                c0sbj.n.setScaleY(f8);
                c0sbj.n.setVisibility(0);
            }
            c0sbe.a.e.c.k.setVisibility(0);
            final float videoCoverStartTimeInMilliseconds = c0sbe.a.b.getVideoCoverStartTimeInMilliseconds() / c0sbe.a.c.LJIJJ.getDuration();
            c0sbe.a.e.getClass();
            if (!c0sbe.a.b.isMvThemeVideoType()) {
                c0sbe.a.e.uV(videoCoverStartTimeInMilliseconds);
            } else {
                ChooseCoverActivity chooseCoverActivity = c0sbe.a;
                chooseCoverActivity.d.LJIIIZ.observe(chooseCoverActivity, new Observer() { // from class: X.0SBF
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C0SBJ c0sbj2;
                        C0SBE c0sbe2 = c0sbe;
                        float f10 = videoCoverStartTimeInMilliseconds;
                        c0sbe2.getClass();
                        if (!((Boolean) obj).booleanValue() && (c0sbj2 = c0sbe2.a.e) != null) {
                            c0sbj2.uV(f10);
                        }
                    }
                });
            }
        }
    }

    public static final void run$4(ARunnableS154S0200000_17 aRunnableS154S0200000_17) {
        int i;
        int bottomMargin;
        int iLIZLLL;
        int[] iArr;
        C0SWB c0swb = (C0SWB) aRunnableS154S0200000_17.l0;
        FrameLayout view = (FrameLayout) aRunnableS154S0200000_17.l1;
        VESize vESizeLJJ = c0swb.k.LJJ();
        int i2 = vESizeLJJ.width;
        if (i2 != 0 && (i = vESizeLJJ.height) != 0) {
            Intrinsics.checkNotNullParameter(view, "view");
            InterfaceC726820SWf interfaceC726820SWf = C728550SbC.LIZLLL;
            if (interfaceC726820SWf != null) {
                interfaceC726820SWf.LIZJ(i2, i, view);
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            InterfaceC726820SWf interfaceC726820SWf2 = C728550SbC.LIZLLL;
            if (interfaceC726820SWf2 != null) {
                bottomMargin = interfaceC726820SWf2.getBottomMargin();
            } else {
                bottomMargin = 0;
            }
            InterfaceC726820SWf interfaceC726820SWf3 = C728550SbC.LIZLLL;
            if (interfaceC726820SWf3 != null) {
                iLIZLLL = interfaceC726820SWf3.LIZLLL();
            } else {
                iLIZLLL = 0;
            }
            C0SE9 c0se9LIZ = C728550SbC.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StickerLayoutManager->updateStickerParentLayout view: ");
            sb.append(view);
            sb.append(", ");
            sb.append(view.getWidth());
            sb.append(", ");
            sb.append(view.getHeight());
            c0se9LIZ.d(StringBuilderCache.release(sb));
            C0SE9 c0se9LIZ2 = C728550SbC.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("StickerLayoutManager->updateStickerParentLayout canvasSize: ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(i);
            c0se9LIZ2.d(StringBuilderCache.release(sb2));
            C0SE9 c0se9LIZ3 = C728550SbC.LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("StickerLayoutManager->updateStickerParentLayout param: ");
            sb3.append(layoutParams.width);
            sb3.append(", ");
            sb3.append(layoutParams.height);
            c0se9LIZ3.d(StringBuilderCache.release(sb3));
            C0SE9 c0se9LIZ4 = C728550SbC.LIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("StickerLayoutManager->updateStickerParentLayout margin: ");
            sb4.append(iLIZLLL);
            sb4.append(", ");
            sb4.append(bottomMargin);
            c0se9LIZ4.d(StringBuilderCache.release(sb4));
            if (i2 * 16 > i * 9.01d) {
                int iLIZJ = (((C706770RhA.LIZJ(view.getContext()) - bottomMargin) - layoutParams.height) / 2) + iLIZLLL;
                C0SE9 c0se9LIZ5 = C728550SbC.LIZ();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("StickerLayoutManager->updateStickerParentLayout 1: ");
                sb5.append(0);
                sb5.append(", ");
                sb5.append(iLIZJ);
                c0se9LIZ5.d(StringBuilderCache.release(sb5));
                iArr = new int[]{0, iLIZJ};
            } else {
                int iLJIIIZ = (C706770RhA.LJIIIZ(view.getContext()) - layoutParams.width) >> 1;
                C0SE9 c0se9LIZ6 = C728550SbC.LIZ();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("StickerLayoutManager->updateStickerParentLayout 2: ");
                sb6.append(iLJIIIZ);
                sb6.append(", ");
                sb6.append(iLIZLLL);
                c0se9LIZ6.d(StringBuilderCache.release(sb6));
                iArr = new int[]{iLJIIIZ, iLIZLLL};
            }
            c0swb.z = iArr[0];
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
            int i3 = layoutParams2.topMargin;
            c0swb.B = new Rect(0, i3, layoutParams2.width, layoutParams2.height + i3);
            c0swb.D = c0swb.f2198m.LJI.invoke(c0swb.a, iArr);
            InterfaceC726900SWn interfaceC726900SWn = C728550SbC.LIZJ.LIZLLL;
            if (interfaceC726900SWn != null) {
                C728420Saz c728420SazLIZ = interfaceC726900SWn.LIZ(c0swb.a);
                c0swb.C = c728420SazLIZ;
                c728420SazLIZ.getContentView();
                view.addView(c728420SazLIZ);
            }
        }
    }

    public ARunnableS154S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
