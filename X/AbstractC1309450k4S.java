package X;

import Y.ACListenerS65S0100000_28;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0k4S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1309450k4S extends AbstractC1309480k4V {
    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZLLL() {
        int i;
        super.LIZLLL();
        if (TiktokSkinHelper.isNightMode()) {
            i = R.drawable.__res_0x7f085d29;
        } else {
            i = R.drawable.__res_0x7f085d2a;
        }
        ImageView imageViewLJIIIZ = LJIIIZ();
        if (imageViewLJIIIZ != null) {
            UiExtKt.LJJIFFI(imageViewLJIIIZ, true);
        }
        ImageView imageViewLJIIIZ2 = LJIIIZ();
        if (imageViewLJIIIZ2 != null) {
            imageViewLJIIIZ2.setImageResource(i);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIIJJI(), new ACListenerS65S0100000_28(this, 88));
    }

    public final boolean LJIIL() {
        User author;
        Aweme aweme;
        User author2;
        Aweme aweme2 = this.d;
        if (aweme2 != null) {
            author = aweme2.getAuthor();
        } else {
            author = null;
        }
        if (author == null || ((aweme = this.d) != null && (author2 = aweme.getAuthor()) != null && author2.getAuthorSourceType() == 2)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1309450k4S(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void LJIILIIL(Aweme aweme) {
        long shareCount;
        String strLJIILJJIL;
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            shareCount = statistics.getShareCount();
        } else {
            shareCount = 0;
        }
        if (!C1308570k32.LIZIZ(aweme) && shareCount > 0) {
            strLJIILJJIL = C874400YBv.LIZ(shareCount);
        } else {
            strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f118a11);
        }
        TextView textViewLJIIIIZZ = LJIIIIZZ();
        if (textViewLJIIIIZZ != null) {
            textViewLJIIIIZZ.setText(strLJIILJJIL);
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onShareEvent(C1308770k3M event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme == null) {
            return;
        }
        String aid2 = aweme.getAid();
        Aweme aweme2 = this.d;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid2, aid)) {
            return;
        }
        this.d = aweme;
        LJIILIIL(aweme);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi event) {
        String str;
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (!TextUtils.equals("videoReportSuccess", JSONObjectProtectorUtils.getString(event.LIZIZ, "eventName"))) {
                return;
            }
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(event.LIZIZ, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            String string = JSONObjectProtectorUtils.getString(jSONObject, "object_id");
            Aweme aweme = this.d;
            if (aweme == null || !TextUtils.equals(aweme.getAid(), string)) {
                return;
            }
            MobParams mobParamsLJII = C2224908gu.LJII(this.a);
            HashMap<String, String> extraMob = mobParamsLJII.getExtraMob();
            if (extraMob == null || (str = extraMob.get("is_fullscreen")) == null) {
                str = "0";
            }
            if (!Intrinsics.areEqual(TeenBaseFeedPanel.r, mobParamsLJII.getEnterFrom()) || !Intrinsics.areEqual(TeenBaseFeedPanel.f12909t, str)) {
                return;
            }
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "group_id", "author_id", "is_fullscreen", "trending_topic_id", "trending_topic_name"});
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            HashMap<String, String> extraMob2 = mobParamsLJII.getExtraMob();
            if (extraMob2 != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : extraMob2.entrySet()) {
                    if (listListOf.contains(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            } else {
                linkedHashMap = null;
            }
            eventMapBuilderNewBuilder.appendParam(new HashMap<>(linkedHashMap));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("teen_report_submit", mapBuilder);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.gen.car.sin7.act19.sha149", "ojsbrocase", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZIZ(int i, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            this.d = aweme;
            LJIILIIL(aweme);
        }
    }
}
