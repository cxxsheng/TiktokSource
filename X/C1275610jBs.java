package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.net_protector.ErrorInfo;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.c2feed.helper.FixSizeLinkedList;
import com.ss.android.ugc.aweme.feed.api.CdnScoreInterceptor;
import com.ss.android.ugc.aweme.feed.api.DetectInterceptor;
import com.ss.android.ugc.aweme.feed.api.FetchNetworkInfoInterceptor;
import com.ss.android.ugc.aweme.feed.api.GetProviderAndCodeInterceptor;
import com.ss.android.ugc.aweme.feed.experiment.FeedErrorMonitorExp;
import com.ss.android.ugc.aweme.feed.presenter.FeedApiErrorData;
import com.ss.android.ugc.aweme.feed.presenter.FeedErrorList;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.net_protector.NetProtectorEnum;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0jBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275610jBs {
    public static final C1275610jBs LIZ = new C1275610jBs();

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0cco] */
    public static List LIZ() {
        Interceptor feedProbeInterceptor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DetectInterceptor());
        arrayList.add(new FetchNetworkInfoInterceptor());
        C1221690hmu.LIZ.getClass();
        if (C1275600jBr.LIZ == null) {
            C1275600jBr.LIZ = Boolean.valueOf(C1275600jBr.LIZ().getBoolean("net_protector_enabled", true));
        }
        if (C1275600jBr.LIZ.booleanValue()) {
            final ?? r2 = new InterfaceC461780Hwz() { // from class: X.0cco
                @Override // X.InterfaceC461780Hwz
                public final NetProtectorEnum getId() {
                    return NetProtectorEnum.FEED;
                }

                @Override // X.InterfaceC461780Hwz
                public final String getException() {
                    FeedErrorList feedErrorList = C1023220ccn.LIZ;
                    FeedErrorList feedErrorList2 = C1023220ccn.LIZ;
                    if (feedErrorList2.dropOverDueElement().isEmpty()) {
                        return "[]";
                    }
                    return FormatExtensionKtKt.toJSONString(feedErrorList2.dropOverDueElement());
                }

                @Override // X.InterfaceC461780Hwz
                public final List<ErrorInfo> getErrorInfo() {
                    int iIntValue;
                    FeedErrorList feedErrorList = C1023220ccn.LIZ;
                    FeedApiErrorData feedApiErrorData = (FeedApiErrorData) CollectionsKt___CollectionsKt.first((List) C1023220ccn.LIZ.dropOverDueElement());
                    if (feedApiErrorData != null) {
                        FixSizeLinkedList<Integer> errorCodeList = feedApiErrorData.getErrorCodeList();
                        FixSizeLinkedList<String> errorMsgList = feedApiErrorData.getErrorMsgList();
                        ArrayList arrayList2 = new ArrayList();
                        if (errorCodeList.size() == errorMsgList.size()) {
                            int size = errorCodeList.size() - 1;
                            for (int i = 0; i < size; i++) {
                                Integer numPoll = errorCodeList.poll();
                                if (numPoll != null) {
                                    iIntValue = numPoll.intValue();
                                } else {
                                    iIntValue = 1;
                                }
                                String strPoll = errorMsgList.poll();
                                if (strPoll == null) {
                                    strPoll = "success";
                                }
                                arrayList2.add(new ErrorInfo(iIntValue, strPoll));
                            }
                            return arrayList2;
                        }
                        return arrayList2;
                    }
                    return CollectionsKt__CollectionsKt.emptyList();
                }
            };
            if (C1275600jBr.LIZIZ == 0) {
                C1275600jBr.LIZIZ = C1275600jBr.LIZ().getInt("sample_rate", 1);
            }
            final int i = C1275600jBr.LIZIZ;
            arrayList.add(new Interceptor(r2, i) { // from class: X.0Hwy
                public final boolean a;
                public final InterfaceC461780Hwz b;

                /* JADX WARN: Code restructure failed: missing block: B:52:0x01ce, code lost:
                
                    r9 = new java.lang.RuntimeException("response is not valid");
                 */
                /* JADX WARN: Code restructure failed: missing block: B:53:0x01d5, code lost:
                
                    if (r19.a == false) goto L67;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:54:0x01d7, code lost:
                
                    r11 = r10.iterator();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:56:0x01df, code lost:
                
                    if (r11.hasNext() == false) goto L80;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:57:0x01e1, code lost:
                
                    r10 = r11.next();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:58:0x01eb, code lost:
                
                    if (r10.getErrorCode() == 1) goto L84;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:59:0x01ed, code lost:
                
                    r1 = com.ss.android.ugc.aweme.net_protector.NetProtectorServiceImpl.LIZ();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:60:0x01f1, code lost:
                
                    if (r1 == null) goto L62;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:61:0x01f3, code lost:
                
                    r1.ensureNotReachHere(r9, java.lang.String.valueOf(r10.getErrorCode()));
                 */
                /* JADX WARN: Code restructure failed: missing block: B:62:0x01fe, code lost:
                
                    r2 = com.ss.android.ugc.aweme.net_protector.NetProtectorServiceImpl.LIZ();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:63:0x0202, code lost:
                
                    if (r2 == null) goto L85;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:64:0x0204, code lost:
                
                    r2.onMobEventResponse(r14, r19.b.getId().toString(), r10.getErrorCode());
                 */
                @Override // com.bytedance.retrofit2.intercept.Interceptor
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r20) {
                    /*
                        Method dump skipped, instructions count: 547
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C461770Hwy.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
                }

                {
                    boolean z;
                    this.b = r2;
                    if (i >= 100 || (i > 0 && new Random().nextInt(100) < i)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.a = z;
                }
            });
        }
        if (((Boolean) FeedErrorMonitorExp.LIZJ.getValue()).booleanValue()) {
            arrayList.add(new GetProviderAndCodeInterceptor());
        }
        arrayList.add(new CdnScoreInterceptor());
        if (AppContextManager.INSTANCE.isDouyinLite() && (feedProbeInterceptor = GoldBoosterDowngradeImpl.LIZ().getFeedProbeInterceptor()) != null) {
            arrayList.add(feedProbeInterceptor);
        }
        return arrayList;
    }
}
