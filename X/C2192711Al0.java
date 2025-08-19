package X;

import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS68S0210000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Al0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192711Al0 implements InterfaceC19814112Xo {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final /* synthetic */ FeedMusicPlaylistDetailFragment LJFF;

    @Override // X.InterfaceC19814112Xo
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC19814112Xo
    public final void LIZJ() {
        MusicLoggerUtil.LJJJJIZL(this.LIZJ, this.LIZLLL, this.LIZIZ, this.LIZ, DirectToLunaType.TOLUNA, this.LJFF.isFromShootGuide, 1, "", null, null, this.LJ, CameraPositionConfigMaxFrameSize.DEFAULT);
        FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment = this.LJFF;
        FeedMusicPlaylistDetailFragment.ClickArea clickArea = feedMusicPlaylistDetailFragment.lastClickArea;
        if (clickArea != null) {
            FeedMusicPlaylistDetailFragment.updateClickArea$default(feedMusicPlaylistDetailFragment, clickArea, false, 2, null);
        } else {
            FeedMusicPlaylistDetailFragment.updateClickArea$default(feedMusicPlaylistDetailFragment, FeedMusicPlaylistDetailFragment.ClickArea.DOWNLOAD, false, 2, null);
        }
        MusicLoggerUtil.LJJLIIIJLLLLLLLZ(this.LJFF.logDownloadParams, FeedMusicPlaylistDetailFragment.ClickArea.GUIDE_LUNA.getClickType(), 0, null, null, this.LJFF.mTechData);
        FeedMusicPlaylistDetailFragment.updateClickArea$default(this.LJFF, null, false, 2, null);
    }

    @Override // X.InterfaceC19814112Xo
    public final void LJ() {
        int i;
        GuideUseLunaScene guideUseLunaSceneLIZ;
        String str;
        boolean z;
        String str2;
        FeedMusicPlaylistDetailFragment.ClickArea clickArea = FeedMusicPlaylistDetailFragment.lastGuideClickArea;
        if (clickArea == null) {
            i = -1;
        } else {
            i = C2192781Al7.LIZ[clickArea.ordinal()];
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST);
            } else {
                guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_MORE);
            }
        } else {
            guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_SONG);
        }
        FeedMusicPlaylistDetailFragment.ClickArea clickArea2 = FeedMusicPlaylistDetailFragment.lastGuideClickArea;
        FeedMusicPlaylistDetailFragment.ClickArea clickArea3 = FeedMusicPlaylistDetailFragment.ClickArea.SONG;
        String str3 = null;
        if (clickArea2 == clickArea3) {
            str = FeedMusicPlaylistDetailFragment.lastMusicId;
        } else {
            str = null;
        }
        if (FeedMusicPlaylistDetailFragment.lastGuideClickArea == clickArea3) {
            str3 = FeedMusicPlaylistDetailFragment.lastMappingSongId;
        }
        String str4 = this.LIZ;
        String str5 = this.LIZIZ;
        String str6 = "";
        if (str == null) {
            str = "";
        }
        GuideUseLunaDialogScene.Companion.getClass();
        String value = GuideUseLunaDialogScene.PLAYLIST.getValue();
        FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment = this.LJFF;
        DiversionDialogTechData diversionDialogTechData = feedMusicPlaylistDetailFragment.mTechData;
        if (diversionDialogTechData != null && (str2 = diversionDialogTechData.a) != null) {
            str6 = str2;
        }
        C2193221Alp c2193221Alp = new C2193221Alp(str4, 0, str5, str, str6, value, feedMusicPlaylistDetailFragment.isFromShootGuide, 64);
        if (FeedMusicPlaylistDetailFragment.lastGuideClickArea == FeedMusicPlaylistDetailFragment.ClickArea.FAVOURITE) {
            z = true;
        } else {
            z = false;
        }
        GuideUseLunaUtils.LJIIIZ(guideUseLunaSceneLIZ, str4, c2193221Alp, str3, z, new ALambdaS68S0210000_46(true, this, this.LJFF, 2), true, null, 128);
    }

    public C2192711Al0(FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment) {
        this.LJFF = feedMusicPlaylistDetailFragment;
        this.LIZ = feedMusicPlaylistDetailFragment.mPlaylistId;
        this.LIZIZ = feedMusicPlaylistDetailFragment.mGroupId;
        this.LIZJ = feedMusicPlaylistDetailFragment.mEnterFrom;
        this.LIZLLL = feedMusicPlaylistDetailFragment.mEnterMethod;
        this.LJ = feedMusicPlaylistDetailFragment.mShowSource;
    }

    @Override // X.InterfaceC19814112Xo
    public final void LIZIZ(ILunaDownloadButton.DownloadState curState) {
        FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment;
        C2196311Aqo c2196311Aqo;
        String clickType;
        Intrinsics.checkNotNullParameter(curState, "curState");
        if (C12Y3.LIZ(curState) && (c2196311Aqo = (feedMusicPlaylistDetailFragment = this.LJFF).logDownloadParams) != null) {
            FeedMusicPlaylistDetailFragment.ClickArea clickArea = feedMusicPlaylistDetailFragment.lastClickArea;
            if (clickArea != null) {
                clickType = clickArea.getClickType();
            } else {
                clickType = null;
            }
            String strLJIIIZ = MusicLoggerUtil.LJIIIZ(clickType);
            if (strLJIIIZ == null) {
                strLJIIIZ = "btn";
            }
            c2196311Aqo.LJIIIIZZ = strLJIIIZ;
        }
    }

    @Override // X.InterfaceC19814112Xo
    public final void LIZ(Function0<Unit> function0) {
        MusicLoggerUtil.LJJJJIZL(this.LIZJ, this.LIZLLL, this.LIZIZ, this.LIZ, DirectToLunaType.TOLUNA, this.LJFF.isFromShootGuide, 1, "", DirectToLunaClickArea.INSTALL, null, this.LJ, 512);
        FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment = this.LJFF;
        FeedMusicPlaylistDetailFragment.ClickArea clickArea = feedMusicPlaylistDetailFragment.lastClickArea;
        if (clickArea != null) {
            FeedMusicPlaylistDetailFragment.updateClickArea$default(feedMusicPlaylistDetailFragment, clickArea, false, 2, null);
        } else {
            FeedMusicPlaylistDetailFragment.updateClickArea$default(feedMusicPlaylistDetailFragment, FeedMusicPlaylistDetailFragment.ClickArea.DOWNLOAD, false, 2, null);
        }
        function0.invoke();
        MusicLoggerUtil.LJJLIIIJLLLLLLLZ(this.LJFF.logDownloadParams, FeedMusicPlaylistDetailFragment.ClickArea.INSTALL.getClickType(), 0, null, null, this.LJFF.mTechData);
        FeedMusicPlaylistDetailFragment.updateClickArea$default(this.LJFF, null, false, 2, null);
    }

    @Override // X.InterfaceC19814112Xo
    public final void LJFF(Function0 function0, boolean z) {
        String str;
        C2196321Aqp c2196321Aqp;
        String str2 = this.LIZJ;
        String str3 = this.LIZLLL;
        String str4 = this.LIZIZ;
        String str5 = this.LIZ;
        DirectToLunaType directToLunaType = DirectToLunaType.TOLUNA;
        FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment = this.LJFF;
        MusicLoggerUtil.LJJJJIZL(str2, str3, str4, str5, directToLunaType, feedMusicPlaylistDetailFragment.isFromShootGuide, 1, "", null, null, feedMusicPlaylistDetailFragment.mShowSource, CameraPositionConfigMaxFrameSize.DEFAULT);
        FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment2 = this.LJFF;
        FeedMusicPlaylistDetailFragment.ClickArea clickArea = feedMusicPlaylistDetailFragment2.lastClickArea;
        if (clickArea != null) {
            FeedMusicPlaylistDetailFragment.updateClickArea$default(feedMusicPlaylistDetailFragment2, clickArea, false, 2, null);
        } else {
            FeedMusicPlaylistDetailFragment.updateClickArea$default(feedMusicPlaylistDetailFragment2, FeedMusicPlaylistDetailFragment.ClickArea.DOWNLOAD, false, 2, null);
        }
        if (z) {
            C12OV c12ovLJII = LunaDownloadUtils.LJII();
            C2196311Aqo c2196311Aqo = this.LJFF.logDownloadParams;
            if (c2196311Aqo != null && (c2196321Aqp = c2196311Aqo.LIZ) != null) {
                str = c2196321Aqp.LJIIJ;
            } else {
                str = null;
            }
            c12ovLJII.LIZJ = str;
        }
        function0.invoke();
        FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment3 = this.LJFF;
        MusicLoggerUtil.LJJLIIIJLLLLLLLZ(feedMusicPlaylistDetailFragment3.logDownloadParams, "download", 0, null, null, feedMusicPlaylistDetailFragment3.mTechData);
        FeedMusicPlaylistDetailFragment.updateClickArea$default(this.LJFF, null, false, 2, null);
    }
}
