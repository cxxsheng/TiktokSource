package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.commonbiz.performance.prefetch.SearchAiFeedPrefetchCore;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hJG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203310hJG implements InterfaceC895730YyG {
    public final C1202560hI3 LIZ;
    public InterfaceC1203470hJW LIZIZ;
    public final Keva LIZJ;
    public final C1203400hJP LIZLLL;

    @Override // X.InterfaceC895730YyG
    public final Map LIZIZ() {
        HashMap map = new HashMap();
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rounds_rank_");
        sb.append(this.LIZ.LIZ.getGroupId());
        map.put("rounds_rank", Integer.valueOf(keva.getInt(StringBuilderCache.release(sb), 0)));
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hJP] */
    public C1203310hJG(C1202560hI3 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_search_scene_info", 1);
        this.LIZLLL = new JsEventSubscriber() { // from class: X.0hJP
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                InterfaceC1203470hJW interfaceC1203470hJW;
                InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
                View viewLJJIJL;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "search_ai_feed_rs_render_end") && (interfaceC1203470hJW = this.a.LIZIZ) != null && (interfaceC891850Ys0LJIILIIL = interfaceC1203470hJW.LJIILIIL()) != null && (viewLJJIJL = interfaceC891850Ys0LJIILIIL.LJJIJL()) != null) {
                    final C1203310hJG c1203310hJG = this.a;
                    TimonTransmit.android_view_View_postDelayed(viewLJJIJL, new Runnable() { // from class: X.0hJX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1203810hK4 interfaceC1203810hK4LIZ;
                            InterfaceC1203470hJW interfaceC1203470hJW2 = c1203310hJG.LIZIZ;
                            if (interfaceC1203470hJW2 != null && (interfaceC1203810hK4LIZ = interfaceC1203470hJW2.LIZ()) != null) {
                                interfaceC1203810hK4LIZ.LJJIJLIJ(true);
                            }
                        }
                    }, 300L);
                }
            }
        };
    }

    @Override // X.InterfaceC895730YyG
    public final Map<String, Object> LIZ(DynamicCardData dynamicCardData) {
        String schema;
        String schema2;
        String str;
        InterfaceC1204520hLD aiTTS;
        InterfaceC1204490hLA interfaceC1204490hLALJIILLIIL;
        SearchAiFeedPrefetchCore searchAiFeedPrefetchCore;
        C535030Krq<T> c535030Krq;
        Object obj = null;
        if (dynamicCardData != null) {
            schema = dynamicCardData.getSchema();
        } else {
            schema = null;
        }
        if (Intrinsics.areEqual(schema, C1203720hJv.LIZ)) {
            str = "/aweme/v1/search/gpt/aisearch/get_video_summary/";
        } else {
            if (C0Z97.LIZIZ) {
                if (dynamicCardData != null) {
                    schema2 = dynamicCardData.getSchema();
                } else {
                    schema2 = null;
                }
                if (Intrinsics.areEqual(schema2, C1203720hJv.LIZIZ)) {
                    str = "/aweme/v1/search/gpt/aisearch/get_feed_rs";
                }
            }
            return new HashMap();
        }
        InterfaceC1197080h9D interfaceC1197080h9DLIZ = C1197070h9C.LIZ(str, this.LIZ.LIZ.getGroupId());
        if ((interfaceC1197080h9DLIZ instanceof SearchAiFeedPrefetchCore) && (searchAiFeedPrefetchCore = (SearchAiFeedPrefetchCore) interfaceC1197080h9DLIZ) != null && (c535030Krq = searchAiFeedPrefetchCore.LIZIZ) != 0 && (obj = c535030Krq.LIZIZ) != null) {
            C1197070h9C.LIZIZ(str, this.LIZ.LIZ.getGroupId());
        }
        String strLIZ = C1200420hEb.LIZ(this.LIZ.LIZ.getGroupId());
        boolean z = true;
        Pair[] pairArr = new Pair[1];
        String str2 = "";
        if (obj == null) {
            obj = "";
        }
        boolean zLJI = false;
        pairArr[0] = TuplesKt.to("prefetch_data", obj);
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1202690hIG c1202690hIG = this.LIZ.LJ;
        String str3 = c1202690hIG.LJ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = c1202690hIG.LJFF;
        if (str4 != null) {
            str2 = str4;
        }
        if (Intrinsics.areEqual(str, "/aweme/v1/search/gpt/aisearch/get_video_summary/")) {
            mapMutableMapOf.put("has_summary", Boolean.valueOf(this.LIZ.LJ.LIZLLL));
            InterfaceC1203470hJW interfaceC1203470hJW = this.LIZIZ;
            if (interfaceC1203470hJW == null || (interfaceC1204490hLALJIILLIIL = interfaceC1203470hJW.LJIILLIIL()) == null || !interfaceC1204490hLALJIILLIIL.LJI()) {
                z = false;
            }
            mapMutableMapOf.put("has_history", Boolean.valueOf(z));
            mapMutableMapOf.put("creator_name", str3);
            mapMutableMapOf.put("creator_avatar_url", str2);
            InterfaceC1203470hJW interfaceC1203470hJW2 = this.LIZIZ;
            if (interfaceC1203470hJW2 != null && (aiTTS = interfaceC1203470hJW2.getAiTTS()) != null) {
                zLJI = aiTTS.LJI();
            }
            mapMutableMapOf.put("is_voice_playing", Boolean.valueOf(zLJI));
        }
        if (Intrinsics.areEqual(str, "/aweme/v1/search/gpt/aisearch/get_feed_rs")) {
            mapMutableMapOf.put("conversation_id", strLIZ);
            mapMutableMapOf.put("creator_name", str3);
            mapMutableMapOf.put("creator_avatar_url", str2);
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[PHI: r4
      0x0052: PHI (r4v11 java.lang.Integer) = (r4v1 java.lang.Integer), (r4v0 java.lang.Integer) binds: [B:19:0x0050, B:13:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae A[PHI: r4
      0x00ae: PHI (r4v4 java.lang.Integer) = (r4v1 java.lang.Integer), (r4v11 java.lang.Integer) binds: [B:19:0x0050, B:20:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.Boolean r9) {
        /*
            r8 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            r7 = 1
            if (r0 != 0) goto L1b
            X.0hI3 r0 = r8.LIZ
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r0.LIZ
            java.lang.String r0 = r0.getGroupId()
            java.lang.String r0 = X.C1200420hEb.LIZ(r0)
            int r0 = r0.length()
            if (r0 != 0) goto L99
        L1b:
            X.0hJW r0 = r8.LIZIZ
            r4 = 0
            if (r0 == 0) goto Lb0
            X.0Ys0 r3 = r0.LJIILIIL()
        L24:
            X.0hI3 r0 = r8.LIZ
            X.0hIG r6 = r0.LJ
            int r5 = X.C0Z97.LIZ
            if (r5 == 0) goto L31
            if (r5 == r7) goto L31
            r0 = 2
            if (r5 != r0) goto L52
        L31:
            boolean r0 = r6.LIZJ
            if (r0 != 0) goto L50
            if (r3 == 0) goto L49
            X.0ZCc r4 = X.C899950ZCc.LIZ
            X.0hJQ r2 = new X.0hJQ
            java.lang.String r1 = r6.LIZ
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.LIZIZ
            r2.<init>(r1, r0)
            X.0Z6o r0 = r4.LJII(r2)
            r3.LJJIIJ(r0)
        L49:
            r0 = 666653(0xa2c1d, float:9.3418E-40)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L50:
            if (r5 == 0) goto Lae
        L52:
            if (r5 == r7) goto Lae
            r0 = 0
        L55:
            r2 = 999(0x3e7, float:1.4E-42)
            if (r0 == 0) goto L6c
            if (r3 == 0) goto L66
            X.0ZCc r1 = X.C899950ZCc.LIZ
            java.lang.String r0 = X.C1203720hJv.LIZ
            X.0Z6o r0 = r1.LIZLLL(r0)
            r3.LJJIIJ(r0)
        L66:
            if (r4 != 0) goto L6c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
        L6c:
            boolean r0 = X.C0Z97.LIZIZ
            if (r0 == 0) goto L83
            r0 = 6
            if (r5 != r0) goto L9a
            X.0hJW r0 = r8.LIZIZ
            if (r0 == 0) goto L9a
            X.0hLA r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L9a
            boolean r0 = r0.LJI()
            if (r0 != 0) goto L9a
        L83:
            if (r4 == 0) goto L99
        L85:
            int r2 = r4.intValue()
            if (r3 == 0) goto L99
            android.view.View r1 = r3.LJJIJL()
            if (r1 == 0) goto L99
            X.0hJY r0 = new X.0hJY
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L99:
            return
        L9a:
            if (r3 == 0) goto La7
            X.0ZCc r1 = X.C899950ZCc.LIZ
            java.lang.String r0 = X.C1203720hJv.LIZIZ
            X.0Z6o r0 = r1.LIZLLL(r0)
            r3.LJJIIJ(r0)
        La7:
            if (r4 != 0) goto L85
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            goto L83
        Lae:
            r0 = 1
            goto L55
        Lb0:
            r3 = r4
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1203310hJG.LIZLLL(java.lang.Boolean):void");
    }

    public final boolean LIZJ(AiContextViewModel aiContextViewModel, Boolean bool) {
        if ((Intrinsics.areEqual(bool, Boolean.TRUE) || aiContextViewModel == null || !aiContextViewModel.bl1().LIZ()) && C0Z97.LIZ == 6) {
            return true;
        }
        return false;
    }
}
