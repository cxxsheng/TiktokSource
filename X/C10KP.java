package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10KP, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10KP extends AbstractC1328450kZ6 {
    public final String B;
    public final C10KS C;
    public final InterfaceC1477705jg D;

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C10KR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2ae1, parent, false), this.B, this.C, this.D);
    }

    public final void LLLZIL(int i, final Context context) {
        String str;
        Collection collection;
        Collection collection2;
        if (context == null) {
            return;
        }
        if (i == 0) {
            str = "你的推荐仅互相关注的人可见";
        } else {
            str = "你的推荐仅粉丝可见";
        }
        SpannableString spannableString = new SpannableString(str);
        if (C2253641D2p.LIZIZ.LJJJLIIL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(' ');
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("设置");
            spannableString = new SpannableString(StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0W27
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060280));
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (NoDoubleClickUtils.isDoubleClick(widget)) {
                        return;
                    }
                    C2253641D2p.LIZIZ.LJJLIIIJJIZ("personal_homepage", "recommend_tab", "click");
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//privacy/setting");
                    smartRouteBuildRoute.withParam("search_highlight_id", "recommend");
                    smartRouteBuildRoute.withParam("recommend_enter_method", "recommend_tab");
                    smartRouteBuildRoute.open();
                }
            }, strRelease.length(), strRelease.length() + 2, 33);
        }
        if (!LLLLZIL() && (collection2 = this.mItems) != null && !collection2.isEmpty()) {
            TextView textView = null;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2ba3, (ViewGroup) null);
            if ((viewInflate instanceof DuxTextView) && (textView = (TextView) viewInflate) != null) {
                textView.setText(spannableString);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setHighlightColor(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.MarginLayoutParams(-1, -2));
                float f = 16;
                C1214150hak.LJIIIIZZ(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                C1214150hak.LJFF(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            LLLZ(textView);
            return;
        }
        if (!LLLLZIL() || (collection = this.mItems) == null || collection.isEmpty()) {
            return;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.x, R.id.u0t)).setText(spannableString);
    }

    @Override // X.AbstractC1331840keZ
    public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
        C10KR c10kr;
        Aweme aweme = null;
        try {
            Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewHolder");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.fam44.fam45", "obiitvhol", "java/lang/Throwable", ProfileManager.VERSION);
            int i2 = (LLLLZIL() ? 1 : 0) + i;
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("is loadMoreVh", String.valueOf(viewHolder instanceof C1334180kiL)), TuplesKt.to("position", String.valueOf(i)), TuplesKt.to("real_pos", String.valueOf(i2)), TuplesKt.to("has_header", String.valueOf(LLLLZIL())), TuplesKt.to("basic_item_count", String.valueOf(getBasicItemCount())), TuplesKt.to("item_count", String.valueOf(getItemCount())), TuplesKt.to("has_footer", String.valueOf(isShowFooter())), TuplesKt.to("real_item_view_type", String.valueOf(getItemViewType(i2))), TuplesKt.to("real_basic_item_view_type", String.valueOf(getBasicItemViewType(i2))), TuplesKt.to("item_view_type", String.valueOf(getItemViewType(i))), TuplesKt.to("basic_item_view_type", String.valueOf(getBasicItemViewType(i))));
            Ensure.ensureNotReachHere("FamiliarRecommendTabAdapter", th, "FamiliarRecommendTabAdapter", (Map<String, String>) mapMapOf);
            C1300550jq6.LIZ("recommend_tab_crash", AppLog.getServerDeviceId(), null);
            C10KQ.LIZ(mapMapOf.toString());
        }
        if ((viewHolder instanceof C10KR) && (c10kr = (C10KR) viewHolder) != null) {
            List<T> list = this.mItems;
            if (list != 0) {
                aweme = (Aweme) list.get(i);
            }
            c10kr.p2(aweme, i, true, c10kr.L0, true, 33);
        }
    }

    public C10KP(String eventLabel, C10KS itemMobHelper, C19450810wZ clickListener) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(itemMobHelper, "itemMobHelper");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.B = eventLabel;
        this.C = itemMobHelper;
        this.D = clickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        C1DXP c1dxp;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Object obj = payloads.get(0);
        if ((obj instanceof Integer) && Intrinsics.areEqual(obj, (Object) 101) && getItemViewType(i) == 0) {
            Aweme aweme = null;
            if ((holder instanceof C10KR) && (c1dxp = (C1DXP) holder) != null) {
                List<T> list = this.mItems;
                if (list != 0) {
                    aweme = (Aweme) list.get(i - (LLLLZIL() ? 1 : 0));
                }
                c1dxp.F2(aweme);
            }
        }
    }
}
