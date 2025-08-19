package X;

import Y.ACListenerS562S0100000_42;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.model.ECV2PopupInfo;
import com.bytedance.android.livesdk.livecommerce.model.JumpUrl;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15YD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15YD {
    public static final C15YD LIZ = new C15YD();

    /* JADX WARN: Multi-variable type inference failed */
    public static ECAlertDialog LIZ(final Context context, ECV2PopupInfo popupInfo) {
        Object objCreateFailure;
        String text;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(popupInfo, "popupInfo");
        ECAlertDialog eCAlertDialog = new ECAlertDialog(context);
        eCAlertDialog.setTitle(popupInfo.title);
        LIZ.getClass();
        List<JumpUrl> list = popupInfo.urls;
        String str = popupInfo.text;
        if (str != null && str.length() != 0) {
            if (list != null && !list.isEmpty()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                for (final JumpUrl jumpUrl : list) {
                    String key = jumpUrl.getKey();
                    if (key != null && (text = jumpUrl.getText()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("${");
                        sb.append(key);
                        sb.append('}');
                        String strRelease = StringBuilderCache.release(sb);
                        for (int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, strRelease, 0, false, 6, (Object) null); iIndexOf$default != -1; iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, strRelease, iIndexOf$default + text.length(), false, 4, (Object) null)) {
                            spannableStringBuilder.replace(iIndexOf$default, strRelease.length() + iIndexOf$default, (CharSequence) text);
                            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.15WT
                                @Override // android.text.style.ClickableSpan
                                public final void onClick(View widget) {
                                    Intrinsics.checkNotNullParameter(widget, "widget");
                                    String url = jumpUrl.getUrl();
                                    if (!AnchorV3ParamKt.isNotNullOrEmpty(url)) {
                                        url = null;
                                    }
                                    Context context2 = context;
                                    TransmitHandler transmitHandler = C0OP7.LIZ;
                                    C625110OXa.LIZIZ(context2, url);
                                }

                                /* JADX WARN: Removed duplicated region for block: B:5:0x000e  */
                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void updateDrawState(android.text.TextPaint r7) {
                                    /*
                                        r6 = this;
                                        java.lang.String r0 = "ds"
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                        super.updateDrawState(r7)
                                        android.content.Context r0 = r2
                                        r5 = 0
                                        if (r0 == 0) goto Le
                                        goto L10
                                    Le:
                                        r2 = r5
                                        goto L21
                                    L10:
                                        android.content.res.Resources r1 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.pluginResources(r0)     // Catch: java.lang.Throwable -> L25
                                        if (r1 == 0) goto Le
                                        r0 = 2131102312(0x7f060a68, float:1.7817058E38)
                                        int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)     // Catch: java.lang.Throwable -> L25
                                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L25
                                    L21:
                                        kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L25
                                        goto L38
                                    L25:
                                        r4 = move-exception
                                        java.lang.String r3 = "c.b.a.li.liv.ut.ECLiveResourceUtils"
                                        java.lang.String r2 = "safeGetResourceColor"
                                        java.lang.String r1 = "java/lang/Throwable"
                                        java.lang.String r0 = "1"
                                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                                        java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
                                        kotlin.Result.m1866constructorimpl(r2)
                                    L38:
                                        java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
                                        if (r0 == 0) goto L4b
                                        com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
                                        java.lang.String r0 = "ECLiveResourceUtils"
                                        com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r1 = r1.tag(r0)
                                        java.lang.String r0 = "safeGetResourceColor error!!!"
                                        r1.i(r0)
                                    L4b:
                                        boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
                                        if (r0 != 0) goto L52
                                        r5 = r2
                                    L52:
                                        java.lang.Integer r5 = (java.lang.Integer) r5
                                        if (r5 == 0) goto L5d
                                        int r0 = r5.intValue()
                                        r7.setColor(r0)
                                    L5d:
                                        r0 = 0
                                        r7.setUnderlineText(r0)
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C15WT.updateDrawState(android.text.TextPaint):void");
                                }
                            }, iIndexOf$default, text.length() + iIndexOf$default, 33);
                        }
                    }
                }
                str = spannableStringBuilder;
            }
        } else {
            str = "";
        }
        eCAlertDialog.setMessage(str);
        eCAlertDialog.openContentClick();
        try {
            objCreateFailure = PluginResourcesKt.pluginResources(context).getString(R.string.__res_0x7f112815);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.wid.sho2.FlashBuyPermissionDialog", "showPermissionDialog", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "    ";
        }
        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrDefault(...)");
        eCAlertDialog.setPositiveButton((String) objCreateFailure, new ACListenerS562S0100000_42(eCAlertDialog, 2));
        eCAlertDialog.hideNegativeButton();
        C0OP7.LJIIIZ(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCAlertDialog);
        return eCAlertDialog;
    }
}
