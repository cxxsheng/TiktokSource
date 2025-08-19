package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.message.MatchAgainstScoreMessage;
import com.bytedance.android.livesdkapi.depend.message.VsScheduleMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Against;
import com.bytedance.android.livesdkapi.depend.model.live.EpisodePreviewImage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.MatchData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.MainCameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.live.vs.LiveGradientTextView;
import com.bytedance.live.vs.LiveStrokeTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916400ZqV {
    public static final /* synthetic */ int LIZ = 0;

    public static AbstractC916380ZqT LIZ(Room room) {
        if (room == null || !room.isMergeVSRoom()) {
            return null;
        }
        Integer numLIZIZ = LIZIZ(room);
        if (numLIZIZ != null && numLIZIZ.intValue() == 2) {
            return new AbstractC916380ZqT() { // from class: X.0ZqU
                public View LJIIIIZZ;
                public RelativeLayout LJIIIZ;
                public View LJIIJ;
                public RemoteImageView LJIIJJI;
                public View LJIIL;
                public LiveStrokeTextView LJIILIIL;
                public LiveStrokeTextView LJIILJJIL;
                public TextView LJIILL;

                @Override // X.AbstractC916380ZqT
                public final int LJ() {
                    return R.layout.__res_0x7f0d2244;
                }

                @Override // X.AbstractC916380ZqT
                public final String LJFF() {
                    return "vertical";
                }

                @Override // X.AbstractC916380ZqT
                public final int LJIIIZ() {
                    return 0;
                }

                @Override // X.AbstractC916380ZqT
                public final void LJIJI() {
                }

                @Override // X.AbstractC916380ZqT
                public final View LIZJ() {
                    return this.LJIILL;
                }

                @Override // X.AbstractC916380ZqT
                public final View LJII() {
                    return this.LJIIIIZZ;
                }

                @Override // X.AbstractC916380ZqT
                public final View LJIIJ() {
                    return this.LJIIIZ;
                }

                @Override // X.AbstractC916380ZqT
                public final void LJIIJJI() {
                    View view = this.LJIIJ;
                    if (view != null) {
                        C915890Zpg.LIZLLL(view);
                    }
                }

                @Override // X.AbstractC916380ZqT
                public final void LJIILIIL() {
                    if (C0ZUU.LIZ()) {
                        LJIJJLI();
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0048  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x0057  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x005c A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:44:0x0066  */
                /* JADX WARN: Removed duplicated region for block: B:47:0x006e  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x009a A[PHI: r6
                  0x009a: PHI (r6v1 boolean) = (r6v0 boolean), (r6v3 boolean) binds: [B:58:0x0097, B:36:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:86:0x00e4  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
                /* JADX WARN: Removed duplicated region for block: B:94:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJIJJLI() {
                    /*
                        Method dump skipped, instructions count: 245
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C916390ZqU.LJIJJLI():void");
                }

                @Override // X.AbstractC916380ZqT
                public final void LIZ(Aweme aweme) {
                    super.LIZ(aweme);
                    LJIJJLI();
                }

                @Override // X.AbstractC916380ZqT
                public final void LIZIZ(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    this.LIZLLL = view;
                    this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0f);
                    this.LJIIIZ = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._49i_res_0x7f0aca45);
                    this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_1_res_0x7f0a6610);
                    this.LJIIJJI = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_7_res_0x7f0a9225);
                    this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_6);
                    this.LJIILIIL = (LiveStrokeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3je_res_0x7f0abfd6);
                    this.LJIILJJIL = (LiveStrokeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3jd_res_0x7f0abfd5);
                    this.LJIILL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3kk_res_0x7f0ac007);
                }
            };
        }
        return new AbstractC916380ZqT() { // from class: X.0ZqS
            public final String LJIIIIZZ = "VSPreviewManagerForHorizontal";
            public View LJIIIZ;
            public RelativeLayout LJIIJ;
            public View LJIIJJI;
            public RemoteImageView LJIIL;
            public LiveGradientTextView LJIILIIL;
            public View LJIILJJIL;
            public RemoteImageView LJIILL;
            public LiveGradientTextView LJIILLIIL;
            public View LJIIZILJ;
            public RemoteImageView LJIJ;
            public DmtTextView LJIJI;
            public RemoteImageView LJIJJ;
            public DmtTextView LJIJJLI;
            public DmtTextView LJIL;
            public TextView LJJ;

            @Override // X.AbstractC916380ZqT
            public final int LJ() {
                return R.layout.__res_0x7f0d2242;
            }

            @Override // X.AbstractC916380ZqT
            public final String LJFF() {
                return "horizontal";
            }

            @Override // X.AbstractC916380ZqT
            public final View LIZJ() {
                return this.LJJ;
            }

            @Override // X.AbstractC916380ZqT
            public final View LJII() {
                return this.LJIIIZ;
            }

            @Override // X.AbstractC916380ZqT
            public final View LJIIJ() {
                return this.LJIIJ;
            }

            @Override // X.AbstractC916380ZqT
            public final void LJIILJJIL() {
                LJJIFFI();
            }

            @Override // X.AbstractC916380ZqT
            public final void LJIILL() {
                LJJIFFI();
            }

            @Override // X.AbstractC916380ZqT
            public final void LJIILLIIL() {
                LJJIFFI();
            }

            @Override // X.AbstractC916380ZqT
            public final void LJIJI() {
                LJJIFFI();
            }

            @Override // X.AbstractC916380ZqT
            public final void LJIILIIL() {
                if (C0ZUU.LIZ()) {
                    LJJI();
                }
            }

            @Override // X.AbstractC916380ZqT
            public final void LJIIJJI() {
                View view = this.LJIIJJI;
                if (view != null) {
                    C915890Zpg.LIZLLL(view);
                }
                View view2 = this.LJIILJJIL;
                if (view2 != null) {
                    C915890Zpg.LIZLLL(view2);
                }
                View view3 = this.LJIIZILJ;
                if (view3 != null) {
                    C915890Zpg.LIZLLL(view3);
                }
            }

            public final void LJJIFFI() {
                MainCameraMatchInfo mainCameraMatchInfo;
                MatchData matchData;
                TextView textView = this.LJJ;
                if (textView != null) {
                    textView.setText("vs refactor");
                }
                DmtTextView dmtTextView = this.LJIL;
                if (dmtTextView != null) {
                    dmtTextView.setText("");
                }
                EpisodeExtraInfo episodeExtraInfoLIZLLL = LIZLLL();
                if (episodeExtraInfoLIZLLL != null && (mainCameraMatchInfo = episodeExtraInfoLIZLLL.mainCameraMatchInfo) != null && (matchData = mainCameraMatchInfo.getMatchData()) != null) {
                    matchData.setCurrentPreviewVersion(Long.MIN_VALUE);
                }
            }

            @Override // X.AbstractC916380ZqT
            public final int LJIIIZ() {
                int i;
                Window window;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                Fragment fragment = this.LIZIZ;
                Fragment fragment2 = null;
                if (fragment == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                    fragment = null;
                }
                FragmentActivity activity = fragment.getActivity();
                int iLIZJ = 0;
                if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
                    i = rect.bottom - rect.top;
                } else {
                    i = 0;
                }
                int i2 = this.LIZJ;
                if (i2 != 1 && i2 != 2) {
                    Fragment fragment3 = this.LIZIZ;
                    if (fragment3 != null) {
                        fragment2 = fragment3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                    }
                    if (fragment2.getActivity() != null && i != 0) {
                        iLIZJ = (int) (i * 0.2d);
                    } else {
                        iLIZJ = C905040ZVr.LJIIIIZZ();
                    }
                } else if (C0ZUU.LIZ() && !C0ZUU.LIZJ()) {
                    iLIZJ = C1621630sBy.LIZJ(224.0f);
                } else if (!C0ZUU.LIZIZ()) {
                    iLIZJ = C1621630sBy.LIZJ(154.0f);
                }
                if (C14HE.LJIIJJI() == 0) {
                    return iLIZJ + LiveScreenUtils.LJ();
                }
                return iLIZJ;
            }

            public final void LJIJJLI() {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                LinearLayout.LayoutParams layoutParams2;
                int iLIZJ;
                int iLIZJ2;
                View view = this.LJIILJJIL;
                ViewGroup.LayoutParams layoutParams3 = null;
                if (view != null) {
                    layoutParams = view.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                if (marginLayoutParams != null) {
                    marginLayoutParams.width = C905040ZVr.LIZJ();
                    if (C0ZUU.LIZIZ()) {
                        iLIZJ2 = C1621630sBy.LIZJ(213.0f);
                    } else {
                        iLIZJ2 = 0;
                    }
                    marginLayoutParams.topMargin = iLIZJ2;
                }
                RemoteImageView remoteImageView = this.LJIILL;
                if (remoteImageView != null) {
                    layoutParams3 = remoteImageView.getLayoutParams();
                }
                if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                    if (C0ZUU.LIZIZ()) {
                        iLIZJ = C1621630sBy.LIZJ(92.0f);
                    } else {
                        iLIZJ = C1621630sBy.LIZJ(86.0f);
                    }
                    layoutParams2.height = iLIZJ;
                    layoutParams2.width = C905040ZVr.LIZJ();
                    layoutParams2.leftMargin = C905040ZVr.LIZLLL(false);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJI() {
                /*
                    r5 = this;
                    boolean r0 = X.C0ZUU.LIZIZ()
                    if (r0 == 0) goto L11
                    android.view.View r0 = r5.LJIIJJI
                    if (r0 == 0) goto Ld
                    X.C915890Zpg.LIZLLL(r0)
                Ld:
                    r5.LJJ()
                    return
                L11:
                    com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r5.LIZLLL()
                    r3 = 0
                    if (r0 == 0) goto L78
                    com.bytedance.android.livesdkapi.depend.model.live.EpisodePreviewImage r2 = r0.previewImage
                    if (r2 == 0) goto L78
                    int r0 = r2.previewType
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                    if (r4 == 0) goto L78
                    int r1 = r4.intValue()
                    r0 = 2
                    if (r1 != r0) goto L46
                    android.view.View r0 = r5.LJIIJJI
                    if (r0 == 0) goto L32
                    X.C915890Zpg.LJFF(r0)
                L32:
                    com.bytedance.live.vs.LiveGradientTextView r0 = r5.LJIILIIL
                    if (r0 == 0) goto L39
                    X.C915890Zpg.LIZLLL(r0)
                L39:
                    com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIL
                    if (r2 == 0) goto L3f
                    com.bytedance.android.live.api.IImageModel r3 = r2.previewImageUp
                L3f:
                    X.AbstractC916380ZqT.LJIIL(r0, r3)
                L42:
                    r5.LJIL()
                    goto Ld
                L46:
                    int r1 = r4.intValue()
                    r0 = 3
                    if (r1 != r0) goto L78
                    android.view.View r0 = r5.LJIIJJI
                    if (r0 == 0) goto L54
                    X.C915890Zpg.LJFF(r0)
                L54:
                    com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIL
                    if (r0 == 0) goto L5b
                    X.C915890Zpg.LIZLLL(r0)
                L5b:
                    com.bytedance.live.vs.LiveGradientTextView r1 = r5.LJIILIIL
                    com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r5.LIZLLL()
                    if (r0 == 0) goto L75
                    java.lang.String r0 = r0.currentPeriod
                    if (r0 == 0) goto L75
                    int r0 = r0.length()
                    if (r0 <= 0) goto L75
                    if (r2 == 0) goto L71
                    java.lang.String r3 = r2.previewWordUp
                L71:
                    X.AbstractC916380ZqT.LJIJ(r1, r3)
                    goto L42
                L75:
                    java.lang.String r3 = ""
                    goto L71
                L78:
                    android.view.View r0 = r5.LJIIJJI
                    if (r0 == 0) goto L42
                    X.C915890Zpg.LIZLLL(r0)
                    goto L42
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C916370ZqS.LJJI():void");
            }

            public final void LJIL() {
                EpisodePreviewImage episodePreviewImage;
                boolean z;
                ViewGroup.LayoutParams layoutParams;
                LinearLayout.LayoutParams layoutParams2;
                LinearLayout.LayoutParams layoutParams3;
                int iLIZJ;
                int iLIZJ2;
                int iLIZLLL;
                int iLIZJ3;
                EpisodeExtraInfo episodeExtraInfoLIZLLL = LIZLLL();
                ViewGroup.LayoutParams layoutParams4 = null;
                if (episodeExtraInfoLIZLLL != null) {
                    episodePreviewImage = episodeExtraInfoLIZLLL.previewImage;
                } else {
                    episodePreviewImage = null;
                }
                boolean z2 = true;
                int iLIZJ4 = 0;
                if (episodePreviewImage != null && episodePreviewImage.previewType == 3) {
                    z = true;
                } else {
                    z = false;
                }
                View view = this.LJIIJJI;
                if (view != null) {
                    layoutParams = view.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                    layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                } else {
                    layoutParams2 = null;
                }
                if (layoutParams2 != null) {
                    if (C0ZUU.LIZIZ()) {
                        iLIZJ2 = C1621630sBy.LIZJ(121.0f);
                    } else {
                        iLIZJ2 = -2;
                    }
                    layoutParams2.height = iLIZJ2;
                    if (C0ZUU.LIZIZ()) {
                        iLIZLLL = C1621630sBy.LIZJ(400.0f);
                    } else {
                        Lazy lazy = LiveScreenUtils.LIZ;
                        iLIZLLL = LiveScreenUtils.LIZLLL(C1621630sBy.LJI());
                    }
                    layoutParams2.width = iLIZLLL;
                    int i = this.LIZJ;
                    if (i != 1 && i != 2) {
                        z2 = false;
                    }
                    if (C0ZUU.LIZIZ() && !z2) {
                        iLIZJ3 = C1621630sBy.LIZJ(30.0f);
                    } else {
                        iLIZJ3 = 0;
                    }
                    layoutParams2.topMargin = iLIZJ3;
                    if (!C0ZUU.LIZIZ() && z) {
                        iLIZJ4 = C1621630sBy.LIZJ(6.0f);
                    }
                    layoutParams2.bottomMargin = iLIZJ4;
                    layoutParams2.leftMargin = C905040ZVr.LIZLLL(z);
                }
                RemoteImageView remoteImageView = this.LJIIL;
                if (remoteImageView != null) {
                    layoutParams4 = remoteImageView.getLayoutParams();
                }
                if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams4) != null) {
                    if (C0ZUU.LIZIZ()) {
                        iLIZJ = C1621630sBy.LIZJ(121.0f);
                    } else {
                        iLIZJ = C1621630sBy.LIZJ(108.0f);
                    }
                    layoutParams3.height = iLIZJ;
                }
                int iLJFF = C905040ZVr.LJFF();
                View view2 = this.LJIIJJI;
                if (view2 != null) {
                    view2.setPadding(iLJFF, iLJFF, iLJFF, iLJFF);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:176:0x024a  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x006e  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJ() {
                /*
                    Method dump skipped, instructions count: 594
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C916370ZqS.LJJ():void");
            }

            @Override // X.AbstractC916380ZqT
            public final void LIZ(Aweme aweme) {
                super.LIZ(aweme);
                LJJI();
            }

            @Override // X.AbstractC916380ZqT
            public final void LJIJJ(ViewGroup.MarginLayoutParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                super.LJIJJ(params);
                LJIL();
                LJIJJLI();
            }

            @Override // X.AbstractC916380ZqT
            public final void LIZIZ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZLLL = view;
                this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0f);
                this.LJIIJ = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._49i_res_0x7f0aca45);
                this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_1_res_0x7f0a6610);
                this.LJIIL = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_6_res_0x7f0a9224);
                this.LJIILIIL = (LiveGradientTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3gz_res_0x7f0abf6f);
                this.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b80);
                this.LJIILL = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_v_res_0x7f0a9219);
                this.LJIILLIIL = (LiveGradientTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1s7_res_0x7f0ab4c4);
                this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o7_);
                this.LJIJ = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o76);
                this.LJIJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o77);
                this.LJIJJ = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o78);
                this.LJIJJLI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o79);
                this.LJIL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o7__res_0x7f0a6528);
                this.LJJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3kk_res_0x7f0ac007);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v53, types: [java.lang.CharSequence] */
            @Override // X.AbstractC916380ZqT
            public final void LJIIZILJ(IMessage message) {
                MainCameraMatchInfo mainCameraMatchInfo;
                long matchId;
                EpisodeExtraInfo episodeExtraInfoLIZLLL;
                MainCameraMatchInfo mainCameraMatchInfo2;
                MatchData matchData;
                Against against;
                String leftName;
                String leftGoal;
                String rightGoal;
                String rightName;
                String leftGoal2;
                String rightGoal2;
                IRoom liveRoom;
                IEpisodeExtraInfo episodeExtra;
                EpisodeExtraInfo episodeExtraInfoLIZ;
                MainCameraMatchInfo mainCameraMatchInfo3;
                String leftGoal3;
                String rightGoal3;
                Long lValueOf;
                IRoom liveRoom2;
                IEpisodeExtraInfo episodeExtra2;
                EpisodeExtraInfo episodeExtraInfoLIZ2;
                MainCameraMatchInfo mainCameraMatchInfo4;
                Intrinsics.checkNotNullParameter(message, "message");
                long version = 0;
                if (message instanceof VsScheduleMessage) {
                    TextView textView = this.LJJ;
                    if (textView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("排播消息：");
                        VsScheduleMessage vsScheduleMessage = (VsScheduleMessage) message;
                        sb.append(vsScheduleMessage.getAction());
                        sb.append(' ');
                        sb.append(vsScheduleMessage.getContentId());
                        textView.setText(StringBuilderCache.release(sb));
                    }
                    Aweme aweme = this.LJ;
                    if (aweme != null && (liveRoom2 = aweme.getLiveRoom()) != null && (episodeExtra2 = liveRoom2.getEpisodeExtra()) != null && (episodeExtraInfoLIZ2 = AwemeUtilsKt.LIZ(episodeExtra2)) != null && (mainCameraMatchInfo4 = episodeExtraInfoLIZ2.mainCameraMatchInfo) != null) {
                        version = mainCameraMatchInfo4.getContentId();
                    }
                    VsScheduleMessage vsScheduleMessage2 = (VsScheduleMessage) message;
                    if ((vsScheduleMessage2.getAction() == 1 && vsScheduleMessage2.getContentId() != version) || (vsScheduleMessage2.getAction() == 2 && vsScheduleMessage2.getContentId() == version)) {
                        C922050Zzc c922050Zzc = this.LJII;
                        if (c922050Zzc != null) {
                            c922050Zzc.LJII = true;
                        }
                        LJJ();
                        return;
                    }
                    return;
                }
                if (!(message instanceof MatchAgainstScoreMessage)) {
                    return;
                }
                TextView textView2 = this.LJJ;
                if (textView2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("比分消息：");
                    MatchAgainstScoreMessage matchAgainstScoreMessage = (MatchAgainstScoreMessage) message;
                    Against against2 = matchAgainstScoreMessage.getAgainst();
                    if (against2 != null) {
                        leftGoal3 = against2.getLeftGoal();
                    } else {
                        leftGoal3 = null;
                    }
                    sb2.append(leftGoal3);
                    sb2.append(' ');
                    Against against3 = matchAgainstScoreMessage.getAgainst();
                    if (against3 != null) {
                        rightGoal3 = against3.getRightGoal();
                    } else {
                        rightGoal3 = null;
                    }
                    sb2.append(rightGoal3);
                    sb2.append(' ');
                    Against against4 = matchAgainstScoreMessage.getAgainst();
                    if (against4 != null) {
                        lValueOf = Long.valueOf(against4.getVersion());
                    } else {
                        lValueOf = null;
                    }
                    sb2.append(lValueOf);
                    textView2.setText(StringBuilderCache.release(sb2));
                }
                EpisodeExtraInfo episodeExtraInfoLIZLLL2 = LIZLLL();
                if (episodeExtraInfoLIZLLL2 == null || (mainCameraMatchInfo = episodeExtraInfoLIZLLL2.mainCameraMatchInfo) == null || !mainCameraMatchInfo.isDisplayScoreType()) {
                    return;
                }
                Aweme aweme2 = this.LJ;
                if (aweme2 != null && (liveRoom = aweme2.getLiveRoom()) != null && (episodeExtra = liveRoom.getEpisodeExtra()) != null && (episodeExtraInfoLIZ = AwemeUtilsKt.LIZ(episodeExtra)) != null && (mainCameraMatchInfo3 = episodeExtraInfoLIZ.mainCameraMatchInfo) != null) {
                    matchId = mainCameraMatchInfo3.getMatchId();
                } else {
                    matchId = 0;
                }
                MatchAgainstScoreMessage matchAgainstScoreMessage2 = (MatchAgainstScoreMessage) message;
                if (matchAgainstScoreMessage2.getMatchId() <= 0 || matchId <= 0 || matchAgainstScoreMessage2.getMatchId() != matchId) {
                    return;
                }
                C922050Zzc c922050Zzc2 = this.LJII;
                if ((c922050Zzc2 != null && c922050Zzc2.LJII) || matchAgainstScoreMessage2.getAgainst() == null || (episodeExtraInfoLIZLLL = LIZLLL()) == null || (mainCameraMatchInfo2 = episodeExtraInfoLIZLLL.mainCameraMatchInfo) == null || (matchData = mainCameraMatchInfo2.getMatchData()) == null || (against = matchData.getAgainst()) == null) {
                    return;
                }
                Against against5 = matchAgainstScoreMessage2.getAgainst();
                if (against5 != null) {
                    version = against5.getVersion();
                }
                if (version > matchData.getCurrentPreviewVersion()) {
                    matchData.setMatchStatus(matchAgainstScoreMessage2.getMatchStatus());
                    Against against6 = matchAgainstScoreMessage2.getAgainst();
                    Intrinsics.checkNotNull(against6);
                    against.setLeftGoal(against6.getLeftGoal());
                    Against against7 = matchAgainstScoreMessage2.getAgainst();
                    Intrinsics.checkNotNull(against7);
                    against.setRightGoal(against7.getRightGoal());
                    Against against8 = matchAgainstScoreMessage2.getAgainst();
                    Intrinsics.checkNotNull(against8);
                    against.setVersion(against8.getVersion());
                    Against against9 = matchAgainstScoreMessage2.getAgainst();
                    Intrinsics.checkNotNull(against9);
                    against.setTimestamp(against9.getTimestamp());
                    Against against10 = matchAgainstScoreMessage2.getAgainst();
                    Intrinsics.checkNotNull(against10);
                    against.setDiffSei2absSecond(against10.getDiffSei2absSecond());
                    matchData.setCurrentPreviewVersion(against.getVersion());
                    String str = "";
                    if (matchData.isMatchBeforeStart()) {
                        DmtTextView dmtTextView = this.LJIL;
                        if (dmtTextView != null) {
                            dmtTextView.setTypeface(null, 0);
                        }
                        DmtTextView dmtTextView2 = this.LJIL;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setText(matchData.getPreviewStartTimeStr());
                        }
                        DmtTextView dmtTextView3 = this.LJIL;
                        if (dmtTextView3 != null) {
                            ?? text = dmtTextView3.getText();
                            if (text != 0) {
                                str = text;
                            }
                            dmtTextView3.setContentDescription(str);
                        }
                    } else {
                        Against against11 = matchData.getAgainst();
                        C0O3I.LIZIZ(this.LJIL);
                        DmtTextView dmtTextView4 = this.LJIL;
                        if (dmtTextView4 != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            if (against11 == null || (leftGoal2 = against11.getLeftGoal()) == null) {
                                leftGoal2 = "";
                            }
                            sb3.append(leftGoal2);
                            sb3.append(" - ");
                            if (against11 == null || (rightGoal2 = against11.getRightGoal()) == null) {
                                rightGoal2 = "";
                            }
                            sb3.append(rightGoal2);
                            dmtTextView4.setText(StringBuilderCache.release(sb3));
                        }
                        DmtTextView dmtTextView5 = this.LJIL;
                        if (dmtTextView5 != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            if (against11 == null || (leftName = against11.getLeftName()) == null) {
                                leftName = "";
                            }
                            sb4.append(leftName);
                            if (against11 == null || (leftGoal = against11.getLeftGoal()) == null) {
                                leftGoal = "";
                            }
                            sb4.append(leftGoal);
                            sb4.append((char) 27604);
                            if (against11 == null || (rightGoal = against11.getRightGoal()) == null) {
                                rightGoal = "";
                            }
                            sb4.append(rightGoal);
                            if (against11 != null && (rightName = against11.getRightName()) != null) {
                                str = rightName;
                            }
                            sb4.append(str);
                            dmtTextView5.setContentDescription(StringBuilderCache.release(sb4));
                        }
                    }
                    C1EWF.LIZIZ(4, this.LJIIIIZZ, "updateMatch: msg.version is update");
                    return;
                }
                C1EWF.LIZIZ(6, this.LJIIIIZZ, "updateMatch: msg.version is low");
            }
        };
    }

    public static Integer LIZIZ(Room room) {
        VSCameraInfo vSCameraInfo;
        if (room != null) {
            EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
            if (episodeExtraInfo != null && (vSCameraInfo = episodeExtraInfo.priorityCameraInfo) != null) {
                if (vSCameraInfo.cameraId > 0 && vSCameraInfo.streamUrl != null) {
                    return Integer.valueOf(C07PV.LIZ(vSCameraInfo));
                }
                boolean z = C07PV.LIZ;
                return Integer.valueOf(C07PV.LIZIZ(room));
            }
            boolean z2 = C07PV.LIZ;
            return Integer.valueOf(C07PV.LIZIZ(room));
        }
        return null;
    }
}
