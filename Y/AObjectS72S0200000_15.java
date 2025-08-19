package Y;

import X.C0PN5;
import X.C0PWW;
import X.C0QC5;
import X.C268680AYd;
import X.C647790PMg;
import X.C650330PWa;
import X.InterfaceC1162704Zy;
import X.InterfaceC291430BNq;
import X.InterfaceC653610Pdc;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType;
import com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget;
import com.bytedance.android.live.soloktv.fragment.PracticeSongFragment;
import com.bytedance.android.live.soloktv.tuningpanel.callback.SoloKtvTuningButtonOuterCallback;
import com.bytedance.android.live.soloktv.view.LyricSeekLine;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongViceSingerTuningButtonOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.anchor.AnchorKtvComponentStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class AObjectS72S0200000_15 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
        }
    }

    public static final void onChanged$4(AObjectS72S0200000_15 aObjectS72S0200000_15, Object obj) {
        ((InterfaceC291430BNq) aObjectS72S0200000_15.l0).LLIIJLIL(new ALambdaS488S0200000_15((SoloKtvTuningButtonOuterCallback) aObjectS72S0200000_15.l1, (Boolean) obj, 55), TuningButtonType.ECHO_ITEM, false);
    }

    public static final void onChanged$7(AObjectS72S0200000_15 aObjectS72S0200000_15, Object obj) {
        ((InterfaceC291430BNq) aObjectS72S0200000_15.l0).LLIIJLIL(new ALambdaS488S0200000_15((KSongViceSingerTuningButtonOuterCallback) aObjectS72S0200000_15.l1, (Boolean) obj, 92), TuningButtonType.ECHO_ITEM, false);
    }

    public static final void onChanged$10(AObjectS72S0200000_15 aObjectS72S0200000_15, Object obj) {
        long jLongValue;
        long jFl1;
        Long l = (Long) obj;
        Long lZk1 = ((C0PWW) aObjectS72S0200000_15.l0).Zk1();
        long jLongValue2 = 0;
        if (lZk1 != null) {
            jLongValue = lZk1.longValue();
        } else {
            jLongValue = 0;
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null) {
            jFl1 = c650330PWaLIZ.fl1();
        } else {
            jFl1 = 0;
        }
        if (l != null) {
            jLongValue2 = l.longValue();
        }
        ((AnchorKtvComponentStrategy) aObjectS72S0200000_15.l1).LJIILIIL(jLongValue2 + jLongValue + jFl1);
    }

    public static final void onChanged$3(AObjectS72S0200000_15 aObjectS72S0200000_15, Object obj) {
        if (!Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((View) aObjectS72S0200000_15.l0).setVisibility(0);
            LyricSeekLine lyricSeekLine = ((PracticeSongFragment) aObjectS72S0200000_15.l1).G;
            if (lyricSeekLine != null) {
                lyricSeekLine.setVisibility(8);
            }
            InterfaceC653610Pdc interfaceC653610PdcFV = ((PracticeSongFragment) aObjectS72S0200000_15.l1).FV();
            if (interfaceC653610PdcFV != null) {
                interfaceC653610PdcFV.LJIIJ(null);
            }
            ((PracticeSongFragment) aObjectS72S0200000_15.l1).f6182J = null;
            return;
        }
        ((View) aObjectS72S0200000_15.l0).setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$8(Y.AObjectS72S0200000_15 r4, java.lang.Object r5) {
        /*
            java.lang.Object r1 = r4.l0
            X.0Pl9 r1 = (X.C658280Pl9) r1
            com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType r0 = com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType.EAR_BACK_VOLUME
            android.view.View r3 = r1.LIZIZ(r0)
            if (r3 == 0) goto L39
            java.lang.Object r0 = r4.l1
            X.0PlB r0 = (X.C658300PlB) r0
            X.0PWu r0 = r0.LIZ
            r2 = 0
            if (r0 == 0) goto L3a
            boolean r1 = r0.LJIIJ()
            r0 = 1
            if (r1 != r0) goto L3a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r4.l1
            X.0PlB r0 = (X.C658300PlB) r0
            X.0PWu r0 = r0.LIZ
            if (r0 == 0) goto L3a
            java.lang.Boolean r0 = r0.LJIIZILJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L3a
        L36:
            r3.setVisibility(r2)
        L39:
            return
        L3a:
            r2 = 8
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS72S0200000_15.onChanged$8(Y.AObjectS72S0200000_15, java.lang.Object):void");
    }

    public static final void onChanged$0(AObjectS72S0200000_15 aObjectS72S0200000_15, Object obj) {
        AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("change start live resolution key params : ");
        anchorVideoResolutionManager.getClass();
        sb.append(AnchorVideoResolutionManager.LJII);
        AnchorVideoResolutionManager.LJIIZILJ(StringBuilderCache.release(sb));
        ((StartLiveViewModel) aObjectS72S0200000_15.l0).Ol1().setValue(AnchorVideoResolutionManager.LJII);
        VideoAudioEffectCoreManager videoAudioEffectCoreManager = (VideoAudioEffectCoreManager) aObjectS72S0200000_15.l1;
        C0QC5 c0qc5 = videoAudioEffectCoreManager.h;
        if (c0qc5 != null) {
            c0qc5.LIZ(videoAudioEffectCoreManager.LJ());
        }
        ((VideoAudioEffectCoreManager) aObjectS72S0200000_15.l1).getClass();
        ((VideoAudioEffectCoreManager) aObjectS72S0200000_15.l1).LIZLLL();
    }

    public static final void onChanged$1(AObjectS72S0200000_15 aObjectS72S0200000_15, Object obj) {
        boolean zBooleanValue;
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue2 = false;
        if (!Intrinsics.areEqual(Boolean.valueOf(((C0PN5) aObjectS72S0200000_15.l0).C), bool)) {
            C647790PMg.LIZ.LIZ("multi_camera_service_camera_status_changed", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("camera_status", String.valueOf(bool))));
        }
        C0PN5 c0pn5 = (C0PN5) aObjectS72S0200000_15.l0;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c0pn5.C = zBooleanValue;
        if (!((C0PN5) aObjectS72S0200000_15.l0).ll1().getValue().booleanValue()) {
            HamletAvatarWidget hamletAvatarWidget = (HamletAvatarWidget) aObjectS72S0200000_15.l1;
            if (bool != null) {
                zBooleanValue2 = bool.booleanValue();
            }
            hamletAvatarWidget.getClass();
            HamletAvatarWidget.Jh(zBooleanValue2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040 A[Catch: Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:11:0x0040, B:12:0x0045, B:9:0x0032), top: B:17:0x0032 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$2(Y.AObjectS72S0200000_15 r10, java.lang.Object r11) {
        /*
            com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme r11 = (com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme) r11
            java.lang.Object r0 = r10.l0
            com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.MicSeatDynamicHandler r0 = (com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.MicSeatDynamicHandler) r0
            java.lang.String r2 = r0.LJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "themeObserver, changeTheme, theme="
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = ", url="
            r1.append(r0)
            if (r11 == 0) goto L30
            com.bytedance.android.live.api.IImageModel r0 = r11.getStaticBackground()
        L1f:
            java.lang.String r0 = com.bytedance.android.live.core.utils.ImageUtil.LIZ(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            if (r11 == 0) goto L40
            goto L32
        L30:
            r0 = 0
            goto L1f
        L32:
            com.google.gson.Gson r0 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> L5c
            com.google.gson.JsonElement r0 = r0.toJsonTree(r11)     // Catch: java.lang.Exception -> L5c
            com.google.gson.JsonObject r7 = r0.getAsJsonObject()     // Catch: java.lang.Exception -> L5c
            if (r7 != 0) goto L45
        L40:
            com.google.gson.JsonObject r7 = new com.google.gson.JsonObject     // Catch: java.lang.Exception -> L5c
            r7.<init>()     // Catch: java.lang.Exception -> L5c
        L45:
            java.lang.Object r1 = r10.l1     // Catch: java.lang.Exception -> L5c
            com.bytedance.ies.sdk.widgets.DataCenter r1 = (com.bytedance.ies.sdk.widgets.DataCenter) r1     // Catch: java.lang.Exception -> L5c
            java.lang.String r0 = "data_multi_lick_dynamic_event_change"
            X.0Pv4 r2 = new X.0Pv4     // Catch: java.lang.Exception -> L5c
            java.lang.String r3 = "bg_theme"
            r4 = 0
            r9 = 94
            r5 = r4
            r6 = r4
            r8 = r4
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L5c
            r1.lambda$put$1(r0, r2)     // Catch: java.lang.Exception -> L5c
            return
        L5c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.liv1.pla4.dyn.ha.MicSeatDynamicHandler$mThemeObserver$1"
            java.lang.String r0 = "ocha1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = r10.l0
            com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.MicSeatDynamicHandler r0 = (com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.MicSeatDynamicHandler) r0
            java.lang.String r1 = r0.LJ
            java.lang.String r0 = "send AudioBGData to Lynx failed!"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS72S0200000_15.onChanged$2(Y.AObjectS72S0200000_15, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$5(Y.AObjectS72S0200000_15 r5, java.lang.Object r6) {
        /*
            java.lang.Object r1 = r5.l0
            X.0Pl9 r1 = (X.C658280Pl9) r1
            com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType r0 = com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType.EAR_BACK_VOLUME
            android.view.View r4 = r1.LIZIZ(r0)
            if (r4 == 0) goto L47
            java.lang.Object r0 = r5.l1
            X.0PlC r0 = (X.C658310PlC) r0
            X.0PWu r0 = r0.LIZ
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L48
            boolean r0 = r0.LJJIII()
            if (r0 != 0) goto L48
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 == 0) goto L48
            java.lang.Object r0 = r5.l1
            X.0PlC r0 = (X.C658310PlC) r0
            X.0PWu r0 = r0.LIZ
            if (r0 == 0) goto L48
            java.lang.Boolean r0 = r0.LJIIZILJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L48
            java.lang.Object r0 = r5.l1
            X.0PlC r0 = (X.C658310PlC) r0
            X.0PWu r0 = r0.LIZ
            if (r0 == 0) goto L48
            boolean r0 = r0.LJIIJ()
            if (r0 != r3) goto L48
        L44:
            r4.setVisibility(r2)
        L47:
            return
        L48:
            r2 = 8
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS72S0200000_15.onChanged$5(Y.AObjectS72S0200000_15, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$6(Y.AObjectS72S0200000_15 r3, java.lang.Object r4) {
        /*
            java.lang.Object r1 = r3.l0
            X.0Pl9 r1 = (X.C658280Pl9) r1
            com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType r0 = com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType.EAR_BACK_VOLUME
            android.view.View r2 = r1.LIZIZ(r0)
            if (r2 == 0) goto L40
            java.lang.Object r0 = r3.l1
            X.0PlA r0 = (X.C658290PlA) r0
            X.0PWu r0 = r0.LIZ
            boolean r0 = r0.LJJIII()
            if (r0 != 0) goto L41
            java.lang.Object r0 = r3.l1
            X.0PlA r0 = (X.C658290PlA) r0
            X.0PWu r0 = r0.LIZ
            boolean r0 = r0.LJIIJ()
            if (r0 == 0) goto L41
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r0 == 0) goto L41
            java.lang.Object r0 = r3.l1
            X.0PlA r0 = (X.C658290PlA) r0
            X.0PWu r0 = r0.LIZ
            java.lang.Boolean r0 = r0.LJIIZILJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L41
            r0 = 0
        L3d:
            r2.setVisibility(r0)
        L40:
            return
        L41:
            r0 = 8
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS72S0200000_15.onChanged$6(Y.AObjectS72S0200000_15, java.lang.Object):void");
    }

    public static final void onChanged$9(AObjectS72S0200000_15 aObjectS72S0200000_15, Object obj) {
        long jLongValue;
        long jLongValue2;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Long> mutableLiveData;
        Long value2;
        Long l = (Long) obj;
        Long lZk1 = ((C0PWW) aObjectS72S0200000_15.l0).Zk1();
        long jLongValue3 = 0;
        if (lZk1 != null) {
            jLongValue = lZk1.longValue();
        } else {
            jLongValue = 0;
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.f) != null && (value2 = mutableLiveData.getValue()) != null) {
            jLongValue2 = value2.longValue();
        } else {
            jLongValue2 = 0;
        }
        if (l != null) {
            jLongValue3 = l.longValue();
        }
        ((AnchorKtvComponentStrategy) aObjectS72S0200000_15.l1).LJIILIIL(jLongValue2 + jLongValue + jLongValue3);
    }

    public AObjectS72S0200000_15(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
