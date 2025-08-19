package X;

import Y.AObserverS238S0100000_4;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.MonitorScrollFrameLayout;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2205208dj extends C818150VwQ {
    public final MonitorScrollFrameLayout a;

    public C2205208dj(MonitorScrollFrameLayout mRootView) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.a = mRootView;
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && videoItemParams.getAweme() != null && this.videoItemParams.getAweme().isAwemeFromXiGua()) {
            this.a.setMCallback(new InterfaceC1667250tNY() { // from class: X.08di
                @Override // X.InterfaceC1667250tNY
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1667250tNY
                public final void LIZ() {
                    Aweme aweme;
                    String str;
                    Aweme aweme2;
                    Aweme aweme3;
                    MixStruct mixInfo;
                    boolean z = true;
                    int intValue = ABManager.getInstance().getIntValue(true, "xiguaVideo_slideToPersonal", 31744, 0);
                    if ((intValue == 1 || intValue == 1) && (aweme = this.LIZ.videoItemParams.getAweme()) != null && aweme.isAwemeFromXiGua()) {
                        C562730LvQ c562730LvQ = C1994307ko.b;
                        Context context = this.LIZ.getQContext().context();
                        c562730LvQ.getClass();
                        String searchKeyword = C562730LvQ.LIZ(context).getSearchKeyword();
                        VideoItemParams videoItemParams2 = this.LIZ.videoItemParams;
                        if (videoItemParams2 == null || (aweme3 = videoItemParams2.getAweme()) == null || (mixInfo = aweme3.getMixInfo()) == null || mixInfo.mixType != 7) {
                            z = false;
                        }
                        String aid = null;
                        if (z) {
                            str = "swipe";
                        } else {
                            str = null;
                        }
                        Context context2 = this.LIZ.getView().getContext();
                        String eventType = this.LIZ.videoItemParams.getEventType();
                        VideoItemParams videoItemParams3 = this.LIZ.videoItemParams;
                        if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
                            aid = aweme2.getAid();
                        }
                        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(context2, eventType, aid);
                        Aweme aweme4 = this.LIZ.videoItemParams.getAweme();
                        String eventType2 = this.LIZ.videoItemParams.getEventType();
                        if (eventType2 == null) {
                            eventType2 = "";
                        }
                        C0YRL.LIZIZ(searchKeyword, aweme4, eventType2, this.LIZ.getQContext().context(), Integer.valueOf(this.LIZ.videoItemParams.LJIJ()), "slide_left", str, interfaceC1067450dm8LIZIZ);
                    }
                }
            });
            QContext qContext = getQContext();
            C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNull(c1025120cfr);
            ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, c1025120cfr)).b.observe(getQContext().lifecycleOwner(), new AObserverS238S0100000_4(this, 44));
        }
    }
}
