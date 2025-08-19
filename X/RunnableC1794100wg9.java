package X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.projection.MediaProjectionManager;
import com.bytedance.bdp.app.miniapp.se.feedback.FeedbackRecordActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.util.ArrayList;

/* renamed from: X.0wg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1794100wg9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedbackRecordActivity a;

    @Override // java.lang.Runnable
    public final void run() {
        FeedbackRecordActivity feedbackRecordActivity = this.a;
        feedbackRecordActivity.a = (MediaProjectionManager) feedbackRecordActivity.getApplicationContext().getSystemService("media_projection");
        final C1794120wgB c1794120wgB = new C1794120wgB(this);
        AsyncTaskHook.execute(new PthreadAsyncTask<String, Void, MediaCodecInfo[]>(c1794120wgB) { // from class: X.0wg8
            public final InterfaceC1794130wgC h;

            {
                this.h = c1794120wgB;
            }

            @Override // android.os.AsyncTask
            public final Object doInBackground(Object[] objArr) {
                String str = ((String[]) objArr)[0];
                MediaCodecList mediaCodecList = new MediaCodecList(1);
                ArrayList arrayList = new ArrayList();
                for (MediaCodecInfo mediaCodecInfo : mediaCodecList.getCodecInfos()) {
                    if (mediaCodecInfo.isEncoder()) {
                        try {
                            if (mediaCodecInfo.getCapabilitiesForType(str) != null) {
                                arrayList.add(mediaCodecInfo);
                            }
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.scr3.ScreenRecordUtils", "findEncodersByType", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        }
                    }
                }
                return arrayList.toArray(new MediaCodecInfo[arrayList.size()]);
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
            @Override // android.os.AsyncTask
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPostExecute(java.lang.Object r13) {
                /*
                    r12 = this;
                    android.media.MediaCodecInfo[] r13 = (android.media.MediaCodecInfo[]) r13
                    X.0wgC r2 = r12.h
                    X.0wgB r2 = (X.C1794120wgB) r2
                    X.0wg9 r0 = r2.LIZ
                    com.bytedance.bdp.app.miniapp.se.feedback.FeedbackRecordActivity r1 = r0.a
                    r1.b = r13
                    X.0wgs r0 = r1.c
                    r3 = 0
                    if (r0 == 0) goto L28
                    r0.LIZJ()
                    r0 = 0
                    r1.c = r0
                    boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG
                    if (r0 == 0) goto L28
                    r0 = 1
                    java.lang.Object[] r1 = new java.lang.Object[r0]
                    java.lang.String r0 = "stop Recorder"
                    r1[r3] = r0
                    java.lang.String r0 = "tma_FeedbackRecordActivity"
                    com.bytedance.bdp.appbase.base.log.BdpLogger.d(r0, r1)
                L28:
                    X.0wg9 r0 = r2.LIZ
                    com.bytedance.bdp.app.miniapp.se.feedback.FeedbackRecordActivity r2 = r0.a
                    android.media.projection.MediaProjectionManager r8 = r2.a
                    r1 = 102100(0x18ed4, float:1.43073E-40)
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8)
                    if (r0 != 0) goto L72
                    java.lang.Object[] r9 = new java.lang.Object[r3]
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8, r9)
                    if (r0 != 0) goto L72
                    com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
                    r4.<init>()
                    com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
                    java.lang.String r0 = "()Landroid/content/Intent;"
                    r11.<init>(r3, r0)
                    r0 = 33040429(0x1f8282d, float:9.115846E-38)
                    r11.setHashTokenValue(r0)
                    r11.psm = r3
                    r5 = 102100(0x18ed4, float:1.43073E-40)
                    java.lang.String r6 = "android/media/projection/MediaProjectionManager"
                    java.lang.String r7 = "createScreenCaptureIntent"
                    java.lang.String r10 = "android.content.Intent"
                    com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
                    boolean r0 = r1.isIntercept()
                    if (r0 == 0) goto L72
                    java.lang.Object r0 = r1.getReturnValue()
                    android.content.Intent r0 = (android.content.Intent) r0
                L6c:
                    r1 = 101(0x65, float:1.42E-43)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(r2, r0, r1)
                    return
                L72:
                    android.content.Intent r0 = r8.createScreenCaptureIntent()
                    goto L6c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AsyncTaskC1794090wg8.onPostExecute(java.lang.Object):void");
            }
        }, "video/avc");
    }

    public RunnableC1794100wg9(FeedbackRecordActivity feedbackRecordActivity) {
        this.a = feedbackRecordActivity;
    }
}
