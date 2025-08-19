package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.view.C2TextStyleLoader;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlowMethodExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommonPresenter;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997810bxo extends NearbyC2LiveCommonPresenter {
    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommonPresenter, X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final NearbyVideoAttribute.NearbyTags LJJIJ() {
        Aweme aweme;
        NearbyVideoAttribute nearbyVideoAttribute;
        NearbyVideoAttribute.GrouponExpressModule grouponExpressModule;
        List<NearbyVideoAttribute.NearbyTags> list;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData == null || (aweme = nearbyC2CardData.getAweme()) == null || (nearbyVideoAttribute = aweme.nearbyVideoAttribute) == null || (grouponExpressModule = nearbyVideoAttribute.grouponExpressModule) == null || (list = grouponExpressModule.c) == null) {
            return null;
        }
        return (NearbyVideoAttribute.NearbyTags) CollectionsKt___CollectionsKt.firstOrNull((List) list);
    }

    public final UrlModel LJJIIZI() {
        Aweme aweme;
        NearbyVideoAttribute nearbyVideoAttribute;
        List<NearbyVideoAttribute.NearbyTags> list;
        NearbyVideoAttribute.NearbyTags nearbyTags;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData == null || (aweme = nearbyC2CardData.getAweme()) == null || (nearbyVideoAttribute = aweme.nearbyVideoAttribute) == null || (list = nearbyVideoAttribute.nearbyTags) == null || (nearbyTags = (NearbyVideoAttribute.NearbyTags) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (grouponTagStruct = nearbyTags.e) == null) {
            return null;
        }
        return grouponTagStruct.a;
    }

    public final void LJJIJIIJI() {
        final SmartImageView smartImageView = this.o;
        if (smartImageView != null) {
            int iDp2px = DuxUnitExtensionKt.dp2px(2);
            smartImageView.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
            smartImageView.setBackgroundResource(R.drawable.__res_0x7f0849ce);
            smartImageView.setPlaceholderImage(R.drawable.__res_0x7f0849ee);
            smartImageView.setLayerType(2, null);
            Runnable runnable = new Runnable() { // from class: X.0bwU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.p.LIZLLL("c2_feed_live_card.webp", smartImageView, 0, 0, true, null);
                }
            };
            if (NearbyC2FeedSlowMethodExp.LIZ()) {
                ThreadPoolHelper.getIOExecutor().execute(runnable);
            } else {
                runnable.run();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommonPresenter, X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        String strLIZIZ;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct2;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct2;
        String str;
        Room roomLIZ;
        User owner;
        Object baseImageUrlModel;
        Room roomLIZ2;
        User owner2;
        ImageModel avatarThumb;
        List<String> urls;
        Room roomLIZ3;
        User owner3;
        ImageModel avatarThumb2;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct3;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(model, "model");
        SmartImageView smartImageView = this.q;
        if (smartImageView != null) {
            smartImageView.setImageResource(R.drawable.__res_0x7f0849ed);
            NearbyVideoAttribute.NearbyTags nearbyTagsLJJIJ = LJJIJ();
            if (nearbyTagsLJJIJ != null && (grouponTagStruct3 = nearbyTagsLJJIJ.e) != null && (urlModel = grouponTagStruct3.a) != null) {
                NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                baseImageUrlModel = NearbyFeedPreloadManager.LJIIIIZZ(urlModel);
            } else {
                Aweme awemeLJJI = LJJI();
                if (awemeLJJI != null && (roomLIZ2 = AwemeUtilsKt.LIZ(awemeLJJI)) != null && (owner2 = roomLIZ2.getOwner()) != null && (avatarThumb = owner2.getAvatarThumb()) != null && (urls = avatarThumb.getUrls()) != null) {
                    baseImageUrlModel = new BaseImageUrlModel(urls);
                } else {
                    baseImageUrlModel = null;
                }
            }
            Aweme awemeLJJI2 = LJJI();
            if (awemeLJJI2 != null && (roomLIZ3 = AwemeUtilsKt.LIZ(awemeLJJI2)) != null && (owner3 = roomLIZ3.getOwner()) != null && (avatarThumb2 = owner3.getAvatarThumb()) != null && avatarThumb2.getUrls() != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(baseImageUrlModel);
                lightenImageRequestBuilderLoad.into(this.q);
                lightenImageRequestBuilderLoad.display();
            }
            C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.c.getPageType());
            if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJ()) {
                RoundingParams roundingParams = smartImageView.getHierarchy().getRoundingParams();
                if (roundingParams != null) {
                    roundingParams.setBorderWidth(DuxUnitExtensionKt.dp2px(0.5f));
                }
                RoundingParams roundingParams2 = smartImageView.getHierarchy().getRoundingParams();
                if (roundingParams2 != null) {
                    roundingParams2.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1618231F"));
                }
            } else {
                RoundingParams roundingParams3 = smartImageView.getHierarchy().getRoundingParams();
                if (roundingParams3 != null) {
                    roundingParams3.setBorderWidth(0.0f);
                }
            }
        }
        DuxTextView duxTextView = this.r;
        if (duxTextView != null) {
            duxTextView.setText("");
            Aweme awemeLJJI3 = LJJI();
            if (awemeLJJI3 != null && (roomLIZ = AwemeUtilsKt.LIZ(awemeLJJI3)) != null && (owner = roomLIZ.getOwner()) != null) {
                com.ss.android.ugc.aweme.profile.model.User userLIZJ = C269030AZm.LIZJ(owner);
                Aweme awemeLJJI4 = LJJI();
                if (awemeLJJI4 != null) {
                    awemeLJJI4.setAuthor(userLIZJ);
                }
                Intrinsics.checkNotNull(userLIZJ);
                strLIZIZ = UserNameUtils.LIZIZ(userLIZJ, "");
            } else {
                strLIZIZ = null;
            }
            NearbyVideoAttribute.NearbyTags nearbyTagsLJJIJ2 = LJJIJ();
            if (nearbyTagsLJJIJ2 != null && (grouponTagStruct2 = nearbyTagsLJJIJ2.e) != null && (grouponTextStruct2 = grouponTagStruct2.b) != null && (str = grouponTextStruct2.a) != null) {
                strLIZIZ = str;
            }
            if (C1009520cGh.LIZ(strLIZIZ)) {
                duxTextView.setText(strLIZIZ);
            }
            NearbyVideoAttribute.NearbyTags nearbyTagsLJJIJ3 = LJJIJ();
            if (nearbyTagsLJJIJ3 != null && (grouponTagStruct = nearbyTagsLJJIJ3.e) != null) {
                grouponTextStruct = grouponTagStruct.b;
            } else {
                grouponTextStruct = null;
            }
            C2TextStyleLoader.LIZ(duxTextView, grouponTextStruct, AbstractC992160boh.LJIIIIZZ(this, R.color.__res_0x7f0614a4, false, null, 12), false, false);
        }
        if (LJJIIZI() != null) {
            SmartImageView smartImageView2 = this.o;
            if (smartImageView2 != null) {
                smartImageView2.setPadding(0, 0, 0, 0);
                smartImageView2.setBackgroundColor(0);
                UrlModel urlModelLJJIIZI = LJJIIZI();
                if (urlModelLJJIIZI != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(urlModelLJJIIZI));
                    lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.FIT_XY);
                    lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad2.into(smartImageView2);
                    lightenImageRequestBuilderLoad2.display(new C997980by5() { // from class: X.0by4
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                            this.LIZIZ.LJJIJIIJI();
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        LJJIJIIJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C997810bxo(AbstractC988070bi6 viewHolder, InterfaceC997190bwo nearbyC2VideoContext) {
        super(viewHolder, nearbyC2VideoContext);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(nearbyC2VideoContext, "nearbyC2VideoContext");
    }
}
