package X;

import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.effect.EffectLocation;
import com.ss.android.ugc.aweme.effect.EffectLocationMessage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;
import com.ss.android.ugc.gamora.editor.effectsticker.business.EditInteractExtra;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0U98, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U98 implements MessageCenter.Listener {
    public String a = "";
    public String b = "";
    public boolean c = true;
    public final LinkedHashMap<String, List<NormalTrackTimeStamp>> d = new LinkedHashMap<>();
    public final LinkedHashMap<String, ExtraParams> e = new LinkedHashMap<>();

    public C0U98() {
        MessageCenter.init();
        MessageCenter.addListener(this);
    }

    public final List<InteractStickerStruct> LIZJ() {
        if (!this.c) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        LinkedList linkedList = new LinkedList();
        int i = 0;
        for (Map.Entry<String, List<NormalTrackTimeStamp>> entry : this.d.entrySet()) {
            String key = entry.getKey();
            List<NormalTrackTimeStamp> value = entry.getValue();
            ExtraParams extraParams = this.e.get(key);
            if (!value.isEmpty() && extraParams != null) {
                EditInteractExtra editInteractExtra = new EditInteractExtra();
                editInteractExtra.formatFromExtraParams(extraParams, key);
                InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("interaction_extra", editInteractExtra);
                interactStickerStruct.setAttr(GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), linkedHashMap));
                interactStickerStruct.setType(2);
                interactStickerStruct.setIndex(i);
                interactStickerStruct.setTrackList(GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), value));
                linkedList.add(interactStickerStruct);
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveToBusinessData: trackList = ");
                sb.append(interactStickerStruct.getTrackList());
                C1G59.LIZLLL(c1dwt, "interactSticker", StringBuilderCache.release(sb));
                i++;
            }
        }
        return linkedList;
    }

    public final void LIZ(ExtraParams extraParams) {
        List<EffectLocation> locations;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        if (!this.c || Intrinsics.areEqual(this.a, "")) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<NormalTrackTimeStamp> list = this.d.get(this.b);
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        try {
            EffectLocationMessage effectLocationMessage = (EffectLocationMessage) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), this.a, EffectLocationMessage.class);
            if (effectLocationMessage != null && (locations = effectLocationMessage.getLocations()) != null && !locations.isEmpty()) {
                LinkedList linkedList = new LinkedList();
                for (EffectLocation effectLocation : effectLocationMessage.getLocations()) {
                    NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
                    normalTrackTimeStamp.setPts(-1);
                    normalTrackTimeStamp.setWidth(effectLocation.getW());
                    normalTrackTimeStamp.setHeight(effectLocation.getH());
                    normalTrackTimeStamp.setX(effectLocation.getX());
                    normalTrackTimeStamp.setY(effectLocation.getY());
                    normalTrackTimeStamp.setScale(Float.valueOf(1.0f));
                    normalTrackTimeStamp.setRotation(effectLocation.getR());
                    linkedList.add(normalTrackTimeStamp);
                }
                arrayList.addAll(linkedList);
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addTimestampToTrack: ");
                sb.append(GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), linkedList));
                C1G59.LIZLLL(c1dwt, "interactSticker", StringBuilderCache.release(sb));
                this.d.put(this.b, arrayList);
                this.e.put(this.b, extraParams);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.bu.edi17", "atista8ttra", "org/json/JSONException", ProfileManager.VERSION);
            CreativeMonitorExperiment.LIZIZ(4, null, "interact json parse error");
        }
    }

    public final void LIZIZ(String str) {
        List<InteractStickerStruct> listLJIILJJIL;
        String trackList;
        Map map;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        NormalTrackTimeStamp[] normalTrackTimeStampArr;
        if (this.c && (listLJIILJJIL = C0TMS.LJIILJJIL(str, InteractTrackPage.TRACK_PAGE_EDIT)) != null && !listLJIILJJIL.isEmpty()) {
            try {
                for (InteractStickerStruct interactStickerStruct : listLJIILJJIL) {
                    if (interactStickerStruct.getType() == 2 && !Intrinsics.areEqual(interactStickerStruct.getAttr(), "") && (trackList = interactStickerStruct.getTrackList()) != null && trackList.length() != 0 && (map = (Map) CreativeNetworkFactory.LIZLLL().fromJson(interactStickerStruct.getAttr(), Map.class)) != null && map.containsKey("interaction_extra")) {
                        Map map2 = (Map) map.get("interaction_extra");
                        if (map2 != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2));
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        }
                        EditInteractExtra editInteractExtra = (EditInteractExtra) CreativeNetworkFactory.LIZLLL().fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, EditInteractExtra.class);
                        if (editInteractExtra != null && !Intrinsics.areEqual(editInteractExtra.getStickerId(), "") && (normalTrackTimeStampArr = (NormalTrackTimeStamp[]) CreativeNetworkFactory.LIZLLL().fromJson(interactStickerStruct.getTrackList(), NormalTrackTimeStamp[].class)) != null && normalTrackTimeStampArr.length != 0) {
                            this.d.put(editInteractExtra.getStickerId(), new ArrayList(CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(normalTrackTimeStampArr, normalTrackTimeStampArr.length))));
                            this.e.put(editInteractExtra.getStickerId(), editInteractExtra.toExtraParams());
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.bu.edi17", "inwdr", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment.LIZIZ(4, null, "interact json parse error");
            }
        }
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (i == 28 && str != null) {
            this.a = str;
        }
    }
}
