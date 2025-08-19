package X;

import Y.ACListenerS11S0101000_13;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.collection.CollectionCardImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.familiar.feed.api.PropReplaceService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;

/* renamed from: X.16Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20800316Kw extends BaseAdapter<C20800516Ky> {
    public String A;
    public final InterfaceC562820LvZ x;
    public View y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return super.getBasicItemCount();
    }

    public final boolean LLLLZIL() {
        if (this.y != null && super.getBasicItemCount() != 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return super.getItemCount() + (LLLLZIL() ? 1 : 0);
    }

    public C20800316Kw(C562810LvY c562810LvY) {
        this.x = c562810LvY;
    }

    public static void LLLLZLLIL(C20800416Kx c20800416Kx) {
        if (c20800416Kx == null) {
            return;
        }
        C16L0 c16l0 = (C16L0) c20800416Kx;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", c16l0.LJIILLIIL);
        eventMapBuilderNewBuilder.appendParam("_param_for_special", c16l0.LJIIZILJ);
        eventMapBuilderNewBuilder.appendParam("entrance_form", "solid_entrance");
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "collection");
        eventMapBuilderNewBuilder.appendParam("enter_position", "collection");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "mobMpShowEvent", "(Lcom/ss/android/ugc/aweme/collection/data/CollectionCardData$CollectionCardImageData;)V", "0");
    }

    public static void LLLLZLLLI(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("is_pic", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "mobShowEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (LLLLZIL() && i == 0) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        if (this.mShowFooter && i == getItemCount() - 1) {
            return Integer.MIN_VALUE;
        }
        if (LLLLZIL()) {
            i--;
        }
        if (((C20800516Ky) this.mItems.get(i)).LIZ == 0 || ((C20800516Ky) this.mItems.get(i)).LIZ == 7) {
            return 1;
        }
        return 0;
    }

    public static void LLLLZLL(C20800416Kx c20800416Kx) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c20800416Kx != null && !TextUtils.isEmpty(c20800416Kx.LJII)) {
            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, c20800416Kx.LJII);
            eventMapBuilderNewBuilder.appendParam("view_type", "ysz_movie_cell_see");
            eventMapBuilderNewBuilder.appendParam("page_name", "show_personal_collection");
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", "collection_entertainment");
        eventMapBuilderNewBuilder.appendParam("is_pic", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "mobMediumShowEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/collection/data/CollectionCardData$CollectionCardImageData;)V", "0");
    }

    public static void LLLZ(C20800416Kx c20800416Kx) {
        if (c20800416Kx == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "collection_bookshelf");
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "book");
        eventMapBuilderNewBuilder.appendParam("author_id", c20800416Kx.LJIILIIL);
        eventMapBuilderNewBuilder.appendParam("group_id", c20800416Kx.LJIILJJIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "setBookDetailEvent", "(Lcom/ss/android/ugc/aweme/collection/data/CollectionCardData$CollectionCardImageData;)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("is_novel", ProfileManager.VERSION);
        eventMapBuilderNewBuilder2.appendParam("novel_id", c20800416Kx.LJIILJJIL);
        eventMapBuilderNewBuilder2.appendParam("book_id", c20800416Kx.LJIILJJIL);
        eventMapBuilderNewBuilder2.appendParam("book_name", c20800416Kx.LJIILL);
        eventMapBuilderNewBuilder2.appendParam("channel_id", "");
        eventMapBuilderNewBuilder2.appendParam("log_id", "");
        eventMapBuilderNewBuilder2.appendParam("duration", "");
        eventMapBuilderNewBuilder2.appendParam("module_name", "mine_tab_collect");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_book", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "setBookDetailEvent", "(Lcom/ss/android/ugc/aweme/collection/data/CollectionCardData$CollectionCardImageData;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        if (viewGroup == null) {
            return null;
        }
        if (i == Integer.MAX_VALUE && this.y != null) {
            final View view = this.y;
            return new RecyclerView.ViewHolder(view) { // from class: X.0kW2
            };
        }
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2a42, viewGroup, false);
        if (i == 0) {
            z = true;
        }
        return new C20800616Kz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, z);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C20800516Ky c20800516Ky;
        if (viewHolder instanceof C1326550kW2) {
            return;
        }
        if (LLLLZIL()) {
            i--;
        }
        if (i >= 0 && i < this.mItems.size()) {
            c20800516Ky = (C20800516Ky) this.mItems.get(i);
        } else {
            c20800516Ky = null;
        }
        C20800616Kz c20800616Kz = (C20800616Kz) viewHolder;
        int i2 = c20800516Ky.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20800616Kz.e, new ACListenerS11S0101000_13(i2, this, 1));
        c20800616Kz.d.setText(c20800516Ky.LIZJ);
        PropReplaceService.INSTANCE.replace(c20800616Kz.d, c20800516Ky.LIZJ);
        Drawable drawable = ContextCompat.getDrawable(c20800616Kz.itemView.getContext(), c20800516Ky.LIZIZ);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        c20800616Kz.d.setCompoundDrawables(drawable, null, null, null);
        if (i2 == 11) {
            LLLZ(c20800516Ky.LIZLLL);
            LLLZ(c20800516Ky.LJ);
            LLLZ(c20800516Ky.LJFF);
        }
        LLLZI(c20800616Kz.a, c20800516Ky.LIZLLL, i2);
        LLLZI(c20800616Kz.b, c20800516Ky.LJ, i2);
        LLLZI(c20800616Kz.c, c20800516Ky.LJFF, i2);
    }

    public final void LLLZI(CollectionCardImageView collectionCardImageView, C20800416Kx c20800416Kx, int i) {
        int i2;
        int i3;
        int i4;
        int iIntValue;
        String strLIZIZ;
        if (c20800416Kx == null) {
            collectionCardImageView.setVisibility(4);
            ViewUtils.LJ(collectionCardImageView.c);
            return;
        }
        collectionCardImageView.setVisibility(0);
        collectionCardImageView.setAwemeLikeCount(c20800416Kx.LJFF);
        collectionCardImageView.setStatusTag(c20800416Kx.LJII);
        collectionCardImageView.setTagType(c20800416Kx.LJIIIIZZ);
        boolean z = c20800416Kx.LIZLLL;
        ImageView imageView = collectionCardImageView.d;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        DmtTextView dmtTextView = collectionCardImageView.b;
        if (z) {
            i3 = 8;
        } else {
            i3 = 0;
        }
        dmtTextView.setVisibility(i3);
        boolean z2 = c20800416Kx.LJ;
        DmtTextView dmtTextView2 = collectionCardImageView.b;
        if (z2) {
            i4 = 8;
        } else {
            i4 = 0;
        }
        dmtTextView2.setVisibility(i4);
        collectionCardImageView.setAwemePrivacyStatus(c20800416Kx.LJIIL);
        collectionCardImageView.setSubTitles(c20800416Kx.LJI);
        Integer num = c20800416Kx.LJIIJ;
        if (num == null) {
            iIntValue = 0;
        } else {
            iIntValue = num.intValue();
        }
        BaseImageUrlModel baseImageUrlModel = c20800416Kx.LIZIZ;
        if (baseImageUrlModel != null) {
            if (collectionCardImageView.a != null) {
                if (((ArrayList) baseImageUrlModel.LIZ).size() != 0) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(baseImageUrlModel);
                    CircleOptions.Builder builder = new CircleOptions.Builder();
                    builder.cornersRadius(UnitUtils.dp2px(4.0d));
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(collectionCardImageView.a.getContext(), R.color.__res_0x7f0600f2);
                    float fDp2px = UnitUtils.dp2px(0.5d);
                    builder.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    builder.LIZIZ = fDp2px;
                    lightenImageRequestBuilderLoad.circle(builder.build());
                    ScaleType scaleType = ScaleType.CENTER_INSIDE;
                    lightenImageRequestBuilderLoad.LJIILL = iIntValue;
                    lightenImageRequestBuilderLoad.LJIJ = scaleType;
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.into(collectionCardImageView.a);
                    lightenImageRequestBuilderLoad.display();
                } else {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(iIntValue);
                    CircleOptions.Builder builder2 = new CircleOptions.Builder();
                    builder2.cornersRadius(UnitUtils.dp2px(4.0d));
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(collectionCardImageView.a.getContext(), R.color.__res_0x7f0600f2);
                    float fDp2px2 = UnitUtils.dp2px(0.5d);
                    builder2.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
                    builder2.LIZIZ = fDp2px2;
                    lightenImageRequestBuilderLoad2.circle(builder2.build());
                    lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_INSIDE);
                    lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad2.into(collectionCardImageView.a);
                    lightenImageRequestBuilderLoad2.display();
                }
            }
        } else {
            String str = c20800416Kx.LIZ;
            if (collectionCardImageView.a != null) {
                if (!TextUtils.isEmpty(str)) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(str);
                    CircleOptions.Builder builder3 = new CircleOptions.Builder();
                    builder3.cornersRadius(UnitUtils.dp2px(4.0d));
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(collectionCardImageView.a.getContext(), R.color.__res_0x7f0600f2);
                    float fDp2px3 = UnitUtils.dp2px(0.5d);
                    builder3.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
                    builder3.LIZIZ = fDp2px3;
                    lightenImageRequestBuilderLoad3.circle(builder3.build());
                    ScaleType scaleType2 = ScaleType.CENTER_INSIDE;
                    lightenImageRequestBuilderLoad3.LJIILL = iIntValue;
                    lightenImageRequestBuilderLoad3.LJIJ = scaleType2;
                    lightenImageRequestBuilderLoad3.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad3.into(collectionCardImageView.a);
                    lightenImageRequestBuilderLoad3.display();
                } else {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(iIntValue);
                    CircleOptions.Builder builder4 = new CircleOptions.Builder();
                    builder4.cornersRadius(UnitUtils.dp2px(4.0d));
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(collectionCardImageView.a.getContext(), R.color.__res_0x7f0600f2);
                    float fDp2px4 = UnitUtils.dp2px(0.5d);
                    builder4.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24;
                    builder4.LIZIZ = fDp2px4;
                    lightenImageRequestBuilderLoad4.circle(builder4.build());
                    lightenImageRequestBuilderLoad4.actualImageScaleType(ScaleType.CENTER_INSIDE);
                    lightenImageRequestBuilderLoad4.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad4.into(collectionCardImageView.a);
                    lightenImageRequestBuilderLoad4.display();
                }
            }
        }
        View.OnClickListener onClickListener = c20800416Kx.LJIIIZ;
        if (onClickListener != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(collectionCardImageView, onClickListener);
        }
        if (!this.z) {
            switch (i) {
                case 0:
                    Boolean bool = c20800416Kx.LIZJ;
                    if (bool != null) {
                        if (bool.booleanValue()) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "collection_video");
                            eventMapBuilderNewBuilder.appendParam("is_pic", 1);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "mobPhotoShowEvent", "(Ljava/lang/String;)V", "0");
                            break;
                        } else {
                            LLLLZLLLI("collection_video");
                            break;
                        }
                    }
                    break;
                case 1:
                    LLLLZLLLI("collection_compilation");
                    break;
                case 2:
                    Object obj = c20800416Kx.LJIIJJI;
                    String str2 = "";
                    if (!(obj instanceof C207535162w)) {
                        strLIZIZ = "";
                    } else {
                        strLIZIZ = ((C207535162w) obj).LIZIZ();
                    }
                    if ("navigation_panel".equals(this.A)) {
                        str2 = "click_navigation_panel";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("poi_id", strLIZIZ);
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "collection_poi");
                    eventMapBuilderNewBuilder2.appendParam("enter_method", str2);
                    eventMapBuilderNewBuilder2.appendParam("is_pic", 0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_personal_collection", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "com.ss.android.ugc.aweme.collection.CollectionCategoryCardAdapter", "mobPoiShowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    break;
                case 3:
                    LLLLZLLLI("collection_goods");
                    break;
                case 4:
                    LLLLZLLLI("collection_tag");
                    break;
                case 5:
                    LLLLZLLLI("collection_music");
                    break;
                case 6:
                    LLLLZLLLI("collection_prop");
                    break;
                case 7:
                    LLLLZLL(c20800416Kx);
                    break;
                case 8:
                    LLLLZLLLI("collection_micro");
                    LLLLZLLIL(c20800416Kx);
                    break;
                case 9:
                    LLLLZLLLI("collection_series");
                    break;
                case 10:
                    LLLLZLLLI("collection_cloud_game");
                    break;
                case 11:
                    LLLLZLLLI("collection_novel");
                    break;
            }
            return;
        }
        if (i == 7) {
            LLLLZLL(c20800416Kx);
        } else {
            if (i != 8) {
                return;
            }
            LLLLZLLIL(c20800416Kx);
        }
    }
}
