package X;

import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.privilege.model.danmu.DanmakuTabList;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.live.profit.privilege.model.touch.DynamicInfo;
import com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTopDetail;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTouchData;
import com.bytedance.android.live.profit.privilege.model.touch.GrowthTouchData$Position;
import com.bytedance.android.live.profit.privilege.model.touch.LightInfo;
import com.bytedance.android.live.profit.privilege.model.touch.PrivilegeEntranceInfo;
import com.bytedance.android.live.profit.privilege.model.touch.RichText;
import com.bytedance.android.live.profit.privilege.model.touch.TouchButton;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPosition;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionData;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionDetail;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositions;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17s2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21206317s2 implements C07VH {
    public final InterfaceC1636450sZs a;
    public final InterfaceC21150317j0 b;
    public final CompositeDisposable c;
    public final C21158117kG d;
    public final C21158117kG e;
    public final C21158117kG f;
    public final C21158117kG g;
    public final C21158117kG h;
    public final C21158117kG i;
    public final C21158117kG j;
    public final C21158117kG k;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
    }

    public final long LIZIZ() {
        return C20880316gY.LIZ(this.a.k6());
    }

    public final String LIZJ() {
        return getCurrentUser().getIdString();
    }

    public final IBaseUser getCurrentUser() {
        IBaseUser iBaseUserM51 = this.a.m51();
        Intrinsics.checkNotNull(iBaseUserM51, "null cannot be cast to non-null type com.bytedance.android.live.base.model.user.IBaseUser");
        return iBaseUserM51;
    }

    public final String LIZ() {
        String idString;
        IBaseUser owner = this.a.k6().getOwner();
        if (owner == null || (idString = owner.getIdString()) == null) {
            return "";
        }
        return idString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(Map<Long, ? extends TouchPositions> map) {
        String json;
        List<TouchPosition> data;
        TouchPosition touchPosition;
        TouchPositionDetail detail;
        GiftPanelEntranceDetail giftPanelPrivilegeEntranceInfo;
        Long metaId;
        IText iTextLIZ;
        IText iTextLIZ2;
        IText iTextLIZ3;
        C966470b9G c966470b9G;
        C21228817vf c21228817vf;
        long jLongValue;
        long jLongValue2;
        List<TouchPosition> data2;
        TouchPosition touchPosition2;
        boolean z;
        List<FreqCtrlParams> freqCtrlParamsList;
        long jLongValue3;
        long jLongValue4;
        Object obj;
        GiftPanelTopDetail giftPanelTopDetail;
        TouchButton button;
        PrivilegeEntranceInfo privilegeEntranceInfo = null;
        IText iTextLIZ4 = null;
        privilegeEntranceInfo = null;
        privilegeEntranceInfo = null;
        privilegeEntranceInfo = null;
        privilegeEntranceInfo = null;
        boolean z2 = true;
        if (map != null && !map.isEmpty()) {
            TouchPositions touchPositions = map.get(Long.valueOf(GrowthTouchData$Position.PositionGiftPanelTop.getValue()));
            long j = 0;
            if (touchPositions != null && (data2 = touchPositions.getData()) != null && (touchPosition2 = data2.get(0)) != null) {
                TouchPositionDetail detail2 = touchPosition2.getDetail();
                if (detail2 != null && (giftPanelTopDetail = detail2.getGiftPanelTopDetail()) != null && (button = giftPanelTopDetail.getButton()) != null && button.getText() != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (touchPosition2.getMeta() == null) {
                    C1649380suj.LIZLLL.setValue(null, C1649380suj.LIZ[2], null);
                } else {
                    TouchPositionMeta meta = touchPosition2.getMeta();
                    if (meta != null && (freqCtrlParamsList = meta.getFreqCtrlParamsList()) != null) {
                        HashMap map2 = (HashMap) C1649380suj.LIZJ.getValue(null, C1649380suj.LIZ[1]);
                        ArrayList arrayList = new ArrayList();
                        Iterator it = map2.entrySet().iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Object value = ((Map.Entry) next).getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                            FlexModel flexModel = (FlexModel) GsonProtectorUtils.fromJson(Json.getGson(), (String) value, TypesJVMKt.getJavaType(Reflection.typeOf(FreqCtrlParams.class)));
                            KProperty<Object>[] kPropertyArr = C17P6.LIZ;
                            Intrinsics.checkNotNullParameter(flexModel, "<this>");
                            C17UM c17um = C17P6.LIZIZ;
                            c17um.getClass();
                            FlexModelBase flexModelBaseLIZ = C17UM.LIZ(flexModel);
                            if (flexModelBaseLIZ != null) {
                                obj = flexModelBaseLIZ.get(c17um.LIZ);
                            } else {
                                obj = null;
                            }
                            Long l = (Long) obj;
                            if (l != null) {
                                long jLongValue5 = l.longValue();
                                if (jLongValue5 > j && jCurrentTimeMillis / 1000 > jLongValue5) {
                                    it.remove();
                                }
                            }
                            j = 0;
                        }
                        C1649380suj.LIZJ.setValue(null, C1649380suj.LIZ[1], map2);
                        for (FreqCtrlParams freqCtrlParams : freqCtrlParamsList) {
                            if (map2.containsKey(freqCtrlParams.getKey())) {
                                String str = (String) map2.get(freqCtrlParams.getKey());
                                if (str != null) {
                                    arrayList.add(GsonProtectorUtils.fromJson(Json.getGson(), str, TypesJVMKt.getJavaType(Reflection.typeOf(FreqCtrlParams.class))));
                                }
                            } else {
                                arrayList.add(freqCtrlParams);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            TouchPositionMeta meta2 = touchPosition2.getMeta();
                            Intrinsics.checkNotNull(meta2);
                            meta2.setFreqCtrlParamsList(arrayList);
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            FreqCtrlParams freqCtrlParams2 = (FreqCtrlParams) it2.next();
                            Long cur = freqCtrlParams2.getCur();
                            if (cur != null) {
                                jLongValue3 = cur.longValue();
                            } else {
                                jLongValue3 = 0;
                            }
                            Long limit = freqCtrlParams2.getLimit();
                            if (limit != null) {
                                jLongValue4 = limit.longValue();
                            } else {
                                jLongValue4 = 0;
                            }
                            if (jLongValue3 >= jLongValue4) {
                                C1649380suj.LIZLLL.setValue(null, C1649380suj.LIZ[2], null);
                            }
                        }
                    }
                    json = GsonProtectorUtils.toJson(Json.getGson(), CollectionsKt__CollectionsKt.mutableListOf(touchPosition2));
                    Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                    z2 = z;
                }
                json = null;
                z2 = z;
            } else {
                json = null;
            }
            TouchPositions touchPositions2 = map.get(Long.valueOf(GrowthTouchData$Position.PositionGiftPanelEntrance.getValue()));
            if (touchPositions2 != null && (data = touchPositions2.getData()) != null && (touchPosition = data.get(0)) != null && (detail = touchPosition.getDetail()) != null && (giftPanelPrivilegeEntranceInfo = detail.getGiftPanelPrivilegeEntranceInfo()) != null) {
                TouchPositionMeta meta3 = touchPosition.getMeta();
                if (meta3 != null) {
                    metaId = meta3.getMetaId();
                } else {
                    metaId = null;
                }
                List<RichText> panelDetail = giftPanelPrivilegeEntranceInfo.getPanelDetail();
                if (panelDetail != null) {
                    iTextLIZ = C1596360rXD.LIZ(panelDetail);
                } else {
                    iTextLIZ = null;
                }
                String panelUrl = giftPanelPrivilegeEntranceInfo.getPanelUrl();
                List<RichText> bubbleText = giftPanelPrivilegeEntranceInfo.getBubbleText();
                if (bubbleText != null) {
                    iTextLIZ2 = C1596360rXD.LIZ(bubbleText);
                } else {
                    iTextLIZ2 = null;
                }
                IImageModel bubbleBackgroundImg = giftPanelPrivilegeEntranceInfo.getBubbleBackgroundImg();
                String bubbleUrl = giftPanelPrivilegeEntranceInfo.getBubbleUrl();
                List<RichText> awardTips = giftPanelPrivilegeEntranceInfo.getAwardTips();
                if (awardTips != null) {
                    iTextLIZ3 = C1596360rXD.LIZ(awardTips);
                } else {
                    iTextLIZ3 = null;
                }
                LightInfo lightInfo = giftPanelPrivilegeEntranceInfo.getLightInfo();
                if (lightInfo != null) {
                    c966470b9G = new C966470b9G(lightInfo.isOn(), lightInfo.getImage());
                } else {
                    c966470b9G = null;
                }
                DynamicInfo dynamicInfo = giftPanelPrivilegeEntranceInfo.getDynamicInfo();
                if (dynamicInfo != null) {
                    Long showAfterTimeMs = dynamicInfo.getShowAfterTimeMs();
                    if (showAfterTimeMs != null) {
                        jLongValue = showAfterTimeMs.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    List<RichText> text = dynamicInfo.getText();
                    if (text != null) {
                        iTextLIZ4 = C1596360rXD.LIZ(text);
                    }
                    Long durationMs = dynamicInfo.getDurationMs();
                    if (durationMs != null) {
                        jLongValue2 = durationMs.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    c21228817vf = new C21228817vf(jLongValue, iTextLIZ4, jLongValue2);
                } else {
                    c21228817vf = null;
                }
                privilegeEntranceInfo = new PrivilegeEntranceInfo(metaId, iTextLIZ, panelUrl, iTextLIZ2, bubbleBackgroundImg, bubbleUrl, iTextLIZ3, c966470b9G, c21228817vf, giftPanelPrivilegeEntranceInfo.getExtra());
            }
            this.f.setValue(new TouchPositionData(json, z2, privilegeEntranceInfo));
            return;
        }
        this.f.setValue(new TouchPositionData(null, true, null));
        C1649380suj.LIZLLL.setValue(null, C1649380suj.LIZ[2], null);
    }

    public C21206317s2(InterfaceC1636450sZs roomDataService, InterfaceC21150317j0 walletService) {
        PayGrade payGrade;
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(walletService, "walletService");
        this.a = roomDataService;
        this.b = walletService;
        this.c = new CompositeDisposable();
        C21158117kG c21158117kG = new C21158117kG(new DanmakuTabList(new ArrayList(), true, false, -1, 0, ""));
        this.d = c21158117kG;
        this.e = c21158117kG;
        C21158117kG c21158117kG2 = new C21158117kG(new TouchPositionData(null, true, null));
        this.f = c21158117kG2;
        this.g = c21158117kG2;
        IBaseUseHonor userHonor = getCurrentUser().getUserHonor();
        if (userHonor != null) {
            payGrade = new PayGrade(userHonor.getScore(), userHonor.getLevel(), userHonor.getThisGradeMinDiamond(), userHonor.getThisGradeMaxDiamond(), userHonor.getGradeDescribe(), userHonor.getNewImIconWithLevel(), userHonor.getNewLiveIcon(), userHonor.getBuffInfo(), userHonor.getGradeDescribeShining(), 0, null);
        } else {
            payGrade = new PayGrade(0L, 0L, 0L, 0L, null, null, null, null, false, 0, null);
        }
        C21158117kG c21158117kG3 = new C21158117kG(payGrade);
        this.h = c21158117kG3;
        this.i = c21158117kG3;
        C21158117kG c21158117kG4 = new C21158117kG(new GiftPanelTouchData(null));
        this.j = c21158117kG4;
        this.k = c21158117kG4;
    }
}
