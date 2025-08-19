package X;

import Y.ACListenerS558S0100000_36;
import Y.AConsumerS270S0200000_4;
import Y.AConsumerS92S0100000_4;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.verifypage.ResendMessageViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMNewSafe;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNewCertExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.UnderAgeVerifySetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CheckMsg;
import com.ss.android.ugc.aweme.im.sdk.model.Extra;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.verify.RealNameManager;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import io.reactivex.functions.BiConsumer;
import java.util.Map;
import java.util.Vector;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0yJU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856930yJU {
    public static volatile C1856930yJU LIZIZ;
    public volatile long LIZ;

    public C1856930yJU() {
        new Vector();
        this.LIZ = -1L;
    }

    public final void LIZ(final Message message, CheckMsg checkMsg) {
        View viewFindFocus;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        long jNanoTime = System.nanoTime() / 1000000;
        if (jNanoTime - this.LIZ <= 5000) {
            CrashlyticsWrapper.log(4, "CheckCodeManager", "twiceVerify return by TIME_LIMIT");
            return;
        }
        this.LIZ = jNanoTime;
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        final Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            CrashlyticsWrapper.log("CheckCodeManager verify activity is null");
            return;
        }
        Window window = activityLJ.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus();
        } else {
            viewFindFocus = null;
        }
        KeyboardUtils.dismissKeyboard(viewFindFocus);
        if (!checkMsg.getDecisionType().isEmpty()) {
            proxy.startVerify(activityLJ, checkMsg.getDecisionType()).doOnEvent(new BiConsumer() { // from class: X.0yJY
                @Override // io.reactivex.functions.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.a.LIZ = -1L;
                }
            }).subscribe(new AConsumerS270S0200000_4(activityLJ, message, 0), new AConsumerS92S0100000_4(activityLJ, 0));
        } else {
            C825540WJx.LIZ(activityLJ, checkMsg.getDecisionConf(), new C0WJB() { // from class: X.08Bu
                @Override // X.C0WJB
                public final void LIZ(int i, JSONObject jSONObject) {
                    CrashlyticsWrapper.log(4, "CheckCodeManager", "verify result:fail");
                    C1745020vOz.LJI(activityLJ, "验证失败，请重试!");
                }

                @Override // X.C0WJB
                public final void onSuccess(int i, JSONObject jSONObject) {
                    CrashlyticsWrapper.log(4, "CheckCodeManager", "verify result:success");
                    ResendMessageViewModel resendMessageViewModel = (ResendMessageViewModel) C567460M7h.LIZ(activityLJ, ResendMessageViewModel.class);
                    if (resendMessageViewModel != null) {
                        ((LiveData) resendMessageViewModel.a.getValue()).postValue(message);
                    }
                }
            });
        }
    }

    public final void LIZIZ(Message message, CheckMsg checkMsg) throws Resources.NotFoundException {
        final String strValueOf;
        final String str;
        final String str2;
        int examHitWords;
        String tips;
        CheckMsg.MessageContent msgContent;
        String string;
        CheckMsg.MessageContent msgContent2;
        int statusCode = checkMsg.getStatusCode();
        if (statusCode != 7396) {
            if (statusCode != 7400) {
                if (statusCode != 8201) {
                    if (statusCode != 8402) {
                        if (((Boolean) ABIMNewSafe.LIZ.getValue()).booleanValue() && !TextUtils.isEmpty(checkMsg.getDecisionConf())) {
                            CrashlyticsWrapper.log("twiceVerify by new safe strategy");
                            synchronized (this) {
                                LIZ(message, checkMsg);
                            }
                            return;
                        }
                        return;
                    }
                    RealNameManager.LIZ(8402, "CheckCodeManager");
                    return;
                }
                RealNameManager realNameManager = RealNameManager.LIZ;
                Intrinsics.checkNotNullParameter(message, "message");
                Activity activityLIZ = C1728540uyP.LIZ();
                if (activityLIZ == null) {
                    CrashlyticsWrapper.log("CheckCodeManager verifyRealName activity is null");
                    return;
                }
                DmtDialog.Builder builder = new DmtDialog.Builder(activityLIZ);
                builder.setTitle(R.string.__res_0x7f114cab);
                CheckMsg.StatusMessage statusMsg = checkMsg.getStatusMsg();
                if (statusMsg == null || (msgContent2 = statusMsg.getMsgContent()) == null || (string = msgContent2.getTips()) == null || string.length() == 0) {
                    string = activityLIZ.getResources().getString(R.string.__res_0x7f114caa);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                builder.setMessage(string);
                builder.setNegativeButton(R.string.__res_0x7f113bee, new DialogInterface.OnClickListener() { // from class: X.0yJX
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.setPositiveButton(R.string.__res_0x7f114ca9, new ACListenerS558S0100000_36(activityLIZ, 20));
                builder.create().showDmtDialog();
                return;
            }
            RealNameManager realNameManager2 = RealNameManager.LIZ;
            Intrinsics.checkNotNullParameter(message, "message");
            RealNameManager.LIZ.getClass();
            DmtDialog dmtDialog = RealNameManager.LIZIZ;
            if (dmtDialog != null && dmtDialog.isShowing()) {
                return;
            }
            final String conversationId = message.getConversationId();
            final Extra extra = (Extra) GsonUtil.LJ(Extra.class, checkMsg.getExtra());
            if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                strValueOf = "";
                str = "group";
            } else {
                strValueOf = String.valueOf(C1754620veT.LJ(conversationId));
                str = "private";
            }
            if (C0FQE.LIZIZ() != null && C0FQE.LIZIZ().getAgeStage() == 1) {
                str2 = "teen";
            } else if (extra != null && extra.getExamHitWords() != 0) {
                str2 = "the_elderly";
            } else {
                str2 = "adult";
            }
            if (extra != null && extra.getExamHitWords() != 0) {
                examHitWords = extra.getExamHitWords();
            } else {
                examHitWords = 0;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI("to_user_id", strValueOf);
            c1849320y7D.LJJIFFI("popup_type", str2);
            c1849320y7D.LJIL(examHitWords, "hit_words");
            C1866710yZG.LJFF("teen_verify_popup_show", c1849320y7D.builder());
            final Activity activityLIZ2 = C1728540uyP.LIZ();
            if (activityLIZ2 == null) {
                CrashlyticsWrapper.log("CheckCodeManager checkAndShowRealNameConfirm activity is null");
                return;
            }
            CheckMsg.StatusMessage statusMsg2 = checkMsg.getStatusMsg();
            if (statusMsg2 == null || (msgContent = statusMsg2.getMsgContent()) == null || (tips = msgContent.getTips()) == null || tips.length() == 0) {
                tips = (String) UnderAgeVerifySetting.LIZ.getValue();
            }
            DmtDialog.Builder builder2 = new DmtDialog.Builder(activityLIZ2);
            builder2.setTitle(R.string.__res_0x7f11b4d6);
            builder2.setMessage(tips);
            PlatformAbility.LIZIZ.getHostEnv().LJIIIIZZ();
            builder2.setPositiveButton("去认证", new DialogInterface.OnClickListener() { // from class: X.0yJV
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    String str3;
                    C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D2.LJJIFFI("chat_type", str);
                    c1849320y7D2.LJJIFFI("conversation_id", conversationId);
                    c1849320y7D2.LJJIFFI("to_user_id", strValueOf);
                    c1849320y7D2.LJJIFFI("popup_type", str2);
                    C1866710yZG.LJFF("teen_verify_popup_click", c1849320y7D2.builder());
                    if (C0FQE.LIZIZ() != null && C0FQE.LIZIZ().getBindPhone() != null) {
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        String bindPhone = platformAbility.getAccount().getCurUser().getBindPhone();
                        Intrinsics.checkNotNull(bindPhone);
                        if (bindPhone.length() == 0) {
                            platformAbility.getAccount().LJIIJJI(activityLIZ2, null, null);
                            return;
                        }
                    }
                    Extra extra2 = extra;
                    if (extra2 != null && extra2.getExamHitWords() != 0) {
                        str3 = "the_elderly";
                    } else {
                        str3 = "chat";
                    }
                    if (((Boolean) ImNewCertExperiment.LIZ.getValue()).booleanValue()) {
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", str3), TuplesKt.to("conversation_id", conversationId), TuplesKt.to("chat_type", str), TuplesKt.to("popup_type", str2));
                        if (!TextUtils.isEmpty(strValueOf)) {
                            mapMutableMapOf.put("to_user_id", strValueOf);
                        }
                        RealNameManager realNameManager3 = RealNameManager.LIZ;
                        Activity activity = activityLIZ2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("im_");
                        sb.append(str3);
                        String strRelease = StringBuilderCache.release(sb);
                        realNameManager3.getClass();
                        RealNameManager.LIZJ(activity, strRelease, mapMutableMapOf);
                        return;
                    }
                    PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                    StringBuilder sb2 = new StringBuilder(platformAbility2.getCommonFeed().LIZ(activityLIZ2));
                    sb2.append("&enter_from=");
                    sb2.append(str3);
                    sb2.append("&conversation_id=");
                    sb2.append(conversationId);
                    sb2.append("&chat_type=");
                    sb2.append(str);
                    if (!TextUtils.isEmpty(strValueOf)) {
                        sb2.append("&to_user_id=");
                        sb2.append(strValueOf);
                    }
                    sb2.append("&popup_type=");
                    sb2.append(str2);
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    platformAbility2.getLive().openLiveBrowser(string2, new Bundle(), activityLIZ2);
                }
            });
            builder2.setNegativeButton(R.string.__res_0x7f113d12, (DialogInterface.OnClickListener) null);
            DmtDialog dmtDialogCreate = builder2.create();
            RealNameManager.LIZIZ = dmtDialogCreate;
            if (dmtDialogCreate != null) {
                dmtDialogCreate.showDmtDialog();
                return;
            }
            return;
        }
        synchronized (this) {
            LIZ(message, checkMsg);
        }
    }
}
