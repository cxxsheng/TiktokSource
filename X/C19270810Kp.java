package X;

import Y.ACListenerS33S0200000_20;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19270810Kp extends RecyclerView.Adapter<C19270710Ko> {
    public final String a;
    public final AwemeListPanelParams b;
    public final InterfaceC830090Waa c;
    public List<C0WDV> d;
    public String e;
    public String f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C0WDV> list = this.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11ad, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C19270710Ko(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, X.0WDV, java.lang.Object] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0WDV c0wdv;
        C19270710Ko holder = (C19270710Ko) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C0WDV> list = this.d;
        String strLIZ = null;
        if (list != null && (c0wdv = list.get(i)) != 0) {
            String keyword = this.e;
            holder.getClass();
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            holder.a = c0wdv;
            String strLIZ2 = c0wdv.LIZ();
            if (strLIZ2 != null) {
                SpannableString spannableString = new SpannableString(strLIZ2);
                try {
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(keyword);
                    Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
                    Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(strLIZ2);
                    Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                    while (matcher.find()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15")), matcher.start(), matcher.end(), 33);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.scr1.vie.fls2", "hig1kwo", "java/lang/Exception", ProfileManager.VERSION);
                }
                holder.f.setText(spannableString);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.g, new ACListenerS33S0200000_20(c0wdv, this, 56));
            C0WDW c0wdwLIZIZ = c0wdv.LIZIZ();
            if (c0wdwLIZIZ != null) {
                strLIZ = c0wdwLIZIZ.LIZ();
            }
            LLLLIL("livesdk_co_play_trending_words_show", strLIZ, c0wdv.LIZ());
        }
    }

    public C19270810Kp(String userType, AwemeListPanelParams params, InterfaceC830090Waa listener) {
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = userType;
        this.b = params;
        this.c = listener;
        this.e = "";
        this.f = "";
    }

    public final void LLLLIL(String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        C19273510Lq c19273510Lq = this.b.LJ;
        String str9 = null;
        if (c19273510Lq != null) {
            str4 = c19273510Lq.LIZJ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str4);
        C19273510Lq c19273510Lq2 = this.b.LJ;
        if (c19273510Lq2 != null) {
            str5 = c19273510Lq2.LIZLLL;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", str5);
        C19273510Lq c19273510Lq3 = this.b.LJ;
        if (c19273510Lq3 != null) {
            str6 = c19273510Lq3.LJFF;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", str6);
        eventMapBuilderNewBuilder.appendParam("user_type", this.a);
        eventMapBuilderNewBuilder.appendParam("impr_id", this.f);
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("words_content", str3);
        eventMapBuilderNewBuilder.appendParam("raw_query", this.e);
        if (Intrinsics.areEqual(this.a, "guest")) {
            C19273510Lq c19273510Lq4 = this.b.LJ;
            if (c19273510Lq4 != null) {
                str7 = c19273510Lq4.LJI;
            } else {
                str7 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str7);
            C19273510Lq c19273510Lq5 = this.b.LJ;
            if (c19273510Lq5 != null) {
                str8 = c19273510Lq5.LJII;
            } else {
                str8 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str8);
            C19273510Lq c19273510Lq6 = this.b.LJ;
            if (c19273510Lq6 != null) {
                str9 = c19273510Lq6.LJIIIIZZ;
            }
            eventMapBuilderNewBuilder.appendParam("action_type", str9);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.screen.widget.FlsSearchSugAdapter", "com.ss.android.ugc.aweme.feedliveshare.screen.widget.FlsSearchSugAdapter", "reportSugWord", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
