package X;

import Y.ACListenerS65S0101000_30;
import Y.AConsumerS269S0200000_3;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.utils.WeakProgressDialogUtil;
import com.bytedance.android.livesdk.verify.HotsoonVerifyApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ms3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417080ms3 {
    public static void LIZ(final Activity activity, final int i, C1417100ms5 c1417100ms5, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj) {
        if (c1417100ms5 != null && c1417100ms5.LIZ() == 5) {
            ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIZ().verifyForStartLive(activity, i, ProfileManager.VERSION, (Bundle) null, interfaceC1417500msj);
            return;
        }
        if (c1417100ms5 != null && c1417100ms5.LIZ() == 2) {
            String strLIZIZ = c1417100ms5.LIZIZ();
            SpannableString spannableString = new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11b3a7));
            spannableString.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff4e33")), 0, spannableString.length(), 33);
            C1456850nuC c1456850nuC = new C1456850nuC(activity, 2);
            c1456850nuC.LIZ.LJFF = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b3a9, strLIZIZ);
            c1456850nuC.LIZ.LJI = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b3a8, strLIZIZ);
            c1456850nuC.LIZLLL(spannableString, new ACListenerS65S0101000_30(i, activity, 1));
            c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f11b3a6), new DialogInterface.OnClickListener() { // from class: X.07F0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                    final Activity activity2 = activity;
                    final int i3 = i;
                    final ProgressDialog progressDialogShowProgressDialog = WeakProgressDialogUtil.showProgressDialog(activity2);
                    progressDialogShowProgressDialog.setCancelable(false);
                    progressDialogShowProgressDialog.setCanceledOnTouchOutside(false);
                    C1713006gX.LIZLLL().getClass();
                    ((HotsoonVerifyApi) LiveClient.get().getService(HotsoonVerifyApi.class)).unbindOldWithdrawAccount("use_withdraw").subscribe(new Consumer<C941030aUE<Void>>() { // from class: X.0mmx
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(C941030aUE<Void> c941030aUE) {
                            if (progressDialogShowProgressDialog.isShowing()) {
                                progressDialogShowProgressDialog.dismiss();
                            }
                            ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIZ().verifyForStartLive(activity2, i3, ProfileManager.VERSION, (Bundle) null, (InterfaceC1417500msj) null);
                        }
                    }, new AConsumerS269S0200000_3(progressDialogShowProgressDialog, activity2, 13));
                }
            });
            c1456850nuC.LJIIIZ();
            return;
        }
        if (LiveFlavorUtils.isDouyin) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (c1417100ms5 == null) {
                    jSONObject.put("realname_verify", 0);
                } else {
                    jSONObject.put("realname_verify", 0);
                }
                jSONObject.put("is_phone_binded", false);
                ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIZ().verifyForStartLive(activity, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), bundle, interfaceC1417500msj);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ver.ver24", "hrea1nacon54", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIZ().verifyForStartLive(activity, i, (String) null, bundle, interfaceC1417500msj);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00da A[PHI: r7
      0x00da: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String), (r7v4 java.lang.String), (r7v4 java.lang.String) binds: [B:6:0x002f, B:11:0x0058, B:13:0x005e, B:17:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final android.app.Activity r8, int r9, X.C1417100ms5 r10, android.os.Bundle r11, java.lang.String r12, X.InterfaceC1417500msj r13) {
        /*
            r8 = r8
            r1 = r12
            if (r8 != 0) goto L5
            return
        L5:
            android.text.SpannableString r3 = new android.text.SpannableString
            r0 = 2131866081(0x7f11b1e1, float:1.9366166E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r3.<init>(r0)
            android.text.style.ForegroundColorSpan r5 = new android.text.style.ForegroundColorSpan
            r0 = 2131107363(0x7f061e23, float:1.7827303E38)
            int r0 = X.C1621630sBy.LJ(r0)
            r5.<init>(r0)
            int r4 = r3.length()
            r2 = 0
            r0 = 33
            r3.setSpan(r5, r2, r4, r0)
            r0 = 2131866086(0x7f11b1e6, float:1.9366176E38)
            java.lang.String r7 = X.C1621630sBy.LJJIII(r0)
            r11 = r11
            if (r11 == 0) goto Lda
            java.lang.String r4 = "enter_from"
            java.lang.String r0 = ""
            java.lang.String r5 = r11.getString(r4, r0)
            java.lang.String r0 = "audio_chat_room"
            boolean r0 = android.text.TextUtils.equals(r5, r0)
            java.lang.String r4 = "video_friend_room"
            java.lang.String r6 = "video_chatroom"
            if (r0 == 0) goto Lb5
            r0 = 2131866085(0x7f11b1e5, float:1.9366174E38)
            java.lang.String r7 = X.C1621630sBy.LJJIII(r0)
        L4c:
            com.bytedance.android.livesdk.config.MULTI_LINK_USER_VERIFY_DIALOG_CONTENT_OPT r0 = com.bytedance.android.livesdk.config.MULTI_LINK_USER_VERIFY_DIALOG_CONTENT_OPT.INSTANCE
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lda
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lda
            boolean r0 = android.text.TextUtils.equals(r5, r6)
            if (r0 != 0) goto L6c
            boolean r0 = android.text.TextUtils.equals(r5, r4)
            if (r0 == 0) goto Lda
        L6c:
            X.0nuC r4 = new X.0nuC
            r0 = 2
            r4.<init>(r8, r0)
            X.0nuD r0 = r4.LIZ
            r0.LJIJI = r2
            r0 = 2131866088(0x7f11b1e8, float:1.936618E38)
            r4.LJI(r0)
            X.0nuD r0 = r4.LIZ
            r0.LJI = r1
            r0 = 2131857950(0x7f11921e, float:1.9349674E38)
            java.lang.String r2 = X.C1621630sBy.LJJIII(r0)
            Y.ACListenerS257S0200000_30 r1 = new Y.ACListenerS257S0200000_30
            r0 = 21
            r12 = r13
            r1.<init>(r8, r12, r0)
            r4.LIZLLL(r2, r1)
            Y.ACListenerS8S0401000_30 r7 = new Y.ACListenerS8S0401000_30
            r13 = 1
            r10 = r10
            r9 = r9
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r4.LJFF(r3, r7)
            X.0ms4 r1 = new X.0ms4
            r1.<init>()
            X.0nuD r0 = r4.LIZ
            r0.LJIILLIIL = r1
            r4.LJIIIZ()
            com.bytedance.android.livesdk.log.MobLogger r2 = com.bytedance.android.livesdk.log.MobLogger.with(r8)
            java.lang.String r1 = "real_name_authentication_popup"
            java.lang.String r0 = "show"
            r2.send(r1, r0)
            return
        Lb5:
            boolean r0 = android.text.TextUtils.equals(r5, r6)
            if (r0 != 0) goto Ld1
            boolean r0 = android.text.TextUtils.equals(r5, r4)
            if (r0 != 0) goto Ld1
            java.lang.String r0 = "guest_connection"
            boolean r0 = android.text.TextUtils.equals(r5, r0)
            if (r0 != 0) goto Ld1
            java.lang.String r0 = "voice_singroom"
            boolean r0 = android.text.TextUtils.equals(r5, r0)
            if (r0 == 0) goto L4c
        Ld1:
            r0 = 2131866093(0x7f11b1ed, float:1.936619E38)
            java.lang.String r7 = X.C1621630sBy.LJJIII(r0)
            goto L4c
        Lda:
            r1 = r7
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1417080ms3.LIZIZ(android.app.Activity, int, X.0ms5, android.os.Bundle, java.lang.String, X.0msj):void");
    }
}
