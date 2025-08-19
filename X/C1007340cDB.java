package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.feed.widget.BottomSheetBehavior;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0cDB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007340cDB {
    public static final /* synthetic */ int LIZLLL = 0;
    public final ViewGroup LIZ;
    public final FrameLayout LIZIZ;
    public final View LIZJ;

    public final void LIZ(final boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int iLIZIZ2;
        int iLIZIZ3;
        int iLIZIZ4;
        ViewGroup viewGroup = this.LIZ;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && C1000490c28.LIZJ() && !C1007360cDD.LJ()) {
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            int i = 420;
            int iLIZIZ5 = 0;
            if (iFoldCommonServiceDelegate.isFoldDevice()) {
                if (iFoldCommonServiceDelegate.getFoldStatusV2() == 1) {
                    C996820bwD.LIZIZ(this.LIZ, -1);
                    ViewGroup viewGroup2 = this.LIZ;
                    if (viewGroup2 != null) {
                        ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
                        if (layoutParams3 != null) {
                            layoutParams3.width = -1;
                        }
                        viewGroup2.requestLayout();
                    }
                    if (z) {
                        iLIZIZ4 = 0;
                    } else {
                        iLIZIZ4 = DimensUtilKt.LIZIZ(96);
                    }
                    marginLayoutParams.topMargin = iLIZIZ4;
                    marginLayoutParams.bottomMargin = 0;
                    TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0cDC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int measuredHeight;
                            C1007340cDB c1007340cDB = this.a;
                            if (c1007340cDB.LIZIZ != null) {
                                boolean z2 = z;
                                View view = c1007340cDB.LIZJ;
                                if (view != null) {
                                    if (z2) {
                                        measuredHeight = -1;
                                    } else {
                                        measuredHeight = c1007340cDB.LIZ.getMeasuredHeight();
                                    }
                                    C996820bwD.LIZIZ(view, measuredHeight);
                                }
                            }
                        }
                    });
                    return;
                }
                if (iFoldCommonServiceDelegate.getFoldStatusV2() <= 1) {
                    return;
                }
                int iLIZ = DuxUnitExtensionKt.LIZ(Integer.valueOf(C1007360cDD.LIZ()[0]));
                if (iLIZ < 419) {
                    i = 375;
                } else if (iLIZ >= 959) {
                    i = LivePhotoEditExperiments.DEFAULT;
                }
                C996820bwD.LIZJ(this.LIZ, 1);
                if (z) {
                    iLIZIZ3 = 0;
                } else {
                    iLIZIZ3 = DimensUtilKt.LIZIZ(96);
                }
                marginLayoutParams.topMargin = iLIZIZ3;
                if (!z) {
                    iLIZIZ5 = DimensUtilKt.LIZIZ(24);
                }
                marginLayoutParams.bottomMargin = iLIZIZ5;
                ViewGroup viewGroup3 = this.LIZ;
                int iLIZIZ6 = DimensUtilKt.LIZIZ(Integer.valueOf(i));
                if (viewGroup3 != null) {
                    ViewGroup.LayoutParams layoutParams4 = viewGroup3.getLayoutParams();
                    if (layoutParams4 != null) {
                        layoutParams4.width = iLIZIZ6;
                    }
                    viewGroup3.requestLayout();
                }
                C996820bwD.LIZIZ(this.LIZIZ, -1);
                C996820bwD.LIZIZ(this.LIZJ, -1);
                return;
            }
            if (!NearbyUtils.LIZIZ()) {
                return;
            }
            IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
            ViewGroup viewGroup4 = this.LIZ;
            int iLIZ2 = DuxUnitExtensionKt.LIZ(Integer.valueOf(C1007360cDD.LIZLLL()));
            if (iLIZ2 < 419) {
                i = 375;
            } else if (iLIZ2 >= 959) {
                i = LivePhotoEditExperiments.DEFAULT;
            }
            int iLIZIZ7 = DimensUtilKt.LIZIZ(Integer.valueOf(i));
            if (viewGroup4 != null) {
                ViewGroup.LayoutParams layoutParams5 = viewGroup4.getLayoutParams();
                if (layoutParams5 != null) {
                    layoutParams5.width = iLIZIZ7;
                }
                viewGroup4.requestLayout();
            }
            if (iPadCommonServiceLIZJ.LIZIZ()) {
                ViewGroup viewGroup5 = this.LIZ;
                if (viewGroup5 != null) {
                    C996820bwD.LIZJ(viewGroup5, 1);
                }
                ViewGroup viewGroup6 = this.LIZ;
                if (viewGroup6 != null) {
                    layoutParams2 = viewGroup6.getLayoutParams();
                }
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    if (z) {
                        iLIZIZ2 = 0;
                    } else {
                        iLIZIZ2 = DimensUtilKt.LIZIZ(24);
                    }
                    marginLayoutParams3.bottomMargin = iLIZIZ2;
                    if (!z) {
                        iLIZIZ5 = DimensUtilKt.LIZIZ(96);
                    }
                    marginLayoutParams3.topMargin = iLIZIZ5;
                }
                C996820bwD.LIZIZ(this.LIZ, -1);
            } else {
                ViewGroup viewGroup7 = this.LIZ;
                if (viewGroup7 != null) {
                    layoutParams2 = viewGroup7.getLayoutParams();
                }
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams2.bottomMargin = 0;
                    marginLayoutParams2.topMargin = 0;
                }
                ViewGroup viewGroup8 = this.LIZ;
                if (viewGroup8 != null) {
                    C996820bwD.LIZJ(viewGroup8, 17);
                }
                if (z) {
                    iLIZIZ = -1;
                } else {
                    iLIZIZ = C1007360cDD.LIZIZ();
                }
                C996820bwD.LIZIZ(this.LIZ, iLIZIZ);
            }
            FrameLayout frameLayout = this.LIZIZ;
            if (frameLayout != null) {
                BottomSheetBehavior.Companion.LIZ(frameLayout).setState(3);
            }
            C996820bwD.LIZIZ(this.LIZIZ, -1);
            C996820bwD.LIZIZ(this.LIZJ, -1);
        }
    }

    public C1007340cDB(ViewGroup viewGroup, FrameLayout frameLayout, View view) {
        this.LIZ = viewGroup;
        this.LIZIZ = frameLayout;
        this.LIZJ = view;
        if (C1000490c28.LIZJ() && !C1007360cDD.LJ()) {
            LIZ(false);
        }
    }
}
