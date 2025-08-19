package X;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;

/* renamed from: X.0INs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C469810INs {
    public final HandlerThread LIZ;
    public final C0IOQ LIZIZ;

    public C469810INs() {
        try {
            if (!PlayerSettingCenter.getEnableCommonThreadReplaceEngineNew()) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("vclould.engine.preload.media");
                this.LIZ = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
            } else {
                this.LIZ = ThreadUtil.getHandlerThread("vclould.engine.preload.media");
            }
            final Looper looper = this.LIZ.getLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0IOQ
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public static void LJI(Message message) {
                    if (message == null) {
                    }
                    try {
                        Object obj = message.obj;
                        if (!(obj instanceof ArrayList)) {
                            TTVideoEngineLog.d("DataLoaderHelper", "[preload] obj should instance of ArrayList");
                            return;
                        }
                        ArrayList arrayList = (ArrayList) obj;
                        if (arrayList == null) {
                            TTVideoEngineLog.d("DataLoaderHelper", "[preload] obj should instance of ArrayList");
                            return;
                        }
                        DataLoaderHelper dataLoaderHelper = (DataLoaderHelper) arrayList.get(0);
                        switch (message.what) {
                            case 111:
                                if (arrayList.size() == 3) {
                                    C20052813Rj c20052813Rj = (C20052813Rj) arrayList.get(1);
                                    String str = (String) arrayList.get(2);
                                    if (dataLoaderHelper != null) {
                                        dataLoaderHelper.LJFF(c20052813Rj, str);
                                        break;
                                    }
                                }
                                break;
                            case 112:
                                if (arrayList.size() == 3) {
                                    String str2 = (String) arrayList.get(1);
                                    String str3 = (String) arrayList.get(2);
                                    if (dataLoaderHelper != null) {
                                        int i = DataLoaderHelper.LJJLIL;
                                        C0IOV.LIZ.LJIIIZ().removeMedia(str2, str3);
                                        break;
                                    }
                                }
                                break;
                            case 113:
                                if (arrayList.size() == 3) {
                                    String str4 = (String) arrayList.get(1);
                                    int iIntValue = ((Integer) arrayList.get(2)).intValue();
                                    if (dataLoaderHelper != null) {
                                        int i2 = DataLoaderHelper.LJJLIL;
                                        C0IOV.LIZ.LJIIIZ().removeAllMedia(str4, iIntValue);
                                        break;
                                    }
                                }
                                break;
                            case 114:
                                if (arrayList.size() == 3) {
                                    String str5 = (String) arrayList.get(1);
                                    int iIntValue2 = ((Integer) arrayList.get(2)).intValue();
                                    if (dataLoaderHelper != null) {
                                        C0IOV.LIZ.LJIIIZ().focusMedia(str5, iIntValue2);
                                        break;
                                    }
                                }
                                break;
                            case 115:
                                if (arrayList.size() == 2) {
                                    C20052813Rj c20052813Rj2 = (C20052813Rj) arrayList.get(1);
                                    if (dataLoaderHelper != null) {
                                        dataLoaderHelper.LJI(c20052813Rj2);
                                        break;
                                    }
                                }
                                break;
                            case 116:
                                if (arrayList.size() == 2) {
                                    String str6 = (String) arrayList.get(1);
                                    if (dataLoaderHelper != null) {
                                        int i3 = DataLoaderHelper.LJJLIL;
                                        C0IOV.LIZ.LJIIIZ().removePriorityTask(str6);
                                        break;
                                    }
                                }
                                break;
                            case 117:
                                if (arrayList.size() == 4) {
                                    String str7 = (String) arrayList.get(1);
                                    int iIntValue3 = ((Integer) arrayList.get(2)).intValue();
                                    int iIntValue4 = ((Integer) arrayList.get(3)).intValue();
                                    if (dataLoaderHelper != null) {
                                        int i4 = DataLoaderHelper.LJJLIL;
                                        C0IOV.LIZ.LJIIIZ().removeMedia(str7, iIntValue3, iIntValue4);
                                        break;
                                    }
                                }
                                break;
                            case 118:
                                if (arrayList.size() == 4) {
                                    String str8 = (String) arrayList.get(1);
                                    int iIntValue5 = ((Integer) arrayList.get(2)).intValue();
                                    int iIntValue6 = ((Integer) arrayList.get(3)).intValue();
                                    if (dataLoaderHelper != null) {
                                        int i5 = DataLoaderHelper.LJJLIL;
                                        C0IOV.LIZ.LJIIIZ().moveMedia(str8, iIntValue5, iIntValue6);
                                        break;
                                    }
                                }
                                break;
                            case 119:
                                if (arrayList.size() == 4) {
                                    C20052813Rj c20052813Rj3 = (C20052813Rj) arrayList.get(1);
                                    String str9 = (String) arrayList.get(2);
                                    int iIntValue7 = ((Integer) arrayList.get(3)).intValue();
                                    if (dataLoaderHelper != null) {
                                        dataLoaderHelper.LJII(c20052813Rj3, str9, iIntValue7);
                                        break;
                                    }
                                }
                                break;
                            case 120:
                                if (arrayList.size() == 3) {
                                    int iIntValue8 = ((Integer) arrayList.get(1)).intValue();
                                    String str10 = (String) arrayList.get(2);
                                    if (dataLoaderHelper != null) {
                                        int i6 = DataLoaderHelper.LJJLIL;
                                        C0IOV.LIZ.LJI(iIntValue8, str10);
                                        break;
                                    }
                                }
                                break;
                            case BuildConfig.VERSION_CODE /* 121 */:
                                if (arrayList.size() == 4) {
                                    int iIntValue9 = ((Integer) arrayList.get(1)).intValue();
                                    String str11 = (String) arrayList.get(2);
                                    C0IOR c0ior = (C0IOR) arrayList.get(3);
                                    if (dataLoaderHelper != null) {
                                        int i7 = DataLoaderHelper.LJJLIL;
                                        String stringValue = C0IOV.LIZ.LJIIIZ().getStringValue(iIntValue9, str11);
                                        if (c0ior != null) {
                                            if (stringValue == null) {
                                                stringValue = "";
                                            }
                                            c0ior.callback(stringValue);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.tt.DataLoaderHelper$PreloadMediaThread$1", "com_ss_ttvideoengine_DataLoaderHelper$PreloadMediaThread$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                        TTVideoEngineLog.d(th);
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "DataLoaderHelper$PreloadMediaThread_<init>_mHandler");
            this.LIZIZ = (C0IOQ) transmitHandler;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.dat60", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
            this.LIZ = null;
            this.LIZIZ = null;
        }
    }

    public final void LIZ(int i, ArrayList arrayList) {
        if (this.LIZIZ != null && this.LIZ != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.obj = arrayList;
            sendMessage(messageObtain);
        }
    }
}
