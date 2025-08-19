package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.backflow.command.CommandObserver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l9W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1351030l9W {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final Bundle LJI;
    public boolean LJII;

    public final void LIZ() {
        AbstractC1350870l9G c20741415zF;
        if (this.LJII) {
            return;
        }
        if (C1109220erV.LIZ()) {
            CrashlyticsWrapper.log(4, "CommandObserver", "is in need avoid scenes, return");
            return;
        }
        this.LJII = true;
        CommandObserver commandObserver = CommandObserver.j;
        CommandObserver commandObserverLIZIZ = C0WH6.LIZIZ();
        Intrinsics.checkNotNull(commandObserverLIZIZ);
        commandObserverLIZIZ.c = false;
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        int i = this.LIZJ;
        boolean z = this.LJ;
        String str3 = this.LJFF;
        Bundle bundle = this.LJI;
        if (BdpApiUtils.isAppBrandSchema(str)) {
            c20741415zF = new C20741415zF();
        } else if (TextUtils.equals(this.LIZIZ, "group_chat")) {
            c20741415zF = new AbstractC1350870l9G() { // from class: X.0l9V
                @Override // X.AbstractC1350870l9G
                public final boolean LIZ(String str4, String str5, int i2, String str6, Boolean bool, String reflowType, Bundle params) {
                    bool.booleanValue();
                    Intrinsics.checkNotNullParameter(reflowType, "reflowType");
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (!TextUtils.equals(str5, "group_chat") || !AccountProxyService.userService().isLogin()) {
                        return false;
                    }
                    if (params.getBoolean("key_clear_clip_board", false)) {
                        C20716515vE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    }
                    IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
                    if (iIMServiceLJIILLIIL == null || iIMServiceLJIILLIIL.isImReduction() || str4 == null) {
                        return false;
                    }
                    iIMServiceLJIILLIIL.getGroupService().LJIIJJI(params, str4);
                    return true;
                }
            };
        } else {
            c20741415zF = new AbstractC1350870l9G() { // from class: X.0l9D
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code restructure failed: missing block: B:27:0x011b, code lost:
                
                    if (r26.equals(com.bytedance.ugc.glue.monitor.UGCMonitor.TYPE_VIDEO) == false) goto L11;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:30:0x0125, code lost:
                
                    if (r26.equals("link") == false) goto L11;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:33:0x012f, code lost:
                
                    if (r26.equals("pic") == false) goto L11;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:36:0x0139, code lost:
                
                    if (r26.equals("video_qr_code") == false) goto L11;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:38:0x013d, code lost:
                
                    r8 = com.bytedance.memoryx.StringBuilderCache.get();
                    r8.append("-------- handle----，");
                    r8.append(r26);
                    r8.append((char) 65292);
                    r8.append(r25);
                    r8.append((char) 65292);
                    r8.append(r27);
                    r8.append((char) 65292);
                    r8.append(r2);
                    r8.append((char) 65292);
                    r8.append(r11);
                    r8.append((char) 65292);
                    r8.append(r30);
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(4, "SchemeHandler", com.bytedance.memoryx.StringBuilderCache.release(r8));
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.LIZLLL("token_analysis", "com.ss.android.ugc.aweme.backflow.command.utils.SchemaHandler", "com.ss.android.ugc.aweme.backflow.command.utils.SchemaHandler", "mobTokenAnalysis", "()V", "0");
                    X.C1027220cjF.LIZIZ().getECShareMonitorService().beginMetric("share_reflow_monitor", "trans_duration");
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(4, "SchemeHandler", "Type.URL or Type.IMAGE");
                    r7 = 3;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:39:0x0199, code lost:
                
                    if (com.ss.android.ugc.aweme.tc21.ShareTC21ServiceImpl.LJFF().LIZ(r25) != false) goto L46;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:40:0x019b, code lost:
                
                    if (r27 == 4) goto L46;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:41:0x019d, code lost:
                
                    if (r27 == 3) goto L46;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:42:0x019f, code lost:
                
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(4, "SchemeHandler", "normal reflow");
                    r0 = r31.getString("enter_from");
                 */
                /* JADX WARN: Code restructure failed: missing block: B:43:0x01a8, code lost:
                
                    if (r0 == null) goto L45;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:44:0x01aa, code lost:
                
                    r6 = r0;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:45:0x01ab, code lost:
                
                    com.ss.android.ugc.aweme.backflow.command.utils.SchemaHandler.LIZ(com.ss.android.ugc.aweme.backflow.command.utils.SchemaHandler.LIZ.getUrlSchema(r2, r25, "16", r6), r25, r26, r27, r11, r30, r13, r31);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:46:0x01bf, code lost:
                
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(4, "SchemeHandler", "isTCCommand or HIDDEN_VIDEO or HIDDEN_PIC");
                    r4 = com.ss.android.ugc.aweme.tc21.ShareTC21ServiceImpl.LJFF();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:47:0x01c8, code lost:
                
                    if (r27 == 3) goto L57;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:48:0x01ca, code lost:
                
                    if (r27 == 4) goto L56;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:50:0x01cd, code lost:
                
                    if (r27 != 5) goto L52;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:51:0x01cf, code lost:
                
                    r7 = 5;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:52:0x01d0, code lost:
                
                    r8 = r4.LIZIZ(r7, r25, r2);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:53:0x01d4, code lost:
                
                    if (r8 == null) goto L55;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:54:0x01d6, code lost:
                
                    r8.setSchemaType(11);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:55:0x01db, code lost:
                
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(4, "SchemeHandler", "tryTCSchemaParse result");
                    bolts.Task.call(new X.CallableC1350830l9C(), bolts.Task.UI_THREAD_EXECUTOR);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:56:0x01ec, code lost:
                
                    r7 = 6;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:57:0x01ee, code lost:
                
                    r7 = 4;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
                
                    return true;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:62:?, code lost:
                
                    return true;
                 */
                /* JADX WARN: Removed duplicated region for block: B:13:0x00b9  */
                /* JADX WARN: Removed duplicated region for block: B:16:0x00cd  */
                /* JADX WARN: Removed duplicated region for block: B:20:0x00eb  */
                @Override // X.AbstractC1350870l9G
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZ(final java.lang.String r25, final java.lang.String r26, final int r27, java.lang.String r28, java.lang.Boolean r29, final java.lang.String r30, final android.os.Bundle r31) {
                    /*
                        Method dump skipped, instructions count: 520
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1350840l9D.LIZ(java.lang.String, java.lang.String, int, java.lang.String, java.lang.Boolean, java.lang.String, android.os.Bundle):boolean");
                }
            };
        }
        c20741415zF.LIZ(str, str2, i, this.LIZLLL, Boolean.valueOf(z), str3, bundle);
    }

    public C1351030l9W(int i, Bundle params, String str, String str2, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = str3;
        this.LJ = z;
        this.LJFF = str4;
        this.LJI = params;
    }
}
