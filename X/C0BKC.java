package X;

import Y.ACListenerS19S0200000_6;
import Y.ATListenerS616S0100000_6;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.teen.search.general.model.TeenSugWord;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BKC, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BKC extends RecyclerView.ViewHolder {
    public TeenSugWord a;
    public String b;
    public final DmtTextView c;
    public float d;
    public float e;
    public boolean f;
    public final /* synthetic */ C0BKF g;

    public final void h2(TeenSugWord teenSugWord, String str, String str2) {
        String word;
        String str3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("words_source", "sug");
        eventMapBuilderNewBuilder.appendParam("words_position", getAdapterPosition());
        String id = null;
        if (teenSugWord != null) {
            word = teenSugWord.getWord();
        } else {
            word = null;
        }
        eventMapBuilderNewBuilder.appendParam("words_content", word);
        if (teenSugWord != null) {
            id = teenSugWord.getId();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", id);
        eventMapBuilderNewBuilder.appendParam("impr_id", this.g.A.get("impr_id"));
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LJFF(this.g.A.get("impr_id")));
        eventMapBuilderNewBuilder.appendParam("search_position", this.g.A.get("search_position"));
        eventMapBuilderNewBuilder.appendParam("raw_query", this.g.z);
        eventMapBuilderNewBuilder.appendParam("sug_type", str);
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("click_type", str2);
            str3 = "trending_words_click";
        } else {
            str3 = "trending_words_show";
        }
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent(str3, mapBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BKC(C0BKF c0bkf, View itemView, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.g = c0bkf;
        this.b = "";
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zhy);
        this.f = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zhw), new ACListenerS19S0200000_6(function1, this, 126));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zhx);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS616S0100000_6(this, 12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS19S0200000_6(function12, this, NitaOptAB.OPEN_ALL));
    }
}
