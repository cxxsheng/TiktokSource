package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdVideoLabel;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xx5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869520Xx5 extends AbstractC869470Xx0 {
    public final ViewGroup a;
    public ViewGroup b;
    public ImageView c;
    public TextView d;

    @Override // X.AbstractC869470Xx0
    public final void LIZIZ() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    public C869520Xx5(ViewGroup videoLayout) {
        Intrinsics.checkNotNullParameter(videoLayout, "videoLayout");
        this.a = videoLayout;
    }

    @Override // X.AbstractC869470Xx0
    public final void LIZ(final AwemeRawAd awemeRawAd) {
        List<SearchAdVideoLabel> videoLabels;
        Drawable background;
        TextView textView;
        ViewGroup.LayoutParams layoutParams = null;
        if (awemeRawAd != null) {
            videoLabels = awemeRawAd.getVideoLabels();
        } else {
            videoLabels = null;
        }
        if (videoLabels != null && (!videoLabels.isEmpty())) {
            if (this.b == null) {
                LinearLayout linearLayout = new LinearLayout(this.a.getContext());
                linearLayout.setOrientation(0);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(C085A.LIZIZ(2));
                linearLayout.setBackground(gradientDrawable);
                ViewGroup viewGroup = this.a;
                viewGroup.addView(linearLayout, viewGroup.getChildCount() - 2);
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams.width = -2;
                marginLayoutParams.height = (int) C085A.LIZIZ(20);
                marginLayoutParams.topMargin = (int) C085A.LIZIZ(8);
                marginLayoutParams.leftMargin = (int) C085A.LIZIZ(8);
                marginLayoutParams.setMarginStart((int) C085A.LIZIZ(8));
                this.b = linearLayout;
                ImageView imageView = new ImageView(this.a.getContext());
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) C085A.LIZIZ(12), (int) C085A.LIZIZ(12));
                layoutParams3.gravity = 16;
                layoutParams3.leftMargin = (int) C085A.LIZIZ(4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams3);
                this.c = imageView;
                ViewGroup viewGroup2 = this.b;
                if (viewGroup2 != null) {
                    viewGroup2.addView(imageView);
                }
                TextView textView2 = new TextView(this.a.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new LinearLayout.LayoutParams(-2, -1));
                textView2.setGravity(16);
                textView2.setTextSize(2, 12.0f);
                textView2.setTypeface(null, 1);
                this.d = textView2;
                ViewGroup viewGroup3 = this.b;
                if (viewGroup3 != null) {
                    viewGroup3.addView(textView2);
                }
                ViewGroup viewGroup4 = this.b;
                if (viewGroup4 != null) {
                    SearchViewCheckShowService.LJI().LIZLLL(viewGroup4, new Runnable() { // from class: X.0Y6T
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C869520Xx5 c869520Xx5 = this.a;
                            AwemeRawAd awemeRawAd2 = awemeRawAd;
                            ViewGroup viewGroup5 = c869520Xx5.b;
                            if (viewGroup5 != null && viewGroup5.getVisibility() == 0) {
                                C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd2, "othershow", null);
                                c19818112ZcLJ.LIZLLL("videotag", "refer");
                                c19818112ZcLJ.LJIIIZ();
                            }
                        }
                    });
                }
            }
            ViewGroup viewGroup5 = this.b;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(0);
            }
            SearchAdVideoLabel searchAdVideoLabel = (SearchAdVideoLabel) CollectionsKt___CollectionsKt.first((List) videoLabels);
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setText(searchAdVideoLabel.getText());
            }
            if (searchAdVideoLabel.getIconUrl() == null) {
                ImageView imageView2 = this.c;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
            } else {
                ImageView imageView3 = this.c;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                ImageView imageView4 = this.c;
                if (imageView4 != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(searchAdVideoLabel.getIconUrl()));
                    lightenImageRequestBuilderLoad.intoImageView(imageView4);
                    lightenImageRequestBuilderLoad.display();
                }
            }
            if (searchAdVideoLabel.getFontColor() != null && (textView = this.d) != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(searchAdVideoLabel.getFontColor()));
            }
            if (searchAdVideoLabel.getBackgroundColor() != null) {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(searchAdVideoLabel.getBackgroundColor());
                ViewGroup viewGroup6 = this.b;
                if (viewGroup6 != null) {
                    background = viewGroup6.getBackground();
                } else {
                    background = null;
                }
                GradientDrawable gradientDrawable2 = (GradientDrawable) background;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
            }
            int padding = searchAdVideoLabel.getPadding();
            int padding2 = searchAdVideoLabel.getPadding();
            if (searchAdVideoLabel.getIconUrl() != null) {
                padding--;
            }
            TextView textView4 = this.d;
            if (textView4 != null) {
                layoutParams = textView4.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams4.leftMargin = (int) C085A.LIZIZ(padding);
            layoutParams4.rightMargin = (int) C085A.LIZIZ(padding2);
            TextView textView5 = this.d;
            if (textView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView5, layoutParams4);
                return;
            }
            return;
        }
        ViewGroup viewGroup7 = this.b;
        if (viewGroup7 == null) {
            return;
        }
        viewGroup7.setVisibility(8);
    }
}
