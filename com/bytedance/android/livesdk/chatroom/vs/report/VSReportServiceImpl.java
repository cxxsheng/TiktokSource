package com.bytedance.android.livesdk.chatroom.vs.report;

import X.C1139804Rd;
import X.C1486070ofK;
import X.C1566805y3;
import X.C1621630sBy;
import X.C18490075x;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.service.IVSReportService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class VSReportServiceImpl implements IVSReportService {
    public final CompositeDisposable mCompositeDisposable = new CompositeDisposable();
    public boolean mIsFetchingReasons;

    private final boolean login(Context context) {
        if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
            builder.setFromType(-1);
            builder.setEnterFrom("live_detail");
            builder.setActionType("user_report");
            builder.setSource("popup");
            interfaceC1485280oe3LJIIIIZZ.login(context, builder.build()).subscribe(new LiveEmptyObserver<IBaseUser>() { // from class: X.074F
                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.mCompositeDisposable.add(d);
                }
            });
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.base.service.IVSReportService
    public boolean loginCheck(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!z) {
            VideoContext videoContext = VideoContext.getVideoContext(context);
            if (videoContext != null) {
                videoContext.exitFullScreen();
            }
            RxBus.LIZJ().LIZ(new C1139804Rd(1, "report"));
        }
        return login(context);
    }

    @Override // com.bytedance.android.live.base.service.IVSReportService
    public void logReport(boolean z, String toUserId, String toCommentId, String reportType, String requestPage, ViewModel viewModel, String str) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toCommentId, "toCommentId");
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        logReport(z, toUserId, toCommentId, reportType, requestPage, viewModel, str, new LinkedHashMap());
    }

    public final void logReport(boolean z, String toUserId, String toCommentId, String reportType, String requestPage, ViewModel viewModel, String str, Map<String, String> mLogParams) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toCommentId, "toCommentId");
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(mLogParams, "mLogParams");
        mLogParams.put("to_user_id", toUserId);
        mLogParams.put("to_comment_id", toCommentId);
        mLogParams.put("report_type", reportType);
        mLogParams.put("request_page", requestPage);
        if (str != null) {
            mLogParams.put("to_comment_type", str);
        }
        if (viewModel != null && (viewModel instanceof DataCenter)) {
            DataCenter dataCenter = (DataCenter) viewModel;
            VSDataContext.f6253m.getClass();
            VSDataContext vSDataContextLIZIZ = C1566805y3.LIZIZ(dataCenter);
            if (vSDataContextLIZIZ != null && (interfaceC1162204ZtCl1 = vSDataContextLIZIZ.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
                C18490075x.LIZ(dataCenter).LIZJ("user_report", mLogParams, new Object[0]);
            } else {
                C18490075x.LIZ(dataCenter).LIZJ("live_user_report", mLogParams, new Object[0]);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04f4  */
    @Override // com.bytedance.android.live.base.service.IVSReportService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean report(X.InterfaceC1712306gQ r34, android.content.Context r35, java.lang.String r36, boolean r37, com.bytedance.android.livesdk.chatroom.event.UserProfileEvent r38, com.bytedance.android.live.base.model.user.User r39, boolean r40, androidx.lifecycle.ViewModel r41) {
        /*
            Method dump skipped, instructions count: 1408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs.report.VSReportServiceImpl.report(X.06gQ, android.content.Context, java.lang.String, boolean, com.bytedance.android.livesdk.chatroom.event.UserProfileEvent, com.bytedance.android.live.base.model.user.User, boolean, androidx.lifecycle.ViewModel):boolean");
    }
}
