package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSWatermark;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.live.vs.LiveGradientTextView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ZqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC916380ZqT {
    public Context LIZ;
    public Fragment LIZIZ;
    public int LIZJ;
    public View LIZLLL;
    public Aweme LJ;
    public C922760a0l LJFF;
    public int LJI = -1;
    public C922050Zzc LJII;

    public abstract void LIZIZ(View view);

    public abstract View LIZJ();

    public abstract int LJ();

    public abstract String LJFF();

    public abstract View LJII();

    public abstract int LJIIIZ();

    public abstract View LJIIJ();

    public abstract void LJIIJJI();

    public abstract void LJIILIIL();

    public void LJIILJJIL() {
    }

    public void LJIILL() {
    }

    public void LJIIZILJ(IMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public abstract void LJIJI();

    public void LJIILLIIL() {
        View viewLJII = LJII();
        if (viewLJII != null) {
            C915890Zpg.LJFF(viewLJII);
        }
    }

    public final EpisodeExtraInfo LIZLLL() {
        IRoom liveRoom;
        IEpisodeExtraInfo episodeExtra;
        Aweme aweme = this.LJ;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (episodeExtra = liveRoom.getEpisodeExtra()) != null) {
            return AwemeUtilsKt.LIZ(episodeExtra);
        }
        return null;
    }

    public final Room LJI() {
        IRoom liveRoom;
        Aweme aweme = this.LJ;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            return AwemeUtilsKt.toRoom(liveRoom);
        }
        return null;
    }

    public final Integer LJIIIIZZ() {
        VSCameraInfo vSCameraInfo;
        Integer numValueOf;
        EpisodeExtraInfo episodeExtraInfoLIZLLL = LIZLLL();
        if (episodeExtraInfoLIZLLL != null && (vSCameraInfo = episodeExtraInfoLIZLLL.priorityCameraInfo) != null) {
            if (vSCameraInfo.cameraId > 0 && vSCameraInfo.streamUrl != null) {
                numValueOf = Integer.valueOf(C07PV.LIZ(vSCameraInfo));
            } else {
                Room roomLJI = LJI();
                if (roomLJI != null) {
                    boolean z = C07PV.LIZ;
                    numValueOf = Integer.valueOf(C07PV.LIZIZ(roomLJI));
                }
            }
            if (numValueOf != null) {
                return numValueOf;
            }
        }
        Room roomLJI2 = LJI();
        if (roomLJI2 == null) {
            return null;
        }
        boolean z2 = C07PV.LIZ;
        return Integer.valueOf(C07PV.LIZIZ(roomLJI2));
    }

    public void LIZ(Aweme aweme) {
        this.LJ = aweme;
        View viewLIZJ = LIZJ();
        if (viewLIZJ != null) {
            C915890Zpg.LIZLLL(viewLIZJ);
        }
    }

    public void LJIJJ(ViewGroup.MarginLayoutParams params) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        final ViewGroup.MarginLayoutParams marginLayoutParams2;
        int width;
        final boolean z;
        int iHashCode;
        final VSWatermark vSWatermark;
        ViewGroup viewGroup;
        VSWatermark vSWatermark2;
        VSWatermark vSWatermark3;
        Integer numLJIIIIZZ;
        Intrinsics.checkNotNullParameter(params, "params");
        View viewLJII = LJII();
        final View viewLJIIJ = LJIIJ();
        if (viewLJII != null) {
            layoutParams = viewLJII.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = params.width;
            marginLayoutParams.height = params.height;
            marginLayoutParams.topMargin = params.topMargin;
            if (viewLJII != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJII, marginLayoutParams);
            }
            if (viewLJIIJ != null) {
                layoutParams2 = viewLJIIJ.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                int i = params.width;
                View view = this.LIZLLL;
                int height = UserPublishActiveness.INVALID_VALUE;
                if (view != null) {
                    width = view.getWidth();
                } else {
                    width = UserPublishActiveness.INVALID_VALUE;
                }
                marginLayoutParams2.width = Math.min(i, width);
                int i2 = params.height;
                View view2 = this.LIZLLL;
                if (view2 != null) {
                    height = view2.getHeight();
                }
                marginLayoutParams2.height = Math.min(i2, height);
                marginLayoutParams2.topMargin = params.topMargin;
                if (viewLJIIJ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIJ, marginLayoutParams2);
                }
                if (AnonymousClass0128.LIZ) {
                    if (marginLayoutParams2.height > marginLayoutParams2.width || ((numLJIIIIZZ = LJIIIIZZ()) != null && numLJIIIIZZ.intValue() == 2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    final int iLIZLLL = marginLayoutParams2.width;
                    int iHashCode2 = -1;
                    if (iLIZLLL == -1) {
                        Lazy lazy = LiveScreenUtils.LIZ;
                        Context context = this.LIZ;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context = null;
                        }
                        iLIZLLL = LiveScreenUtils.LIZLLL(context);
                    }
                    int i3 = this.LJI;
                    EpisodeExtraInfo episodeExtraInfoLIZLLL = LIZLLL();
                    if (episodeExtraInfoLIZLLL != null && (vSWatermark3 = episodeExtraInfoLIZLLL.vsWatermark) != null) {
                        iHashCode = vSWatermark3.hashCode();
                    } else {
                        iHashCode = -1;
                    }
                    if (i3 != iHashCode) {
                        EpisodeExtraInfo episodeExtraInfoLIZLLL2 = LIZLLL();
                        if (episodeExtraInfoLIZLLL2 != null && (vSWatermark2 = episodeExtraInfoLIZLLL2.vsWatermark) != null) {
                            iHashCode2 = vSWatermark2.hashCode();
                        }
                        this.LJI = iHashCode2;
                        C922760a0l c922760a0l = this.LJFF;
                        if (c922760a0l != null) {
                            ViewParent parent = c922760a0l.getParent();
                            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                            }
                            this.LJFF = null;
                        }
                        EpisodeExtraInfo episodeExtraInfoLIZLLL3 = LIZLLL();
                        if (episodeExtraInfoLIZLLL3 != null && (vSWatermark = episodeExtraInfoLIZLLL3.vsWatermark) != null && viewLJIIJ != null) {
                            TimonTransmit.android_view_View_post(viewLJIIJ, new Runnable() { // from class: X.0ZqW
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    AbstractC916380ZqT abstractC916380ZqT = this.a;
                                    if (abstractC916380ZqT.LJFF == null) {
                                        Context context2 = this.a.LIZ;
                                        if (context2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                                            context2 = null;
                                        }
                                        abstractC916380ZqT.LJFF = new C922760a0l(context2, vSWatermark, z, marginLayoutParams2.width, false);
                                        View view3 = viewLJIIJ;
                                        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
                                        ((ViewGroup) view3).addView(this.a.LJFF);
                                    }
                                    C922760a0l c922760a0l2 = this.a.LJFF;
                                    if (c922760a0l2 != null) {
                                        c922760a0l2.LJI(iLIZLLL, z);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (viewLJIIJ == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_post(viewLJIIJ, new Runnable() { // from class: X.0ZqX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C922760a0l c922760a0l2 = this.a.LJFF;
                            if (c922760a0l2 != null) {
                                c922760a0l2.LJI(iLIZLLL, z);
                            }
                        }
                    });
                }
            }
        }
    }

    public static void LJIJ(LiveGradientTextView liveGradientTextView, CharSequence charSequence) {
        if (liveGradientTextView == null) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            C915890Zpg.LIZLLL(liveGradientTextView);
        } else {
            C915890Zpg.LJFF(liveGradientTextView);
            liveGradientTextView.setGradientText(charSequence);
        }
    }

    public static void LJIIL(RemoteImageView remoteImageView, IImageModel iImageModel) {
        if (remoteImageView == null) {
            return;
        }
        if (iImageModel != null && iImageModel.isValid()) {
            C915890Zpg.LJFF(remoteImageView);
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(iImageModel.getUrls());
            urlModel.setUri(iImageModel.getUri());
            FrescoHelper.LJIIJJI(urlModel, remoteImageView);
            return;
        }
        C915890Zpg.LIZLLL(remoteImageView);
    }
}
