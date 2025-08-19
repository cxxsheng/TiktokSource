package X;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.FeedLiveShareConstants$FeedShareRequestActionType;
import com.ss.android.ugc.aweme.feedliveshare.api.callback.TrackingTouchStatus;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.operators.FeedShareReplaceRequestParams;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.146w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202543146w implements InterfaceC2230608hp {
    public final /* synthetic */ FeedShareFragment LIZ;

    @Override // X.InterfaceC2230608hp
    public final void LIZIZ() {
        this.LIZ.TV().LLZL();
    }

    public final boolean LIZLLL() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 == null || !anonymousClass1478.LJIIZILJ()) {
            return false;
        }
        return true;
    }

    public final View LJ() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            return anonymousClass1478.getMicrophoneViewExternal();
        }
        return null;
    }

    public final void LJII() {
        FeedShareFragmentPanel feedShareFragmentPanelTV = this.LIZ.TV();
        DmtStatusView statusViewSafely = feedShareFragmentPanelTV.getStatusViewSafely(true);
        if (statusViewSafely != null) {
            statusViewSafely.setVisibility(0);
            statusViewSafely.showLoading();
            TimonTransmit.android_view_View_postDelayed(statusViewSafely, new RunnableC1354470lF4(feedShareFragmentPanelTV.T2), 5000L);
        }
    }

    public C202543146w(FeedShareFragment feedShareFragment) {
        this.LIZ = feedShareFragment;
    }

    @Override // X.InterfaceC2230608hp
    public final void updateTextureViewVisible(boolean z) {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            anonymousClass1478.updateTextureViewVisible(z);
        }
    }

    @Override // X.InterfaceC2230608hp
    public final void LIZ(boolean z) {
        BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
        if (bizMsgSynchronizer != null) {
            bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.valueOf(z), null, null, 6));
        }
    }

    @Override // X.InterfaceC2230608hp
    public final void LIZJ(TrackingTouchStatus status) {
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IPlayState playState;
        IPlayerManager iPlayerManager;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == TrackingTouchStatus.Start) {
            AnonymousClass1470 anonymousClass1470 = this.LIZ.z;
            if (anonymousClass1470 != null) {
                AnonymousClass1470.Yk1(anonymousClass1470, 1, 1);
                return;
            }
            return;
        }
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        IPlayerManager iPlayerManager2 = C1681600tkh.LIZ;
        if (iPlayerManager2 != null && (iSimPlayerLLIIJLIL = iPlayerManager2.LLIIJLIL()) != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null && playState.isPaused() && (iPlayerManager = C1681600tkh.LIZ) != null) {
            iPlayerManager.resumePlay();
        }
        AnonymousClass1470 anonymousClass14702 = this.LIZ.z;
        if (anonymousClass14702 == null) {
            return;
        }
        AnonymousClass1470.Yk1(anonymousClass14702, 1, 2);
    }

    public final void LJFF(int i, String str) {
        if (!TextUtils.equals(this.LIZ.TV().getCurrentAwemeId(), str)) {
            return;
        }
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        if (anonymousClass1477.LJIIIIZZ()) {
            int i2 = i + 1;
            Long lValueOf = null;
            if (this.LIZ.TV().getAdapter().getItems().size() > i2) {
                VerticalViewPager verticalViewPager = this.LIZ.TV().mViewPager;
                if (verticalViewPager != null) {
                    verticalViewPager.LJJIL(i2, false);
                }
                BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
                if (bizMsgSynchronizer != null) {
                    bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.TRUE, null, null, 6));
                    return;
                }
                return;
            }
            C10LS c10ls = new C10LS();
            FeedShareFragment feedShareFragment = this.LIZ;
            c10ls.LIZJ(AwemeListPanelParams.ShareFeedStreamType.RECOMMEND);
            String strUV = feedShareFragment.UV();
            if (strUV != null) {
                lValueOf = Long.valueOf(Long.parseLong(strUV));
            }
            c10ls.LJIIJJI = lValueOf;
            anonymousClass1477.LJIIL(c10ls);
        }
    }

    public final void LJI(Aweme aweme, Integer num, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && num != null) {
            List<Aweme> items = this.LIZ.TV().getAdapter().getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(((Aweme) it.next()).getAid());
            }
            int iIndexOf = arrayList.indexOf(str);
            if (iIndexOf >= 0) {
                C147H c147h = C147H.LIZ;
                this.LIZ.getClass();
                if (c147h.LLLIIIIL(AnonymousClass1477.d)) {
                    this.LIZ.ZV(String.valueOf(str), aweme, String.valueOf(str2), iIndexOf, num.intValue());
                } else {
                    EventBusWrapper.post(new C777350UUo(null, Integer.valueOf(FeedLiveShareConstants$FeedShareRequestActionType.REPLACE.getValue()), Long.valueOf(C147Q.LIZIZ()), GsonUtil.toJson(new FeedShareReplaceRequestParams(iIndexOf, String.valueOf(str), String.valueOf(str2), num.intValue())), 4));
                }
            }
        }
    }
}
