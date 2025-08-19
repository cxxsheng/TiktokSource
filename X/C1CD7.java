package X;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.ss.android.excitingvideo.BannerAdListener;
import com.ss.android.excitingvideo.BannerAdView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* renamed from: X.1CD7, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CD7<T extends BannerAdView> extends C1CDA<T> {
    public final AtomicBoolean LJFF;

    public abstract T LJIIIIZZ();

    @Override // X.C1CDA
    public final void LJ() {
        BannerAdView bannerAdView;
        if (this.LIZIZ == null || (bannerAdView = this.LIZJ) == null || bannerAdView.getVisibility() != 0 || !this.LJ) {
            return;
        }
        LJIIIZ(new InterfaceC2230891CDc() { // from class: X.1CDE
            @Override // X.InterfaceC2230891CDc
            public final void onSuccess(int i, int i2) throws JSONException {
                C1808370x3A.LIZLLL(this.LIZ.LIZIZ(), this.LIZ.LIZIZ.adUnitId, "onTimer");
                if (this.LIZ.LIZJ.getVisibility() == 0) {
                    this.LIZ.LIZJ.show();
                }
            }

            @Override // X.InterfaceC2230891CDc
            public final void LIZ(int i, int i2, String str, String str2) throws JSONException {
                C1808370x3A.LIZJ(this.LIZ.LIZIZ(), this.LIZ.LIZIZ.adUnitId, i, "onTimer", str2);
            }
        }, false);
    }

    @Override // X.C1CDA
    public final void LIZ() {
        ViewGroup viewGroup;
        if (this.LIZIZ != null && this.LIZJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addBannerView 回调");
            sb.append(this.LIZIZ);
            BdpLogger.d("GameBannerAd", StringBuilderCache.release(sb));
            C1CDB c1cdb = (C1CDB) this.LIZ;
            c1cdb.getClass();
            GameAdModel gameAdModel = this.LIZIZ;
            if (gameAdModel != null && c1cdb.d.get(gameAdModel.adUnitId) == this) {
                KeyEvent.Callback bannerAdContainer = c1cdb.b.getBannerAdContainer();
                if (bannerAdContainer == null && c1cdb.LIZIZ() != null) {
                    bannerAdContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c1cdb.LIZIZ().getWindow());
                }
                if ((bannerAdContainer instanceof ViewGroup) && (viewGroup = (ViewGroup) bannerAdContainer) != null) {
                    int childCount = viewGroup.getChildCount();
                    if (viewGroup == c1cdb.LJ() && c1cdb.a.b.isShowingVideoAd() && childCount > 0) {
                        viewGroup.addView(this.LIZJ, childCount - 1);
                    } else {
                        viewGroup.addView(this.LIZJ);
                    }
                }
            }
            ViewGroup.LayoutParams layoutParams = this.LIZJ.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                GameAdModel gameAdModel2 = this.LIZIZ;
                marginLayoutParams.leftMargin = gameAdModel2.left;
                marginLayoutParams.topMargin = gameAdModel2.top;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, layoutParams);
            this.LIZJ.setWidth(this.LIZIZ.width);
        }
    }

    public C1CD7(C1CDB c1cdb) {
        super(c1cdb);
        this.LJFF = new AtomicBoolean(false);
    }

    @Override // X.C1CDA
    public final void LIZJ(GameAdModel gameAdModel) {
        GameAdModel gameAdModel2 = this.LIZIZ;
        if (gameAdModel2 != null && this.LIZJ != null) {
            String str = gameAdModel.type;
            gameAdModel2.type = str;
            if (TextUtils.equals(str, "show")) {
                if (this.LIZJ.getVisibility() != 0) {
                    this.LIZJ.show();
                    LJFF();
                    return;
                }
                return;
            }
            if (TextUtils.equals(this.LIZIZ.type, "hide")) {
                if (this.LIZJ.getVisibility() == 0) {
                    this.LIZJ.hide();
                }
                TransmitHandler transmitHandler = this.LIZLLL;
                if (transmitHandler == null) {
                    return;
                }
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                return;
            }
            if (!TextUtils.equals(this.LIZIZ.type, "destroy")) {
                return;
            }
            LIZLLL(true);
            TransmitHandler transmitHandler2 = this.LIZLLL;
            if (transmitHandler2 == null) {
                return;
            }
            QmiHandler.removeCallbacksAndMessages2(transmitHandler2, null);
        }
    }

    @Override // X.C1CDA
    public final void LJI(GameAdModel gameAdModel) {
        BannerAdView bannerAdView;
        GameAdModel gameAdModel2 = this.LIZIZ;
        if (gameAdModel2 != null && (bannerAdView = this.LIZJ) != null) {
            gameAdModel2.left = gameAdModel.left;
            gameAdModel2.top = gameAdModel.top;
            ViewGroup.LayoutParams layoutParams = bannerAdView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                GameAdModel gameAdModel3 = this.LIZIZ;
                marginLayoutParams.leftMargin = gameAdModel3.left;
                marginLayoutParams.topMargin = gameAdModel3.top;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, layoutParams);
            }
            GameAdModel gameAdModel4 = this.LIZIZ;
            int i = gameAdModel4.width;
            int i2 = gameAdModel.width;
            if (i != i2) {
                gameAdModel4.width = i2;
                this.LIZJ.setWidth(i2);
                int[] iArrLJII = LJII(0, 0);
                GameAdModel gameAdModel5 = this.LIZIZ;
                gameAdModel5.width = iArrLJII[0];
                gameAdModel5.height = iArrLJII[1];
                ((C1CDB) this.LIZ).LJFF(gameAdModel5);
            }
        }
    }

    public final int[] LJII(int i, int i2) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int[] iArr = new int[2];
        BannerAdView bannerAdView = this.LIZJ;
        if (bannerAdView == null) {
            return iArr;
        }
        if (i > 0 && i2 > 0) {
            iArr[0] = i;
            iArr[1] = i2;
            return iArr;
        }
        if (i > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        if (i2 > 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        } else {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        bannerAdView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        iArr[0] = this.LIZJ.getMeasuredWidth();
        iArr[1] = this.LIZJ.getMeasuredHeight();
        return iArr;
    }

    public final void LJIIIZ(final InterfaceC2230891CDc interfaceC2230891CDc, boolean z) {
        String str;
        C2230881CDb c2230881CDb = new C2230881CDb();
        c2230881CDb.LIZ.setMpParamsDataMap(((AdContextService) LIZIZ().getService(AdContextService.class)).getMpParamsDataMap(this.LIZIZ.adUnitId));
        c2230881CDb.LIZ.setGroupId(((AdContextService) LIZIZ().getService(AdContextService.class)).getGroupId());
        c2230881CDb.LIZ.setCreatorId(LIZIZ().getAppInfo().getTtId());
        if (LIZIZ().getAppInfo().isGame()) {
            str = "game";
        } else {
            str = "applet";
        }
        c2230881CDb.LIZ.setAdFrom(str);
        c2230881CDb.LIZ.isNeedHide(z);
        this.LIZJ.createBannerAd(c2230881CDb.LIZ.build(), new BannerAdListener() { // from class: X.1CDO
            @Override // com.ss.android.excitingvideo.BannerAdListener
            public final void success(int i, int i2) {
                interfaceC2230891CDc.onSuccess(i, i2);
            }

            @Override // com.ss.android.excitingvideo.BannerAdListener
            public final void error(int i, String str2) {
                C1CDW c1cdwLIZIZ = C21556219Hp.LIZIZ(i, str2);
                interfaceC2230891CDc.LIZ(c1cdwLIZIZ.LIZIZ, c1cdwLIZIZ.LIZJ, c1cdwLIZIZ.LIZLLL, c1cdwLIZIZ.LJ);
            }
        });
    }
}
