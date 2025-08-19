package X;

import Y.ACListenerS43S0100000_6;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Br0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305190Br0 extends C305200Br1 {
    public final C305150Bqw a;
    public TeenHotSpot b;
    public final SmartImageView c;
    public final DmtTextView d;
    public final DmtTextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C305190Br0(C305150Bqw dependencyCenter, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(dependencyCenter, "dependencyCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = dependencyCenter;
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.krd);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kre);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.krf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS43S0100000_6(this, 649));
    }

    public static void h2(TeenHotSpot teenHotSpot, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_page", "trending_list");
        eventMapBuilderNewBuilder.appendParam("enter_from", "trending_list");
        eventMapBuilderNewBuilder.appendParam("trending_topic_id", teenHotSpot.getHotId());
        eventMapBuilderNewBuilder.appendParam("trending_topic_name", teenHotSpot.getTitle());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent(str, mapBuilder);
    }
}
