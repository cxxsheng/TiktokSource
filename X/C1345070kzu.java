package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.tools.utils.UIUtils;

/* renamed from: X.0kzu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345070kzu extends BaseAdapter<Music> {
    public RecyclerView x;
    public final InterfaceC1345100kzx y;

    public C1345070kzu(InterfaceC1345100kzx interfaceC1345100kzx) {
        this.y = interfaceC1345100kzx;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.x = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
        if (viewHolder instanceof C1345080kzv) {
            ((C1345080kzv) viewHolder).s.LIZIZ();
        }
    }

    public final void LLLLZIL(int i, boolean z) {
        RecyclerView recyclerView = this.x;
        if (recyclerView != null) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            if (viewHolderFindViewHolderForAdapterPosition instanceof C1345080kzv) {
                ((C1345080kzv) viewHolderFindViewHolderForAdapterPosition).i2(z, true);
            } else {
                notifyItemChanged(i);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        return new C1345080kzv(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3300, viewGroup, false), this.y);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        boolean z;
        String str;
        int i2;
        String authorName;
        RoundingParams roundingParams;
        Music music = (Music) this.mItems.get(i);
        final C1345080kzv c1345080kzv = (C1345080kzv) viewHolder;
        if (i == this.y.getSelectedPosition() && this.y.isPlaying().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (music == null) {
            c1345080kzv.getClass();
            return;
        }
        c1345080kzv.y = music;
        if (music.getCoverMedium() != null && music.getCoverMedium().getUrlList() != null && music.getCoverMedium().getUrlList().size() > 0) {
            str = c1345080kzv.y.getCoverMedium().getUrlList().get(0);
        } else if (music.getCoverThumb() != null && music.getCoverThumb().getUrlList() != null && music.getCoverThumb().getUrlList().size() > 0) {
            str = c1345080kzv.y.getCoverThumb().getUrlList().get(0);
        } else if (music.getCoverLarge() != null && music.getCoverLarge().getUrlList() != null && music.getCoverLarge().getUrlList().size() > 0) {
            str = c1345080kzv.y.getCoverLarge().getUrlList().get(0);
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            FrescoHelper.bindDrawableResource(c1345080kzv.f, R.drawable.__res_0x7f085853);
        } else {
            c1345080kzv.g.setVisibility(4);
            if (c1345080kzv.y.maskCover == 1) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.with(c1345080kzv.x);
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0kzb
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        c1345080kzv.g.setVisibility(0);
                        if (bitmap == null) {
                            return;
                        }
                        int measuredWidth = c1345080kzv.g.getMeasuredWidth();
                        if (measuredWidth == 0) {
                            measuredWidth = (int) UIUtils.dip2Px(34.0f);
                        }
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, measuredWidth, measuredWidth, true);
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(measuredWidth, measuredWidth, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        Paint paint = new Paint();
                        paint.setAntiAlias(true);
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint.setShader(new BitmapShader(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, tileMode, tileMode));
                        float f = measuredWidth / 2.0f;
                        canvas.drawCircle(f, f, f, paint);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 0.0f, 0.0f, paint);
                        c1345080kzv.g.setImageDrawable(C2293861Ejl.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                        c1345080kzv.g.setVisibility(0);
                        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
                        FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
                        int iLJI = C2255171D8m.LIZ.LJI(bitmap);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setGradientType(0);
                        gradientDrawable.setColor(iLJI);
                        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                        gradientDrawable.setShape(0);
                        gradientDrawable.setCornerRadius((int) UIUtils.dip2Px(8.0f));
                        c1345080kzv.f.setImageDrawable(gradientDrawable);
                    }
                });
            } else {
                FrescoHelper.bindImage(c1345080kzv.f, str);
            }
        }
        RemoteImageView remoteImageView = c1345080kzv.f;
        Context context = c1345080kzv.x;
        if (z) {
            i2 = R.string.__res_0x7f1115c6;
        } else {
            i2 = R.string.__res_0x7f1115c7;
        }
        remoteImageView.setContentDescription(context.getString(i2));
        if (music.getMatchedPGCSoundInfo() != null && !TextUtils.isEmpty(music.getMatchedPGCSoundInfo().getShowInfo())) {
            c1345080kzv.e.setText(music.getMatchedPGCSoundInfo().getShowInfo());
            c1345080kzv.d.setText("");
        } else {
            TextView textView = c1345080kzv.d;
            if (TextUtils.isEmpty(c1345080kzv.y.getAuthorName())) {
                authorName = c1345080kzv.itemView.getResources().getString(R.string.__res_0x7f11b50e);
            } else {
                authorName = c1345080kzv.y.getAuthorName();
            }
            textView.setText(authorName);
            c1345080kzv.e.setText("");
        }
        c1345080kzv.a.setText(c1345080kzv.y.getMusicName());
        if (!TextUtils.isEmpty(c1345080kzv.y.getMusicName()) && (music.isOriginMusic() || music.isArtistMusic())) {
            c1345080kzv.c.setVisibility(0);
        } else {
            c1345080kzv.c.setVisibility(8);
        }
        c1345080kzv.b.setVisibility(8);
        C1344850kzY.LIZ(c1345080kzv.a, music, false);
        c1345080kzv.k.setText(MusicServiceV2Impl.LIZJ().LJJI(C2199621Aw9.LIZ(c1345080kzv.y)));
        LinearLayout linearLayout = c1345080kzv.i;
        if (linearLayout != null) {
            linearLayout.setMinimumHeight(0);
            c1345080kzv.i.setPadding(0, (int) UIUtils.dip2Px(8.0f), 0, (int) UIUtils.dip2Px(8.0f));
            c1345080kzv.i.setGravity(16);
        }
        TextView textView2 = c1345080kzv.d;
        if (textView2 != null) {
            ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = (int) UIUtils.dip2Px(2.0f);
                marginLayoutParams.setMarginEnd(0);
                marginLayoutParams.rightMargin = 0;
            }
        }
        TextView textView3 = c1345080kzv.k;
        if (textView3 != null) {
            ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = (int) UIUtils.dip2Px(2.0f);
                marginLayoutParams2.setMarginEnd(0);
                marginLayoutParams2.rightMargin = 0;
            }
        }
        TextView textView4 = c1345080kzv.e;
        if (textView4 != null) {
            ViewGroup.LayoutParams layoutParams3 = textView4.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.topMargin = (int) UIUtils.dip2Px(2.0f);
                marginLayoutParams3.setMarginEnd(0);
                marginLayoutParams3.rightMargin = 0;
            }
        }
        ImageView imageView = c1345080kzv.n;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams4 = imageView.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = (int) UIUtils.dip2Px(0.0f);
            }
        }
        TextView textView5 = c1345080kzv.a;
        if (textView5 != null) {
            ViewGroup.LayoutParams layoutParams5 = textView5.getLayoutParams();
            if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams5;
                marginLayoutParams4.setMarginEnd(0);
                marginLayoutParams4.rightMargin = 0;
            }
        }
        RemoteImageView remoteImageView2 = c1345080kzv.f;
        if (remoteImageView2 != null && (roundingParams = remoteImageView2.getHierarchy().getRoundingParams()) != null) {
            roundingParams.setCornersRadius((int) UIUtils.dip2Px(8.0f));
        }
        ImageView imageView2 = c1345080kzv.h;
        if (imageView2 != null) {
            imageView2.getLayoutParams().width = (int) UIUtils.dip2Px(40.0f);
            c1345080kzv.h.getLayoutParams().height = c1345080kzv.h.getLayoutParams().width;
        }
        ProgressBar progressBar = c1345080kzv.j;
        if (progressBar != null) {
            progressBar.getLayoutParams().width = (int) UIUtils.dip2Px(40.0f);
            c1345080kzv.j.getLayoutParams().height = c1345080kzv.j.getLayoutParams().width;
        }
        ImageView imageView3 = c1345080kzv.n;
        if (imageView3 != null) {
            imageView3.getLayoutParams().width = (int) UIUtils.dip2Px(44.0f);
            c1345080kzv.n.getLayoutParams().height = c1345080kzv.n.getLayoutParams().width;
        }
        TextView textView6 = c1345080kzv.a;
        if (textView6 != null) {
            textView6.setTypeface(null, 0);
            TextPaint paint = c1345080kzv.a.getPaint();
            if (paint != null) {
                paint.setFakeBoldText(true);
            }
        }
        if (c1345080kzv.itemView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) c1345080kzv.itemView.getLayoutParams()).setMargins(0, (int) UIUtils.dip2Px(4.0f), 0, (int) UIUtils.dip2Px(16.0f));
        }
        c1345080kzv.i.setMinimumHeight(0);
        c1345080kzv.i.setPadding(0, 0, 0, 0);
        c1345080kzv.p.getLayoutParams().width = -2;
        c1345080kzv.p.getLayoutParams().height = -2;
        c1345080kzv.f.getLayoutParams().width = (int) UIUtils.dip2Px(56.0f);
        c1345080kzv.f.getLayoutParams().height = (int) UIUtils.dip2Px(56.0f);
        c1345080kzv.g.getLayoutParams().width = (int) UIUtils.dip2Px(30.0f);
        c1345080kzv.g.getLayoutParams().height = (int) UIUtils.dip2Px(30.0f);
        RoundingParams roundingParams2 = c1345080kzv.f.getHierarchy().getRoundingParams();
        if (roundingParams2 != null) {
            roundingParams2.setCornersRadius((int) UIUtils.dip2Px(8.0f));
        }
        c1345080kzv.f.getHierarchy().setRoundingParams(roundingParams2);
        c1345080kzv.h.getLayoutParams().width = (int) UIUtils.dip2Px(24.0f);
        c1345080kzv.h.getLayoutParams().height = (int) UIUtils.dip2Px(24.0f);
        c1345080kzv.h.setPadding(0, 0, 0, 0);
        c1345080kzv.j.getLayoutParams().width = (int) UIUtils.dip2Px(24.0f);
        c1345080kzv.j.getLayoutParams().height = (int) UIUtils.dip2Px(24.0f);
        c1345080kzv.j.setPadding(0, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams6.gravity = 16;
        layoutParams6.leftMargin = (int) UIUtils.dip2Px(12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1345080kzv.q, layoutParams6);
        c1345080kzv.c.setVisibility(8);
        c1345080kzv.d.setVisibility(8);
        c1345080kzv.e.setVisibility(8);
        c1345080kzv.k.setVisibility(8);
        if (IExternalService.Companion.getOrDefault().abTestService().profileEffectTemplateTab()) {
            ((LinearLayout.LayoutParams) c1345080kzv.l.getLayoutParams()).leftMargin = (int) UIUtils.dip2Px(12.0f);
            c1345080kzv.f3246t.setVisibility(0);
            c1345080kzv.u.setVisibility(0);
            c1345080kzv.v.setVisibility(0);
            c1345080kzv.f3246t.setText(MusicServiceV2Impl.LIZJ().LJJI(C2199621Aw9.LIZ(c1345080kzv.y)));
            if (TextUtils.isEmpty(c1345080kzv.y.getAuthorName())) {
                c1345080kzv.v.setText(c1345080kzv.itemView.getResources().getString(R.string.__res_0x7f11b50e));
            } else {
                c1345080kzv.v.setText(c1345080kzv.y.getAuthorName());
            }
        } else {
            c1345080kzv.r.setVisibility(0);
            StringBuilder sb = new StringBuilder();
            sb.append(MusicServiceV2Impl.LIZJ().LJJI(C2199621Aw9.LIZ(c1345080kzv.y)));
            sb.append(" · ");
            if (TextUtils.isEmpty(c1345080kzv.y.getAuthorName())) {
                sb.append(c1345080kzv.itemView.getResources().getString(R.string.__res_0x7f11b50e));
            } else {
                sb.append(c1345080kzv.y.getAuthorName());
            }
            c1345080kzv.r.setText(sb.toString());
        }
        c1345080kzv.n.setVisibility(8);
        c1345080kzv.o.setVisibility(0);
        c1345080kzv.o.getLayoutParams().height = (int) UIUtils.dip2Px(28.0f);
        if (c1345080kzv.o.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) c1345080kzv.o.getLayoutParams()).setMarginEnd((int) UIUtils.dip2Px(16.0f));
        }
        c1345080kzv.o.setText("拍同款");
        c1345080kzv.o.setTypeface(Typeface.defaultFromStyle(1));
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.LIZLLL(56, c1345080kzv.f);
        profileLargeFontModeUtil.LIZLLL(30, c1345080kzv.g);
        profileLargeFontModeUtil.LIZLLL(24, c1345080kzv.h);
        profileLargeFontModeUtil.LIZLLL(24, c1345080kzv.j);
        profileLargeFontModeUtil.LIZLLL(16, c1345080kzv.s);
        c1345080kzv.o.getLayoutParams().width = ProfileLargeFontModeUtil.LJIIZILJ(68);
        c1345080kzv.o.getLayoutParams().height = ProfileLargeFontModeUtil.LJIIZILJ(28);
        c1345080kzv.n.getLayoutParams().width = ProfileLargeFontModeUtil.LJIIZILJ(12) + ((int) UIUtils.dip2Px(24.0f));
        c1345080kzv.n.getLayoutParams().height = ProfileLargeFontModeUtil.LJIIZILJ(12) + ((int) UIUtils.dip2Px(24.0f));
        c1345080kzv.i2(z, false);
        c1345080kzv.K1();
    }
}
