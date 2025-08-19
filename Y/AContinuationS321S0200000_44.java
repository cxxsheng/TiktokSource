package Y;

import X.AbstractC21421318lc;
import X.C18GQ;
import X.C18GT;
import X.C18GV;
import X.C18J6;
import X.C18RN;
import X.C18RO;
import X.C18RP;
import X.C19L3;
import X.C19Z4;
import X.C738400Sr5;
import X.InterfaceC21569119Mo;
import androidx.lifecycle.MutableLiveData;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.calendar.model.CalendarErrorCode;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.challenge.recommend.RecommendHashTagResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.sandbox.net.BindAwemeUserResponse;
import com.ss.android.ugc.aweme.scan.CommercializeScanPresenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes40.dex */
public class AContinuationS321S0200000_44 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS321S0200000_44 aContinuationS321S0200000_44, Task task) {
        ((C19Z4) aContinuationS321S0200000_44.l0).LJIJI((Map) aContinuationS321S0200000_44.l1);
        return null;
    }

    public static final Object then$1(AContinuationS321S0200000_44 aContinuationS321S0200000_44, Task task) {
        IScanView iScanView = ((CommercializeScanPresenter) aContinuationS321S0200000_44.l0).LIZIZ;
        if (iScanView != null) {
            iScanView.LLLJL();
        }
        ((Function1) aContinuationS321S0200000_44.l1).invoke(Boolean.valueOf(task.isFaulted()));
        return null;
    }

    public static final Object then$2(AContinuationS321S0200000_44 aContinuationS321S0200000_44, Task task) {
        if (task.isFaulted()) {
            Exception error = task.getError();
            CompletionBlock completionBlock = (CompletionBlock) aContinuationS321S0200000_44.l0;
            int value = CalendarErrorCode.Failed.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete calendar event failed. error msg = ");
            sb.append(error.getMessage());
            sb.append(", request id = ");
            sb.append(((C18J6) aContinuationS321S0200000_44.l1).getIdentifier());
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, value, StringBuilderCache.release(sb), null, 4, null);
        } else {
            CalendarErrorCode calendarErrorCode = (CalendarErrorCode) task.getResult();
            if (calendarErrorCode.getValue() == CalendarErrorCode.Success.getValue()) {
                ((CompletionBlock) aContinuationS321S0200000_44.l0).onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18GT.class)), "update success");
            } else {
                CompletionBlock.DefaultImpls.onFailure$default((CompletionBlock) aContinuationS321S0200000_44.l0, calendarErrorCode.getValue(), "update failed.", null, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS321S0200000_44 aContinuationS321S0200000_44, Task task) {
        if (task.isFaulted()) {
            Exception error = task.getError();
            CompletionBlock completionBlock = (CompletionBlock) aContinuationS321S0200000_44.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete calendar with unknown failure. id = ");
            sb.append(((C18GV) aContinuationS321S0200000_44.l1).getIdentifier());
            sb.append(" , error msg = ");
            sb.append(error.getMessage());
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb), null, 4, null);
        } else {
            CalendarErrorCode calendarErrorCode = (CalendarErrorCode) task.getResult();
            if (calendarErrorCode.getValue() == CalendarErrorCode.Success.getValue()) {
                ((CompletionBlock) aContinuationS321S0200000_44.l0).onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18GQ.class)), "delete Success");
            } else {
                CompletionBlock.DefaultImpls.onFailure$default((CompletionBlock) aContinuationS321S0200000_44.l0, calendarErrorCode.getValue(), "delete failed.", null, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS321S0200000_44 aContinuationS321S0200000_44, Task task) {
        if (task != null && task.getResult() != null) {
            final int code = ((BindAwemeUserResponse) task.getResult()).getCode();
            if (code != 0 && code != 10006) {
                InterfaceC21569119Mo interfaceC21569119Mo = (InterfaceC21569119Mo) aContinuationS321S0200000_44.l0;
                if (interfaceC21569119Mo != null) {
                    interfaceC21569119Mo.onFail(code, ((BindAwemeUserResponse) task.getResult()).getMsg());
                }
            } else {
                InterfaceC21569119Mo interfaceC21569119Mo2 = (InterfaceC21569119Mo) aContinuationS321S0200000_44.l0;
                if (interfaceC21569119Mo2 != null) {
                    interfaceC21569119Mo2.onSuccess();
                }
            }
            final AbstractC21421318lc abstractC21421318lc = (AbstractC21421318lc) aContinuationS321S0200000_44.l1;
            Task.callInBackground(new Callable() { // from class: X.19L4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C19L3.LIZJ(abstractC21421318lc, true, Integer.valueOf(code));
                    return null;
                }
            });
            return null;
        }
        InterfaceC21569119Mo interfaceC21569119Mo3 = (InterfaceC21569119Mo) aContinuationS321S0200000_44.l0;
        if (interfaceC21569119Mo3 != null) {
            interfaceC21569119Mo3.onFail(-1, "bind sandbox aweme user fail");
        }
        Task.callInBackground(new ACallableS431S0100000_44((AbstractC21421318lc) aContinuationS321S0200000_44.l1, 34));
        return null;
    }

    public static final Object then$6(AContinuationS321S0200000_44 aContinuationS321S0200000_44, Task task) {
        if (task != null && task.getResult() != null) {
            int code = ((BindAwemeUserResponse) task.getResult()).getCode();
            if (code != 0 && code != 10006) {
                InterfaceC21569119Mo interfaceC21569119Mo = (InterfaceC21569119Mo) aContinuationS321S0200000_44.l0;
                if (interfaceC21569119Mo != null) {
                    interfaceC21569119Mo.onFail(code, ((BindAwemeUserResponse) task.getResult()).getMsg());
                }
            } else {
                InterfaceC21569119Mo interfaceC21569119Mo2 = (InterfaceC21569119Mo) aContinuationS321S0200000_44.l0;
                if (interfaceC21569119Mo2 != null) {
                    interfaceC21569119Mo2.onSuccess();
                }
            }
            C19L3.LIZJ((AbstractC21421318lc) aContinuationS321S0200000_44.l1, false, Integer.valueOf(code));
            return null;
        }
        InterfaceC21569119Mo interfaceC21569119Mo3 = (InterfaceC21569119Mo) aContinuationS321S0200000_44.l0;
        if (interfaceC21569119Mo3 != null) {
            interfaceC21569119Mo3.onFail(-1, "bind debug aweme user fail");
        }
        C19L3.LIZJ((AbstractC21421318lc) aContinuationS321S0200000_44.l1, false, null);
        return null;
    }

    public static final Object then$4(AContinuationS321S0200000_44 aContinuationS321S0200000_44, Task task) {
        String str;
        String str2;
        String str3;
        String imprId;
        String str4 = "";
        if (task.isCompleted()) {
            if (task.getResult() != null) {
                ((MutableLiveData) aContinuationS321S0200000_44.l0).setValue(task.getResult());
                C738400Sr5 c738400Sr5 = (C738400Sr5) aContinuationS321S0200000_44.l1;
                if (c738400Sr5 == null || (str3 = c738400Sr5.LIZLLL) == null) {
                    str3 = "";
                }
                C18RO c18roLIZ = C18RP.LIZ(str3);
                c18roLIZ.LIZIZ();
                int size = 0;
                c18roLIZ.LIZJ(0);
                int i = ((BaseResponse) task.getResult()).error_code;
                C18RO c18ro = C18RN.LIZ;
                if (!Intrinsics.areEqual(c18roLIZ, c18ro)) {
                    c18roLIZ.LJI = i;
                }
                if (((RecommendHashTagResponse) task.getResult()).a == null) {
                    new ArrayList(0);
                }
                Collection arrayList = ((RecommendHashTagResponse) task.getResult()).a;
                if (arrayList == null) {
                    arrayList = new ArrayList(0);
                }
                if (!CollectionUtils.isEmpty(arrayList)) {
                    List arrayList2 = ((RecommendHashTagResponse) task.getResult()).a;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(0);
                    }
                    size = arrayList2.size();
                }
                if (!Intrinsics.areEqual(c18roLIZ, c18ro)) {
                    c18roLIZ.LJIIIIZZ = size;
                }
                LogPbBean logPbBean = ((RecommendHashTagResponse) task.getResult()).g;
                if (logPbBean != null && (imprId = logPbBean.getImprId()) != null) {
                    str4 = imprId;
                }
                if (!Intrinsics.areEqual(c18roLIZ, c18ro)) {
                    c18roLIZ.LJII = str4;
                }
                c18roLIZ.LIZ();
                return null;
            }
            ((MutableLiveData) aContinuationS321S0200000_44.l0).setValue(new RecommendHashTagResponse());
            C738400Sr5 c738400Sr52 = (C738400Sr5) aContinuationS321S0200000_44.l1;
            if (c738400Sr52 != null && (str2 = c738400Sr52.LIZLLL) != null) {
                str4 = str2;
            }
            C18RO c18roLIZ2 = C18RP.LIZ(str4);
            c18roLIZ2.LIZIZ();
            c18roLIZ2.LIZJ(1);
            c18roLIZ2.LIZ();
            return null;
        }
        if (!task.isFaulted()) {
            return null;
        }
        ((MutableLiveData) aContinuationS321S0200000_44.l0).setValue(new RecommendHashTagResponse());
        C738400Sr5 c738400Sr53 = (C738400Sr5) aContinuationS321S0200000_44.l1;
        if (c738400Sr53 != null && (str = c738400Sr53.LIZLLL) != null) {
            str4 = str;
        }
        C18RO c18roLIZ3 = C18RP.LIZ(str4);
        c18roLIZ3.LIZIZ();
        c18roLIZ3.LIZJ(1);
        c18roLIZ3.LIZ();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS321S0200000_44(Object obj, MutableLiveData<RecommendHashTagResponse> mutableLiveData, C738400Sr5 c738400Sr5) {
        this.$t = c738400Sr5;
        this.l0 = obj;
        this.l1 = mutableLiveData;
    }
}
