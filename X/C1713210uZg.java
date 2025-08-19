package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantCombinedLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0uZg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713210uZg extends RecyclerView.Adapter<AbstractC1713240uZj> {
    public final SmartAssistantCombinedLogic a;
    public final InputApi b;
    public final SessionInfo c;
    public List<Object> d;
    public Long e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj = this.d.get(i);
        if (obj instanceof SuggestMsg) {
            return 1;
        }
        if (obj instanceof RecommendQuickReply) {
            return 2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Illegal data: ");
        sb.append(obj);
        C559630LqQ.LJI(new IllegalStateException(StringBuilderCache.release(sb)), false, false, 14);
        return super.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a07, parent, false);
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Illegal viewType: ");
                sb.append(i);
                C559630LqQ.LJI(new IllegalStateException(StringBuilderCache.release(sb)), false, false, 14);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1713230uZi(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1713220uZh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b, this.c);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1713230uZi(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int iLongValue;
        String str;
        String str2;
        LiveData<C1717500ugb> exposureState;
        C1717500ugb value;
        String str3;
        String str4;
        String str5;
        AbstractC1713240uZj holder = (AbstractC1713240uZj) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int editTextLength = 0;
        if (holder instanceof C1713230uZi) {
            C1713230uZi c1713230uZi = (C1713230uZi) holder;
            Object obj = this.d.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg");
            SuggestMsg suggestMsg = (SuggestMsg) obj;
            Long l = this.e;
            c1713230uZi.getClass();
            Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
            c1713230uZi.d = suggestMsg;
            c1713230uZi.e = l;
            String str6 = suggestMsg.content;
            ComponentInfo componentInfo = suggestMsg.component_info;
            if (componentInfo != null && (str5 = componentInfo.content) != null && str5.length() != 0) {
                String string = c1713230uZi.itemView.getContext().getString(R.string.__res_0x7f114b14);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str6);
                sb.append(string);
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                new C1717200ug7(componentInfo);
                Context context = c1713230uZi.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C838250Wnk c838250WnkLIZJ = C1717200ug7.LIZJ(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c838250WnkLIZJ, str6.length(), spannableString.length(), 33);
                c1713230uZi.c.setText(spannableString);
                DuxTextView duxTextView = c1713230uZi.c;
                Intrinsics.checkNotNull(str6);
                C838290Wno.LIZ(duxTextView, str6, string, c838250WnkLIZJ);
            } else {
                c1713230uZi.c.setText(str6);
            }
            if (TiktokSkinHelper.isNightMode()) {
                str4 = suggestMsg.layer_icon_dark;
            } else {
                str4 = suggestMsg.layer_icon_light;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(c1713230uZi.b);
            c555440Ljf.LIZ("SuggestMsgViewHolder");
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = str4;
            ImFrescoHelper.loadFresco(frescoLoadParams);
            c1713230uZi.a.reportSuggestMsgItemShow(suggestMsg, l);
            c1713230uZi.a.reportItemShow(suggestMsg, null);
            return;
        }
        if (holder instanceof C1713220uZh) {
            C1713220uZh c1713220uZh = (C1713220uZh) holder;
            Object obj2 = this.d.get(i);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply");
            RecommendQuickReply quickReply = (RecommendQuickReply) obj2;
            c1713220uZh.getClass();
            Intrinsics.checkNotNullParameter(quickReply, "quickReply");
            c1713220uZh.f = quickReply;
            Long l2 = quickReply.index;
            if (l2 != null) {
                iLongValue = (int) l2.longValue();
            } else {
                iLongValue = -1;
            }
            DuxTextView duxTextView2 = c1713220uZh.c;
            if (iLongValue >= 0) {
                SpannableString spannableString2 = new SpannableString(quickReply.content);
                Context context2 = c1713220uZh.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                InputDrawerApi inputDrawerApi = (InputDrawerApi) RipsDslKt.getRipsService(context2, InputDrawerApi.class, RipsScene.ChatRoom);
                if (ImInputDrawerExp.LIZ(Integer.valueOf(c1713220uZh.e.getChatType()))) {
                    if (inputDrawerApi != null && (exposureState = inputDrawerApi.getExposureState()) != null && (value = exposureState.getValue()) != null && (str3 = value.LIZ) != null) {
                        editTextLength = str3.length();
                    }
                } else {
                    editTextLength = c1713220uZh.d.getEditTextLength();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1713220uZh.itemView.getContext(), R.color.__res_0x7f060156)), iLongValue, RangesKt___RangesKt.coerceAtMost(editTextLength + iLongValue, spannableString2.length()), 33);
                str = spannableString2;
            } else {
                str = quickReply.content;
            }
            duxTextView2.setText(str);
            if (TiktokSkinHelper.isNightMode()) {
                str2 = quickReply.layer_icon_dark;
            } else {
                str2 = quickReply.layer_icon_light;
            }
            C555440Ljf c555440Ljf2 = new C555440Ljf(c1713220uZh.b);
            c555440Ljf2.LIZ("QuickReplyViewHolder");
            FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
            frescoLoadParams2.LIZLLL = str2;
            ImFrescoHelper.loadFresco(frescoLoadParams2);
            c1713220uZh.a.reportItemShow(null, quickReply);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public C1713210uZg(SmartAssistantCombinedLogic logic, InputApi inputApi, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(inputApi, "inputApi");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.a = logic;
        this.b = inputApi;
        this.c = sessionInfo;
        this.d = new ArrayList();
    }
}
