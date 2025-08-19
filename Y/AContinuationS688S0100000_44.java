package Y;

import X.C18GT;
import X.C1972707hK;
import X.C19A0;
import X.C19WC;
import X.C21446018pb;
import X.C215361199w;
import X.C215364199z;
import X.C21607219aV;
import X.C21626019dX;
import X.C21626319da;
import X.InterfaceC21569119Mo;
import X.RunnableC21445918pa;
import X.RunnableC21446218pd;
import X.RunnableC21625819dV;
import android.view.View;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.calendar.model.CalendarErrorCode;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.depend.AdSimilarTypeDependImpl;
import com.ss.android.ugc.aweme.commercialize.depend.IAdSimilarTypeDepend;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.sandbox.net.BindAwemeUserResponse;
import com.ss.android.ugc.aweme.scan.CommercializeScanPresenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.EventBus;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class AContinuationS688S0100000_44 implements Continuation {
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
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS688S0100000_44(Object obj, CompletionBlock<C18GT> completionBlock) {
        this.$t = completionBlock;
        this.l0 = obj;
    }

    public static final Object then$2(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        ((C21607219aV) aContinuationS688S0100000_44.l0).LJJJJLL();
        return null;
    }

    public static final Object then$5(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        FeedImShareGuidePresenter feedImShareGuidePresenter = (FeedImShareGuidePresenter) aContinuationS688S0100000_44.l0;
        if (feedImShareGuidePresenter.mIsSelected) {
            feedImShareGuidePresenter.doShowModule();
            return null;
        }
        return null;
    }

    public static final Object then$6(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        IScanView iScanView = ((CommercializeScanPresenter) aContinuationS688S0100000_44.l0).LIZIZ;
        if (iScanView != null) {
            iScanView.LLLJL();
            return null;
        }
        return null;
    }

    public static final Object then$8(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        ((C19WC) aContinuationS688S0100000_44.l0).getClass();
        C19WC.LIZIZ();
        return null;
    }

    public static final Object then$0(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        Keva.getRepo("AWESOME_SPLASH").storeStringArray("STOP_UDP_ADDRESS", (String[]) ((List) aContinuationS688S0100000_44.l0).toArray(new String[0]));
        return null;
    }

    public static final Object then$3(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        C21446018pb c21446018pb = C21446018pb.LIZ;
        String originVideoPath = ((RunnableC21446218pd) aContinuationS688S0100000_44.l0).a;
        synchronized (c21446018pb) {
            Intrinsics.checkNotNullParameter(originVideoPath, "originVideoPath");
            String strLIZIZ = C21446018pb.LIZIZ(originVideoPath);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearCompileUploadCache:");
            sb.append(strLIZIZ);
            IMLog.LIZIZ("VideoCompileUploadHelper", StringBuilderCache.release(sb));
            C21446018pb.LIZJ.remove(strLIZIZ);
        }
        return null;
    }

    public static final Object then$4(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        C21446018pb c21446018pb = C21446018pb.LIZ;
        RunnableC21445918pa runnableC21445918pa = (RunnableC21445918pa) aContinuationS688S0100000_44.l0;
        String originVideoLocalPath = runnableC21445918pa.b;
        String videoLocalPath = runnableC21445918pa.c;
        synchronized (c21446018pb) {
            Intrinsics.checkNotNullParameter(originVideoLocalPath, "originVideoLocalPath");
            Intrinsics.checkNotNullParameter(videoLocalPath, "videoLocalPath");
            String strLIZIZ = C21446018pb.LIZIZ(videoLocalPath);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearCache ");
            sb.append(strLIZIZ);
            IMLog.LIZIZ("VideoCompileUploadHelper", StringBuilderCache.release(sb));
            C21446018pb.LIZIZ.remove(strLIZIZ);
        }
        return null;
    }

    public static final Object then$7(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        CrashlyticsWrapper.log(4, "KeyboardControllerGuide", "guide show timeout, dismiss");
        EventBus.getDefault().post(new C21626019dX());
        View view = ((C21626319da) aContinuationS688S0100000_44.l0).f;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new RunnableC21625819dV(view), 100L);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$10(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        if (task.isFaulted()) {
            Exception error = task.getError();
            CompletionBlock completionBlock = (CompletionBlock) aContinuationS688S0100000_44.l0;
            int value = CalendarErrorCode.NotFound.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("read calendar with a failure operation. error msg = ");
            sb.append(error.getMessage());
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, value, StringBuilderCache.release(sb), null, 4, null);
        } else {
            XBaseResultModel xBaseResultModel = (XBaseResultModel) task.getResult();
            if (xBaseResultModel == null) {
                CompletionBlock.DefaultImpls.onFailure$default((CompletionBlock) aContinuationS688S0100000_44.l0, CalendarErrorCode.NotFound.getValue(), "read calendar but got a null.", null, 4, null);
            } else {
                ((CompletionBlock) aContinuationS688S0100000_44.l0).onSuccess(xBaseResultModel, "read success");
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$11(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        if (task != null && task.getResult() != null) {
            int code = ((BindAwemeUserResponse) task.getResult()).getCode();
            if (code != 0 && code != 10006) {
                InterfaceC21569119Mo interfaceC21569119Mo = (InterfaceC21569119Mo) aContinuationS688S0100000_44.l0;
                if (interfaceC21569119Mo != null) {
                    interfaceC21569119Mo.onFail(code, ((BindAwemeUserResponse) task.getResult()).getMsg());
                    return null;
                }
                return null;
            }
            InterfaceC21569119Mo interfaceC21569119Mo2 = (InterfaceC21569119Mo) aContinuationS688S0100000_44.l0;
            if (interfaceC21569119Mo2 == null) {
                return null;
            }
            interfaceC21569119Mo2.onSuccess();
            return null;
        }
        InterfaceC21569119Mo interfaceC21569119Mo3 = (InterfaceC21569119Mo) aContinuationS688S0100000_44.l0;
        if (interfaceC21569119Mo3 == null) {
            return null;
        }
        interfaceC21569119Mo3.onFail(-1, "unbind aweme user fail");
        return null;
    }

    public static final Object then$9(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        if (task.isFaulted()) {
            Exception error = task.getError();
            CompletionBlock completionBlock = (CompletionBlock) aContinuationS688S0100000_44.l0;
            int value = CalendarErrorCode.Unknown.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create calendar failed with unknown error, error msg = ");
            sb.append(error.getMessage());
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, value, StringBuilderCache.release(sb), null, 4, null);
        } else {
            CalendarErrorCode calendarErrorCode = (CalendarErrorCode) task.getResult();
            if (calendarErrorCode == CalendarErrorCode.Success) {
                ((CompletionBlock) aContinuationS688S0100000_44.l0).onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18GT.class)), "create calendar success!");
            } else {
                XBridge.LIZ("create calendar failed!");
                CompletionBlock.DefaultImpls.onFailure$default((CompletionBlock) aContinuationS688S0100000_44.l0, calendarErrorCode.getValue(), "create calendar failed!", null, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS688S0100000_44 aContinuationS688S0100000_44, Task task) {
        List<Aweme> listLIZ;
        String strRelease;
        if (task.isCancelled()) {
            C19A0 c19a0 = (C19A0) aContinuationS688S0100000_44.l0;
            if (c19a0 != null) {
                String message = task.getError().getMessage();
                if (message == null) {
                    message = "cancel";
                }
                c19a0.onCancel(message);
            }
        } else if (task.isFaulted()) {
            IAdSimilarTypeDepend iAdSimilarTypeDependLIZ = AdSimilarTypeDependImpl.LIZ();
            Exception error = task.getError();
            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
            Object objLIZIZ = iAdSimilarTypeDependLIZ.LIZIZ(error);
            String message2 = task.getError().getMessage();
            if (message2 != null && message2.length() != 0) {
                strRelease = task.getError().getMessage();
                if (strRelease == null) {
                    strRelease = "请求失败";
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请求失败：");
                if (objLIZIZ == null) {
                    objLIZIZ = "";
                }
                sb.append(objLIZIZ);
                strRelease = StringBuilderCache.release(sb);
            }
            C19A0 c19a02 = (C19A0) aContinuationS688S0100000_44.l0;
            if (c19a02 != null) {
                task.getError();
                c19a02.onFail(strRelease);
            }
        } else {
            C215364199z c215364199z = (C215364199z) task.getResult();
            C215361199w c215361199wLIZ = c215364199z.LIZ();
            if (c215361199wLIZ != null && (listLIZ = c215361199wLIZ.LIZ()) != null) {
                if (listLIZ.size() <= 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("count_");
                    sb2.append(listLIZ.size());
                    String strRelease2 = StringBuilderCache.release(sb2);
                    C19A0 c19a03 = (C19A0) aContinuationS688S0100000_44.l0;
                    if (c19a03 != null) {
                        new IllegalArgumentException(strRelease2);
                        c19a03.onFail(strRelease2);
                    }
                }
                for (Aweme aweme : listLIZ) {
                    if (aweme != null) {
                        aweme.setRequestId(c215364199z.getRequestId());
                    }
                    AwemeService.LJIJI().LLIIIZ(aweme);
                }
                C1972707hK.LIZ.LJII(c215364199z.LIZIZ(), c215364199z.getRequestId());
                C19A0 c19a04 = (C19A0) aContinuationS688S0100000_44.l0;
                if (c19a04 != null) {
                    c19a04.LIZ(c215361199wLIZ);
                }
            } else {
                C19A0 c19a05 = (C19A0) aContinuationS688S0100000_44.l0;
                if (c19a05 != null) {
                    new IllegalArgumentException("response data is null");
                    c19a05.onFail("response data is null");
                }
            }
        }
        return Unit.INSTANCE;
    }
}
