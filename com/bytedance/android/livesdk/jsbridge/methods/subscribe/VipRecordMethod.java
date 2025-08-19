package com.bytedance.android.livesdk.jsbridge.methods.subscribe;

import X.AbstractC1412620mkr;
import X.C0WW3;
import X.C1295704vQ;
import X.C1423040n1f;
import X.C197309121o;
import X.C21244117y8;
import X.InterfaceC1774330wAG;
import android.app.Activity;
import android.content.Context;
import android.media.MediaRecorder;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.jsbridge.methods.subscribe.AudioRecordHelper;
import com.bytedance.android.livesdk.jsbridge.methods.subscribe.VipRecordResultModel;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.mediarecorder.MediaRecorderEntry;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Completable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes46.dex */
public final class VipRecordMethod extends AbstractC1412620mkr<C1423040n1f, VipRecordResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        AudioRecordHelper.LIZIZ();
    }

    public static VipRecordResultModel LJIIIIZZ(VipRecordResultModel.Code code) {
        ALambdaS880S0100000_49 aLambdaS880S0100000_49 = new ALambdaS880S0100000_49(code, 88);
        VipRecordResultModel vipRecordResultModel = new VipRecordResultModel();
        vipRecordResultModel.LIZ(code);
        vipRecordResultModel.LIZJ((String) aLambdaS880S0100000_49.invoke());
        return vipRecordResultModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.1E6M] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws Throwable {
        Pair pair;
        C1423040n1f params = (C1423040n1f) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null) {
            int iHashCode = strLIZ.hashCode();
            if (iHashCode != -1367724422) {
                if (iHashCode != 3540994) {
                    if (iHashCode == 109757538 && strLIZ.equals("start")) {
                        TokenCert tokenCert = AudioRecordHelper.LIZ;
                        Completable completableObserveOn = Completable.fromAction(new Action() { // from class: X.02Qx
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                                File[] fileArrListFiles;
                                File file = (File) AudioRecordHelper.LJFF.getValue();
                                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: X.02Qp
                                    @Override // java.io.FileFilter
                                    public final boolean accept(File file2) {
                                        long jCurrentTimeMillis = System.currentTimeMillis() - file2.lastModified();
                                        String name = file2.getName();
                                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                        if (!StringsKt__StringsJVMKt.startsWith$default(name, "/vip_broadcast", false, 2, null) || jCurrentTimeMillis <= TimeUnit.DAYS.toMillis(2L)) {
                                            return false;
                                        }
                                        return true;
                                    }
                                })) != null) {
                                    for (File file2 : fileArrListFiles) {
                                        if (file2.isFile()) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                        }
                                    }
                                }
                            }
                        }).observeOn(Schedulers.io());
                        Intrinsics.checkNotNullExpressionValue(completableObserveOn, "observeOn(...)");
                        completableObserveOn.subscribe(new Action() { // from class: X.1E6N
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                            }
                        });
                        Context context2 = context.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        ALambdaS866S0100000_35 aLambdaS866S0100000_35 = new ALambdaS866S0100000_35(this, 82);
                        ALambdaS880S0100000_49 aLambdaS880S0100000_49 = new ALambdaS880S0100000_49(this, 89);
                        final ALambdaS880S0100000_49 aLambdaS880S0100000_492 = new ALambdaS880S0100000_49(this, 90);
                        if (C197309121o.LJ(context2, "android.permission.RECORD_AUDIO")) {
                            aLambdaS866S0100000_35.invoke();
                            return;
                        }
                        aLambdaS880S0100000_49.invoke();
                        Activity activityLIZ = C1295704vQ.LIZ(context2);
                        SettingKey<Boolean> settingKey = C0WW3.LIZ;
                        new C21244117y8(activityLIZ).LIZIZ(new InterfaceC1774330wAG() { // from class: X.183X
                            @Override // X.InterfaceC1774330wAG
                            public final void LIZJ(String... permissions) {
                                Intrinsics.checkNotNullParameter(permissions, "permissions");
                            }

                            @Override // X.InterfaceC1774330wAG
                            public final void LIZ(String... permissions) {
                                Intrinsics.checkNotNullParameter(permissions, "permissions");
                                aLambdaS880S0100000_492.invoke();
                            }
                        }, null, AudioRecordHelper.LIZ, "android.permission.RECORD_AUDIO");
                        return;
                    }
                } else if (strLIZ.equals("stop")) {
                    AudioRecordHelper.LIZLLL = 0;
                    long jUptimeMillis = SystemClock.uptimeMillis() - AudioRecordHelper.LIZIZ;
                    if (jUptimeMillis < 1000) {
                        File file = AudioRecordHelper.LJ;
                        if (file != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                        pair = TuplesKt.to(VipRecordResultModel.Code.DURATION_TOO_SHORT, null);
                    } else if (jUptimeMillis > 60000) {
                        File file2 = AudioRecordHelper.LJ;
                        if (file2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                        pair = TuplesKt.to(VipRecordResultModel.Code.DURATION_TOO_LONG, null);
                    } else {
                        MediaRecorder mediaRecorder = AudioRecordHelper.LIZJ;
                        if (mediaRecorder != null) {
                            MediaRecorderEntry.Companion.stop(mediaRecorder, AudioRecordHelper.LIZ);
                        }
                        MediaRecorder mediaRecorder2 = AudioRecordHelper.LIZJ;
                        if (mediaRecorder2 != null) {
                            MediaRecorderEntry.Companion.release(mediaRecorder2, AudioRecordHelper.LIZ);
                        }
                        if (AudioRecordHelper.LJ != null) {
                            pair = TuplesKt.to(VipRecordResultModel.Code.Success, AudioRecordHelper.LJ);
                        } else {
                            pair = TuplesKt.to(VipRecordResultModel.Code.Failed, AudioRecordHelper.LJ);
                        }
                    }
                    VipRecordResultModel.Code code = (VipRecordResultModel.Code) pair.getFirst();
                    File file3 = (File) pair.getSecond();
                    if (file3 == null) {
                        finishWithResult(LJIIIIZZ(code));
                        return;
                    }
                    VipRecordResultModel vipRecordResultModel = new VipRecordResultModel();
                    ?? r1 = new Object() { // from class: X.1E6M

                        @SerializedName("audioPath")
                        public String LIZ;

                        public final void LIZ(String str) {
                            this.LIZ = str;
                        }
                    };
                    r1.LIZ(file3.getAbsolutePath());
                    vipRecordResultModel.LIZIZ(r1);
                    finishWithResult(vipRecordResultModel);
                    return;
                }
            } else if (strLIZ.equals("cancel")) {
                AudioRecordHelper.LIZLLL = 0;
                AudioRecordHelper.LIZIZ();
                File file4 = AudioRecordHelper.LJ;
                if (file4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
                }
                finishWithSuccess();
                return;
            }
        }
        finishWithFailure(new Throwable("error action"));
    }
}
