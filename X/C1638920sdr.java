package X;

import android.text.SpannableString;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.dress.api.OpenAssetPlayErrorType;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.model.IEffectUtilImageInfo;
import com.bytedance.android.livesdk.gift.model.IEffectUtilTextInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.log.model.SendGiftResultLog;
import com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0sdr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638920sdr {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJII(EffectMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.v != 0) {
            return false;
        }
        msg.v = 1;
        IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(msg.l, null);
        if (iGiftLJIIIIZZ == null) {
            return false;
        }
        String strAY0 = ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).AY0(iGiftLJIIIIZZ.getPrimaryEffectId());
        if (TextUtils.isEmpty(strAY0)) {
            return false;
        }
        msg.b = iGiftLJIIIIZZ.getPrimaryEffectId();
        msg.d = strAY0;
        msg.g = true;
        return true;
    }

    public static boolean LJI(EffectMessage msg) {
        Map map;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.v != 0) {
            return false;
        }
        msg.v = 1;
        if (GiftUtilsKt.LJFF(msg) == null || (map = (Map) C1640800sgt.LJJIIJZLJL.getValue(null, C1640800sgt.LIZ[28])) == null) {
            return false;
        }
        Object obj = map.get(String.valueOf(msg.l));
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Double");
        double dDoubleValue = ((Double) obj).doubleValue();
        if (dDoubleValue == 0.0d) {
            return false;
        }
        long j = (long) dDoubleValue;
        String strAY0 = ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).AY0(j);
        if (TextUtils.isEmpty(strAY0)) {
            return false;
        }
        msg.b = j;
        msg.d = strAY0;
        msg.g = true;
        return true;
    }

    public static EffectMessage LIZLLL(IAssetMessage iAssetMessage) {
        Long lLIZ = C1638940sdt.LIZ(iAssetMessage);
        ArrayList arrayList = null;
        long jLongValue = 0;
        if (lLIZ != null && lLIZ.longValue() == 0) {
            return null;
        }
        String strAY0 = ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).AY0(iAssetMessage.getAssetId());
        new SpannableString("");
        EffectMessage effectMessage = new EffectMessage();
        Long lLIZ2 = C1638940sdt.LIZ(iAssetMessage);
        if (lLIZ2 != null) {
            jLongValue = lLIZ2.longValue();
        }
        effectMessage.a = jLongValue;
        effectMessage.b = iAssetMessage.getAssetId();
        effectMessage.d = strAY0;
        effectMessage.g = true;
        effectMessage.h = iAssetMessage.getToUser();
        effectMessage.i = iAssetMessage.getFromUser();
        iAssetMessage.getShowMessage();
        ((HashMap) effectMessage.B).putAll(iAssetMessage.getMaps());
        iAssetMessage.getShowPanel();
        effectMessage.n = iAssetMessage.getLogId();
        effectMessage.w = iAssetMessage.isLocalExt();
        effectMessage.z = iAssetMessage.getCommonData();
        effectMessage.L = 1;
        List<Integer> requiredAssets = iAssetMessage.getRequiredAssets();
        if (requiredAssets != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(requiredAssets, 10));
            Iterator<T> it = requiredAssets.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((Number) it.next()).intValue()));
            }
        }
        effectMessage.M = arrayList;
        effectMessage.s = iAssetMessage.getDiyItemInfo();
        effectMessage.N = iAssetMessage.getScene();
        effectMessage.f6452O = true;
        return effectMessage;
    }

    @JvmStatic
    public static final IGiftMessage LIZ(IGiftMessage originMessage) {
        long roomId;
        String describe;
        IText displayText;
        Intrinsics.checkNotNullParameter(originMessage, "originMessage");
        IGiftMessage iGiftMessage = (IGiftMessage) ((FlexModel) C21248617yr.LIZLLL(IGiftMessage.class));
        ICommonMessageData iCommonMessageData = (ICommonMessageData) ((FlexModel) C21248617yr.LIZLLL(ICommonMessageData.class));
        ICommonMessageData commonData = originMessage.getCommonData();
        if (commonData != null) {
            roomId = commonData.getRoomId();
        } else {
            roomId = 0;
        }
        iCommonMessageData.setRoomId(roomId);
        iCommonMessageData.setMessageId(originMessage.getMessageId());
        iCommonMessageData.setShowMsg(true);
        ICommonMessageData commonData2 = originMessage.getCommonData();
        if (commonData2 == null || (describe = commonData2.getDescribe()) == null) {
            describe = "";
        }
        iCommonMessageData.setDescribe(describe);
        ICommonMessageData commonData3 = originMessage.getCommonData();
        if (commonData3 != null) {
            displayText = commonData3.getDisplayText();
        } else {
            displayText = null;
        }
        iCommonMessageData.setDisplayText(displayText);
        iGiftMessage.setCommonData(iCommonMessageData);
        iGiftMessage.setFromUser(originMessage.getFromUser());
        iGiftMessage.setTrayDisplayText(originMessage.getTrayDisplayText());
        iGiftMessage.setTrayInfo(originMessage.getTrayInfo());
        iGiftMessage.setRepeatCount(originMessage.getRepeatCount());
        iGiftMessage.setFanTicketCount(originMessage.getFanTicketCount());
        iGiftMessage.setRoomFanTicketCount(originMessage.getRoomFanTicketCount());
        iGiftMessage.setGiftId(originMessage.getGiftId());
        iGiftMessage.setToUser(originMessage.getToUser());
        iGiftMessage.setComboCount(originMessage.getComboCount());
        iGiftMessage.setGroupCount(originMessage.getGroupCount());
        iGiftMessage.setGroupId(originMessage.getGroupId());
        iGiftMessage.setLocal(originMessage.isLocal());
        iGiftMessage.setRepeatEnd(originMessage.getRepeatEnd());
        iGiftMessage.setLogId(originMessage.getLogId());
        iGiftMessage.setTraceId(originMessage.getTraceId());
        iGiftMessage.setAssetEffectMixInfo(originMessage.getAssetEffectMixInfo());
        List<String> toUserIdStrings = originMessage.getToUserIdStrings();
        if (toUserIdStrings == null) {
            toUserIdStrings = new ArrayList<>();
        }
        iGiftMessage.setToUserIdString(toUserIdStrings);
        iGiftMessage.setSendGiftTime(originMessage.getSendGiftTime());
        iGiftMessage.setForceDisplayEffects(originMessage.getForceDisplayEffects());
        iGiftMessage.setGift(originMessage.getGift());
        iGiftMessage.setClientGiftSource(originMessage.getClientGiftSource());
        iGiftMessage.setCount(originMessage.getCount());
        iGiftMessage.setAnchorGift(originMessage.getAnchorGift());
        iGiftMessage.setSendTogetherInfo(originMessage.getSendTogetherInfo());
        iGiftMessage.setExtraEffectInfo(originMessage.getExtraEffectInfo());
        iGiftMessage.setMultiSendEffectLevel(originMessage.getMultiSendEffectLevel());
        iGiftMessage.setSeriesGiftData(originMessage.getSeriesGiftData());
        iGiftMessage.setDiyItemInfoList(originMessage.getDiyItemInfoList());
        return iGiftMessage;
    }

    public static EffectMessage LIZJ(IAssetEffectUtilMessage iAssetEffectUtilMessage) {
        Object objCreateFailure;
        C1634820sXF c1634820sXF;
        IBaseUser user;
        long jLongValue = 0;
        C1634860sXJ c1634860sXJ = null;
        if (iAssetEffectUtilMessage.getAssetId() == 0) {
            return null;
        }
        String strAY0 = ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).AY0(iAssetEffectUtilMessage.getAssetId());
        try {
            if (!StringUtils.isEmpty(iAssetEffectUtilMessage.getTracking())) {
                objCreateFailure = C784530UjI.LIZ(new JSONObject(iAssetEffectUtilMessage.getTracking()));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.co.ut.gif56", "gefme", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Map map = (Map) objCreateFailure;
        if (map != null) {
            Object obj = map.get("effect_source");
            if (obj == null || (Intrinsics.areEqual(obj, "livevip_package") && !C1641370sho.LJ() && !((Boolean) C1646460sq1.LJIIJ.getValue(null, C1646460sq1.LIZ[8])).booleanValue())) {
                return null;
            }
            IText text = iAssetEffectUtilMessage.getText();
            Map<String, ITextPiece> textPieceOverrides = iAssetEffectUtilMessage.getTextPieceOverrides();
            ICommonMessageData commonData = iAssetEffectUtilMessage.getCommonData();
            if (commonData != null) {
                user = commonData.getUser();
                if (user != null && (text != null || textPieceOverrides != null)) {
                    if (((Boolean) C1646440spz.LJIILIIL.getValue(null, C1646440spz.LIZ[12])).booleanValue() && iAssetEffectUtilMessage.getDressId().length() > 0) {
                        c1634820sXF = null;
                        c1634860sXJ = new C1634860sXJ(iAssetEffectUtilMessage.getDressId(), text, textPieceOverrides, user, iAssetEffectUtilMessage.getFinishSelfSchema(), map);
                    } else {
                        IText text2 = iAssetEffectUtilMessage.getText();
                        if (text2 == null) {
                            return null;
                        }
                        c1634820sXF = new C1634820sXF(text2, (int) iAssetEffectUtilMessage.getTextWidth(), (int) iAssetEffectUtilMessage.getTextHeight(), user, iAssetEffectUtilMessage.getFinishSelfSchema(), map);
                    }
                }
            } else {
                user = null;
            }
            InterfaceC1576470r18 privilegeSlardarMonitor = ((InterfaceC1148640ft5) C1486800ogV.LIZ(InterfaceC1148620ft3.class)).getPrivilegeSlardarMonitor();
            String dressId = iAssetEffectUtilMessage.getDressId();
            OpenAssetPlayErrorType openAssetPlayErrorType = OpenAssetPlayErrorType.SomeIsNull;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("user=");
            sb.append(user);
            sb.append(", textValues=");
            sb.append(textPieceOverrides);
            sb.append(", fullText=");
            sb.append(text);
            privilegeSlardarMonitor.LJFF(dressId, 0L, openAssetPlayErrorType, StringBuilderCache.release(sb));
            return null;
        }
        c1634820sXF = null;
        EffectMessage effectMessage = new EffectMessage();
        Long lLIZ = C1638940sdt.LIZ(iAssetEffectUtilMessage);
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        }
        effectMessage.a = jLongValue;
        List<IEffectUtilImageInfo> imageInfoList = iAssetEffectUtilMessage.getImageList();
        List<IEffectUtilTextInfo> textInfoList = iAssetEffectUtilMessage.getTextList();
        Intrinsics.checkNotNullParameter(imageInfoList, "imageInfoList");
        Intrinsics.checkNotNullParameter(textInfoList, "textInfoList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (IEffectUtilImageInfo iEffectUtilImageInfo : imageInfoList) {
            arrayList.add(new C1638970sdw(iEffectUtilImageInfo.getMixImage(), iEffectUtilImageInfo.getPlaceholderKey()));
        }
        for (IEffectUtilTextInfo iEffectUtilTextInfo : textInfoList) {
            arrayList2.add(new C1638980sdx(iEffectUtilTextInfo.getPlaceholderKey(), iEffectUtilTextInfo.getContent(), Long.valueOf(iEffectUtilTextInfo.getFontSize()), iEffectUtilTextInfo.getFontColor()));
        }
        effectMessage.q = new C1634870sXK(arrayList, arrayList2, c1634820sXF, c1634860sXJ);
        effectMessage.b = iAssetEffectUtilMessage.getAssetId();
        ((HashMap) effectMessage.B).putAll(iAssetEffectUtilMessage.getMaps());
        effectMessage.w = iAssetEffectUtilMessage.isLocalExt();
        effectMessage.d = strAY0;
        effectMessage.z = iAssetEffectUtilMessage.getCommonData();
        effectMessage.L = 2;
        return effectMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.gift.effect.model.EffectMessage LIZIZ(com.bytedance.android.live.base.model.user.IBaseUser r13, com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1638920sdr.LIZIZ(com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage):com.bytedance.android.livesdk.gift.effect.model.EffectMessage");
    }

    public static SendGiftResultLog LJFF(ISendGiftResult result, long j, long j2) {
        int diamondCount;
        Intrinsics.checkNotNullParameter(result, "result");
        IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(result.getGiftId(), null);
        if (iGiftLJIIIIZZ != null) {
            diamondCount = iGiftLJIIIIZZ.getDiamondCount();
        } else {
            diamondCount = 0;
        }
        return new SendGiftResultLog(result.getGiftId(), iGiftLJIIIIZZ, result.getPropId(), result.getProp(), result.getSendType(), j2, j2 * j, j, diamondCount);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x017f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.livesdk.message.model.IGiftMessage LJ(long r6, com.bytedance.android.livesdk.gift.model.ISendGiftResult r8, com.bytedance.android.live.base.model.user.IBaseUser r9, com.bytedance.android.live.base.model.user.IBaseUser r10) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1638920sdr.LJ(long, com.bytedance.android.livesdk.gift.model.ISendGiftResult, com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.live.base.model.user.IBaseUser):com.bytedance.android.livesdk.message.model.IGiftMessage");
    }
}
