package X;

import X.C10GY;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10GY, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10GY extends FavoritesFolderInfoViewHolderV2 {
    public final ImageView o;
    public final TextView p;
    public final ImageView q;
    public final DmtSettingSwitch r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public FavoritesFolderInfo f3888t;
    public Function1<? super Boolean, Unit> u;
    public Function2<? super Boolean, ? super FavoritesFolderInfo, Unit> v;

    @Override // com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2
    public final void m2(View view, Aweme aweme, FavoritesFolderInfo info, int i) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10GY(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.llq);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_x_res_0x7f0ab7b5);
        this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mzg);
        this.r = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0nw_res_0x7f0aad94);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zns);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q2(FavoritesFolderInfo favoritesFolderInfo) {
        TextView textView;
        String str;
        if (favoritesFolderInfo != null && (textView = this.p) != null) {
            FavoritesFolderInfo favoritesFolderInfo2 = this.f3888t;
            if (favoritesFolderInfo2 == null) {
                str = "";
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1HGI.LIZIZ(favoritesFolderInfo2.getVideosCount()));
                sb.append("个作品");
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                spannableStringBuilder.append((CharSequence) " · ");
                if (!favoritesFolderInfo2.isPrivate()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1HGI.LIZIZ(favoritesFolderInfo2.getFollowedCount()));
                    sb2.append("人关注");
                    spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
                    str = spannableStringBuilder;
                } else {
                    spannableStringBuilder.append((CharSequence) ResUtilKt.getString(R.string.__res_0x7f116dd6));
                    Context context = this.itemView.getContext();
                    str = spannableStringBuilder;
                    if (context != null) {
                        Drawable drawableLIZ = C19270310Kk.LIZIZ.LJIILJJIL().LIZ(context);
                        str = spannableStringBuilder;
                        if (drawableLIZ != null) {
                            drawableLIZ.setBounds(0, 0, DimensUtilKt.getDp(12), DimensUtilKt.getDp(12));
                            C2191008bR c2191008bR = new C2191008bR(drawableLIZ, 1);
                            c2191008bR.a = DimensUtilKt.getDp(2);
                            spannableStringBuilder.append((CharSequence) " ");
                            spannableStringBuilder.setSpan(c2191008bR, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
                            str = spannableStringBuilder;
                        }
                    }
                }
            }
            textView.setText(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2
    public final void k2(FavoritesFolderInfo info, int i) {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(info, "info");
        super.k2(info, i);
        this.f3888t = info;
        ImageView imageView = this.o;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            C10GZ c10gzLJIILJJIL = C19270310Kk.LIZIZ.LJIILJJIL();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView2.setImageDrawable(c10gzLJIILJJIL.LIZ(context));
        }
        ImageView imageView3 = this.o;
        if (imageView3 != null && (layoutParams = imageView3.getLayoutParams()) != null) {
            layoutParams.height = DimensUtilKt.getDp(12);
            layoutParams.width = DimensUtilKt.getDp(12);
            ImageView imageView4 = this.o;
            if (imageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView4, layoutParams);
            }
        }
        ImageView imageView5 = this.o;
        if (imageView5 != null) {
            imageView5.setPadding(0, 0, 0, 0);
        }
        q2(info);
        TextView textView = this.p;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ImageView imageView6 = this.q;
        if (imageView6 != null) {
            imageView6.setVisibility(8);
        }
        View view = this.s;
        if (view != null) {
            view.setVisibility(0);
        }
        DmtSettingSwitch dmtSettingSwitch = this.r;
        if (dmtSettingSwitch != null) {
            FavoritesFolderInfo favoritesFolderInfo = this.f3888t;
            if (favoritesFolderInfo != null && !favoritesFolderInfo.isPrivate()) {
                z = true;
            } else {
                z = false;
            }
            dmtSettingSwitch.setChecked(z);
        }
        DmtSettingSwitch dmtSettingSwitch2 = this.r;
        if (dmtSettingSwitch2 != null) {
            dmtSettingSwitch2.setEnableTouch(false);
        }
        View view2 = this.s;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new DebounceOnClickListener() { // from class: com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV3$setSwitchBtnClick$1
                {
                    super(800L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    C10GY c10gy = this.a;
                    DmtSettingSwitch dmtSettingSwitch3 = c10gy.r;
                    if (dmtSettingSwitch3 != null) {
                        dmtSettingSwitch3.setChecked(!dmtSettingSwitch3.isChecked());
                        dmtSettingSwitch3.isChecked();
                        ImageView imageView7 = c10gy.o;
                        if (imageView7 != null) {
                            imageView7.setVisibility(8);
                        }
                        Function2<? super Boolean, ? super FavoritesFolderInfo, Unit> function2 = c10gy.v;
                        if (function2 != null) {
                            function2.invoke(Boolean.valueOf(dmtSettingSwitch3.isChecked()), c10gy.f3888t);
                        }
                        FavoritesApiWrapper.LJII(c10gy.f3888t, !dmtSettingSwitch3.isChecked(), new ALambdaS563S0200000_38(c10gy, dmtSettingSwitch3, 31), new ALambdaS563S0200000_38(dmtSettingSwitch3, c10gy, 32));
                    }
                }
            });
        }
    }
}
