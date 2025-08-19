package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.ugc.aweme.sticker.NormalizedSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0LE7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LE7 {
    public final C0LA6 LIZ;

    public C0LE7(C0LA6 c0la6) {
        this.LIZ = c0la6;
    }

    public final ArrayList<StickerItemModel> LIZ(Pair<Integer, Integer> screenSize) {
        List<C0G9C> list;
        String str;
        boolean z;
        int iIntValue;
        List<C0LEG> list2;
        List<C0LE5> list3;
        List<C0G9D> list4;
        List<C0G9A> list5;
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        ArrayList<StickerItemModel> arrayList = new ArrayList<>();
        C0LA6 c0la6 = this.LIZ;
        if (c0la6 != null && (list5 = c0la6.LIZ) != null) {
            Iterator<T> it = list5.iterator();
            while (it.hasNext()) {
                StickerItemModel stickerItemModelLJI = C0LEA.LJI((C0G9A) it.next());
                if (stickerItemModelLJI != null) {
                    arrayList.add(stickerItemModelLJI);
                }
            }
        }
        C0LA6 c0la62 = this.LIZ;
        if (c0la62 != null && (list4 = c0la62.LIZIZ) != null) {
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                StickerItemModel stickerItemModelLJII = C0LEA.LJII((C0G9D) it2.next());
                if (stickerItemModelLJII != null) {
                    arrayList.add(stickerItemModelLJII);
                }
            }
        }
        C0LA6 c0la63 = this.LIZ;
        if (c0la63 != null && (list3 = c0la63.LIZLLL) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list3) {
                if (!C0LA5.LIZIZ((C0LE5) obj)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList.add(C0LEA.LJIIIIZZ((C0LE5) it3.next(), screenSize));
            }
        }
        C0LA6 c0la64 = this.LIZ;
        if (c0la64 != null && (list2 = c0la64.LIZJ) != null) {
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList.add(C0LEA.LJFF((C0LEG) it4.next(), screenSize));
            }
        }
        C0LA6 c0la65 = this.LIZ;
        if (c0la65 != null && (list = c0la65.LJI) != null) {
            for (C0G9C c0g9c : list) {
                Intrinsics.checkNotNullParameter(c0g9c, "<this>");
                PoiStruct poiStruct = c0g9c.LIZIZ;
                StickerItemModel stickerItemModel = null;
                if (poiStruct != null) {
                    str = poiStruct.poiName;
                } else {
                    str = null;
                }
                int iIntValue2 = 0;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && !c0g9c.LIZ.getStyleEffectIds().isEmpty()) {
                    int layerIndex = c0g9c.LIZ.getBasic().getLayerIndex();
                    Integer startTime = c0g9c.LIZ.getBasic().getStartTime();
                    if (startTime != null) {
                        iIntValue = startTime.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer endTime = c0g9c.LIZ.getBasic().getEndTime();
                    if (endTime != null) {
                        iIntValue2 = endTime.intValue();
                    }
                    stickerItemModel = new StickerItemModel("", "", "", layerIndex, false, iIntValue, iIntValue2, -1);
                    stickerItemModel.type = -1;
                    stickerItemModel.currentOffsetX = c0g9c.LIZ.getBasic().getLocation().getX();
                    stickerItemModel.currentOffsetY = c0g9c.LIZ.getBasic().getLocation().getY();
                    NormalizedSize normalizedSize = c0g9c.LIZ.getBasic().getNormalizedSize();
                    if (normalizedSize == null) {
                        normalizedSize = new NormalizedSize(-1.0f, -1.0f);
                    }
                    stickerItemModel.w = normalizedSize.getWidth();
                    stickerItemModel.h = normalizedSize.getHeight();
                    stickerItemModel.deletable = c0g9c.LIZ.getBasic().getDeletable();
                    stickerItemModel.rotateAngle = c0g9c.LIZ.getBasic().getLocation().getRotation();
                    stickerItemModel.scale = c0g9c.LIZ.getBasic().getLocation().getScale();
                    stickerItemModel.deletable = c0g9c.LIZ.getBasic().getDeletable();
                    stickerItemModel.isEnableInteraction = c0g9c.LIZ.getBasic().getGestureSupport().getTap();
                    stickerItemModel.uiStartTime = stickerItemModel.startTime;
                    stickerItemModel.uiEndTime = stickerItemModel.endTime;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("poi_struct", CreativeNetworkFactory.LIZLLL().toJson(c0g9c.LIZIZ));
                        jSONObject.putOpt("style_effect_ids", CreativeNetworkFactory.LIZLLL().toJson(c0g9c.LIZ.getStyleEffectIds()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.uti.sti16", "con1tstiitmod", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    stickerItemModel.extra2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                if (stickerItemModel != null) {
                    arrayList.add(stickerItemModel);
                }
            }
        }
        return arrayList;
    }
}
