package Y;

import X.C16EO;
import X.C19516511Hc;
import X.C1H0S;
import X.C2285191EPy;
import X.C2352271Gvm;
import X.C2360271HKs;
import X.C861760XkZ;
import X.InterfaceC2285111EPq;
import X.InterfaceC2348791GqA;
import android.app.Activity;
import android.content.Context;
import android.os.Process;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import androidx.core.view.MotionEventCompat;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.popupNotice.NoticeExtra;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.sysoptimizer.GetHeldByThreadOpt;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.legoImp.task.AnrOptTask;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.TaskModel;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.qrcode.presenter.QRCodeScanPresenterV2;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel;
import com.ss.android.ugc.aweme.topic.search.inflow.SearchTagButtonShowEvent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class AContinuationS695S0100000_51 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            case 12:
                return then$12(this, task);
            case 13:
                return then$13(this, task);
            case 14:
                return then$14(this, task);
            case 15:
                return then$15(this, task);
            case 16:
                return then$16(this, task);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return then$17(this, task);
            case 18:
                return then$18(this, task);
            case 19:
                return then$19(this, task);
            case 20:
                return then$20(this, task);
            case 21:
                return then$21(this, task);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return then$22(this, task);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return then$23(this, task);
            case 24:
                return then$24(this, task);
            default:
                return null;
        }
    }

    public static final Object then$11(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        IScanView iScanView = ((QRCodeScanPresenterV2) aContinuationS695S0100000_51.l0).LIZIZ;
        if (iScanView != null) {
            iScanView.showLoadingDialog();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$21(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        ((C2352271Gvm) aContinuationS695S0100000_51.l0).LIZ();
        return null;
    }

    public static final Object then$22(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        ((C2352271Gvm) aContinuationS695S0100000_51.l0).LIZ();
        return null;
    }

    public static final Object then$23(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        ((C2352271Gvm) aContinuationS695S0100000_51.l0).LIZ();
        return null;
    }

    public static final Object then$24(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        ((C2352271Gvm) aContinuationS695S0100000_51.l0).LIZ();
        return null;
    }

    public AContinuationS695S0100000_51(ContinueCallback continueCallback, int i) {
        this.$t = i;
        switch (i) {
            case 8:
            case 18:
                this.l0 = continueCallback;
                break;
            default:
                this.l0 = continueCallback;
                break;
        }
    }

    public static final Object then$13(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        synchronized (((ScanQRCodeActivityV2) aContinuationS695S0100000_51.l0)) {
            ScanQRCodeActivityV2 scanQRCodeActivityV2 = (ScanQRCodeActivityV2) aContinuationS695S0100000_51.l0;
            IQRCodeScanner iQRCodeScanner = scanQRCodeActivityV2.h;
            if (iQRCodeScanner != null && !scanQRCodeActivityV2.f11937m) {
                iQRCodeScanner.stop();
            }
        }
        return null;
    }

    public static final Object then$17(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        CallInBackgroundCallback callInBackgroundCallback = (CallInBackgroundCallback) aContinuationS695S0100000_51.l0;
        if (callInBackgroundCallback != null) {
            TaskModel taskModel = new TaskModel();
            taskModel.isFaulted = task.isFaulted();
            taskModel.result = task.getResult();
            return callInBackgroundCallback.onResult(taskModel);
        }
        return null;
    }

    public static final Object then$18(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        ContinueCallback continueCallback = (ContinueCallback) aContinuationS695S0100000_51.l0;
        if (continueCallback != null) {
            TaskModel taskModel = new TaskModel();
            taskModel.isFaulted = task.isFaulted();
            taskModel.result = task.getResult();
            return continueCallback.onResult(taskModel);
        }
        return null;
    }

    public static final Object then$19(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        TaskModel taskModel = new TaskModel();
        taskModel.isFaulted = task.isFaulted();
        taskModel.result = task.getResult();
        ((ContinueCallback) aContinuationS695S0100000_51.l0).onResult(taskModel);
        return null;
    }

    public static final Object then$4(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        Downloader.getInstance(((C1H0S) aContinuationS695S0100000_51.l0).c.a).resetSleepDownloadingTaskState();
        AnrOptTask.E = false;
        return null;
    }

    public static final Object then$5(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) throws SecurityException, IllegalArgumentException {
        C1H0S c1h0s = (C1H0S) aContinuationS695S0100000_51.l0;
        AnrOptTask anrOptTask = c1h0s.c;
        Process.setThreadPriority(anrOptTask.e, anrOptTask.d);
        AnrOptTask anrOptTask2 = c1h0s.c;
        anrOptTask2.d = -1;
        anrOptTask2.e = -1;
        return null;
    }

    public static final Object then$6(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        C2360271HKs c2360271HKs = (C2360271HKs) aContinuationS695S0100000_51.l0;
        synchronized (c2360271HKs) {
            IQRCodeScanner iQRCodeScanner = c2360271HKs.e;
            if (iQRCodeScanner != null && !c2360271HKs.d) {
                iQRCodeScanner.stop();
            }
        }
        return null;
    }

    public static final Object then$7(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        CallInBackgroundCallback callInBackgroundCallback = (CallInBackgroundCallback) aContinuationS695S0100000_51.l0;
        if (callInBackgroundCallback != null) {
            TaskModel taskModel = new TaskModel();
            taskModel.isFaulted = task.isFaulted();
            taskModel.result = task.getResult();
            return callInBackgroundCallback.onResult(taskModel);
        }
        return null;
    }

    public static final Object then$8(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        ContinueCallback continueCallback = (ContinueCallback) aContinuationS695S0100000_51.l0;
        if (continueCallback != null) {
            TaskModel taskModel = new TaskModel();
            taskModel.isFaulted = task.isFaulted();
            taskModel.result = task.getResult();
            return continueCallback.onResult(taskModel);
        }
        return null;
    }

    public static final Object then$9(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        TaskModel taskModel = new TaskModel();
        taskModel.isFaulted = task.isFaulted();
        taskModel.result = task.getResult();
        ((ContinueCallback) aContinuationS695S0100000_51.l0).onResult(taskModel);
        return null;
    }

    public AContinuationS695S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$10(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        if (((ContinueCallback) aContinuationS695S0100000_51.l0) != null) {
            TaskModel taskModel = new TaskModel();
            taskModel.isFaulted = task.isFaulted();
            taskModel.result = task.getResult();
            return ((ContinueCallback) aContinuationS695S0100000_51.l0).onResult(taskModel);
        }
        return null;
    }

    public static final Object then$14(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        Context context = ((ScanSurfaceView) aContinuationS695S0100000_51.l0).getContext();
        Unit unit = null;
        if (context != null) {
            ScanSurfaceView scanSurfaceView = (ScanSurfaceView) aContinuationS695S0100000_51.l0;
            synchronized (context) {
                IQRCodeScanner iQRCodeScanner = scanSurfaceView.b;
                if ((!scanSurfaceView.getMIsSurfaceCreated()) && iQRCodeScanner != null) {
                    iQRCodeScanner.stop();
                    unit = Unit.INSTANCE;
                }
            }
        }
        return unit;
    }

    public static final Object then$20(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        if (((ContinueCallback) aContinuationS695S0100000_51.l0) != null) {
            TaskModel taskModel = new TaskModel();
            taskModel.isFaulted = task.isFaulted();
            taskModel.result = task.getResult();
            return ((ContinueCallback) aContinuationS695S0100000_51.l0).onResult(taskModel);
        }
        return null;
    }

    public static final Object then$3(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        if (!((DanmuEmojiEditDialog) aContinuationS695S0100000_51.l0).needShowLoading) {
            DanmuEmojiUtil.LJIIL("needShowLoading = false, not showLoadingToast");
        } else {
            DanmuEmojiUtil.LJIIL("showLoadingToast");
            ((DanmuEmojiEditDialog) aContinuationS695S0100000_51.l0).showLoadingToast(CommonExtKt.LJIIJJI(R.string.__res_0x7f113e41));
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        if (task.isFaulted()) {
            if (task.getError() instanceof ApiServerException) {
                InterfaceC2348791GqA interfaceC2348791GqA = (InterfaceC2348791GqA) aContinuationS695S0100000_51.l0;
                Exception error = task.getError();
                Intrinsics.checkNotNull(error, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                String prompt = ((ApiServerException) error).getPrompt();
                Intrinsics.checkNotNullExpressionValue(prompt, "getPrompt(...)");
                interfaceC2348791GqA.onError(prompt);
            } else {
                InterfaceC2348791GqA interfaceC2348791GqA2 = (InterfaceC2348791GqA) aContinuationS695S0100000_51.l0;
                String message = task.getError().getMessage();
                if (message == null) {
                    message = "";
                }
                interfaceC2348791GqA2.onError(message);
            }
        } else if (task.isCompleted()) {
            ((InterfaceC2348791GqA) aContinuationS695S0100000_51.l0).onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        if (task.isFaulted()) {
            if (task.getError() instanceof ApiServerException) {
                InterfaceC2348791GqA interfaceC2348791GqA = (InterfaceC2348791GqA) aContinuationS695S0100000_51.l0;
                Exception error = task.getError();
                Intrinsics.checkNotNull(error, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                String prompt = ((ApiServerException) error).getPrompt();
                Intrinsics.checkNotNullExpressionValue(prompt, "getPrompt(...)");
                interfaceC2348791GqA.onError(prompt);
            } else {
                InterfaceC2348791GqA interfaceC2348791GqA2 = (InterfaceC2348791GqA) aContinuationS695S0100000_51.l0;
                String message = task.getError().getMessage();
                if (message == null) {
                    message = "";
                }
                interfaceC2348791GqA2.onError(message);
            }
        } else if (task.isCompleted()) {
            ((InterfaceC2348791GqA) aContinuationS695S0100000_51.l0).onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$12(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        ScanQRCodeActivityV2 scanQRCodeActivityV2 = (ScanQRCodeActivityV2) aContinuationS695S0100000_51.l0;
        ScanQRCodeActivityV2 scanQRCodeActivityV22 = (ScanQRCodeActivityV2) aContinuationS695S0100000_51.l0;
        final ScanQRCodeActivityV2 scanQRCodeActivityV23 = (ScanQRCodeActivityV2) aContinuationS695S0100000_51.l0;
        scanQRCodeActivityV2.z = new GestureDetector(scanQRCodeActivityV22, new GestureDetector.SimpleOnGestureListener() { // from class: X.1HKX
            public long a;

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                if (scanQRCodeActivityV23.h == null) {
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.a < 500) {
                    return false;
                }
                this.a = jCurrentTimeMillis;
                if (scanQRCodeActivityV23.C <= 1.0f) {
                    while (true) {
                        ScanQRCodeActivityV2 scanQRCodeActivityV24 = scanQRCodeActivityV23;
                        float f = scanQRCodeActivityV24.C;
                        if (f >= 3.0f) {
                            break;
                        }
                        float f2 = f + 0.03f;
                        scanQRCodeActivityV24.C = f2;
                        scanQRCodeActivityV24.h.zoomByRatio(f2);
                    }
                } else {
                    while (true) {
                        ScanQRCodeActivityV2 scanQRCodeActivityV25 = scanQRCodeActivityV23;
                        float f3 = scanQRCodeActivityV25.C;
                        if (f3 <= 1.0f) {
                            break;
                        }
                        float f4 = f3 - 0.03f;
                        scanQRCodeActivityV25.C = f4;
                        scanQRCodeActivityV25.h.zoomByRatio(f4);
                    }
                }
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (motionEvent != null && motionEvent2 != null) {
                    motionEvent.getX();
                    motionEvent2.getX();
                    motionEvent.getY();
                    motionEvent2.getY();
                    scanQRCodeActivityV23.getClass();
                }
                return true;
            }
        });
        ScanQRCodeActivityV2 scanQRCodeActivityV24 = (ScanQRCodeActivityV2) aContinuationS695S0100000_51.l0;
        final ScanQRCodeActivityV2 scanQRCodeActivityV25 = (ScanQRCodeActivityV2) aContinuationS695S0100000_51.l0;
        scanQRCodeActivityV24.A = new ScaleGestureDetector(scanQRCodeActivityV25, new ScaleGestureDetector.OnScaleGestureListener() { // from class: X.1HKZ
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onScale(android.view.ScaleGestureDetector r6) {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2 r0 = r1
                    com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner r0 = r0.h
                    if (r0 == 0) goto L2b
                    if (r6 == 0) goto L2b
                    float r0 = r6.getScaleFactor()
                    r4 = 1065353216(0x3f800000, float:1.0)
                    int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                    r3 = 1028443341(0x3d4ccccd, float:0.05)
                    if (r0 < 0) goto L2d
                    com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2 r2 = r1
                    float r1 = r2.C
                    r0 = 1077936128(0x40400000, float:3.0)
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    if (r0 > 0) goto L2d
                    float r1 = r1 + r3
                    r2.C = r1
                L22:
                    com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2 r0 = r1
                    com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner r1 = r0.h
                    float r0 = r0.C
                    r1.zoomByRatio(r0)
                L2b:
                    r0 = 0
                    return r0
                L2d:
                    com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2 r2 = r1
                    float r1 = r2.C
                    int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                    if (r0 < 0) goto L22
                    float r1 = r1 - r3
                    r2.C = r1
                    goto L22
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1HKZ.onScale(android.view.ScaleGestureDetector):boolean");
            }
        });
        ScanQRCodeActivityV2 scanQRCodeActivityV26 = (ScanQRCodeActivityV2) aContinuationS695S0100000_51.l0;
        final ScanQRCodeActivityV2 scanQRCodeActivityV27 = (ScanQRCodeActivityV2) aContinuationS695S0100000_51.l0;
        scanQRCodeActivityV26.B = new GestureDetector(scanQRCodeActivityV27, new GestureDetector.OnGestureListener() { // from class: X.1HKY
            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                ScanQRCodeActivityV2 scanQRCodeActivityV28 = scanQRCodeActivityV27;
                if (scanQRCodeActivityV28.h != null) {
                    scanQRCodeActivityV27.h.processTouchEvent(motionEvent.getX() / ScreenUtils.getScreenWidth(scanQRCodeActivityV28), motionEvent.getY() / ScreenUtils.getScreenHeight(scanQRCodeActivityV27));
                    return true;
                }
                return true;
            }
        });
        return null;
    }

    public static final Object then$2(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task) {
        if (task.isFaulted()) {
            if (task.getError() instanceof ApiServerException) {
                InterfaceC2348791GqA interfaceC2348791GqA = (InterfaceC2348791GqA) aContinuationS695S0100000_51.l0;
                Exception error = task.getError();
                Intrinsics.checkNotNull(error, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                String prompt = ((ApiServerException) error).getPrompt();
                Intrinsics.checkNotNullExpressionValue(prompt, "getPrompt(...)");
                interfaceC2348791GqA.onError(prompt);
            } else {
                InterfaceC2348791GqA interfaceC2348791GqA2 = (InterfaceC2348791GqA) aContinuationS695S0100000_51.l0;
                String message = task.getError().getMessage();
                if (message == null) {
                    message = "";
                }
                interfaceC2348791GqA2.onError(message);
            }
        } else if (task.isCompleted()) {
            ((InterfaceC2348791GqA) aContinuationS695S0100000_51.l0).onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$16(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task1) throws JSONException {
        String challengeId;
        final C19516511Hc c19516511Hc;
        int iIntValue;
        Intrinsics.checkNotNullParameter(task1, "task1");
        if (!task1.isFaulted() && !task1.isCancelled()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("new_state", 0);
            BottomBarConfig bottomBarConfig = ((GeneralSearchTopicFragmentPanel) aContinuationS695S0100000_51.l0).V2;
            if (bottomBarConfig == null || (challengeId = bottomBarConfig.getChallengeId()) == null) {
                challengeId = "";
            }
            jSONObject.put("challenge_id", challengeId);
            EventCenter.enqueueEvent(new Event("search_on_topic_favorite_change", System.currentTimeMillis(), new ReadableMapImpl(jSONObject)));
            GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = (GeneralSearchTopicFragmentPanel) aContinuationS695S0100000_51.l0;
            final Activity activity = generalSearchTopicFragmentPanel.getActivity();
            if (generalSearchTopicFragmentPanel.s4 == null) {
                generalSearchTopicFragmentPanel.s4 = new C19516511Hc(AFLambdaS397S0000000_39.get$arr$(242), AFLambdaS397S0000000_39.get$arr$(244));
            }
            if (activity != null && (c19516511Hc = generalSearchTopicFragmentPanel.s4) != null) {
                NoticeExtra extra = NoticeBizProxy.INSTANCE.LJFF();
                Intrinsics.checkNotNullParameter(extra, "extra");
                DuxPopupNotice duxPopupNoticeBuild = c19516511Hc.LIZIZ;
                if (duxPopupNoticeBuild == null) {
                    DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                    DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, extra);
                    Integer num = c19516511Hc.LIZ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = R.string.__res_0x7f11244a;
                    }
                    builder.setLeftTitle(activity.getString(iIntValue));
                    builder.setRightTitle("");
                    builder.setLeftIconAttrs(new ALambdaS885S0100000_1(activity, 290));
                    builder.setCallback(new InterfaceC2285111EPq() { // from class: X.11Hb
                        @Override // X.InterfaceC2285111EPq
                        public final void LIZ(DuxPopupNotice obj) {
                            Intrinsics.checkNotNullParameter(obj, "obj");
                        }

                        @Override // X.InterfaceC2285111EPq
                        public final void LIZIZ(DuxPopupNotice obj) {
                            Intrinsics.checkNotNullParameter(obj, "obj");
                        }

                        @Override // X.InterfaceC2285111EPq
                        public final void LIZJ(DuxPopupNotice obj) {
                            Intrinsics.checkNotNullParameter(obj, "obj");
                            c19516511Hc.LIZJ.getClass();
                        }

                        @Override // X.InterfaceC2285111EPq
                        public final void LIZLLL(DuxPopupNotice obj) {
                            Intrinsics.checkNotNullParameter(obj, "obj");
                            Function1<? super Context, Unit> function1 = c19516511Hc.LIZJ.LIZ;
                            if (function1 != null) {
                                function1.invoke(activity);
                            }
                        }
                    });
                    Function1<? super Activity, Integer> function1 = c19516511Hc.LIZLLL.LIZ;
                    if (function1 != null) {
                        builder.setYOffset(function1.invoke(activity).intValue());
                    }
                    builder.setOutsideTouchable(true);
                    duxPopupNoticeBuild = builder.build();
                    c19516511Hc.LIZIZ = duxPopupNoticeBuild;
                }
                duxPopupNoticeBuild.show();
                return null;
            }
            return null;
        }
        GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel2 = (GeneralSearchTopicFragmentPanel) aContinuationS695S0100000_51.l0;
        generalSearchTopicFragmentPanel2.q4 = 1;
        generalSearchTopicFragmentPanel2.x();
        return null;
    }

    public static final Object then$15(AContinuationS695S0100000_51 aContinuationS695S0100000_51, Task task1) throws JSONException {
        String challengeId;
        String strLIZJ;
        String strLIZIZ;
        final C2285191EPy c2285191EPy;
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(task1, "task1");
        if (!task1.isFaulted() && !task1.isCancelled()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("new_state", 1);
            BottomBarConfig bottomBarConfig = ((GeneralSearchTopicFragmentPanel) aContinuationS695S0100000_51.l0).V2;
            if (bottomBarConfig == null || (challengeId = bottomBarConfig.getChallengeId()) == null) {
                challengeId = "";
            }
            jSONObject.put("challenge_id", challengeId);
            EventCenter.enqueueEvent(new Event("search_on_topic_favorite_change", System.currentTimeMillis(), new ReadableMapImpl(jSONObject)));
            GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = (GeneralSearchTopicFragmentPanel) aContinuationS695S0100000_51.l0;
            final Activity activity = generalSearchTopicFragmentPanel.getActivity();
            if (generalSearchTopicFragmentPanel.r4 == null) {
                generalSearchTopicFragmentPanel.r4 = new C2285191EPy(AFLambdaS408S0000000_49.get$arr$(53), new ALambdaS521S0200000_49(activity, generalSearchTopicFragmentPanel, 49));
            }
            if (activity != null && (c2285191EPy = generalSearchTopicFragmentPanel.r4) != null) {
                NoticeExtra extra = NoticeBizProxy.INSTANCE.LJFF();
                Intrinsics.checkNotNullParameter(extra, "extra");
                DuxPopupNotice duxPopupNoticeBuild = c2285191EPy.LIZJ;
                if (duxPopupNoticeBuild == null) {
                    DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                    DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, extra);
                    Integer num = c2285191EPy.LIZ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = R.string.__res_0x7f1123d2;
                    }
                    builder.setLeftTitle(activity.getString(iIntValue));
                    Integer num2 = c2285191EPy.LIZIZ;
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    } else {
                        iIntValue2 = R.string.__res_0x7f1123d3;
                    }
                    builder.setRightTitle(activity.getString(iIntValue2));
                    builder.setLeftIconAttrs(new ALambdaS885S0100000_1(activity, 288));
                    builder.setRightIconAttrs(new ALambdaS885S0100000_1(activity, 289));
                    builder.setPopViewClickAction(new ALambdaS521S0200000_49(c2285191EPy, activity, 48));
                    builder.setCallback(new InterfaceC2285111EPq() { // from class: X.1EPx
                        @Override // X.InterfaceC2285111EPq
                        public final void LIZ(DuxPopupNotice obj) {
                            Intrinsics.checkNotNullParameter(obj, "obj");
                        }

                        @Override // X.InterfaceC2285111EPq
                        public final void LIZIZ(DuxPopupNotice obj) {
                            Intrinsics.checkNotNullParameter(obj, "obj");
                        }

                        @Override // X.InterfaceC2285111EPq
                        public final void LIZJ(DuxPopupNotice obj) {
                            Intrinsics.checkNotNullParameter(obj, "obj");
                            c2285191EPy.LIZLLL.getClass();
                        }

                        @Override // X.InterfaceC2285111EPq
                        public final void LIZLLL(DuxPopupNotice obj) {
                            Intrinsics.checkNotNullParameter(obj, "obj");
                            Function1<? super Context, Unit> function1 = c2285191EPy.LIZLLL.LIZ;
                            if (function1 != null) {
                                function1.invoke(activity);
                            }
                        }
                    });
                    Function1<? super Activity, Integer> function1 = c2285191EPy.LJ.LIZ;
                    if (function1 != null) {
                        builder.setYOffset(function1.invoke(activity).intValue());
                    }
                    builder.setOutsideTouchable(true);
                    duxPopupNoticeBuild = builder.build();
                    c2285191EPy.LIZJ = duxPopupNoticeBuild;
                }
                duxPopupNoticeBuild.show();
            }
            SearchTagButtonShowEvent searchTagButtonShowEvent = new SearchTagButtonShowEvent();
            searchTagButtonShowEvent.enterFrom(generalSearchTopicFragmentPanel.getEventType());
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(generalSearchTopicFragmentPanel.getCurrentAweme()))) {
                strLIZJ = C16EO.LIZJ(generalSearchTopicFragmentPanel.getCurrentAweme());
            } else {
                strLIZJ = generalSearchTopicFragmentPanel.V3;
            }
            searchTagButtonShowEvent.appendCustomParams("author_id", strLIZJ);
            searchTagButtonShowEvent.appendCustomParams("btm", "a1128.b7947.c80536");
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(generalSearchTopicFragmentPanel.getCurrentAweme()))) {
                strLIZIZ = C16EO.LIZIZ(generalSearchTopicFragmentPanel.getCurrentAweme());
            } else {
                strLIZIZ = generalSearchTopicFragmentPanel.b4;
            }
            searchTagButtonShowEvent.groupId(strLIZIZ);
            searchTagButtonShowEvent.appendCustomParams("search_keyword", generalSearchTopicFragmentPanel.C3);
            SearchTagButtonShowEvent searchTagButtonShowEvent2 = searchTagButtonShowEvent;
            searchTagButtonShowEvent2.LJIL(generalSearchTopicFragmentPanel.H3);
            searchTagButtonShowEvent2.LJJ(generalSearchTopicFragmentPanel.o3);
            String strLIZ = C861760XkZ.LIZ(generalSearchTopicFragmentPanel.getCurrentAweme());
            if (strLIZ == null) {
                strLIZ = generalSearchTopicFragmentPanel.G3;
            }
            searchTagButtonShowEvent2.appendCustomParams("token_type", strLIZ);
            searchTagButtonShowEvent2.rank(generalSearchTopicFragmentPanel.P3);
            searchTagButtonShowEvent2.LJIJJLI(true);
            searchTagButtonShowEvent2.appendCustomParams("button_type", "look");
            searchTagButtonShowEvent2.post();
            return null;
        }
        GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel2 = (GeneralSearchTopicFragmentPanel) aContinuationS695S0100000_51.l0;
        generalSearchTopicFragmentPanel2.q4 = 0;
        generalSearchTopicFragmentPanel2.x();
        return null;
    }

    public AContinuationS695S0100000_51(C1H0S c1h0s, GetHeldByThreadOpt.ThreadData threadData, int i) {
        this.$t = i;
        this.l0 = c1h0s;
    }
}
