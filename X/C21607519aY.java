package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19aY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21607519aY extends C1348700l5l {
    public C21611419bB u;
    public final C1104530ejw v = new InterfaceC1350650l8u() { // from class: X.0ejw
        @Override // X.InterfaceC1350650l8u
        public boolean interceptClick(View view) {
            return false;
        }

        @Override // X.InterfaceC1350650l8u
        public boolean interceptLongClick(View view) {
            return false;
        }

        @Override // X.InterfaceC1350650l8u
        public void onClick() {
            CoinShareManagerServiceImpl.LJJIJLIJ().LJI();
        }

        @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
        public Map<String, Integer> providePriorityInfo() {
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
        public Map<String, String> providePrioritySceneInfo() {
            return new LinkedHashMap();
        }
    };

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        C1025120cfr c1025120cfr;
        InterfaceC1669210tQi interfaceC1669210tQiLIZ;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) != null) {
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1350650l8u.class, this.v);
        }
        CoinShareManagerServiceImpl.LJJIJLIJ().LJJIJ(null);
        this.u = null;
    }

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        InterfaceC1669210tQi interfaceC1669210tQiLIZ;
        super.mustBind(qModel, qUIManager);
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) != null) {
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1350650l8u.class, this.v);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.19bB] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.19ZW] */
    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        final Context context = getQContext().context();
        if (this.u == null) {
            ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
            if (iCoinShareManagerServiceLJJIJLIJ.LIZ() && iCoinShareManagerServiceLJJIJLIJ.LJIIJ()) {
                this.u = new Object() { // from class: X.19bB
                };
                final ?? r1 = new C19ZX() { // from class: X.19ZW
                    @Override // X.C19ZX
                    public final void LIZ(Drawable drawable) {
                        C1025120cfr c1025120cfr;
                        InterfaceC1669210tQi interfaceC1669210tQiLIZ;
                        C19ZV c19zv;
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        VideoItemParams videoItemParams2 = this.LIZ.g;
                        if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null && (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) != null && (c19zv = (C19ZV) interfaceC1669210tQiLIZ.getAbility(C19ZV.class)) != null) {
                            c19zv.LLLIIIL(drawable);
                        }
                    }
                };
                iCoinShareManagerServiceLJJIJLIJ.LJJIJ(new InterfaceC1104470ejq() { // from class: X.19aa
                    @Override // X.InterfaceC1104470ejq
                    public final void LJFF() {
                        C21607519aY c21607519aY = this.a;
                        if (c21607519aY.u != null) {
                            AsyncQuery targetQuery = c21607519aY.getQuery();
                            Aweme aweme = this.a.g.getAweme();
                            Intrinsics.checkNotNullParameter(targetQuery, "targetQuery");
                            ALog.i("CoinFeedShareItemViewReplacer", "backToShareOrigin");
                            int iLIZ = C1348650l5g.LIZ(aweme);
                            if (iLIZ > 0) {
                                targetQuery.LJIIJ(R.id.x37).LJIILIIL(iLIZ);
                            } else {
                                targetQuery.LJIIJ(R.id.x37).LJIILIIL(R.drawable.__res_0x7f084220);
                            }
                        }
                    }

                    @Override // X.InterfaceC1104470ejq
                    public final void LJIIZILJ(String feedUrl) {
                        Intrinsics.checkNotNullParameter(feedUrl, "feedUrl");
                        C21607519aY c21607519aY = this.a;
                        if (c21607519aY.u != null) {
                            Context mContext = context;
                            AsyncQuery targetQuery = c21607519aY.getQuery();
                            C19ZX feedShareReplacerCallback = r1;
                            Intrinsics.checkNotNullParameter(mContext, "mContext");
                            Intrinsics.checkNotNullParameter(targetQuery, "targetQuery");
                            Intrinsics.checkNotNullParameter(feedShareReplacerCallback, "feedShareReplacerCallback");
                            ALog.i("CoinFeedShareItemViewReplacer", "startReplaceShare");
                            Drawable drawableLJIJ = CoinShareManagerServiceImpl.LJJIJLIJ().LJIJ();
                            if (drawableLJIJ != null) {
                                feedShareReplacerCallback.LIZ(drawableLJIJ);
                            }
                        }
                    }
                });
            }
        }
    }
}
