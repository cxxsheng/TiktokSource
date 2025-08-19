package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.absettings.PopularRecommendImageExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchClickRecomOptExp;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.holder.ClickRecomCardImageShowMonitor;
import com.ss.android.ugc.aweme.search.abtest.experiment.ColorConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.DistanceConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.StyleConfig;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C885810YiG extends RecyclerView.Adapter<C885780YiD> {
    public RecomWordData a;
    public boolean b;
    public List<Word> c;
    public int d;
    public final String e;
    public boolean f;
    public ItemMobParam g;

    public String LLLLIL() {
        return this.e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.c.size();
    }

    public C885810YiG() {
        List<Word> listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
        this.c = listEmptyList;
        this.d = -1;
        this.e = "single";
    }

    public int LLLLJI(C885780YiD holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return (int) UIUtils.dip2Px(holder.itemView.getContext(), 328.0f);
    }

    public final void LLLLLJIL(List<Word> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.c = value;
        if (C885820YiH.LIZIZ()) {
            this.b = C885830YiI.LIZIZ(value);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        int iLIZ;
        StaggeredGridLayoutManager.LayoutParams layoutParams2;
        C885780YiD holder = (C885780YiD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        Integer numValueOf = null;
        if (C885820YiH.LIZJ()) {
            int i = holder.f;
            Word word = (Word) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
            if (word == null) {
                EnsureManager.ensureNotReachHere(String.valueOf(this.a));
            } else if (this.f && !word.isMasked()) {
                if (Intrinsics.areEqual(LLLLIL(), "single")) {
                    ViewGroup.LayoutParams layoutParams3 = holder.itemView.getLayoutParams();
                    if ((layoutParams3 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams3) != null) {
                        numValueOf = Integer.valueOf(layoutParams2.getSpanIndex());
                    }
                }
                C886050Yie.LIZJ(word, i, this.a, LLLLIL(), this.g, true, numValueOf);
            }
        }
        if (Intrinsics.areEqual(LLLLIL(), "single") && C885820YiH.LIZJ()) {
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            StyleConfig styleConfig = C885080Yh5.LIZ;
            C1072340du1.LIZLLL(itemView, (int) C901003Xh.LIZ(styleConfig.getCellSpace()));
            ViewGroup.LayoutParams layoutParams4 = holder.itemView.getLayoutParams();
            if ((layoutParams4 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams4) != null) {
                int spanIndex = layoutParams.getSpanIndex();
                View itemView2 = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                int iLIZ2 = 0;
                if (spanIndex != 0) {
                    iLIZ = ((int) C901003Xh.LIZ(styleConfig.getLineSpace())) / 2;
                } else {
                    iLIZ = 0;
                }
                C1072340du1.LJ(itemView2, iLIZ);
                View itemView3 = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                if (spanIndex != C885820YiH.LIZLLL() - 1) {
                    iLIZ2 = ((int) C901003Xh.LIZ(styleConfig.getLineSpace())) / 2;
                }
                C1072340du1.LIZ(itemView3, iLIZ2);
            }
        }
    }

    public C885780YiD LLLLLIL(ViewGroup parent) throws Throwable {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (C885820YiH.LIZIZ()) {
            i = R.layout.__res_0x7f0d3039;
        } else if (C885820YiH.LIZJ()) {
            i = R.layout.__res_0x7f0d303a;
        } else {
            i = R.layout.__res_0x7f0d3049;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, parent, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        StyleConfig styleConfig = C885080Yh5.LIZ;
        if (this.b && C885820YiH.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (marginLayoutParams != null) {
                marginLayoutParams.height = (int) C901003Xh.LIZ(PopularRecommendImageExp.LIZ().LIZIZ());
            }
        } else if (C885820YiH.LIZJ()) {
            float lineSpace = styleConfig.getLineSpace();
            int iLIZ = ((int) C901003Xh.LIZ(lineSpace)) / 2;
            if (marginLayoutParams != null) {
                marginLayoutParams.height = ((int) C901003Xh.LIZ(styleConfig.getCellHeight())) + iLIZ;
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C1072340du1.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, iLIZ);
            int i2 = (int) (lineSpace / 2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            } else {
                viewGroup2 = null;
            }
            styleConfig.getCellHeight();
            C885050Yh2.LIZLLL(((int) styleConfig.getCellHeight115()) + i2, ((int) styleConfig.getCellHeight130()) + i2, viewGroup2);
        } else {
            if (marginLayoutParams != null) {
                marginLayoutParams.height = UnitUtils.dp2px(styleConfig.getCellHeight());
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            } else {
                viewGroup = null;
            }
            styleConfig.getCellHeight();
            C885050Yh2.LIZLLL((int) styleConfig.getCellHeight115(), (int) styleConfig.getCellHeight130(), viewGroup);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xgx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DistanceConfig wordMargin = styleConfig.getWordMargin();
        if (wordMargin != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(DuxUnitExtensionKt.dp2px(wordMargin.getLeft()), 0, DuxUnitExtensionKt.dp2px(wordMargin.getRight()), 0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2fv_res_0x7f0ab8f4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        textView.setTextSize(styleConfig.getWordSize());
        C885050Yh2.LIZJ((int) styleConfig.getWordSize(), textView);
        C885050Yh2.LIZIZ(styleConfig.getIconWidth130(), styleConfig.getIconHeight130(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m5t));
        if (styleConfig.getWordBold() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        C866530XsG.LIZ(textView, z2);
        ColorConfig wordColor = styleConfig.getWordColor();
        if (wordColor != null) {
            if (C0Z8X.LIZ(context)) {
                String dark = wordColor.getDark();
                if (dark != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(dark));
                }
            } else {
                String light = wordColor.getLight();
                if (light != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(light));
                }
            }
        }
        float fDp2px = UnitUtils.dp2px(styleConfig.getCellRadius());
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(new float[]{fDp2px, fDp2px, fDp2px, fDp2px, fDp2px, fDp2px, fDp2px, fDp2px}, null, null));
        shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060056));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(shapeDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams);
        return new C885780YiD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "single", false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return LLLLLIL(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLL, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final C885780YiD holder, final int i) {
        int i2;
        CommentExtraInfo extraInfo;
        final String ecomCoverImageUrl;
        int i3;
        CommentExtraInfo extraInfo2;
        View viewInflate;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.f = i;
        String columnType = LLLLIL();
        Intrinsics.checkNotNullParameter(columnType, "columnType");
        String string = null;
        if (holder.f == 0 && Intrinsics.areEqual(columnType, "single") && C885820YiH.LIZJ() && StringExtKt.isNotNullOrEmpty(SearchClickRecomOptExp.LIZ().LJ())) {
            if (holder.e == null) {
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.dvx);
                if (viewStub != null) {
                    viewInflate = viewStub.inflate();
                } else {
                    viewInflate = null;
                }
                TextView textView = (TextView) viewInflate;
                holder.e = textView;
                if (textView != null) {
                    textView.setText(SearchClickRecomOptExp.LIZ().LJ());
                    C885820YiH.LJ(textView);
                    C885820YiH.LIZ(textView);
                }
            }
            TextView textView2 = holder.e;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        } else {
            TextView textView3 = holder.e;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        final Word word = this.c.get(i);
        if (!C885820YiH.LIZJ() && this.f && !word.isMasked()) {
            i2 = 0;
            C886050Yie.LIZJ(word, i, this.a, LLLLIL(), this.g, true, null);
        } else {
            i2 = 0;
        }
        final String word2 = word.getWord();
        holder.b.setText(word2);
        holder.b.setMaxWidth(LLLLJI(holder));
        holder.b.setSingleLine(true);
        holder.b.setEllipsize(TextUtils.TruncateAt.END);
        Params params = word.getParams();
        if (params != null && (extraInfo2 = params.getExtraInfo()) != null) {
            if (word.getWordType() == 2) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) extraInfo2.getIconUrl());
                lightenImageRequestBuilderLoad.into(holder.c);
                lightenImageRequestBuilderLoad.display();
                holder.c.setVisibility(i2);
            } else {
                holder.c.setVisibility(8);
            }
        }
        if (C885820YiH.LIZIZ()) {
            if (this.b) {
                Params params2 = word.getParams();
                if (params2 != null && (extraInfo = params2.getExtraInfo()) != null && (ecomCoverImageUrl = extraInfo.getEcomCoverImageUrl()) != null && StringExtKt.isNotNullOrEmpty(ecomCoverImageUrl)) {
                    SmartImageView smartImageView = holder.d;
                    if (smartImageView != null) {
                        smartImageView.setVisibility(i2);
                    }
                    SmartImageView smartImageView2 = holder.d;
                    if (smartImageView2 != null) {
                        ViewGroup.LayoutParams layoutParams = smartImageView2.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = (int) C938603ev.LIZ(PopularRecommendImageExp.LIZ().LJ());
                            layoutParams.height = (int) C938603ev.LIZ(PopularRecommendImageExp.LIZ().LJ());
                        }
                        if (C0Z8X.LIZ(smartImageView2.getContext())) {
                            i3 = 352321535;
                        } else {
                            i3 = 336992291;
                        }
                        CircleOptions.Builder builder = new CircleOptions.Builder();
                        builder.cornersRadius(C938603ev.LIZ(4));
                        builder.LIZJ = i3;
                        builder.LIZIZ = C901003Xh.LIZ(0.5f);
                        CircleOptions circleOptionsBuild = builder.build();
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(ecomCoverImageUrl);
                        lightenImageRequestBuilderLoad2.callerId("ContentImageViewHolder");
                        lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
                        ScaleType scaleType = ScaleType.CENTER_CROP;
                        lightenImageRequestBuilderLoad2.LJIILL = R.color.__res_0x7f060040;
                        lightenImageRequestBuilderLoad2.LJIJ = scaleType;
                        lightenImageRequestBuilderLoad2.actualImageScaleType(scaleType);
                        lightenImageRequestBuilderLoad2.circle(circleOptionsBuild);
                        lightenImageRequestBuilderLoad2.into(smartImageView2);
                        lightenImageRequestBuilderLoad2.display(new DummyImageDisplayListener() { // from class: X.0YiJ
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view, Throwable th) {
                                C885810YiG c885810YiG = this.LIZIZ;
                                String str = ecomCoverImageUrl;
                                if (str == null) {
                                    str = "";
                                }
                                c885810YiG.LLLLLILLIL(ProfileManager.VERSION, str, "image load fail");
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                                this.LIZIZ.LLLLLILLIL("0", "", "");
                            }
                        });
                    }
                    DistanceConfig distanceConfigLIZLLL = PopularRecommendImageExp.LIZ().LIZLLL();
                    if (distanceConfigLIZLLL != null) {
                        holder.a.setPadding(DuxUnitExtensionKt.dp2px(distanceConfigLIZLLL.getLeft()), i2, DuxUnitExtensionKt.dp2px(distanceConfigLIZLLL.getRight()), i2);
                    }
                    int iLIZJ = PopularRecommendImageExp.LIZ().LIZJ();
                    SmartImageView smartImageView3 = holder.d;
                    if (smartImageView3 != null) {
                        C864730XpM.LJIIIZ(DuxUnitExtensionKt.dp2px(iLIZJ), smartImageView3);
                    }
                } else {
                    SmartImageView smartImageView4 = holder.d;
                    if (smartImageView4 != null) {
                        smartImageView4.setVisibility(8);
                    }
                    DistanceConfig wordMargin = C885080Yh5.LIZ.getWordMargin();
                    if (wordMargin != null) {
                        holder.a.setPadding(DuxUnitExtensionKt.dp2px(wordMargin.getLeft()), i2, DuxUnitExtensionKt.dp2px(wordMargin.getRight()), i2);
                    }
                }
            } else {
                SmartImageView smartImageView5 = holder.d;
                if (smartImageView5 != null) {
                    smartImageView5.setVisibility(8);
                }
                DistanceConfig wordMargin2 = C885080Yh5.LIZ.getWordMargin();
                if (wordMargin2 != null) {
                    holder.a.setPadding(DuxUnitExtensionKt.dp2px(wordMargin2.getLeft()), i2, DuxUnitExtensionKt.dp2px(wordMargin2.getRight()), i2);
                }
            }
        } else {
            SmartImageView smartImageView6 = holder.d;
            if (smartImageView6 != null) {
                smartImageView6.setVisibility(8);
            }
        }
        TextView textView4 = holder.b;
        Context context = textView4.getContext();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f1177d4);
        }
        C1199890hDk.LIZJ(textView4, string, word2);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(holder.a, new AbstractC1070060dqL() { // from class: X.0gfc
            /* JADX WARN: Removed duplicated region for block: B:103:0x030b  */
            /* JADX WARN: Removed duplicated region for block: B:105:0x031b  */
            /* JADX WARN: Removed duplicated region for block: B:113:0x06b3  */
            /* JADX WARN: Removed duplicated region for block: B:122:0x06f3  */
            /* JADX WARN: Removed duplicated region for block: B:125:0x06fb  */
            /* JADX WARN: Removed duplicated region for block: B:130:0x0729  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x074b  */
            /* JADX WARN: Removed duplicated region for block: B:136:0x075f  */
            /* JADX WARN: Removed duplicated region for block: B:141:0x077a  */
            /* JADX WARN: Removed duplicated region for block: B:146:0x0790  */
            /* JADX WARN: Removed duplicated region for block: B:149:0x079b  */
            /* JADX WARN: Removed duplicated region for block: B:158:0x07b8  */
            /* JADX WARN: Removed duplicated region for block: B:161:0x07c3  */
            /* JADX WARN: Removed duplicated region for block: B:164:0x07ce  */
            /* JADX WARN: Removed duplicated region for block: B:167:0x07d9  */
            /* JADX WARN: Removed duplicated region for block: B:170:0x07e4  */
            /* JADX WARN: Removed duplicated region for block: B:173:0x07f3  */
            /* JADX WARN: Removed duplicated region for block: B:176:0x0809  */
            /* JADX WARN: Removed duplicated region for block: B:177:0x080b  */
            /* JADX WARN: Removed duplicated region for block: B:178:0x080d  */
            /* JADX WARN: Removed duplicated region for block: B:179:0x080f  */
            /* JADX WARN: Removed duplicated region for block: B:180:0x0811  */
            /* JADX WARN: Removed duplicated region for block: B:181:0x0813  */
            /* JADX WARN: Removed duplicated region for block: B:182:0x0815  */
            /* JADX WARN: Removed duplicated region for block: B:183:0x0818  */
            /* JADX WARN: Removed duplicated region for block: B:184:0x081b  */
            /* JADX WARN: Removed duplicated region for block: B:185:0x081e  */
            /* JADX WARN: Removed duplicated region for block: B:186:0x0821  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x0824  */
            /* JADX WARN: Removed duplicated region for block: B:192:0x0835  */
            /* JADX WARN: Removed duplicated region for block: B:194:0x0b9b  */
            /* JADX WARN: Removed duplicated region for block: B:200:0x0bb3  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x01a3  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x01c7  */
            @Override // X.AbstractC1070060dqL
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(android.view.MotionEvent r232, android.view.View r233) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 2998
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1178730gfc.LIZLLL(android.view.MotionEvent, android.view.View):void");
            }
        });
    }

    public final void LLLLLILLIL(String state, String imageUrl, String message) {
        ClickRecomCardImageShowMonitor clickRecomCardImageShowMonitor = new ClickRecomCardImageShowMonitor();
        clickRecomCardImageShowMonitor.LJJI(Scene.SCENE_SERVICE, "single");
        Intrinsics.checkNotNullParameter(state, "state");
        clickRecomCardImageShowMonitor.LJJI("state", state);
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        clickRecomCardImageShowMonitor.LJJI("image_url", imageUrl);
        Intrinsics.checkNotNullParameter(message, "message");
        clickRecomCardImageShowMonitor.LJJI("message", message);
        clickRecomCardImageShowMonitor.post();
    }
}
