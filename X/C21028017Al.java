package X;

import Y.AObjectS0S0601000_43;
import Y.AObjectS521S0100000_43;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.multianchor.feed.viewstate.FeedMultiPlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.feed.wm.FeedMultiWindowManager;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21028017Al {
    public final Function0<Unit> LIZ;
    public FeedMultiWindowManager LIZIZ;
    public C17AV LIZJ;
    public C17D6 LIZLLL;
    public FeedMultiPlayMode LJ;
    public C17DL LJFF;
    public Integer LJI;
    public Integer LJII;
    public final MutableLiveData<C17C4> LJIIIIZZ = new MutableLiveData<>();
    public IBattleTitleConfig LJIIIZ;
    public IBreakthroughConfig LJIIJ;
    public IBreakthroughInfo LJIIJJI;
    public List<? extends InterfaceC20899116ja> LJIIL;
    public Long LJIILIIL;
    public boolean LJIILJJIL;

    public final void LIZ() {
        FeedMultiWindowManager feedMultiWindowManager;
        AnonymousClass1702 anonymousClass1702 = AnonymousClass1702.LIZ;
        if ((!anonymousClass1702.LIZ().getFeedHubLoadEnable() || !anonymousClass1702.LIZ().getFeedNativeControl()) && (feedMultiWindowManager = this.LIZIZ) != null) {
            feedMultiWindowManager.LIZJ(null, true);
        }
    }

    public final void LIZIZ() {
        FrameLayout frameLayout;
        AnonymousClass1702 anonymousClass1702 = AnonymousClass1702.LIZ;
        if ((!anonymousClass1702.LIZ().getFeedHubLoadEnable() || !anonymousClass1702.LIZ().getFeedNativeControl()) && this.LJ == FeedMultiPlayMode.BREAK_THROUGH) {
            C17AV c17av = this.LIZJ;
            if (c17av != null) {
                frameLayout = c17av.LIZJ;
            } else {
                frameLayout = null;
            }
            FeedMultiWindowManager feedMultiWindowManager = this.LIZIZ;
            if (feedMultiWindowManager != null) {
                feedMultiWindowManager.LIZJ(frameLayout, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009d A[PHI: r6
      0x009d: PHI (r6v3 com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkViewState) = 
      (r6v1 com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkViewState)
      (r6v1 com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkViewState)
      (r6v5 com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkViewState)
     binds: [B:42:0x008a, B:44:0x0095, B:8:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r13 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r13.LIZ
            if (r0 == 0) goto L7
            r0.invoke()
        L7:
            X.17D6 r1 = r13.LIZLLL
            boolean r0 = r1 instanceof X.C17D5
            if (r0 == 0) goto L82
            com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkViewState r6 = com.bytedance.android.livesdk.link.model.IPreviewIMExtend.IMFeedPkViewState.PK
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.multianchor.feed.machine.state.FeedMultiState.PK"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.17D5 r1 = (X.C17D5) r1
            X.17Cq r0 = r1.LIZIZ
            if (r0 == 0) goto L9d
            X.16lQ r0 = r0.LIZLLL
        L1c:
            r12 = 1
            r8 = 0
            if (r0 == 0) goto L46
            com.bytedance.android.livesdk.link.model.IBattleConfigSetting r5 = r0.getBattleConfigSetting()
            if (r5 == 0) goto L46
            com.bytedance.android.livesdk.link.model.IVoteSetting r0 = r5.getVoteData()
            if (r0 == 0) goto L3c
            com.bytedance.android.livesdk.link.model.IVoteSetting r0 = r5.getVoteData()
            if (r0 == 0) goto L7f
            long r3 = r0.getVoteType()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L7f
        L3c:
            com.bytedance.android.livesdk.link.model.IBattleShellConfig r0 = r5.getShellConfig()
            if (r0 == 0) goto L73
            com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkPlayMode r2 = com.bytedance.android.livesdk.link.model.IPreviewIMExtend.IMFeedPkPlayMode.SHELLCONFIG
        L44:
            if (r2 != 0) goto L48
        L46:
            com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkPlayMode r2 = com.bytedance.android.livesdk.link.model.IPreviewIMExtend.IMFeedPkPlayMode.CONNECTION
        L48:
            androidx.lifecycle.MutableLiveData<X.17C4> r1 = r13.LJIIIIZZ
            X.17C4 r7 = new X.17C4
            java.lang.Integer r0 = r13.LJII
            if (r0 == 0) goto L54
            int r8 = r0.intValue()
        L54:
            int r0 = r6.ordinal()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            int r0 = r2.ordinal()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            r11 = 2131258525(0x7f086c9d, float:1.8133896E38)
            boolean r0 = r13.LJIILJJIL
            if (r0 != 0) goto L6c
            r12 = 2
        L6c:
            r7.<init>(r8, r9, r10, r11, r12)
            r1.setValue(r7)
            return
        L73:
            com.bytedance.android.livesdk.link.model.IBreakthroughConfig r0 = r5.getBreakthroughConfig()
            if (r0 == 0) goto L7c
            com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkPlayMode r2 = com.bytedance.android.livesdk.link.model.IPreviewIMExtend.IMFeedPkPlayMode.PVE
            goto L44
        L7c:
            com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkPlayMode r2 = com.bytedance.android.livesdk.link.model.IPreviewIMExtend.IMFeedPkPlayMode.PK
            goto L44
        L7f:
            com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkPlayMode r2 = com.bytedance.android.livesdk.link.model.IPreviewIMExtend.IMFeedPkPlayMode.VOTE
            goto L44
        L82:
            boolean r0 = r1 instanceof X.C17D4
            if (r0 == 0) goto L9a
            com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkViewState r6 = com.bytedance.android.livesdk.link.model.IPreviewIMExtend.IMFeedPkViewState.PENAL
        L88:
            boolean r0 = r1 instanceof X.C17D4
            if (r0 == 0) goto L9d
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.multianchor.feed.machine.state.FeedMultiState.PENAL"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.17D4 r1 = (X.C17D4) r1
            X.17Cz r0 = r1.LIZIZ
            if (r0 == 0) goto L9d
            X.16lQ r0 = r0.LIZJ
            goto L1c
        L9a:
            com.bytedance.android.livesdk.link.model.IPreviewIMExtend$IMFeedPkViewState r6 = com.bytedance.android.livesdk.link.model.IPreviewIMExtend.IMFeedPkViewState.LINK
            goto L88
        L9d:
            r0 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21028017Al.LIZLLL():void");
    }

    public C21028017Al(AObjectS521S0100000_43 aObjectS521S0100000_43) {
        this.LIZ = aObjectS521S0100000_43;
        Intrinsics.checkNotNullParameter(C21031317Bs.LIZJ, "<this>");
        C20982016wx.LJFF(new C21031317Bs(AnonymousClass1702.LIZ.LIZ().getDynamicOffset(), 0));
    }

    public final void LIZJ(int i) {
        String str;
        C172B c172b;
        C17NE<?> c17neM8;
        Integer num = this.LJII;
        IBattleTitleConfig iBattleTitleConfig = this.LJIIIZ;
        IBreakthroughConfig iBreakthroughConfig = this.LJIIJ;
        IBreakthroughInfo iBreakthroughInfo = this.LJIIJJI;
        List<? extends InterfaceC20899116ja> list = this.LJIIL;
        C17AV c17av = this.LIZJ;
        if (c17av != null) {
            AObjectS0S0601000_43 aObjectS0S0601000_43 = new AObjectS0S0601000_43(this, i, iBreakthroughConfig, iBreakthroughInfo, list, iBattleTitleConfig, num, 1);
            C21027517Ag c21027517Ag = c17av.LJ;
            if (c21027517Ag != null) {
                C17D6 c17d6 = c21027517Ag.LIZIZ;
                aObjectS0S0601000_43.invoke(c21027517Ag);
                C17D6 c17d62 = c21027517Ag.LIZIZ;
                String str2 = null;
                if (c17d6 != null) {
                    str = c17d6.LIZ;
                } else {
                    str = null;
                }
                if (c17d62 != null) {
                    str2 = c17d62.LIZ;
                }
                if (!Intrinsics.areEqual(str, str2) && c17av.LJII && (c172b = c17av.LJIIIIZZ) != null) {
                    ViewGroup viewGroup = c172b.LIZ;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    }
                    C17MI c17mi = c172b.LIZJ;
                    if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                        c17neM8.load();
                    }
                    C17AT c17at = c172b.LIZIZ;
                    if (c17at != null) {
                        c17at.LIZ();
                    }
                }
            }
        }
    }
}
