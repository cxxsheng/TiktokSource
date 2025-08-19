package X;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.LargeFontOptSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.setting.ab.SettingActivityNightStyleOptimizeExp;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Cm6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244351Cm6 extends BaseAdapter<InterfaceC2244381Cm9> {
    public String x = "";

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        List<T> list;
        if (i >= 0 && (list = this.mItems) != 0 && list.size() > i) {
            if (this.mItems.get(i) instanceof C2244371Cm8) {
                return 10003;
            }
            return 10004;
        }
        return 10005;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 10003) {
            if (i != 10005) {
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d330e, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0QTU
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        if (LargeFontOptSettings.LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon)) != null) {
                            float f = 20;
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    }
                };
            }
            final FrameLayout frameLayout = new FrameLayout(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(0, 0));
            return new RecyclerView.ViewHolder(frameLayout) { // from class: X.0eVP
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(frameLayout);
                    Intrinsics.checkNotNullParameter(frameLayout, "itemView");
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d330f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0eVQ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<T> list;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (i >= 0 && (list = this.mItems) != 0 && list.size() > i) {
            InterfaceC2244381Cm9 data = (InterfaceC2244381Cm9) this.mItems.get(i);
            if (viewHolder instanceof C1095530eVQ) {
                Intrinsics.checkNotNull(data);
                viewHolder.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                if (data instanceof C2244371Cm8) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.title)).setText(((C2244371Cm8) data).LIZ);
                    return;
                }
                return;
            }
            if (!(viewHolder instanceof C0QTU)) {
                return;
            }
            C0QTU c0qtu = (C0QTU) viewHolder;
            Intrinsics.checkNotNull(data);
            String searchKeyWord = this.x;
            c0qtu.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
            if (!(data instanceof C2244361Cm7)) {
                return;
            }
            C2244361Cm7 c2244361Cm7 = (C2244361Cm7) data;
            if (c2244361Cm7.LJI) {
                if (c2244361Cm7.LJII) {
                    View view = c0qtu.itemView;
                    Drawable drawable = ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f085773);
                    if (drawable != null) {
                        if (SettingActivityNightStyleOptimizeExp.LIZ()) {
                            drawable.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0qtu.itemView.getContext(), R.color.__res_0x7f060114));
                        }
                    } else {
                        drawable = null;
                    }
                    view.setBackground(drawable);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                } else {
                    View view2 = c0qtu.itemView;
                    Drawable drawable2 = ContextCompat.getDrawable(view2.getContext(), R.drawable.__res_0x7f085772);
                    if (drawable2 != null) {
                        if (SettingActivityNightStyleOptimizeExp.LIZ()) {
                            drawable2.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0qtu.itemView.getContext(), R.color.__res_0x7f060114));
                        }
                    } else {
                        drawable2 = null;
                    }
                    view2.setBackground(drawable2);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.divider);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    }
                }
            } else if (c2244361Cm7.LJII) {
                View view3 = c0qtu.itemView;
                Drawable drawable3 = ContextCompat.getDrawable(view3.getContext(), R.drawable.__res_0x7f085771);
                if (drawable3 != null) {
                    if (SettingActivityNightStyleOptimizeExp.LIZ()) {
                        drawable3.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0qtu.itemView.getContext(), R.color.__res_0x7f060114));
                    }
                } else {
                    drawable3 = null;
                }
                view3.setBackground(drawable3);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.divider);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                }
            } else {
                View view4 = c0qtu.itemView;
                Drawable drawable4 = ContextCompat.getDrawable(view4.getContext(), R.drawable.__res_0x7f085770);
                if (drawable4 != null) {
                    if (SettingActivityNightStyleOptimizeExp.LIZ()) {
                        drawable4.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0qtu.itemView.getContext(), R.color.__res_0x7f060114));
                    }
                } else {
                    drawable4 = null;
                }
                view4.setBackground(drawable4);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.divider);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                }
            }
            ViewGroup.LayoutParams layoutParams = c0qtu.itemView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (c2244361Cm7.LJII) {
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = UnitUtils.dp2px(16.0d);
                }
            } else if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = UnitUtils.dp2px(0.0d);
            }
            View view5 = c0qtu.itemView;
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.title);
            if (textView != null) {
                IExternalContactService contactService = IMProxy.get().getContactService();
                Intrinsics.checkNotNullExpressionValue(contactService, "<get-contactService>(...)");
                String strConvertPinyinToChinese = contactService.convertPinyinToChinese(c2244361Cm7.LIZ, c2244361Cm7.LIZIZ, c2244361Cm7.LIZJ, searchKeyWord);
                String str = c2244361Cm7.LIZ;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060180);
                if (StringsKt__StringsKt.contains$default((CharSequence) strConvertPinyinToChinese, (CharSequence) ".", false, 2, (Object) null)) {
                    strConvertPinyinToChinese = StringsKt__StringsJVMKt.replace$default(strConvertPinyinToChinese, ".", "\\.", false, 4, (Object) null);
                }
                SpannableString spannableString = new SpannableString(str);
                try {
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strConvertPinyinToChinese);
                    Intrinsics.checkNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
                    Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(spannableString);
                    if (matcher.find()) {
                        int iStart = matcher.start();
                        int iEnd = matcher.end();
                        if (iStart >= 0) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), iStart, iEnd, 33);
                        }
                    }
                } catch (PatternSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.sea.ui.set48", "ghigligkwo", "java/util/regex/PatternSyntaxException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                textView.setText(spannableString);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.s4__res_0x7f0a7dcd);
            if (textView2 != null) {
                textView2.setText(c2244361Cm7.LIZLLL);
            }
            Intrinsics.checkNotNull(view5);
            C2251331CxM.LIZLLL(view5, new ALambdaS520S0200000_48(data, c0qtu, 108));
        }
    }
}
