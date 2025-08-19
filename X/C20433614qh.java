package X;

import Y.ACallableS428S0100000_41;
import android.content.Context;
import android.os.Looper;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.im.core.utils.ThreadUtils;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.dependency.IIMSdkDBHelper;
import com.bytedance.im.core.internal.link.handler.IIMHandlerCenter;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.IMessageUtils;
import com.bytedance.im.core.internal.utils.IObserverUtils;
import com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.IConversationModelMultiInstanceExt;
import com.bytedance.im.core.model.ILeakMsgRepairManager;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20433614qh {
    public static final Context LIZJ() {
        C20437814rN.LJI();
        return C1740710vI2.LIZJ();
    }

    public static final InterfaceC20452414tj LJII() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMUtilService().getExecutorFactory();
    }

    public static final InterfaceC1861510yQs LJIIIZ() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMManagerService().getFoldGroupBoxManager();
    }

    public static final IClientBridge LJIIJ() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMSdkEnvService().getBridge();
    }

    public static final IIMSdkDBHelper LJIIJJI() {
        SDKManager sDKManager = SDKManager.a;
        IIMSdkDBHelper iMDBHelper = SDKManager.o.getIMDBHelper();
        Intrinsics.checkNotNullExpressionValue(iMDBHelper, "getIMDBHelper(...)");
        return iMDBHelper;
    }

    public static final IIMHandlerCenter LJIIL() {
        SDKManager sDKManager = SDKManager.a;
        IIMHandlerCenter iMHandlerCenter = SDKManager.o.getIMHandlerCenter();
        Intrinsics.checkNotNullExpressionValue(iMHandlerCenter, "getIMHandlerCenter(...)");
        return iMHandlerCenter;
    }

    public static final InterfaceC1861690yRA LJIILIIL() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMManagerService().getLabelManager();
    }

    public static final ILeakMsgRepairManager LJIILJJIL() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMManagerService().getLeakMsgRepairManager();
    }

    public static final InterfaceC1858440yLv LJIILL() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMManagerService().getLiveConsultBoxManager();
    }

    public static final InterfaceC1858240yLb LJIILLIIL() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMManagerService().getLiveUserBoxManager();
    }

    public static final IMessageUtils LJIIZILJ() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMUtilService().getMessageUtils();
    }

    public static final IObserverUtils LJIJ() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMUtilService().getObserverUtils();
    }

    public static final InterfaceC1865540yXN LJIJJ() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMManagerService().getStrangerManager();
    }

    public static final InterfaceC375220Egf LJIJJLI() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMUtilService().getTestUtils();
    }

    public static final InterfaceC20405414m9 LJIL() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMManagerService().getThreadConversationManager();
    }

    public static final boolean LJJ() {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMSdkEnvService().isLogin();
    }

    public static final InterfaceC561960LuB LIZLLL() {
        SDKManager sDKManager = SDKManager.a;
        InterfaceC561960LuB conversationAuditModel = SDKManager.o.getIIMSdkModelService().getConversationAuditModel();
        Intrinsics.checkNotNullExpressionValue(conversationAuditModel, "getConversationAuditModel(...)");
        return conversationAuditModel;
    }

    public static final IConversationListModel LJ() {
        SDKManager sDKManager = SDKManager.a;
        IConversationListModel conversationListModel = SDKManager.o.getIIMSdkModelService().getConversationListModel();
        Intrinsics.checkNotNullExpressionValue(conversationListModel, "getConversationListModel(...)");
        return conversationListModel;
    }

    public static final IConversationModelMultiInstanceExt LJFF() {
        SDKManager sDKManager = SDKManager.a;
        IConversationModelMultiInstanceExt conversationModelMultiInstanceExt = SDKManager.o.getIIMSdkModelService().getConversationModelMultiInstanceExt();
        Intrinsics.checkNotNullExpressionValue(conversationModelMultiInstanceExt, "getConversationModelMultiInstanceExt(...)");
        return conversationModelMultiInstanceExt;
    }

    public static final InterfaceC20451214tX LJI() {
        SDKManager sDKManager = SDKManager.a;
        InterfaceC20451214tX dBRepairModelDelegate = SDKManager.o.getIIMSdkModelService().getDBRepairModelDelegate();
        Intrinsics.checkNotNullExpressionValue(dBRepairModelDelegate, "getDBRepairModelDelegate(...)");
        return dBRepairModelDelegate;
    }

    public static final InterfaceC559720LqZ LJIIIIZZ() {
        SDKManager sDKManager = SDKManager.a;
        InterfaceC559720LqZ fTSSearchModel = SDKManager.o.getIIMSdkModelService().getFTSSearchModel();
        Intrinsics.checkNotNullExpressionValue(fTSSearchModel, "getFTSSearchModel(...)");
        return fTSSearchModel;
    }

    public static final ISPUtilsExposeAbility LJIJI() throws JSONException {
        if (!SDKManager.o.getIIMSdkEnvService().isClientInited()) {
            RuntimeException runtimeException = new RuntimeException();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSPUtils call before IMClient init stacktrace=");
            sb.append(Log.getStackTraceString(runtimeException));
            C1754610veS.LIZ(StringBuilderCache.release(sb));
            Lazy<ScheduledThreadPoolExecutor> lazy = ThreadUtils.LIZ;
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                C20437814rN.LIZJ();
                ImTask.callInBackground("monitorGetSPUtilsIllegal", new ACallableS428S0100000_41(runtimeException, 1));
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_stack", Log.getStackTraceString(runtimeException));
                C20437714rM.LIZ.LJFF(jSONObject, "im_sdk_init_sp_before_client_init", 1.0f);
            }
        }
        return SDKManager.o.getIIMUtilService().getSPUtils();
    }

    public static final InterfaceC1859910yOI LIZIZ(BusinessBoxType boxType) {
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        return SDKManager.o.getIIMManagerService().getCSBBoxManager(boxType);
    }

    public static final <T> void LIZ(String taskName, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        SDKManager.o.getIIMUtilService().getTaskManager().execute(taskName, iTaskRunnable, iTaskCallback);
    }
}
