package X;

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.service.AdFeedVideoShrinkImpl;
import com.ss.android.ugc.aweme.feed.experiment.CommentPanelVideoShrinkFilter;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387591IRu {
    public static final int LIZ = UnitUtils.dp2px(539.0d);

    public static void LIZ(ViewGroup.MarginLayoutParams marginLayoutParams) {
        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 49;
        } else {
            if (!(marginLayoutParams instanceof RelativeLayout.LayoutParams)) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) marginLayoutParams;
            layoutParams.addRule(14, -1);
            layoutParams.addRule(10, -1);
            layoutParams.removeRule(13);
        }
    }

    public static void LJ(int i, View view) {
        if (view == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResetParams, ");
        sb.append(i);
        sb.append(", ");
        sb.append(marginLayoutParams.bottomMargin);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("VideoScaling", msg);
        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (layoutParams.gravity != i) {
                layoutParams.gravity = i;
            }
            if (i == 80 && layoutParams.bottomMargin == 0) {
                layoutParams.gravity = 17;
                EventBusWrapper.post(new Object() { // from class: X.0tS1
                });
            }
        } else if (marginLayoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.addRule(13, -1);
            layoutParams2.removeRule(10);
        }
        if (marginLayoutParams.topMargin != 0) {
            marginLayoutParams.topMargin = 0;
        }
        if (i == 17 && marginLayoutParams.bottomMargin != 0) {
            marginLayoutParams.bottomMargin = 0;
        }
    }

    public static AbstractC2396701IlF LIZIZ(final View view, View view2, final View view3, List<InterfaceC2387601IRv> list) {
        Iterator<InterfaceC2387601IRv> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().LJJIL()) {
                return new AbstractC2396701IlF(view, view3) { // from class: X.1IlI
                    public final View LJIJJLI;
                    public final View LJIL;

                    @Override // X.InterfaceC2396641Il9
                    public final void LIZ() {
                        this.LJIIIIZZ = 0.0f;
                    }

                    @Override // X.AbstractC2396701IlF
                    public final void LJIIJ() {
                        int i;
                        String aid;
                        Aweme aweme;
                        View view4 = this.LJIILLIIL;
                        if (view4 != null && (i = this.LJIILL) != Integer.MAX_VALUE) {
                            C2387591IRu.LJ(i, view4);
                            VideoItemParams videoItemParams = this.LJIJ;
                            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            C19MZ.LIZ(aid, "VideoScalingForTexturePresenter resetParamByUnbind");
                        }
                        LJII();
                    }

                    @Override // X.InterfaceC2396641Il9
                    public final void LIZJ(C21589719Um transYAnimParams) {
                        String aid;
                        Aweme aweme;
                        Intrinsics.checkNotNullParameter(transYAnimParams, "transYAnimParams");
                        boolean z = true;
                        this.LIZIZ = true;
                        float fLJI = transYAnimParams.LIZ;
                        if (fLJI <= transYAnimParams.LIZIZ) {
                            z = false;
                        }
                        this.LJIIJJI = z;
                        if (z) {
                            if (transYAnimParams.LIZLLL == PanelType.COMMENT) {
                                fLJI = AbstractC2396701IlF.LJI();
                            }
                            this.LJIIL = fLJI;
                        }
                        if (transYAnimParams.LIZJ > 0) {
                            CommentService.LIZ.getClass();
                            CommentServiceImpl.LLLL().getExperimentService().getClass();
                            if (!C1058120dX5.LIZIZ() && transYAnimParams.LIZLLL == PanelType.COMMENT) {
                                this.LJIIL = AbstractC2396701IlF.LJI() + transYAnimParams.LIZJ;
                            }
                        }
                        VideoItemParams videoItemParams = this.LJIJ;
                        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("panelTransYStart: isUp = ");
                        sb.append(this.LJIIJJI);
                        sb.append(", panelTotalHeight = ");
                        sb.append(this.LJIIL);
                        sb.append(", panelType = ");
                        sb.append(transYAnimParams.LIZLLL);
                        C19MZ.LIZ(aid, StringBuilderCache.release(sb));
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:112:0x0241  */
                    /* JADX WARN: Removed duplicated region for block: B:118:0x024d  */
                    /* JADX WARN: Removed duplicated region for block: B:121:0x0255  */
                    /* JADX WARN: Removed duplicated region for block: B:123:0x025a  */
                    /* JADX WARN: Removed duplicated region for block: B:126:0x026c  */
                    /* JADX WARN: Removed duplicated region for block: B:134:0x0280  */
                    /* JADX WARN: Removed duplicated region for block: B:141:0x029c  */
                    /* JADX WARN: Removed duplicated region for block: B:142:0x029e  */
                    /* JADX WARN: Removed duplicated region for block: B:144:0x02a7  */
                    /* JADX WARN: Removed duplicated region for block: B:145:0x02a9 A[PHI: r1
                      0x02a9: PHI (r1v49 float) = (r1v48 float), (r1v51 float) binds: [B:106:0x0229, B:108:0x0230] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:164:0x0316  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
                    @Override // X.InterfaceC2396641Il9
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZIZ(X.C21588719Uc r39) {
                        /*
                            Method dump skipped, instructions count: 1315
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2396731IlI.LIZIZ(X.19Uc):void");
                    }

                    {
                        Intrinsics.checkNotNullParameter(view, "mRootView");
                        this.LJIJJLI = view;
                        this.LJIL = view3;
                    }

                    public static void LJIIJJI(ViewGroup.MarginLayoutParams marginLayoutParams, int i, C21590519Uu c21590519Uu) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2;
                        View view4 = c21590519Uu.LIZ;
                        int i2 = c21590519Uu.LIZJ;
                        double d = c21590519Uu.LIZLLL;
                        double d2 = c21590519Uu.LJ;
                        int i3 = c21590519Uu.LJFF;
                        ViewGroup.LayoutParams layoutParams = null;
                        if (view4 != null) {
                            layoutParams = view4.getLayoutParams();
                        }
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            for (View view5 : ViewKt.getChildren(view4)) {
                                view5.getLayoutParams().width = marginLayoutParams.width;
                                view5.getLayoutParams().height = (int) (view5.getLayoutParams().width * d);
                            }
                            int i4 = marginLayoutParams.width;
                            marginLayoutParams2.width = i4;
                            int i5 = (int) (i4 * d2);
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.topMargin = (marginLayoutParams.topMargin - i3) + (((i2 - i5) - (i - marginLayoutParams.height)) / 2);
                        }
                    }
                };
            }
        }
        if (view2 instanceof TextureView) {
            return new AbstractC2396701IlF(view, view3) { // from class: X.1IlI
                public final View LJIJJLI;
                public final View LJIL;

                @Override // X.InterfaceC2396641Il9
                public final void LIZ() {
                    this.LJIIIIZZ = 0.0f;
                }

                @Override // X.AbstractC2396701IlF
                public final void LJIIJ() {
                    int i;
                    String aid;
                    Aweme aweme;
                    View view4 = this.LJIILLIIL;
                    if (view4 != null && (i = this.LJIILL) != Integer.MAX_VALUE) {
                        C2387591IRu.LJ(i, view4);
                        VideoItemParams videoItemParams = this.LJIJ;
                        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        C19MZ.LIZ(aid, "VideoScalingForTexturePresenter resetParamByUnbind");
                    }
                    LJII();
                }

                @Override // X.InterfaceC2396641Il9
                public final void LIZJ(C21589719Um transYAnimParams) {
                    String aid;
                    Aweme aweme;
                    Intrinsics.checkNotNullParameter(transYAnimParams, "transYAnimParams");
                    boolean z = true;
                    this.LIZIZ = true;
                    float fLJI = transYAnimParams.LIZ;
                    if (fLJI <= transYAnimParams.LIZIZ) {
                        z = false;
                    }
                    this.LJIIJJI = z;
                    if (z) {
                        if (transYAnimParams.LIZLLL == PanelType.COMMENT) {
                            fLJI = AbstractC2396701IlF.LJI();
                        }
                        this.LJIIL = fLJI;
                    }
                    if (transYAnimParams.LIZJ > 0) {
                        CommentService.LIZ.getClass();
                        CommentServiceImpl.LLLL().getExperimentService().getClass();
                        if (!C1058120dX5.LIZIZ() && transYAnimParams.LIZLLL == PanelType.COMMENT) {
                            this.LJIIL = AbstractC2396701IlF.LJI() + transYAnimParams.LIZJ;
                        }
                    }
                    VideoItemParams videoItemParams = this.LJIJ;
                    if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("panelTransYStart: isUp = ");
                    sb.append(this.LJIIJJI);
                    sb.append(", panelTotalHeight = ");
                    sb.append(this.LJIIL);
                    sb.append(", panelType = ");
                    sb.append(transYAnimParams.LIZLLL);
                    C19MZ.LIZ(aid, StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC2396641Il9
                public final void LIZIZ(C21588719Uc v) {
                    /*
                        Method dump skipped, instructions count: 1315
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2396731IlI.LIZIZ(X.19Uc):void");
                }

                {
                    Intrinsics.checkNotNullParameter(view, "mRootView");
                    this.LJIJJLI = view;
                    this.LJIL = view3;
                }

                public static void LJIIJJI(ViewGroup.MarginLayoutParams marginLayoutParams, int i, C21590519Uu c21590519Uu) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2;
                    View view4 = c21590519Uu.LIZ;
                    int i2 = c21590519Uu.LIZJ;
                    double d = c21590519Uu.LIZLLL;
                    double d2 = c21590519Uu.LJ;
                    int i3 = c21590519Uu.LJFF;
                    ViewGroup.LayoutParams layoutParams = null;
                    if (view4 != null) {
                        layoutParams = view4.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        for (View view5 : ViewKt.getChildren(view4)) {
                            view5.getLayoutParams().width = marginLayoutParams.width;
                            view5.getLayoutParams().height = (int) (view5.getLayoutParams().width * d);
                        }
                        int i4 = marginLayoutParams.width;
                        marginLayoutParams2.width = i4;
                        int i5 = (int) (i4 * d2);
                        marginLayoutParams2.height = i5;
                        marginLayoutParams2.topMargin = (marginLayoutParams.topMargin - i3) + (((i2 - i5) - (i - marginLayoutParams.height)) / 2);
                    }
                }
            };
        }
        return new C2396721IlH(view, view3);
    }

    public static AbstractC2396691IlE LIZJ(View view, View view2, View view3, List<InterfaceC2387601IRv> list) {
        Iterator<InterfaceC2387601IRv> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().LJJIL()) {
                return new C2396741IlJ(view, view3);
            }
        }
        if (view2 instanceof TextureView) {
            return new C2396741IlJ(view, view3);
        }
        return new C2396751IlK(view, view3);
    }

    public static boolean LIZLLL(Aweme aweme, View view, float f, int i) {
        if (AdFeedVideoShrinkImpl.LIZJ().LIZ(aweme)) {
            return true;
        }
        if (((Boolean) VideoScalingHelper.LIZ.getValue()).booleanValue()) {
            return false;
        }
        float measuredHeight = (view.getMeasuredHeight() - f) + i;
        if (view.getMeasuredHeight() <= 0 || measuredHeight / view.getMeasuredHeight() < ((Number) CommentPanelVideoShrinkFilter.LIZ.getValue()).floatValue()) {
            return true;
        }
        return false;
    }
}
