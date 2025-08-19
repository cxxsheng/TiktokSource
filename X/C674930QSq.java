package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcelable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter;
import com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QSq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674930QSq extends CutSameVideoImageMixedAdapter.CutSameVideoImageMixedViewHolder {

    /* renamed from: t, reason: collision with root package name */
    public final Context f2025t;
    public final /* synthetic */ PixelPlasticVideoImageMixedAdapter u;

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder
    public final void k2(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder
    public final void j2(final MyMediaModel myMediaModel, final int i) {
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout != null) {
            final PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter = this.u;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0QSs
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view) {
                    String str;
                    String str2;
                    ShortVideoContext shortVideoContext;
                    PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter2 = pixelPlasticVideoImageMixedAdapter;
                    MyMediaModel myMediaModel2 = myMediaModel;
                    pixelPlasticVideoImageMixedAdapter2.getClass();
                    if (myMediaModel2 != null && myMediaModel2.getType() == 7) {
                        PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter3 = pixelPlasticVideoImageMixedAdapter;
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(pixelPlasticVideoImageMixedAdapter3.n, "//tools/ai_creation/lora/multi/portrait/switch");
                        smartRouteBuildRoute.withParam("force_dark", false);
                        AvAlbumModel avAlbumModel = pixelPlasticVideoImageMixedAdapter3.r;
                        ShortVideoContext shortVideoContext2 = null;
                        if (avAlbumModel != null) {
                            str = avAlbumModel.d;
                        } else {
                            str = null;
                        }
                        smartRouteBuildRoute.withParam("enter_from", str);
                        AvAlbumModel avAlbumModel2 = pixelPlasticVideoImageMixedAdapter3.r;
                        if (avAlbumModel2 != null) {
                            str2 = avAlbumModel2.c;
                        } else {
                            str2 = null;
                        }
                        smartRouteBuildRoute.withParam("shoot_way", str2);
                        smartRouteBuildRoute.withParam("ai_entrance", "album_change_role");
                        AiPortraitModelListResponse aiPortraitModelListResponse = pixelPlasticVideoImageMixedAdapter3.u;
                        if (!(aiPortraitModelListResponse instanceof Parcelable)) {
                            aiPortraitModelListResponse = null;
                        }
                        smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponse);
                        AvAlbumModel avAlbumModel3 = pixelPlasticVideoImageMixedAdapter3.r;
                        if (avAlbumModel3 != null) {
                            shortVideoContext = avAlbumModel3.b;
                        } else {
                            shortVideoContext = null;
                        }
                        if (shortVideoContext instanceof Parcelable) {
                            shortVideoContext2 = shortVideoContext;
                        }
                        smartRouteBuildRoute.withParam("key_short_video_context", shortVideoContext2);
                        smartRouteBuildRoute.open();
                        return;
                    }
                    PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter4 = pixelPlasticVideoImageMixedAdapter;
                    MyMediaModel myMediaModel3 = myMediaModel;
                    pixelPlasticVideoImageMixedAdapter4.getClass();
                    if (PixelPlasticVideoImageMixedAdapter.LLLZIIL(myMediaModel3)) {
                        PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter5 = pixelPlasticVideoImageMixedAdapter;
                        int i2 = pixelPlasticVideoImageMixedAdapter5.i;
                        pixelPlasticVideoImageMixedAdapter5.i = i;
                        if (i2 >= 0 && i2 < pixelPlasticVideoImageMixedAdapter5.e.size()) {
                            pixelPlasticVideoImageMixedAdapter.notifyItemChanged(i2);
                        }
                        pixelPlasticVideoImageMixedAdapter.notifyItemChanged(i);
                        pixelPlasticVideoImageMixedAdapter.p.invoke(Integer.valueOf(i));
                        return;
                    }
                    MyMediaModel myMediaModel4 = myMediaModel;
                    if (myMediaModel4 != null) {
                        myMediaModel4.c = i;
                    }
                    C0QO0 c0qo0 = pixelPlasticVideoImageMixedAdapter.c;
                    if (c0qo0 == null) {
                        return;
                    }
                    c0qo0.LIZIZ(myMediaModel4, view);
                }
            });
        }
    }

    public final void m2(boolean z, boolean z2) {
        int i;
        ImageView imageViewI2 = i2();
        if (imageViewI2 != null) {
            if (z) {
                imageViewI2.setVisibility(0);
                MyMediaModel myMediaModel = this.n;
                if (myMediaModel != null && i2() != null && myMediaModel.isLivePhotoType()) {
                    if (z2) {
                        i = R.drawable.__res_0x7f0803f7;
                    } else {
                        i = R.drawable.__res_0x7f0803f6;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
                    ImageView imageViewI22 = i2();
                    Intrinsics.checkNotNull(imageViewI22, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
                    lightenImageRequestBuilderLoad.into((SmartImageView) imageViewI22);
                    lightenImageRequestBuilderLoad.display();
                    return;
                }
                return;
            }
            imageViewI2.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C674930QSq(PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter, ViewGroup parent) {
        super(pixelPlasticVideoImageMixedAdapter, parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.u = pixelPlasticVideoImageMixedAdapter;
        Context context = parent.getContext();
        this.f2025t = context;
        View view = (View) this.f8596m.getValue();
        if (view != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setGradientType(0);
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            float fApplyDimension = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, fApplyDimension, fApplyDimension, 0.0f, 0.0f, fApplyDimension, fApplyDimension});
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060779));
            view.setBackground(gradientDrawable);
        }
        View view2 = (View) this.k.getValue();
        if (view2 != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setGradientType(0);
            gradientDrawable2.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            float fApplyDimension2 = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            gradientDrawable2.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2});
            gradientDrawable2.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.transparent), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060779)});
            view2.setBackground(gradientDrawable2);
        }
    }

    @Override // com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter.CutSameVideoImageMixedViewHolder
    public final void l2(MyMediaModel myMediaModel, CutSameVideoImageMixedAdapter.CutSameVideoImageMixedViewHolder holder, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (myMediaModel != null) {
            this.n = myMediaModel;
        }
        super.l2(myMediaModel, holder, i);
        this.u.LLLLZ(this.a, 0);
        this.u.getClass();
        if (myMediaModel != null && myMediaModel.getType() == 7) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.u.LLLLZ(this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f2025t, R.color.__res_0x7f06077b));
            View view = (View) this.k.getValue();
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = (View) this.l.getValue();
            if (view2 != null) {
                view2.setVisibility(0);
            }
            this.b.setVisibility(8);
            this.f.setVisibility(8);
            this.g.setVisibility(8);
            TextView textView = this.d;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        this.u.getClass();
        if (PixelPlasticVideoImageMixedAdapter.LLLZIIL(myMediaModel)) {
            View view3 = (View) this.k.getValue();
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = (View) this.l.getValue();
            if (view4 != null) {
                view4.setVisibility(8);
            }
            this.c.setVisibility(8);
            return;
        }
        View view5 = (View) this.k.getValue();
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = (View) this.l.getValue();
        if (view6 != null) {
            view6.setVisibility(8);
        }
        this.c.setVisibility(0);
        this.b.setVisibility(0);
        this.b.setTextColor(-1);
    }
}
