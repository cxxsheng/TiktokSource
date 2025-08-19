package X;

import Y.ACListenerS36S0200000_23;
import android.text.TextPaint;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponLargeCard;
import com.ss.android.ugc.aweme.feed.model.nearby.Product;
import com.ss.android.ugc.aweme.feed.model.nearby.ProductInfo;
import com.ss.android.ugc.aweme.feed.model.nearby.RoomInfo;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bwF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996840bwF extends AbstractC992160boh {
    public DuxTextView n;
    public DuxTextView o;
    public DuxTextView p;
    public DuxTextView q;
    public DuxTextView r;
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public View f2775t;
    public SmartImageView u;

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC992160boh
    public final void LJIJ() {
        super.LJIJ();
    }

    public final Aweme LJIJJ() {
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null) {
            return nearbyC2CardData.getAweme();
        }
        return null;
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988140biD
    public final void onViewDetachedFromWindow() {
        Aweme aweme;
        InterfaceC985000bd9 interfaceC985000bd9LIZ;
        super.onViewDetachedFromWindow();
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && aweme.isNearbyClientShow && (interfaceC985000bd9LIZ = C847603Ct.LIZIZ.LIZ(this.c.q0().LJI)) != null) {
            interfaceC985000bd9LIZ.cU(aweme);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C996840bwF(InterfaceC997190bwo nearbyC2VideoContext) {
        super(nearbyC2VideoContext);
        Intrinsics.checkNotNullParameter(nearbyC2VideoContext, "nearbyC2VideoContext");
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        TextPaint paint;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxk);
        this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_4_res_0x7f0a6613);
        this.u = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uso);
        this.p = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.urr);
        this.q = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.r = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.umx);
        this.s = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.umz);
        this.f2775t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cwp);
        DuxTextView duxTextView = this.s;
        if (duxTextView != null && (paint = duxTextView.getPaint()) != null) {
            paint.setFlags(16);
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        String title;
        boolean z;
        GrouponLargeCard grouponLargeCard;
        RoomInfo roomInfo;
        ProductInfo productInfo;
        String title2;
        Aweme awemeLJIJJ;
        GrouponLargeCard grouponLargeCard2;
        RoomInfo roomInfo2;
        ProductInfo productInfo2;
        List<Product> products;
        Product product;
        GrouponLargeCard grouponLargeCard3;
        RoomInfo roomInfo3;
        ProductInfo productInfo3;
        GrouponLargeCard grouponLargeCard4;
        RoomInfo roomInfo4;
        ProductInfo productInfo4;
        List<Product> products2;
        NearbyVideoAttribute nearbyVideoAttribute;
        List<NearbyVideoAttribute.NearbyTags> list;
        NearbyVideoAttribute.NearbyTags nearbyTags;
        Room roomLIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme awemeLJIJJ2 = LJIJJ();
        String title3 = null;
        if (awemeLJIJJ2 != null && (roomLIZ = AwemeUtilsKt.LIZ(awemeLJIJJ2)) != null) {
            title = roomLIZ.getTitle();
        } else {
            title = null;
        }
        if (title != null && title.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            DuxTextView duxTextView = this.n;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
        } else {
            DuxTextView duxTextView2 = this.n;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = this.n;
            if (duxTextView3 != null) {
                duxTextView3.setText(title);
            }
        }
        DuxTextView duxTextView4 = this.o;
        if (duxTextView4 != null) {
            duxTextView4.setVisibility(8);
        }
        Aweme awemeLJIJJ3 = LJIJJ();
        if (awemeLJIJJ3 != null && (nearbyVideoAttribute = awemeLJIJJ3.nearbyVideoAttribute) != null && (list = nearbyVideoAttribute.nearbyTags) != null && (nearbyTags = list.get(0)) != null && StringUtilsKt.isNonNullOrEmpty(nearbyTags.a)) {
            DuxTextView duxTextView5 = this.o;
            if (duxTextView5 != null) {
                duxTextView5.setText(nearbyTags.a);
            }
            DuxTextView duxTextView6 = this.o;
            if (duxTextView6 != null) {
                duxTextView6.setVisibility(0);
            }
        }
        Aweme awemeLJIJJ4 = LJIJJ();
        if (awemeLJIJJ4 != null && (grouponLargeCard = awemeLJIJJ4.grouponLargeCard) != null && (roomInfo = grouponLargeCard.getRoomInfo()) != null && (productInfo = roomInfo.getProductInfo()) != null && (title2 = productInfo.getTitle()) != null && title2.length() != 0 && (awemeLJIJJ = LJIJJ()) != null && (grouponLargeCard2 = awemeLJIJJ.grouponLargeCard) != null && (roomInfo2 = grouponLargeCard2.getRoomInfo()) != null && (productInfo2 = roomInfo2.getProductInfo()) != null && (products = productInfo2.getProducts()) != null && !products.isEmpty()) {
            Aweme awemeLJIJJ5 = LJIJJ();
            if (awemeLJIJJ5 != null && (grouponLargeCard4 = awemeLJIJJ5.grouponLargeCard) != null && (roomInfo4 = grouponLargeCard4.getRoomInfo()) != null && (productInfo4 = roomInfo4.getProductInfo()) != null && (products2 = productInfo4.getProducts()) != null) {
                product = products2.get(0);
            } else {
                product = null;
            }
            View view = this.f2775t;
            if (view != null) {
                view.setVisibility(0);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            Aweme awemeLJIJJ6 = LJIJJ();
            if (awemeLJIJJ6 != null && (grouponLargeCard3 = awemeLJIJJ6.grouponLargeCard) != null && (roomInfo3 = grouponLargeCard3.getRoomInfo()) != null && (productInfo3 = roomInfo3.getProductInfo()) != null) {
                title3 = productInfo3.getTitle();
            }
            sb.append(title3);
            String strRelease = StringBuilderCache.release(sb);
            DuxTextView duxTextView7 = this.q;
            if (duxTextView7 != null) {
                duxTextView7.setText(strRelease);
            }
            if (product != null) {
                DuxTextView duxTextView8 = this.p;
                if (duxTextView8 != null) {
                    duxTextView8.setText(product.getProductName());
                }
                DuxTextView duxTextView9 = this.r;
                if (duxTextView9 != null) {
                    duxTextView9.setText(product.getPrice());
                }
                DuxTextView duxTextView10 = this.s;
                if (duxTextView10 != null) {
                    duxTextView10.setText(product.getOriginPrice());
                }
                View view2 = this.f2775t;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS36S0200000_23(this, product, 4));
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(product.getCover().getUrlList()));
                lightenImageRequestBuilderLoad.resize((int) C085A.LIZIZ(87), (int) C085A.LIZIZ(87));
                lightenImageRequestBuilderLoad.into(this.u);
                lightenImageRequestBuilderLoad.display();
                return;
            }
            return;
        }
        View view3 = this.f2775t;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }
}
