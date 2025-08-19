package Y;

import X.C2216791Bik;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.broadcast.LiveCameraResManager;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.AbsBookProviderProxy;
import com.dragon.reader.lib.drawlevel.view.AbsReaderLayout;
import com.dragon.reader.lib.model.ReaderInitArgs;
import com.dragon.reader.lib.support.DefaultFrameController;
import com.dragon.reader.lib.support.OperationCanceledException;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.log.LogHelper;
import io.reactivex.SingleEmitter;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class AConsumerS134S0100000_47 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$0(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$1(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$10(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$11(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$22(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$23(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$24(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$3(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final void accept$4(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        LiveCameraResManager.LIZLLL((LiveCameraResManager) aConsumerS134S0100000_47.l0, (Boolean) obj);
    }

    public static final void accept$5(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        LiveCameraResManager.LJ((LiveCameraResManager) aConsumerS134S0100000_47.l0, (Throwable) obj);
    }

    public static final /* synthetic */ void accept$6(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$7(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$8(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$9(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((Function1) aConsumerS134S0100000_47.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
            case 20:
                accept$20(this, obj);
                break;
            case 21:
                accept$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                accept$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                accept$23(this, obj);
                break;
            case 24:
                accept$24(this, obj);
                break;
        }
    }

    public AConsumerS134S0100000_47(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void accept$21(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((IpcBaseCallback) aConsumerS134S0100000_47.l0).onResponse(103, null, null);
    }

    public AConsumerS134S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$12(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((AbsBookProviderProxy) aConsumerS134S0100000_47.l0).getReaderClient().getRawDataObservable().dispatch(new ReaderInitArgs(true, null, false));
    }

    public static final void accept$15(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((AbsBookProviderProxy) aConsumerS134S0100000_47.l0).getReaderClient().getRawDataObservable().dispatch(new ReaderInitArgs(true, null, false));
    }

    public static final void accept$20(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object it) {
        SingleEmitter singleEmitter = (SingleEmitter) aConsumerS134S0100000_47.l0;
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        if (singleEmitter != null && !singleEmitter.isDisposed()) {
            singleEmitter.onSuccess(it);
        }
    }

    public static final void accept$13(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        ((AbsBookProviderProxy) aConsumerS134S0100000_47.l0).getReaderClient().getRawDataObservable().dispatch(new ReaderInitArgs(false, null, true));
        ((AbsBookProviderProxy) aConsumerS134S0100000_47.l0).getReaderClient().getFrameController().startLoadData();
    }

    public static final void accept$14(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        ((AbsBookProviderProxy) aConsumerS134S0100000_47.l0).getReaderClient().getRawDataObservable().dispatch(new ReaderInitArgs(false, th, false));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parse book async error = ");
        sb.append(Log.getStackTraceString(th));
        ReaderLog.error("AbsBookProvider", StringBuilderCache.release(sb), new Object[0]);
    }

    public static final void accept$16(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        ((AbsBookProviderProxy) aConsumerS134S0100000_47.l0).getReaderClient().getRawDataObservable().dispatch(new ReaderInitArgs(false, th, false));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parse book sync error = ");
        sb.append(Log.getStackTraceString(th));
        ReaderLog.error("AbsBookProvider", StringBuilderCache.release(sb), new Object[0]);
    }

    public static final void accept$17(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        Integer num = (Integer) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchApplyWindowInsets concaveHeight = ");
        sb.append(num);
        ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
        if (num.intValue() > 0 || ((C2216791Bik) aConsumerS134S0100000_47.l0).a.readerClient.getReaderConfig().getConcaveHeight() > 0) {
            AbsReaderLayout absReaderLayout = ((C2216791Bik) aConsumerS134S0100000_47.l0).a;
            num.intValue();
            absReaderLayout.getClass();
            ((C2216791Bik) aConsumerS134S0100000_47.l0).a.onFixConcave(num.intValue());
            ReaderClient readerClient = ((C2216791Bik) aConsumerS134S0100000_47.l0).a.readerClient;
            if (readerClient != null) {
                readerClient.getReaderConfig().setConcaveHeight(num.intValue());
            }
        }
    }

    public static final void accept$18(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof OperationCanceledException) {
            LogHelper logHelper = ((DefaultFrameController) aConsumerS134S0100000_47.l0).getLogHelper();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("【重载】章节取消, ");
            sb.append(th.getMessage());
            logHelper.info(StringBuilderCache.release(sb));
            return;
        }
        LogHelper logHelper2 = ((DefaultFrameController) aConsumerS134S0100000_47.l0).getLogHelper();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("【重载】章节失败, ");
        sb2.append(Log.getStackTraceString(th));
        logHelper2.error(StringBuilderCache.release(sb2));
    }

    public static final void accept$19(AConsumerS134S0100000_47 aConsumerS134S0100000_47, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof OperationCanceledException) {
            LogHelper logHelper = ((DefaultFrameController) aConsumerS134S0100000_47.l0).getLogHelper();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("【加载】章节取消, ");
            sb.append(th.getMessage());
            logHelper.info(StringBuilderCache.release(sb));
            return;
        }
        LogHelper logHelper2 = ((DefaultFrameController) aConsumerS134S0100000_47.l0).getLogHelper();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("【加载】章节失败, ");
        sb2.append(Log.getStackTraceString(th));
        logHelper2.error(StringBuilderCache.release(sb2));
    }
}
