package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.commercialize.model.SearchAlbumParams;
import com.ss.android.ugc.aweme.commercialize.search.constant.CommercializeSearchConst$SearchImageJumpType;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Xpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865030Xpq extends C864940Xph {
    public AwemeRawAd h7;

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void G2() {
        super.G2();
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.InterfaceC873680Y9b
    public final void LJJLI() {
        onResume();
        G6();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void L2() throws JSONException {
        super.L2();
        Aweme aweme = this.b;
        if (aweme != null) {
            AwemeRawAdExtensions.LIZIZ(aweme);
        }
        this.h7 = AwemeRawAdExtensions.LIZIZ(this.b);
        throw null;
    }

    public final void G6() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yk4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xeh);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        KeepSurfaceTextureView keepSurfaceTextureView = this.o4;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final void n6() throws JSONException {
        Integer numValueOf;
        AwemeRawAd awemeRawAd = this.h7;
        if (awemeRawAd != null) {
            SearchAlbumParams searchAlbumParams = awemeRawAd.searchAlbumParams;
            if (searchAlbumParams != null) {
                numValueOf = Integer.valueOf(searchAlbumParams.getSearchAlbumDescClickStyle());
            } else {
                numValueOf = null;
            }
            int id = CommercializeSearchConst$SearchImageJumpType.JUMP_PIN_JIE_PAGE.getId();
            if (numValueOf != null && numValueOf.intValue() == id) {
                if (NoDoubleClickUtils.isDoubleClick(this.n4)) {
                    return;
                }
                this.y6 = "textinfo";
                K5(false, false);
            } else {
                this.y6 = "videoinfo";
                k4();
            }
            H6(0, MiPushMessage.KEY_TITLE);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void I3() throws JSONException {
        String str;
        Integer numValueOf;
        AwemeRawAd awemeRawAd = this.h7;
        if (awemeRawAd != null) {
            if (this.z6) {
                str = "blank";
            } else {
                str = "image";
            }
            SearchAlbumParams searchAlbumParams = awemeRawAd.searchAlbumParams;
            if (searchAlbumParams != null) {
                numValueOf = Integer.valueOf(searchAlbumParams.getSearchAlbumImageClickStyle());
            } else {
                numValueOf = null;
            }
            int id = CommercializeSearchConst$SearchImageJumpType.JUMP_PIN_JIE_PAGE.getId();
            if (numValueOf != null && numValueOf.intValue() == id) {
                if (NoDoubleClickUtils.isDoubleClick(this.n4)) {
                    return;
                }
                K5(false, false);
                y4("click_photo");
            } else {
                this.y6 = "videoinfo";
                k4();
            }
            H6(0, str);
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void G3(View view) {
        throw null;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void w3(View view) {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        throw null;
    }

    @Override // X.C864940Xph, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void i3(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        super.i3(root);
        C1167820gO1 c1167820gO1 = new C1167820gO1(root.getContext());
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_g_res_0x7f0aa502);
        viewStub.setLayoutInflater(c1167820gO1);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d3165);
        o2(12.0f, 0.0f, viewStub.inflate());
    }

    public final void H6(int i, String str) {
        int searchAlbumImageClickStyle;
        Integer numValueOf;
        boolean zEquals = TextUtils.equals(str, "image");
        AwemeRawAd awemeRawAd = this.h7;
        if (awemeRawAd != null) {
            boolean zAreEqual = Intrinsics.areEqual(str, MiPushMessage.KEY_TITLE);
            SearchAlbumParams searchAlbumParams = awemeRawAd.searchAlbumParams;
            if (zAreEqual) {
                if (searchAlbumParams != null) {
                    searchAlbumImageClickStyle = searchAlbumParams.getSearchAlbumDescClickStyle();
                    numValueOf = Integer.valueOf(searchAlbumImageClickStyle);
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        SearchAdDataUtils.INSTANCE.logAd(this.b, "otherclick", str, false, i, 0L, zEquals, true);
                        return;
                    }
                }
            } else if (searchAlbumParams != null) {
                searchAlbumImageClickStyle = searchAlbumParams.getSearchAlbumImageClickStyle();
                numValueOf = Integer.valueOf(searchAlbumImageClickStyle);
                if (numValueOf != null) {
                    SearchAdDataUtils.INSTANCE.logAd(this.b, "otherclick", str, false, i, 0L, zEquals, true);
                    return;
                }
            }
            SearchAdDataUtils searchAdDataUtils = SearchAdDataUtils.INSTANCE;
            searchAdDataUtils.logAd(this.b, "click", str, false, i, 0L, zEquals, true);
            searchAdDataUtils.logAd(this.b, "open_url_h5", str, false, i, 0L, zEquals, true);
        }
    }
}
