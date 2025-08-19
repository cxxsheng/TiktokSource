package X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgHideTitleSetting;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Md4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576830Md4 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i, int i2) {
        List list = (List) ((Map) ImRefMsgHideTitleSetting.LIZIZ.getValue()).get(Integer.valueOf(i));
        if (list == null || list.isEmpty() || !list.contains(Integer.valueOf(i2))) {
            return true;
        }
        return false;
    }

    public static int LIZIZ(InterfaceC576170Mc0 interfaceC576170Mc0, Context context) {
        if (interfaceC576170Mc0.isWallpaperFinalSet()) {
            return Color.argb(34, 22, 24, 35);
        }
        if (C1865790yXm.LJIILJJIL()) {
            return Color.argb(25, 255, 255, 255);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput);
    }

    public static int LJ(Context context, SessionInfo sessionInfo) {
        int screenWidth;
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABIMExperienceOptPart1.LJIILJJIL() && ((sessionInfo != null && sessionInfo.isInPadMode()) || !PlatformAbility.LIZIZ.getPad().isPad())) {
            ChatScreenSizeLogic chatScreenSizeLogic = (ChatScreenSizeLogic) RipsDslKt.getRipsService(context, ChatScreenSizeLogic.class, RipsScene.ChatRoom);
            if (chatScreenSizeLogic != null) {
                if (sessionInfo != null && sessionInfo.isInPadMode()) {
                    screenWidth = chatScreenSizeLogic.LJIJI();
                } else {
                    screenWidth = chatScreenSizeLogic.LJIIZILJ();
                }
            } else {
                screenWidth = UIUtils.getScreenWidth(context);
            }
            return RangesKt___RangesKt.coerceAtMost(screenWidth, ZoomUtils.LJI(context, LivePhotoEditExperiments.DEFAULT)) - ZoomUtils.LJI(context, 136);
        }
        if (sessionInfo != null && sessionInfo.isInPadMode()) {
            return C1743720vMt.LIZIZ(context);
        }
        return C1743720vMt.LIZ(0, context, true);
    }

    public static Drawable LIZJ(InterfaceC576170Mc0 sireContext, Context context) {
        float fLIZ;
        float fLIZ2;
        Intrinsics.checkNotNullParameter(sireContext, "sireContext");
        Intrinsics.checkNotNullParameter(context, "context");
        if (sireContext.isWallpaperFinalSet()) {
            if (ABIMExperienceOptPart1.LJFF()) {
                fLIZ2 = ABIMExperienceOptPart1.LJIIL();
            } else {
                AhaUtil.Companion.getClass();
                fLIZ2 = C1865690yXc.LIZ(12.0f);
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fLIZ2, fLIZ2, fLIZ2, fLIZ2, fLIZ2, fLIZ2, fLIZ2, fLIZ2}, null, null));
            shapeDrawable.getPaint().setColor(LIZIZ(sireContext, context));
            return shapeDrawable;
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            fLIZ = ABIMExperienceOptPart1.LJIIL();
        } else {
            AhaUtil.Companion.getClass();
            fLIZ = C1865690yXc.LIZ(12.0f);
        }
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(new float[]{fLIZ, fLIZ, fLIZ, fLIZ, fLIZ, fLIZ, fLIZ, fLIZ}, null, null));
        shapeDrawable2.getPaint().setColor(LIZIZ(sireContext, context));
        return shapeDrawable2;
    }

    public static String LJFF(int i, BaseContent baseContent, String str) {
        String msgHint4RefMode;
        if (baseContent != null) {
            if (LIZ(i, baseContent.getType())) {
                msgHint4RefMode = baseContent.getMsgHint4RefMode(1);
                Intrinsics.checkNotNullExpressionValue(msgHint4RefMode, "getMsgHint4RefMode(...)");
            } else {
                msgHint4RefMode = baseContent.getMsgHint4RefMode(2);
                Intrinsics.checkNotNullExpressionValue(msgHint4RefMode, "getMsgHint4RefMode(...)");
            }
            if (!TextUtils.isEmpty(msgHint4RefMode)) {
                return msgHint4RefMode;
            }
        }
        return str;
    }

    public static String LIZLLL(BaseContent baseContent, Message message, int i, String backUpHint, String msgSenderId, Context context) {
        String msgHint4RefMode;
        Intrinsics.checkNotNullParameter(backUpHint, "backUpHint");
        Intrinsics.checkNotNullParameter(msgSenderId, "msgSenderId");
        Intrinsics.checkNotNullParameter(context, "context");
        int type = 0;
        if (i == 111) {
            if (baseContent instanceof ExchangeMediaContent) {
                return ((ExchangeMediaContent) baseContent).generateChangeableMsgHint(!TextUtils.equals(msgSenderId, String.valueOf(C568800MCl.LIZLLL())), false, false, false);
            }
        } else if (i == 116) {
            if (baseContent instanceof ExchangeMediaContent) {
                return ((ExchangeMediaContent) baseContent).generateChangeableMsgHint(!TextUtils.equals(msgSenderId, String.valueOf(C568800MCl.LIZLLL())), true, false, false);
            }
        } else if (i == 167) {
            String string = context.getString(R.string.__res_0x7f1144bf);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i == 136) {
            String strLJFF = LJFF(i, baseContent, backUpHint);
            if (!TextUtils.isEmpty(strLJFF)) {
                return strLJFF;
            }
            String string2 = context.getString(R.string.__res_0x7f114a40);
            if (string2 == null) {
                return "";
            }
            return string2;
        }
        if (i == 149) {
            if (baseContent instanceof TransferGroupContent) {
                TransferGroupContent transferGroupContent = (TransferGroupContent) baseContent;
                if (transferGroupContent.isThirdParty()) {
                    String thirdPartyHint = transferGroupContent.getThirdPartyHint();
                    if (thirdPartyHint == null) {
                        return "";
                    }
                    return thirdPartyHint;
                }
                if (transferGroupContent.isSender()) {
                    String senderHint = transferGroupContent.getSenderHint();
                    if (senderHint == null) {
                        return "";
                    }
                    return senderHint;
                }
                String receiverHint = transferGroupContent.getReceiverHint();
                if (receiverHint == null) {
                    return "";
                }
                return receiverHint;
            }
        } else if (i == 135 && (baseContent instanceof TransferContent) && message != null) {
            if (TextUtils.equals(msgSenderId, String.valueOf(C568800MCl.LIZLLL()))) {
                String senderHint2 = ((TransferContent) baseContent).getSenderHint(message);
                if (senderHint2 == null) {
                    return "";
                }
                return senderHint2;
            }
            String receiverHint2 = ((TransferContent) baseContent).getReceiverHint(message);
            if (receiverHint2 == null) {
                return "";
            }
            return receiverHint2;
        }
        if (C576390McM.LIZLLL.contains(Integer.valueOf(i)) && message != null) {
            if (baseContent != null) {
                msgHint4RefMode = baseContent.getMsgHint4RefMode(2);
                type = baseContent.getType();
            } else {
                msgHint4RefMode = null;
            }
            if (LIZ(i, type)) {
                C1732790v5G.LIZ.getClass();
                String strLJ = C1732790v5G.LJ(message);
                if (strLJ == null) {
                    return backUpHint;
                }
                if (Intrinsics.areEqual(strLJ, "")) {
                    if (msgHint4RefMode == null) {
                        return "";
                    }
                    return msgHint4RefMode;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(msgHint4RefMode);
                sb.append(strLJ);
                return StringBuilderCache.release(sb);
            }
            if (msgHint4RefMode == null) {
                return "";
            }
            return msgHint4RefMode;
        }
        return LJFF(i, baseContent, backUpHint);
    }
}
