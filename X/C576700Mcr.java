package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.abtest.AbTestSupportAudioReplyBullet;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.SireDowngradeConfigExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576700Mcr {
    public static final C576700Mcr LIZ = new C576700Mcr();
    public static final LRUCache<String, Boolean> LIZIZ = new LRUCache<>(20);
    public static final List<Integer> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8301, 8302, 8304, 8305});

    public static RefMsgHint LJI(Message message) {
        InterfaceC576680Mcp interfaceC576680Mcp;
        if (message == null) {
            return null;
        }
        if (message.getMsgType() == 83) {
            interfaceC576680Mcp = new InterfaceC576680Mcp() { // from class: X.0Mcj
                @Override // X.InterfaceC576680Mcp
                public final RefMsgHint LIZ(Message msg) {
                    RefContent refContent;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    BaseContent baseContentLIZ = C574440MYd.LIZ(msg, null);
                    if (!(baseContentLIZ instanceof RefContent) || (refContent = (RefContent) baseContentLIZ) == null) {
                        return null;
                    }
                    RefMsgHint refMsgHint = new RefMsgHint(1);
                    refMsgHint.optionRefMsgContent(refContent, false);
                    refMsgHint.setContent("");
                    refMsgHint.setRefMsgUid(refContent.getUser());
                    refMsgHint.setRefMsgSecUid(refContent.getSecUid());
                    refMsgHint.setRefMsgStatus(MessageStatus.AVAILABLE);
                    refMsgHint.setRefMsgType(83);
                    refMsgHint.setCurrentMsg(msg);
                    return refMsgHint;
                }
            };
        } else if (message.getReferenceInfo() != null) {
            interfaceC576680Mcp = C576630Mck.LIZ;
        } else {
            interfaceC576680Mcp = new InterfaceC576680Mcp() { // from class: X.0Mci
                @Override // X.InterfaceC576680Mcp
                public final RefMsgHint LIZ(Message msg) {
                    ExternalRefInfo externalRefInfo;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    BaseContent baseContentLIZ = C576640Mcl.LIZ(msg);
                    if (baseContentLIZ == null || (externalRefInfo = baseContentLIZ.getExternalRefInfo()) == null) {
                        return null;
                    }
                    RefMsgHint refMsgHint = new RefMsgHint(3);
                    refMsgHint.setContent("");
                    refMsgHint.setExternalRefInfo(externalRefInfo);
                    refMsgHint.setRefMsgUid(externalRefInfo.getItemAuthorUid());
                    refMsgHint.setItemId(externalRefInfo.getItemId());
                    refMsgHint.setSceneType(externalRefInfo.getSceneType());
                    refMsgHint.setRefMsgStatus(MessageStatus.AVAILABLE);
                    refMsgHint.setCurrentMsg(msg);
                    return refMsgHint;
                }
            };
        }
        return interfaceC576680Mcp.LIZ(message);
    }

    public static boolean LIZ(MsgRefInfoWrapper msgRefInfoWrapper) {
        int contentType;
        if (msgRefInfoWrapper == null) {
            return false;
        }
        ReferenceInfo referenceInfoExtractMsgRef = msgRefInfoWrapper.extractMsgRef();
        if (referenceInfoExtractMsgRef != null) {
            C576700Mcr c576700Mcr = LIZ;
            int iLongValue = (int) referenceInfoExtractMsgRef.ref_message_type.longValue();
            c576700Mcr.getClass();
            return LIZIZ(iLongValue);
        }
        ExternalRefInfo externalRefInfoExtractExternalRef = msgRefInfoWrapper.extractExternalRef();
        if (externalRefInfoExtractExternalRef == null || ((contentType = externalRefInfoExtractExternalRef.getContentType()) != 8000 && contentType != 8001)) {
            return false;
        }
        return true;
    }

    public static String LIZLLL(RefMsgHint refMsgHint) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        if (refMsgHint.isExternalRefMode() || !CommonExtKt.LJJLIIIIJ(refMsgHint.getRefMsgType())) {
            return null;
        }
        String hideStatus = refMsgHint.getHideStatus();
        String hideTips = refMsgHint.getHideTips();
        if (hideStatus == null || !Intrinsics.areEqual(hideStatus, ProfileManager.VERSION)) {
            return null;
        }
        return hideTips;
    }

    @Deprecated(message = "旧引用架构在用")
    public static boolean LJ(ReferenceInfo referenceInfo) {
        JsonObject jsonObject;
        if (referenceInfo == null || (jsonObject = (JsonObject) GsonUtil.LJII(JsonObject.class, referenceInfo.hint)) == null) {
            return false;
        }
        try {
            if (!jsonObject.has("a:s_async_hide_status")) {
                return false;
            }
            return Intrinsics.areEqual(jsonObject.get("a:s_async_hide_status").getAsString(), ProfileManager.VERSION);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.ref27", "isref3hid", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return false;
        }
    }

    public static boolean LIZIZ(int i) {
        if (i <= 0) {
            return false;
        }
        if (ImRefMsgUIOptExp.LIZ()) {
            return true;
        }
        switch (i) {
            case 2:
            case 5:
            case 7:
            case 8:
            case 12:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case MotionEventCompat.AXIS_TILT /* 25 */:
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
            case 30:
            case 51:
            case 77:
            case 109:
            case 111:
            case 116:
            case 136:
            case 140:
            case 141:
            case 152:
            case 153:
            case 168:
            case 501:
                return true;
            case 110:
                if (((Boolean) AbTestSupportAudioReplyBullet.LIZ.getValue()).booleanValue()) {
                    return true;
                }
            default:
                return false;
        }
    }

    public static String LIZJ(RefMsgHint refMsgHint) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        if (refMsgHint.isExternalRefMode()) {
            ExternalRefInfo externalRefInfo = refMsgHint.getExternalRefInfo();
            if (externalRefInfo != null && CollectionsKt___CollectionsKt.contains(LIZJ, Integer.valueOf(externalRefInfo.getAweType()))) {
                if (externalRefInfo.isNotes()) {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114454);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    PlatformAbility.LIZIZ.getMoment().LJJLIIJ();
                    String str = String.format(strLJFF, Arrays.copyOf(new Object[]{"喊话"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    return str;
                }
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                return platformAbility.getBrand().getString(R.string.__res_0x7f114453, platformAbility.getBrand().getDefaultMapForMoment());
            }
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f114465);
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
            return strLJFF2;
        }
        int refMsgType = refMsgHint.getRefMsgType();
        if (refMsgType != 12 && refMsgType == 83) {
            BaseContent refMsgContent = refMsgHint.getRefMsgContent();
            BaseContent baseContent = null;
            if ((refMsgContent instanceof BaseContent) && refMsgContent != null) {
                numValueOf = Integer.valueOf(refMsgContent.getType());
            } else {
                numValueOf = null;
            }
            if (CollectionsKt___CollectionsKt.contains(LIZJ, numValueOf)) {
                BaseContent refMsgContent2 = refMsgHint.getRefMsgContent();
                if (refMsgContent2 instanceof RefContent) {
                    baseContent = refMsgContent2;
                }
                RefContent refContent = (RefContent) baseContent;
                if (refContent != null && refContent.isNotes()) {
                    String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f114454);
                    Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
                    PlatformAbility.LIZIZ.getMoment().LJJLIIJ();
                    String str2 = String.format(strLJFF3, Arrays.copyOf(new Object[]{"喊话"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    return str2;
                }
                PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                return platformAbility2.getBrand().getString(R.string.__res_0x7f114453, platformAbility2.getBrand().getDefaultMapForMoment());
            }
        }
        String strLJFF4 = C817760Vvn.LJFF(R.string.__res_0x7f114465);
        Intrinsics.checkNotNullExpressionValue(strLJFF4, "getString(...)");
        return strLJFF4;
    }

    public static boolean LJFF(RefMsgHint refMsgHint, C576760Mcx c576760Mcx) {
        Long lLIZ;
        Integer numValueOf;
        Set<Integer> setLIZIZ;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        C576810Md2 c576810Md2 = SireDowngradeConfigExp.LIZ;
        int refMsgType = refMsgHint.getRefMsgType();
        C576810Md2 c576810Md22 = (C576810Md2) SireDowngradeConfigExp.LIZIZ.getValue();
        if (c576810Md22 != null && (setLIZIZ = c576810Md22.LIZIZ()) != null && setLIZIZ.contains(Integer.valueOf(refMsgType))) {
            return false;
        }
        if (c576760Mcx != null && (lLIZ = c576760Mcx.LIZ()) != null) {
            long jLongValue = lLIZ.longValue();
            if (C1740710vI2.LJII() < jLongValue) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(refMsgHint.getRefMsgType());
                sb.append('-');
                BaseContent refMsgContent = refMsgHint.getRefMsgContent();
                if (refMsgContent != null) {
                    numValueOf = Integer.valueOf(refMsgContent.getType());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" is support up ");
                sb.append(jLongValue);
                IMLog.i(StringBuilderCache.release(sb));
                return false;
            }
            return true;
        }
        return true;
    }
}
