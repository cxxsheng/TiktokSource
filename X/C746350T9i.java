package X;

import android.text.Editable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.expand.ExpandMobUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0T9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746350T9i {
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<java.lang.Integer, java.lang.String> LIZ(boolean r8) {
        /*
            X.0T4R r0 = com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig.LIZ()
            java.lang.String r3 = ""
            if (r0 == 0) goto L22
            X.0T8g r2 = r0.LIZ()
            if (r2 == 0) goto L22
            int r0 = r2.LIZ()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = r2.LIZIZ()
            if (r0 == 0) goto L1d
            r3 = r0
        L1d:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r3)
            return r0
        L22:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.CreateLimitPublishDescCount.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r0 = "publish_long_text_type"
            r6 = 1
            r5 = 31744(0x7c00, float:4.4483E-41)
            r7 = 0
            int r1 = r1.getIntValue(r6, r0, r5, r7)
            r4 = 55
            if (r1 == 0) goto L86
            if (r1 == r6) goto L55
            r0 = 2
            if (r1 == r0) goto L55
            com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment r0 = com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment.INSTANCE
            r0.isOpen()
        L4a:
            r2 = 55
        L4c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r3)
            return r0
        L55:
            if (r8 != 0) goto L4c
            com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment r0 = com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment.INSTANCE
            boolean r0 = r0.isOpen()
            if (r0 != 0) goto L90
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            int r2 = r0.getFansCount()
            com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r0 = "tools_user_fans_threshold"
            int r0 = r1.getIntValue(r6, r0, r5, r7)
            if (r2 < r0) goto L4a
            com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r0 = "tools_publish_max_words"
            int r2 = r1.getIntValue(r6, r0, r5, r4)
            goto L4c
        L86:
            if (r8 != 0) goto L4c
            com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment r0 = com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment.INSTANCE
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto L4a
        L90:
            r2 = 1000(0x3e8, float:1.401E-42)
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C746350T9i.LIZ(boolean):kotlin.Pair");
    }

    public static final void LIZIZ(BaseShortVideoContext shortVideoContext, HashTagMentionEditText hashTagMentionEditText) {
        Editable text;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (hashTagMentionEditText == null) {
            text = null;
        } else {
            try {
                text = hashTagMentionEditText.getText();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.exp6.pub40", "remcon49en", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(e, "creation_jdk_17_marcher");
                return;
            }
        }
        String strValueOf = String.valueOf(text);
        if (StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "\n\n\n", false, 2, (Object) null)) {
            if (shortVideoContext instanceof VideoPublishEditModel) {
                ExpandMobUtilsKt.LIZIZ((VideoPublishEditModel) shortVideoContext);
            }
            String strReplaceAll = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\r?\n(\\s*\r?\n)+)").matcher(strValueOf).replaceAll("\n\n");
            if (strReplaceAll.charAt(strReplaceAll.length() - 1) == '\n') {
                strReplaceAll = strReplaceAll.subSequence(0, strReplaceAll.length() - 1).toString();
            }
            if (strReplaceAll.charAt(0) == '\n') {
                strReplaceAll = strReplaceAll.subSequence(1, strReplaceAll.length()).toString();
            }
            if (hashTagMentionEditText != null) {
                hashTagMentionEditText.setText(strReplaceAll);
            }
        }
    }
}
