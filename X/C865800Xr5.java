package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865800Xr5 {
    public final ViewGroup LIZ;
    public final WeakReference<Fragment> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public ViewGroup.MarginLayoutParams LJ;
    public ViewGroup LJFF;
    public ImageView LJI;
    public TextView LJII;
    public CharSequence LJIIIIZZ;
    public float LJIIIZ;

    public final void LIZLLL() {
        ViewGroup viewGroup;
        CharSequence charSequence = this.LJIIIIZZ;
        if (charSequence != null && (viewGroup = this.LJFF) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) charSequence);
            sb.append(",按钮");
            viewGroup.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ() {
        LinearLayout linearLayout = new LinearLayout(this.LIZ.getContext());
        linearLayout.setId(R.id.xid);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.VideoTagViewHolder.createTagLayout()");
        linearLayout.setOrientation(0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.LJIIIZ);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setFocusableInTouchMode(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = this.LJ;
        if (marginLayoutParams == null) {
            this.LIZ.addView(linearLayout);
        } else {
            this.LIZ.addView(linearLayout, marginLayoutParams);
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams2.width = -2;
        marginLayoutParams2.height = (int) C938603ev.LIZ(20);
        marginLayoutParams2.topMargin = (int) C938603ev.LIZ(8);
        marginLayoutParams2.leftMargin = (int) C938603ev.LIZ(8);
        marginLayoutParams2.setMarginStart((int) C938603ev.LIZ(8));
        this.LJFF = linearLayout;
        ImageView imageView = new ImageView(this.LIZ.getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) C938603ev.LIZ(12), (int) C938603ev.LIZ(12));
        layoutParams2.gravity = 16;
        layoutParams2.leftMargin = (int) C938603ev.LIZ(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        this.LJI = imageView;
        ViewGroup viewGroup = this.LJFF;
        Intrinsics.checkNotNull(viewGroup);
        viewGroup.addView(this.LJI);
        TextView textView = new TextView(this.LIZ.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -1));
        textView.setGravity(16);
        textView.setTextSize(2, 12.0f);
        textView.setTypeface(null, 1);
        this.LJII = textView;
        ViewGroup viewGroup2 = this.LJFF;
        Intrinsics.checkNotNull(viewGroup2);
        viewGroup2.addView(this.LJII);
    }

    public final void LIZ(Aweme aweme, List list) {
        VideoTag videoTag;
        CooperationInfoStruct cooperationInfoStruct = null;
        if (list != null) {
            videoTag = (VideoTag) CollectionsKt___CollectionsKt.firstOrNull(list);
        } else {
            videoTag = null;
        }
        int iLJFF = C0Y4Z.LJFF(aweme);
        boolean z = true;
        if (1 > iLJFF || iLJFF >= 3) {
            z = false;
        }
        if (z) {
            ViewGroup viewGroup = this.LJFF;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        if ((videoTag == null || videoTag.getIconUrl() == null) && C0W41.LIZ(aweme)) {
            ViewGroup viewGroup2 = this.LJFF;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
                return;
            }
            return;
        }
        if (aweme != null) {
            cooperationInfoStruct = aweme.cooperationInfo;
        }
        LIZIZ(list, cooperationInfoStruct);
    }

    public final void LIZIZ(List<? extends VideoTag> list, CooperationInfoStruct cooperationInfoStruct) {
        String string;
        List<CoCreatorStruct> list2;
        Drawable background;
        ViewGroup.LayoutParams layoutParams;
        Drawable background2;
        TextView textView;
        Fragment fragment;
        C884870Ygk c884870YgkLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoTagViewHolder.bind: tags=");
        CharSequence text = null;
        if (list != null) {
            string = list.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(' ');
        StringBuilderCache.release(sb);
        if (list != null && (!list.isEmpty())) {
            if (this.LJFF == null) {
                LIZJ();
            }
            ViewGroup viewGroup = this.LJFF;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            VideoTag videoTag = (VideoTag) CollectionsKt___CollectionsKt.first((List) list);
            TextView textView2 = this.LJII;
            if (textView2 != null) {
                textView2.setText(videoTag.getTitle());
            }
            SettingsManager settingsManager = SettingsManager.getInstance();
            C0ISQ c0isq = C0ISR.LIZ;
            C0ISQ c0isq2 = (C0ISQ) settingsManager.getValueSafely("search_video_card_texttag_dismiss_2", C0ISQ.class, c0isq);
            if (c0isq2 != null) {
                c0isq = c0isq2;
            }
            if (c0isq.LIZ()) {
                Intrinsics.checkNotNullExpressionValue(videoTag.getTitle(), "getTitle(...)");
                WeakReference<Fragment> weakReference = this.LIZIZ;
                if (weakReference != null && (fragment = weakReference.get()) != null && (c884870YgkLIZ = C2038707ry.LIZ(fragment)) != null) {
                    String str = this.LIZJ;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    String str3 = this.LIZLLL;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    c884870YgkLIZ.Yk1(str, str2, CollectionsKt__CollectionsKt.arrayListOf("search_tag_recent_view"));
                }
            }
            if (videoTag.getIconUrl() == null) {
                ImageView imageView = this.LJI;
                Intrinsics.checkNotNull(imageView);
                imageView.setVisibility(8);
            } else {
                ImageView imageView2 = this.LJI;
                Intrinsics.checkNotNull(imageView2);
                imageView2.setVisibility(0);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(videoTag.getIconUrl()));
                ImageView imageView3 = this.LJI;
                Intrinsics.checkNotNull(imageView3);
                lightenImageRequestBuilderLoad.intoImageView(imageView3);
                lightenImageRequestBuilderLoad.display();
            }
            if (videoTag.getFontColor() != null && (textView = this.LJII) != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(videoTag.getFontColor()));
            }
            if (videoTag.getBackgroundColor() != null) {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(videoTag.getBackgroundColor());
                ViewGroup viewGroup2 = this.LJFF;
                if (viewGroup2 != null) {
                    background2 = viewGroup2.getBackground();
                } else {
                    background2 = null;
                }
                Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                ((GradientDrawable) background2).setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            }
            int padding = videoTag.getPadding();
            int padding2 = videoTag.getPadding();
            if (videoTag.getIconUrl() != null) {
                padding--;
            }
            TextView textView3 = this.LJII;
            Intrinsics.checkNotNull(textView3);
            ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
            layoutParams3.leftMargin = (int) C938603ev.LIZ(padding);
            layoutParams3.rightMargin = (int) C938603ev.LIZ(padding2);
            TextView textView4 = this.LJII;
            Intrinsics.checkNotNull(textView4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, layoutParams3);
        } else if (cooperationInfoStruct != null && (list2 = cooperationInfoStruct.coCreators) != null && !list2.isEmpty()) {
            if (this.LJFF == null) {
                LIZJ();
            }
            ImageView imageView4 = this.LJI;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.LJFF;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            TextView textView5 = this.LJII;
            if (textView5 != null) {
                Lazy lazy = SearchTools.LIZ;
                textView5.setText(SearchTools.LJIILIIL(R.string.__res_0x7f11788e));
            }
            TextView textView6 = this.LJII;
            if (textView6 != null) {
                textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.ConstTextInverse));
            }
            ViewGroup viewGroup4 = this.LJFF;
            if (viewGroup4 != null) {
                background = viewGroup4.getBackground();
            } else {
                background = null;
            }
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f060035));
            TextView textView7 = this.LJII;
            if (textView7 != null) {
                layoutParams = textView7.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams4.leftMargin = (int) C938603ev.LIZ(4);
            layoutParams4.rightMargin = (int) C938603ev.LIZ(4);
            TextView textView8 = this.LJII;
            if (textView8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView8, layoutParams4);
            }
        } else {
            ViewGroup viewGroup5 = this.LJFF;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(8);
            }
        }
        TextView textView9 = this.LJII;
        if (textView9 != null) {
            text = textView9.getText();
        }
        this.LJIIIIZZ = text;
    }

    public C865800Xr5(ViewGroup videoLayout, WeakReference<Fragment> weakReference, String str, String str2) {
        Intrinsics.checkNotNullParameter(videoLayout, "videoLayout");
        this.LIZ = videoLayout;
        this.LIZIZ = weakReference;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJIIIZ = C938603ev.LIZ(2);
    }
}
