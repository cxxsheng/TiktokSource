package X;

import X.C070F;
import X.C1721806hx;
import X.C274780Aj3;
import X.C941030aUE;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.replay.report.ReplayCommentReportApi;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.070F, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C070F implements C070K, C07VH {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final boolean LIZJ(Context context) {
        if (!C1696306dq.LIZ().isLogin()) {
            C1696306dq.LIZ().LIZLLL(context, C1621630sBy.LJJIII(R.string.__res_0x7f11ad97), "popup", "live_detail", null, "user_report", -1).subscribe(new LiveEmptyObserver<IBaseUser>() { // from class: X.070H
                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.a.add(d);
                }
            });
            return false;
        }
        return true;
    }

    @Override // X.C070K
    public final void logReport(boolean z, String toUserId, String toCommentId, String reportType, String requestPage, ViewModel viewModel, String str) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toCommentId, "toCommentId");
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("to_user_id", toUserId);
        linkedHashMap.put("to_comment_id", toCommentId);
        linkedHashMap.put("report_type", reportType);
        linkedHashMap.put("request_page", requestPage);
        if (str != null) {
            linkedHashMap.put("to_comment_type", str);
        }
        if (viewModel != null && (viewModel instanceof DataCenter)) {
            C1721806hx.LIZ((DataCenter) viewModel).LIZLLL("user_report", linkedHashMap, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017c  */
    @Override // X.C070K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r26, android.content.Context r27, java.lang.String r28, boolean r29, X.C070G r30, com.bytedance.android.live.base.model.user.IBaseUser r31, com.bytedance.ies.sdk.widgets.DataCenter r32) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C070F.LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.episode.Episode, android.content.Context, java.lang.String, boolean, X.070G, com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.ies.sdk.widgets.DataCenter):boolean");
    }

    @Override // X.C070K
    public final void LIZ(Long l, long j, final long j2, String secTargetUserId, String content, long j3, String str, String toCommentType, final DataCenter dataCenter, final Context context) {
        String str2;
        final String str3 = str;
        Intrinsics.checkNotNullParameter(secTargetUserId, "secTargetUserId");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(toCommentType, "toCommentType");
        if (l != null) {
            l.longValue();
            ReplayCommentReportApi replayCommentReportApi = (ReplayCommentReportApi) AnonymousClass0701.LJIILIIL().getService(ReplayCommentReportApi.class);
            long jLongValue = l.longValue();
            if (AnonymousClass0701.LIZLLL().isSaas()) {
                str2 = "/webcast/openapi/review/episode/report_chat/";
            } else {
                str2 = "/webcast/review/episode/report_chat/";
            }
            Observable<C941030aUE<Unit>> observableReportVSChat = replayCommentReportApi.reportVSChat(jLongValue, j, 1, j2, secTargetUserId, str3, "", content, 4, j3, str2);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            final boolean z = false;
            observableReportVSChat.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new Function1<C941030aUE<Unit>, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.replay.report.ReplayReportServiceImpl$reportComment$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<Unit> c941030aUE) {
                    Context context2 = context;
                    if (context2 != null) {
                        UIToastUtil.showTextToast$default(UIToastUtil.LIZ, context2, R.string.__res_0x7f11adcd, 0, true, false, 16, (Object) null);
                    }
                    C070F c070f = this;
                    String str4 = str3;
                    if (str4 == null) {
                        str4 = "";
                    }
                    long j4 = j2;
                    boolean z2 = z;
                    ViewModel viewModel = dataCenter;
                    c070f.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("to_user_id", str4);
                    linkedHashMap.put("to_comment_id", String.valueOf(j4));
                    linkedHashMap.put("report_type", "report_message");
                    if (z2) {
                        linkedHashMap.put("request_page", "data_card_audience");
                    } else {
                        linkedHashMap.put("request_page", "comment_popup");
                    }
                    if (viewModel != null && (viewModel instanceof DataCenter)) {
                        C1721806hx.LIZ((DataCenter) viewModel).LIZLLL("user_report_submit_success", linkedHashMap, C274780Aj3.class);
                    }
                    return Unit.INSTANCE;
                }
            }, 188), new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, context, 51), 188));
        }
        if (str3 == null) {
            str3 = "";
        }
        logReport(false, str3, String.valueOf(j2), "report_message", "comment_popup", dataCenter, toCommentType);
    }
}
