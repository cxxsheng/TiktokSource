package X;

import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.ChapterSeekBarDrawer;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.VideoAbstractSeekBarDrawer;
import com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0th7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679380th7 {
    public final IBaseListFragmentPanel LIZ;
    public final C1681400tkN LIZIZ;

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0tkN, com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1] */
    public C1679380th7(final C1671620tUb p, IBaseListFragmentPanel iBaseListFragmentPanel) {
        Intrinsics.checkNotNullParameter(p, "p");
        this.LIZ = iBaseListFragmentPanel;
        final IBaseListFragmentPanel iBaseListFragmentPanel2 = this.LIZ;
        ?? r4 = new VideoSeekBarControlV1(p, iBaseListFragmentPanel2) { // from class: X.0tkN
            public final String C3;
            public final VideoAbstractSeekBarDrawer G3;

            @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
            public final void onDestroy() {
                super.onDestroy();
                EventBusWrapper.unregister(this);
            }

            @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
            public final int LJIIJ() {
                if (NewHubbleHomePageSearchPlan.LIZ()) {
                    return 68;
                }
                Boolean boolValueOf = Boolean.valueOf(TextUtils.equals(this.C3, "compilation_play"));
                if (!IPadCommonServiceDelegate.INSTANCE.isPad() && Build.VERSION.SDK_INT == 27 && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    return 71;
                }
                return super.LJIIJ();
            }

            @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
            @Subscribe
            public void onPlayerControllerRenderFirstFrameEvent(C1681590tkg event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (Intrinsics.areEqual(this.T, event.LIZLLL)) {
                    super.onPlayerControllerRenderFirstFrameEvent(event);
                }
            }

            @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
            @Subscribe
            public void onPlayerControllerVideoStatusEvent(PlayerControllerVideoStatusEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (Intrinsics.areEqual(this.T, event.LIZLLL)) {
                    super.onPlayerControllerVideoStatusEvent(event);
                }
            }

            @Subscribe
            public final void onFullFeedFragmentPageStateChangeEvent(C1681550tkc event) {
                Intrinsics.checkNotNullParameter(event, "event");
                LJJJ(event.LIZIZ, event.LIZ, true);
                LJJIIJZLJL(event.LIZJ);
                VideoAbstractSeekBarDrawer videoAbstractSeekBarDrawer = this.G3;
                if (videoAbstractSeekBarDrawer != null) {
                    String str = event.LIZJ;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    videoAbstractSeekBarDrawer.LJFF = str;
                }
                ChapterSeekBarDrawer chapterSeekBarDrawer = this.y2;
                if (chapterSeekBarDrawer != null) {
                    String str2 = event.LIZJ;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    chapterSeekBarDrawer.LJFF = str2;
                }
                C1679780thl c1679780thlLJIJ = LJIJ();
                if (c1679780thlLJIJ != null) {
                    String str3 = event.LIZJ;
                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                    c1679780thlLJIJ.g = str3;
                }
            }

            @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
            @Subscribe
            public void onFullFeedVideoChangeEvent(C1681480tkV event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (Intrinsics.areEqual(this.T, event.LIZLLL)) {
                    super.onFullFeedVideoChangeEvent(event);
                    VideoAbstractSeekBarDrawer videoAbstractSeekBarDrawer = this.G3;
                    String str = "";
                    if (videoAbstractSeekBarDrawer != null) {
                        String str2 = event.LIZIZ;
                        if (str2 == null) {
                            str2 = "";
                        }
                        videoAbstractSeekBarDrawer.LJFF = str2;
                    }
                    ChapterSeekBarDrawer chapterSeekBarDrawer = this.y2;
                    if (chapterSeekBarDrawer != null) {
                        String str3 = event.LIZIZ;
                        if (str3 == null) {
                            str3 = "";
                        }
                        chapterSeekBarDrawer.LJFF = str3;
                    }
                    C1679780thl c1679780thlLJIJ = LJIJ();
                    if (c1679780thlLJIJ != null) {
                        String str4 = event.LIZIZ;
                        if (str4 != null) {
                            str = str4;
                        }
                        c1679780thlLJIJ.g = str;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                Fragment fragment;
                String eventType;
                super(p);
                Intrinsics.checkNotNullParameter(p, "p");
                String str = "";
                this.C3 = "";
                AObjectS170S0100000_33 aObjectS170S0100000_33 = new AObjectS170S0100000_33(this, 421);
                Context context = this.a.getContext();
                VideoAbstractSeekBarDrawer videoAbstractSeekBarDrawer = null;
                if ((context instanceof FragmentActivity) && context != null && C791500UuX.LIZ.LIZJ() != 1) {
                    videoAbstractSeekBarDrawer = new VideoAbstractSeekBarDrawer(this.a);
                }
                this.G3 = videoAbstractSeekBarDrawer;
                EventBusWrapper.register(this);
                LJJIIJ(iBaseListFragmentPanel2);
                if (iBaseListFragmentPanel2 != null && (eventType = iBaseListFragmentPanel2.getEventType()) != null) {
                    str = eventType;
                }
                this.C3 = str;
                if (videoAbstractSeekBarDrawer != null) {
                    videoAbstractSeekBarDrawer.LJFF = str;
                }
                if (iBaseListFragmentPanel2 != null && (fragment = iBaseListFragmentPanel2.getFragment()) != null) {
                    ((C809490ViS) new ViewModelProvider(fragment).get(C809490ViS.class)).a.observe(fragment, aObjectS170S0100000_33);
                }
            }
        };
        this.LIZIZ = r4;
        if (iBaseListFragmentPanel != null) {
            r4.onFullFeedVideoChangeEvent(new C1681480tkV(iBaseListFragmentPanel.getPageType(), iBaseListFragmentPanel.getCurrentAweme(), iBaseListFragmentPanel, iBaseListFragmentPanel.getEventType()));
        }
    }

    public final void LIZ(int i, String source) {
        VideoControl videoControl;
        Intrinsics.checkNotNullParameter(source, "source");
        if (i == 0) {
            Aweme aweme = this.LIZIZ.E;
            if (aweme != null && (videoControl = aweme.getVideoControl()) != null && videoControl.showProgressBar == 1) {
                this.LIZIZ.a.LJIILIIL(i, source);
                return;
            }
            return;
        }
        this.LIZIZ.a.LJIILIIL(i, source);
    }
}
