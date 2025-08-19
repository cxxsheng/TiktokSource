package X;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.impl.recognition.asr.engine.AsrEngine;
import com.bytedance.android.live.ai.impl.recognition.asr.task.RecognizeException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import defpackage.v2;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: X.0ZuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918900ZuX extends LinearLayout implements InterfaceC918960Zud {
    public C940220aSv a;

    public static File[] LIZJ() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C442650HHg.LIZ());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.exists()) {
            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, "asr_local_test");
            if (file.exists() && file.isDirectory()) {
                return file.listFiles();
            }
            return null;
        }
        return null;
    }

    public File getModelPath() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C442650HHg.LIZ());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.exists()) {
            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, "debug_asr_model");
            if (file.exists() && file.isDirectory() && file.listFiles().length != 0) {
                return file;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.dev2.asr1", "com_bytedance_android_live_ai_impl_devtools_ASRConfigView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C918900ZuX(Context context) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        File modelPath = getModelPath();
        if (modelPath != null && modelPath.exists()) {
            textView.setTextSize(10.0f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("asr test model:");
            sb.append(modelPath.getAbsolutePath());
            textView.setText(StringBuilderCache.release(sb));
        } else {
            textView.setText("asr test model not found");
            textView.setTextColor(-65536);
        }
        addView(textView);
        TextView textView2 = new TextView(context);
        File[] fileArrLIZJ = LIZJ();
        if (fileArrLIZJ != null && fileArrLIZJ.length > 0) {
            textView2.setTextSize(10.0f);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("test audio:");
            sb2.append(fileArrLIZJ[0].getAbsolutePath());
            textView2.setText(StringBuilderCache.release(sb2));
        } else {
            textView2.setText("test audio not found");
            textView2.setTextColor(-65536);
        }
        addView(textView2);
        Button button = new Button(context);
        button.setText("do recognize");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: X.0ZuY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                FileInputStream fileInputStream;
                C918900ZuX c918900ZuX = this.a;
                if (c918900ZuX.a == null) {
                    C918720ZuF c918720ZuF = new C918720ZuF();
                    c918720ZuF.LIZ = new InterfaceC940350aT8() { // from class: X.0aSz
                        @Override // X.InterfaceC940350aT8
                        public final AsrEngine LIZ(C918710ZuE c918710ZuE) {
                            C940270aT0 c940270aT0 = new C940270aT0();
                            c940270aT0.LJI = true;
                            c940270aT0.LJIIIIZZ = 16000;
                            String str = "";
                            String string = KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "liveai_asr_model", 0).getString("asr_model_path", "");
                            if (FileUtils.checkFileExists(string)) {
                                str = string;
                            }
                            c940270aT0.LJ = str;
                            AsrEngine.AsrMode asrMode = AsrEngine.AsrMode.STREAM;
                            c940270aT0.LJFF = asrMode;
                            c940270aT0.LIZ = 1;
                            c940270aT0.LIZIZ = true;
                            if (asrMode != null) {
                                return new AsrEngine(c940270aT0);
                            }
                            throw new AssertionError("asr mode not specified");
                        }
                    };
                    C940220aSv c940220aSv = new C940220aSv(new C918710ZuE(c918720ZuF));
                    c918900ZuX.a = c940220aSv;
                    c940220aSv.LJ(c918900ZuX);
                }
                if (c918900ZuX.a == null) {
                    ToastUtil.centerToast("asr init failed ,please check if the model file exists");
                    return;
                }
                File[] fileArrLIZJ2 = C918900ZuX.LIZJ();
                if (fileArrLIZJ2 != null && fileArrLIZJ2.length != 0) {
                    for (int i = 0; i < fileArrLIZJ2.length; i++) {
                        File file = fileArrLIZJ2[i];
                        FileInputStream fileInputStream2 = null;
                        try {
                            try {
                                fileInputStream = new FileInputStream(file);
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = null;
                                if (0 != 0) {
                                }
                                throw th;
                            }
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            byte[] bArr = new byte[fileInputStream.available()];
                            fileInputStream.read(bArr);
                            fileInputStream.close();
                            HashMap map = new HashMap();
                            map.put("file_name", file.getName());
                            c918900ZuX.a.LIZJ(new C918890ZuW(i, 0L, 20L, bArr, map));
                            try {
                                fileInputStream.close();
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.dev2.asr1", "strec18", "java/io/IOException", ProfileManager.VERSION);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("close file error:");
                                sb3.append(e2.getMessage());
                                ALogger.d("ASRConfigView", StringBuilderCache.release(sb3));
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileInputStream2 = fileInputStream;
                            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.dev2.asr1", "strec18", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("read file error:");
                            sb4.append(e.getMessage());
                            ALogger.d("ASRConfigView", StringBuilderCache.release(sb4));
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                fileInputStream.close();
                                throw th;
                            } catch (IOException e4) {
                                CatcherTrace.reportThrowable(e4, "c.b.a.l.ai.im.dev2.asr1", "strec18", "java/io/IOException", ProfileManager.VERSION);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("close file error:");
                                sb5.append(e4.getMessage());
                                ALogger.d("ASRConfigView", StringBuilderCache.release(sb5));
                                throw th;
                            }
                        }
                    }
                    return;
                }
                ToastUtil.centerToast("audio file not found");
            }
        });
        addView(button);
    }

    @Override // X.InterfaceC918960Zud
    public final void LIZ(C918890ZuW c918890ZuW, RecognizeException recognizeException) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recognize failed:");
        sb.append(recognizeException.getMessage());
        ALogger.e("ASRConfigView", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC918960Zud
    public final void LIZIZ(C918890ZuW c918890ZuW, C918700ZuD c918700ZuD) {
        if (Build.VERSION.SDK_INT >= 24) {
            ((HashMap) c918890ZuW.LJ).getOrDefault("file_name", "unknown");
        }
    }
}
