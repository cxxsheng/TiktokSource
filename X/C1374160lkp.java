package X;

import X.C1374060lkf;
import X.C1382910lyw;
import X.C1G59;
import X.C21442218oz;
import X.C2268221DjV;
import X.C530450KkS;
import X.InterfaceC1900860zSL;
import Y.AContinuationS682S0100000_37;
import android.text.TextUtils;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.shortvideo.STSAuthConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.UploaderService;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.upload.UploadFileTask;
import com.ss.android.ugc.aweme.upload.UploadScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import com.ss.bduploader.UploadEventManager;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS136S1100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0lkp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374160lkp {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ() {
        JSONArray jSONArrayPopAllEvents = UploadEventManager.instance.popAllEvents();
        if (jSONArrayPopAllEvents != null) {
            int length = jSONArrayPopAllEvents.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayPopAllEvents, i);
                    if (jSONObject != null) {
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(jSONObject.get("event").toString(), jSONObject, "com.ss.android.ugc.aweme.upload.UploadFileUtil", "com.ss.android.ugc.aweme.upload.UploadFileUtil", "uploadLog", "()V", ProfileManager.VERSION);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.up.upl22", "upl", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public static void LIZ(final InterfaceC1900860zSL interfaceC1900860zSL, final UploadScene scene, final String path, final Function1 extraChecker) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(extraChecker, "extraChecker");
        Futures.addCallback(new UploaderService(0).LIZLLL(null), new FutureCallback<Object>() { // from class: com.ss.android.ugc.aweme.upload.UploadFileUtil$uploadFile$2
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                InterfaceC1900860zSL interfaceC1900860zSL2 = interfaceC1900860zSL;
                if (interfaceC1900860zSL2 != null) {
                    interfaceC1900860zSL2.LIZ(t2);
                }
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(Object obj) {
                Triple triple;
                Task taskForError;
                String sdkV4AuthKey = C2268221DjV.LIZ().LJIJJLI().getSdkV4AuthKey("");
                if (TextUtils.isEmpty(sdkV4AuthKey)) {
                    sdkV4AuthKey = C1382910lyw.LIZ();
                }
                if (TextUtils.isEmpty(sdkV4AuthKey)) {
                    InterfaceC1900860zSL interfaceC1900860zSL2 = interfaceC1900860zSL;
                    if (interfaceC1900860zSL2 != null) {
                        interfaceC1900860zSL2.LIZ(new Throwable("no auth key"));
                        return;
                    }
                    return;
                }
                final UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), sdkV4AuthKey, UploadAuthKeyConfig.class);
                UploadVideoConfig uploadVideoConfig = uploadAuthKeyConfig.a;
                Intrinsics.checkNotNullExpressionValue(uploadVideoConfig, "getUploadVideoConfig(...)");
                UploadScene scene2 = scene;
                Intrinsics.checkNotNullParameter(scene2, "scene");
                int i = C1374060lkf.LIZ[scene2.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            triple = new Triple(uploadVideoConfig.f12363J, uploadVideoConfig.K, uploadVideoConfig.L);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        triple = new Triple(uploadVideoConfig.H, uploadVideoConfig.G, uploadVideoConfig.I);
                    }
                } else {
                    triple = new Triple(uploadVideoConfig.D, uploadVideoConfig.E, uploadVideoConfig.F);
                }
                String str = (String) triple.getFirst();
                String str2 = (String) triple.getSecond();
                STSAuthConfig sTSAuthConfig = (STSAuthConfig) triple.getThird();
                if (str.length() != 0 && str2.length() != 0) {
                    final UploadFileTask uploadFileTask = new UploadFileTask(path, str, str2, sTSAuthConfig);
                    Intrinsics.checkNotNull(uploadAuthKeyConfig);
                    ALambdaS136S1100000_11 aLambdaS136S1100000_11 = new ALambdaS136S1100000_11((Function1) extraChecker, (Function1<? super String, Boolean>) path, (String) 1);
                    if (FileUtils.LIZJ(uploadFileTask.a) && ((Boolean) aLambdaS136S1100000_11.invoke(uploadFileTask.a)).booleanValue()) {
                        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        final BDVideoUploader bDVideoUploaderLJFF = C21442218oz.LJFF(uploadAuthKeyConfig);
                        try {
                            bDVideoUploaderLJFF.setListener(new BDVideoUploaderListener() { // from class: X.0Tte
                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final String getStringFromExtern(int i2) {
                                    return null;
                                }

                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final void onLog(int i2, int i3, String str3) {
                                }

                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final void onUploadVideoStage(int i2, long j) {
                                }

                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final int videoUploadCheckNetState(int i2, int i3) {
                                    return C532740Ko9.LIZ(uploadAuthKeyConfig.a, "UploadFileTask");
                                }

                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final void onNotify(int i2, long j, BDVideoInfo bDVideoInfo) {
                                    String str3;
                                    if (i2 != 0) {
                                        if (i2 == 2) {
                                            bDVideoUploaderLJFF.close();
                                            TaskCompletionSource<UploadFileTask> taskCompletionSource2 = taskCompletionSource;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("upload failed ");
                                            sb.append(j);
                                            sb.append('.');
                                            taskCompletionSource2.LIZIZ(new IllegalArgumentException(StringBuilderCache.release(sb)));
                                            return;
                                        }
                                        return;
                                    }
                                    UploadFileTask uploadFileTask2 = uploadFileTask;
                                    if (bDVideoInfo != null) {
                                        str3 = bDVideoInfo.mTosKey;
                                    } else {
                                        str3 = null;
                                    }
                                    uploadFileTask2.e = str3;
                                    bDVideoUploaderLJFF.close();
                                    taskCompletionSource.LIZJ(uploadFileTask);
                                }
                            });
                            bDVideoUploaderLJFF.setUploadDomain(uploadAuthKeyConfig.a.d);
                            STSAuthConfig sTSAuthConfig2 = uploadFileTask.d;
                            Intrinsics.checkNotNull(sTSAuthConfig2);
                            bDVideoUploaderLJFF.setTopAccessKey(sTSAuthConfig2.getAccessKeyId());
                            STSAuthConfig sTSAuthConfig3 = uploadFileTask.d;
                            Intrinsics.checkNotNull(sTSAuthConfig3);
                            bDVideoUploaderLJFF.setTopSecretKey(sTSAuthConfig3.getSecretAccessKey());
                            STSAuthConfig sTSAuthConfig4 = uploadFileTask.d;
                            Intrinsics.checkNotNull(sTSAuthConfig4);
                            bDVideoUploaderLJFF.setTopSessionToken(sTSAuthConfig4.getSessionToken());
                            STSAuthConfig sTSAuthConfig5 = uploadFileTask.d;
                            Intrinsics.checkNotNull(sTSAuthConfig5);
                            bDVideoUploaderLJFF.setSpaceName(sTSAuthConfig5.getSpaceName());
                            bDVideoUploaderLJFF.setPathName(uploadFileTask.a);
                            bDVideoUploaderLJFF.start();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.up.upl25", "cupbol1ta", "java/lang/Exception", ProfileManager.VERSION);
                            bDVideoUploaderLJFF.close();
                        }
                        taskForError = taskCompletionSource.getTask();
                        Intrinsics.checkNotNullExpressionValue(taskForError, "getTask(...)");
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("file illegal, ");
                        sb.append(uploadFileTask.a);
                        taskForError = Task.forError(new IllegalStateException(StringBuilderCache.release(sb)));
                        Intrinsics.checkNotNullExpressionValue(taskForError, "forError(...)");
                    }
                    taskForError.continueWith(new AContinuationS682S0100000_37(interfaceC1900860zSL, 2));
                    return;
                }
                C1G59.LIZJ(C530450KkS.LIZIZ, "uploadFile failed, userKey or auth invalid");
            }
        }, Task.BACKGROUND_EXECUTOR);
    }
}
