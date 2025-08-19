package com.bytedance.android.livesdk.interactivity.publicscreen.highlight.comp;

import X.C1448570ngq;
import X.C1587850rJU;
import X.C1589310rLq;
import X.C1594220rTl;
import X.C2489709iW;
import X.C260050A0y;
import X.C274780Aj3;
import X.C774850UKy;
import X.InterfaceC1594150rTe;
import X.InterfaceC1594180rTh;
import X.InterfaceC1594660rUT;
import X.InterfaceC1595970rWa;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.PSHighlightRenderHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.PSHighlightType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.TriggerKey;
import com.bytedance.android.livesdk.interactivity.api.settings.config.PSHighlightCommonConfig;
import com.bytedance.android.livesdk.interactivity.publicscreen.highlight.comp.PSHighlightCommonComp;
import com.bytedance.android.livesdk.interactivity.service.richcontent.LiveRichContentEngine;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.RoomHighlightAreaContainerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class PSHighlightCommonComp extends AbsPSHighlightComp implements InterfaceC1594180rTh {
    public RoomHighlightAreaContainerMessage LJFF;
    public final PSHighlightType LJI;
    public final Context LJII;
    public View LJIIIIZZ;
    public TextView LJIIIZ;
    public Disposable LJIIJ;
    public final CompositeDisposable LJIIJJI;
    public final Map<C2489709iW, List<InterfaceC1594150rTe>> LJIIL;

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
    public final InterfaceC1594660rUT LJI() {
        return this.LJI;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
    public final void LJIIIZ() {
        LJIJI();
    }

    public final C260050A0y LJIJJ() {
        return this.LJFF.getHighlightAreaContainer();
    }

    @Override // X.InterfaceC1594730rUa
    public final View getView() {
        return LJIJI();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
    public final void LIZIZ() {
        Disposable disposable = this.LJIIJ;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.LJIIJ = null;
        super.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
    public final String LJ() {
        Long l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJI.getType());
        sb.append('_');
        sb.append(this.LJI.getBizScene());
        sb.append('_');
        C260050A0y c260050A0yLJIJJ = LJIJJ();
        if (c260050A0yLJIJJ != null) {
            l = c260050A0yLJIJJ.e;
        } else {
            l = null;
        }
        sb.append(l);
        return StringBuilderCache.release(sb);
    }

    public final View LJIJI() {
        View viewInflate = this.LJIIIIZZ;
        TextView textView = null;
        if (viewInflate == null) {
            viewInflate = View.inflate(this.LJII, R.layout.__res_0x7f0d4077, null);
            this.LJIIIIZZ = viewInflate;
        }
        View view = this.LJIIIIZZ;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1i7_res_0x7f0ab32f);
        }
        this.LJIIIZ = textView;
        PSHighlightRenderHelper.LIZ(this.LIZJ, textView);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
    public final void LJIIJ() {
        Disposable disposable = this.LJIIJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIJ = null;
        this.LJIIJJI.clear();
        Iterator it = ((LinkedHashMap) this.LJIIL).values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1594150rTe) it2.next()).release();
            }
        }
        ((LinkedHashMap) this.LJIIL).clear();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
    public final void LJIIL() {
        Long l;
        String str;
        Room room;
        Map<String, String> map;
        String str2;
        long jLIZ;
        Long l2;
        Object objLIZJ = LIZJ("extra_key_reshow_from_rotate");
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(objLIZJ, bool)) {
            Disposable disposable = this.LJIIJ;
            if (disposable != null) {
                disposable.dispose();
            }
            C260050A0y c260050A0yLJIJJ = LJIJJ();
            if (c260050A0yLJIJJ != null && (l2 = c260050A0yLJIJJ.h) != null) {
                jLIZ = l2.longValue();
            } else {
                PSHighlightCommonConfig value = PSHighlightCommonConfig.LIZLLL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                jLIZ = value.LIZ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("highlight common comp show duration is ");
            sb.append(jLIZ);
            C1448570ngq.LIZJ(StringBuilderCache.release(sb));
            Observable<Long> observableTimer = Observable.timer(jLIZ, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            this.LJIIJ = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS916S0100000_32(this, 818), 19));
        }
        LJJ(this.LJFF);
        LJIJ(AFLambdaS330S0000000_32.get$arr$(342), true);
        if (!Intrinsics.areEqual(LIZJ("extra_key_reshow_from_rotate"), bool)) {
            Pair[] pairArr = new Pair[1];
            C260050A0y c260050A0yLJIJJ2 = LJIJJ();
            Long lValueOf = null;
            if (c260050A0yLJIJJ2 != null) {
                l = c260050A0yLJIJJ2.e;
            } else {
                l = null;
            }
            pairArr[0] = TuplesKt.to("interaction_theme_id", String.valueOf(l));
            Map extra = MapsKt__MapsKt.mutableMapOf(pairArr);
            C260050A0y c260050A0yLJIJJ3 = LJIJJ();
            if (c260050A0yLJIJJ3 != null && (map = c260050A0yLJIJJ3.f) != null && (str2 = map.get("interaction_theme_long_text")) != null) {
                extra.put("interaction_theme_long_text", str2);
            }
            DataCenter dataCenter = this.LIZJ;
            String msgShowType = this.LJI.getBizScene();
            boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(this.LIZJ, false);
            DataCenter dataCenter2 = this.LIZJ;
            if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null) {
                lValueOf = Long.valueOf(room.getId());
            }
            String roomId = String.valueOf(lValueOf);
            Intrinsics.checkNotNullParameter(msgShowType, "msgShowType");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(extra, "extra");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("msg_show_type", msgShowType);
            linkedHashMap.put("live_type", C1448570ngq.LIZIZ(dataCenter));
            if (zIsAnchor) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_anchor", str);
            linkedHashMap.put("room_id", roomId);
            linkedHashMap.put("live_sub_type", C1448570ngq.LIZ(dataCenter));
            linkedHashMap.putAll(extra);
            MiddlewareLiveLogger.inst().sendLog("livesdk_public_screen_emphasize_msg_show", linkedHashMap, C274780Aj3.class, IRoom.class);
        }
        ((Map) this.LIZLLL.getValue()).remove("extra_key_reshow_from_rotate");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0rTa] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL() {
        /*
            r8 = this;
            android.widget.TextView r3 = r8.LJIIIZ
            r4 = 0
            if (r3 == 0) goto L26
            X.0rTa r1 = new X.0rTa
            r1.<init>()
            int r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.PSHighlightRenderHelper.LIZ
            X.0rTY r2 = new X.0rTY
            r2.<init>()
            X.0hau r0 = new X.0hau
            r0.<init>()
            r3.setMovementMethod(r0)
            r3.setHighlightColor(r4)
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 719(0x2cf, float:1.008E-42)
            r1.<init>(r2, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r1)
        L26:
            java.lang.String r0 = "extra_key_reshow_from_rotate"
            java.lang.Object r1 = r8.LIZJ(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Ld5
            java.util.Map<X.09iW, java.util.List<X.0rTe>> r0 = r8.LJIIL
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            com.bytedance.android.livesdk.message.model.RoomHighlightAreaContainerMessage r0 = r8.LJFF
            X.0A0y r0 = r0.getHighlightAreaContainer()
            if (r0 == 0) goto L9a
            java.util.List<X.09iW> r0 = r0.i
            if (r0 == 0) goto L9a
            java.util.Iterator r7 = r0.iterator()
        L4b:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r6 = r7.next()
            X.09iW r6 = (X.C2489709iW) r6
            java.util.Map<X.09iW, java.util.List<X.0rTe>> r5 = r8.LJIIL
            X.0rTi r0 = r8.LIZLLL()
            if (r0 == 0) goto L92
            X.0rTg r0 = r0.nc0()
            if (r0 == 0) goto L92
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r8.LIZJ
            if (r6 == 0) goto L8c
            java.util.List<X.0rTf> r0 = r0.LIZ
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L76:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r0 = r1.next()
            X.0rTf r0 = (X.InterfaceC1594160rTf) r0
            com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.trigger.TopicWithoutClickThenDismissTrigger r0 = r0.LIZ(r3, r6)
            if (r0 == 0) goto L76
            r2.add(r0)
            goto L76
        L8c:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
            if (r2 != 0) goto L96
        L92:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L96:
            r5.put(r6, r2)
            goto L4b
        L9a:
            java.util.Map<X.09iW, java.util.List<X.0rTe>> r0 = r8.LJIIL
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        La6:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Ld5
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            X.09iW r2 = (X.C2489709iW) r2
            java.lang.Object r0 = r0.getValue()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r1 = r0.iterator()
        Lc2:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La6
            java.lang.Object r0 = r1.next()
            X.0rTe r0 = (X.InterfaceC1594150rTe) r0
            r0.LIZIZ(r8)
            r0.LIZ(r2)
            goto Lc2
        Ld5:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r8.LIZJ
            if (r0 == 0) goto L101
            boolean r1 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.isAnchor(r0, r4)
            r0 = 1
            if (r1 != r0) goto L101
            com.bytedance.android.livesdk.rxbus.RxBus r1 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            java.lang.Class<X.05vD> r0 = X.C1549205vD.class
            io.reactivex.Observable r3 = r1.LIZIZ(r0)
            kotlin.jvm.internal.ALambdaS916S0100000_32 r2 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 819(0x333, float:1.148E-42)
            r2.<init>(r8, r0)
            Y.AConsumerS106S0100000_19 r1 = new Y.AConsumerS106S0100000_19
            r0 = 19
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r3.subscribe(r1)
            io.reactivex.disposables.CompositeDisposable r0 = r8.LJIIJJI
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
        L101:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.highlight.comp.PSHighlightCommonComp.LJIILL():void");
    }

    public static boolean LJIL(RoomHighlightAreaContainerMessage roomHighlightAreaContainerMessage) {
        PublicAreaCommon publicAreaCommon;
        if (!C1587850rJU.LIZ.getValue().booleanValue() || (publicAreaCommon = roomHighlightAreaContainerMessage.getPublicAreaCommon()) == null || !publicAreaCommon.getHasTailButton()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1594180rTh
    public final void LIZ(TriggerKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (C774850UKy.LIZ[key.ordinal()] == 1) {
            if (LJII()) {
                return;
            }
            LJIJ(new ALambdaS863S0100000_32(this, 296), false);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void LJJ(RoomHighlightAreaContainerMessage areaContainerMessage) {
        IText iText;
        Intrinsics.checkNotNullParameter(areaContainerMessage, "areaContainerMessage");
        int i = PSHighlightRenderHelper.LIZ;
        TextView textView = this.LJIIIZ;
        if (textView != null) {
            int i2 = PSHighlightRenderHelper.LIZIZ;
            int i3 = PSHighlightRenderHelper.LIZJ;
            textView.setPadding(i2, i3, i2, i3);
        }
        this.LJFF = areaContainerMessage;
        C260050A0y c260050A0yLJIJJ = LJIJJ();
        if (c260050A0yLJIJJ != null && (iText = c260050A0yLJIJJ.d) != null) {
            LiveRichContentEngine.LIZ().LIZ().LIZJ(C1589310rLq.LIZ(iText, null, 1.0f), (C1594220rTl) PSHighlightRenderHelper.LIZLLL.getValue(), new InterfaceC1595970rWa() { // from class: X.0rTd
                @Override // X.InterfaceC1595970rWa
                public final void LIZIZ(C1592980rRl rendResult) {
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                }

                @Override // X.InterfaceC1595970rWa
                public final void LIZLLL(C1592980rRl rendResult) {
                    TextView textView2;
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    TextView textView3 = this.LIZ.LJIIIZ;
                    if (textView3 != null) {
                        textView3.setText(rendResult.LIZ);
                    }
                    if (PSHighlightCommonComp.LJIL(this.LIZ.LJFF) && (textView2 = this.LIZ.LJIIIZ) != null) {
                        TimonTransmit.android_view_View_post(textView2, new RunnableC291710BOs(textView2));
                    }
                }
            });
        }
    }

    public final void LJIJJLI(String clickArea) {
        Long l;
        String str;
        Room room;
        Map<String, String> map;
        String str2;
        Pair[] pairArr = new Pair[1];
        C260050A0y c260050A0yLJIJJ = LJIJJ();
        Long lValueOf = null;
        if (c260050A0yLJIJJ != null) {
            l = c260050A0yLJIJJ.e;
        } else {
            l = null;
        }
        pairArr[0] = TuplesKt.to("interaction_theme_id", String.valueOf(l));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C260050A0y c260050A0yLJIJJ2 = LJIJJ();
        if (c260050A0yLJIJJ2 != null && (map = c260050A0yLJIJJ2.f) != null && (str2 = map.get("interaction_theme_long_text")) != null) {
            mapMutableMapOf.put("interaction_theme_long_text", str2);
        }
        mapMutableMapOf.put("live_type", C1448570ngq.LIZIZ(this.LIZJ));
        mapMutableMapOf.put("live_sub_type", C1448570ngq.LIZ(this.LIZJ));
        DataCenter dataCenter = this.LIZJ;
        String msgShowType = this.LJI.getBizScene();
        boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(this.LIZJ, false);
        DataCenter dataCenter2 = this.LIZJ;
        if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null) {
            lValueOf = Long.valueOf(room.getId());
        }
        String roomId = String.valueOf(lValueOf);
        Intrinsics.checkNotNullParameter(msgShowType, "msgShowType");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_show_type", msgShowType);
        linkedHashMap.put("live_type", C1448570ngq.LIZIZ(dataCenter));
        linkedHashMap.put("live_sub_type", C1448570ngq.LIZ(dataCenter));
        if (zIsAnchor) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_anchor", str);
        linkedHashMap.put("room_id", roomId);
        linkedHashMap.put("click_area", clickArea);
        linkedHashMap.putAll(mapMutableMapOf);
        MiddlewareLiveLogger.inst().sendLog("livesdk_public_screen_emphasize_msg_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public final void LJIJ(Function0 function0, boolean z) {
        PSHighlightRenderHelper.LIZIZ(this.LJIIIIZZ, z, PSHighlightRenderHelper.AnimType.VerticalFadeSlide, new ALambdaS863S0100000_32(function0, (Function0<Unit>) 295)).LIZJ();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PSHighlightCommonComp(RoomHighlightAreaContainerMessage containerMessage, PSHighlightType type, Context context, DataCenter dataCenter) {
        Long l;
        Intrinsics.checkNotNullParameter(containerMessage, "containerMessage");
        Intrinsics.checkNotNullParameter(type, "type");
        C260050A0y highlightAreaContainer = containerMessage.getHighlightAreaContainer();
        if (highlightAreaContainer != null) {
            l = highlightAreaContainer.e;
        } else {
            l = null;
        }
        super(String.valueOf(l), type, dataCenter);
        this.LJFF = containerMessage;
        this.LJI = type;
        this.LJII = context;
        this.LJIIJJI = new CompositeDisposable();
        this.LJIIL = new LinkedHashMap();
    }
}
