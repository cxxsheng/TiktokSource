package X;

import Y.ACListenerS6S0201000_9;
import Y.ATListenerS618S0100000_9;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.SearchSugDetail;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchSugViewHolder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S5001000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0GY6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GY6 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC424300Gdd a;
    public final Function1<String, Unit> b;
    public final Function1<MotionEvent, Unit> c;
    public String d;
    public final List<SearchSugDetail> e;
    public String f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e14, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new InspireSearchSugViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        InspireSearchSugViewHolder inspireSearchSugViewHolder;
        String name;
        Intrinsics.checkNotNullParameter(holder, "holder");
        SearchSugDetail searchSugDetail = (SearchSugDetail) CollectionsKt___CollectionsKt.getOrNull(this.e, i);
        if (searchSugDetail != null) {
            if (holder instanceof InspireSearchSugViewHolder) {
                inspireSearchSugViewHolder = (InspireSearchSugViewHolder) holder;
            } else {
                inspireSearchSugViewHolder = null;
            }
            if (inspireSearchSugViewHolder != null) {
                String keyword = this.d;
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                String word = searchSugDetail.getWord();
                if (word != null && !StringsKt__StringsKt.isBlank(word)) {
                    SpannableString spannableString = new SpannableString(word);
                    if (word.length() > inspireSearchSugViewHolder.d) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C10902048b(inspireSearchSugViewHolder.d), inspireSearchSugViewHolder.d, word.length(), 33);
                    }
                    Locale locale = Locale.ROOT;
                    String lowerCase = keyword.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String string = spannableString.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String lowerCase2 = string.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    int i2 = 0;
                    for (int i3 = 0; i3 < lowerCase.length(); i3++) {
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) lowerCase2, String.valueOf(lowerCase.charAt(i3)), i2, false, 4, (Object) null);
                        if (iIndexOf$default != -1) {
                            Context context = inspireSearchSugViewHolder.a.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            i2 = iIndexOf$default + 1;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(C423870Gcw.LIZJ(R.attr.__res_0x7f040739, context)), iIndexOf$default, i2, 33);
                        }
                    }
                    Object value = inspireSearchSugViewHolder.c.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((TextView) value).setText(spannableString);
                    inspireSearchSugViewHolder.a.setVisibility(0);
                } else {
                    inspireSearchSugViewHolder.a.setVisibility(8);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS6S0201000_9(this, i, searchSugDetail, 1));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(holder.itemView, new ATListenerS618S0100000_9(this, 4));
            String word2 = searchSugDetail.getWord();
            if (word2 != null && !StringsKt__StringsKt.isBlank(word2) && word2 != null) {
                String rawQuery = this.d;
                String str = this.f;
                String groupId = searchSugDetail.getGroupId();
                InspireCategory inspireCategoryT71 = this.a.t71();
                if (inspireCategoryT71 == null || (name = inspireCategoryT71.getName()) == null) {
                    name = "";
                }
                Intrinsics.checkNotNullParameter(rawQuery, "rawQuery");
                CreativeMonitorExperiment.LJII("trending_words_show", new ALambdaS0S5001000_6(i, word2, rawQuery, str, groupId, name, 1));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GY6(InterfaceC424300Gdd inspireUIApi, Function1<? super String, Unit> function1, Function1<? super MotionEvent, Unit> function12) {
        Intrinsics.checkNotNullParameter(inspireUIApi, "inspireUIApi");
        this.a = inspireUIApi;
        this.b = function1;
        this.c = function12;
        this.d = "";
        this.e = new ArrayList();
    }
}
