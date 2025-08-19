package X;

import Y.AConsumerS101S0100000_14;
import androidx.paging.PageKeyedDataSource;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.playback.ExplainReplayResponse;
import com.bytedance.android.ec.model.playback.ReplayCard;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.livereplay.repository.NetState;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0OGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620720OGd extends PageKeyedDataSource<Integer, C620830OGo> {
    public final InterfaceC620690OGa LJFF;
    public final C620730OGe LJI;
    public final InterfaceC620740OGf LJII;
    public final C0OGQ LJIIIIZZ;

    @Override // androidx.paging.PageKeyedDataSource
    public final void LJIILJJIL(AbstractC620810OGm callback, C620800OGl params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0OEQ.LIZJ().i("loadRange");
        LJIJI((C1AJB) callback, params);
    }

    @Override // androidx.paging.PageKeyedDataSource
    public final void LJIILL(C1AJB callback, C620800OGl params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0OEQ.LIZJ().i("loadBefore");
        LJIJI(callback, params);
    }

    @Override // androidx.paging.PageKeyedDataSource
    public final void LJIILLIIL(C621190OHy<Integer> params, PageKeyedDataSource.LoadInitialCallback<Integer, C620830OGo> callback) throws JSONException {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0OEQ.LIZJ().i("loadInitial");
        List<ReplayCard> list = this.LJI.LJ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.LJII.nc(NetState.SUCCESS);
            long j = this.LJI.LJFF;
            if (list.size() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            List listLJIJ = LJIJ(j, list, z2);
            this.LJII.DX0(((C620830OGo) listLJIJ.get(0)).a, list.get(0).getVideoInfo(), list.get(0).getVideoMbr(), list.get(0).getSubTitle());
            callback.LIZ(null, 1, listLJIJ);
            return;
        }
        this.LJII.nc(NetState.REPLAY_CARDS_EMPTY);
        ILogger.DefaultImpls.e$default(C0OEQ.LIZJ(), "loadInitial response.replayCards is null or empty", null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJI(C1AJB c1ajb, C620800OGl c620800OGl) {
        int size;
        List<String> listSubList;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Disposable disposableSubscribe;
        ExplainPlaybackRequest explainPlaybackRequest = this.LJI.LIZ;
        if (explainPlaybackRequest == null) {
            ILogger.DefaultImpls.e$default(C0OEQ.LIZJ(), "loadInitialRequest is null.", null, 2, null);
            return;
        }
        String promotionId = explainPlaybackRequest.getPromotionId();
        String roomId = explainPlaybackRequest.getRoomId();
        String authorId = explainPlaybackRequest.getAuthorId();
        String sourcePage = explainPlaybackRequest.getSourcePage();
        String entranceInfo = explainPlaybackRequest.getEntranceInfo();
        if (entranceInfo == null) {
            entranceInfo = "";
        }
        String carrierSource = explainPlaybackRequest.getCarrierSource();
        String secAuthorId = explainPlaybackRequest.getSecAuthorId();
        boolean needAdaptAddr = explainPlaybackRequest.getNeedAdaptAddr();
        Integer modelType = explainPlaybackRequest.getModelType();
        String enterScene = explainPlaybackRequest.getEnterScene();
        String originFragmentId = explainPlaybackRequest.getOriginFragmentId();
        Integer enableMultiCard = explainPlaybackRequest.getEnableMultiCard();
        Integer pageSize = explainPlaybackRequest.getPageSize();
        Key key = c620800OGl.LIZ;
        Intrinsics.checkNotNullExpressionValue(key, "key");
        int iIntValue = ((Number) key).intValue();
        int i = c620800OGl.LIZIZ;
        int i2 = i * iIntValue;
        int i3 = i * (iIntValue + 1);
        List<String> list = this.LJI.LIZLLL;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (i2 > size) {
            ECLogService.ECLogger eCLoggerLIZJ = C0OEQ.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startSize:");
            sb.append(i2);
            sb.append(", totalSize is: ");
            sb.append(size);
            eCLoggerLIZJ.i(StringBuilderCache.release(sb));
        } else {
            List<String> list2 = this.LJI.LIZLLL;
            if (list2 != null) {
                listSubList = list2.subList(i2, Math.min(i3, size));
            }
            ExplainPlaybackRequest explainPlaybackRequest2 = new ExplainPlaybackRequest(promotionId, roomId, authorId, secAuthorId, sourcePage, entranceInfo, needAdaptAddr, carrierSource, modelType, enterScene, originFragmentId, enableMultiCard, pageSize, 0, listSubList);
            if (this.LJI.LIZIZ <= 0 && ((Number) c620800OGl.LIZ).intValue() > 0) {
                List<String> promotionIDs = explainPlaybackRequest2.getPromotionIDs();
                if (promotionIDs != null && !promotionIDs.isEmpty()) {
                    FilterNullArrayList filterNullArrayListLIZ = ExplainPlaybackUtils.LIZ(explainPlaybackRequest2);
                    InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(C620920OGx.LIZ);
                    if (interfaceC338530D8u != null) {
                        interfaceC338530D8u.LIZ("request_start");
                    }
                    InterfaceC620690OGa interfaceC620690OGa = this.LJFF;
                    if (interfaceC620690OGa != null) {
                        String URL_API_PROMOTION_COMMENTARY_V2 = C0OYD.LJJJJJ;
                        Intrinsics.checkNotNullExpressionValue(URL_API_PROMOTION_COMMENTARY_V2, "URL_API_PROMOTION_COMMENTARY_V2");
                        Observable observableLIZ = interfaceC620690OGa.LIZ(filterNullArrayListLIZ, null, ExplainReplayResponse.class, URL_API_PROMOTION_COMMENTARY_V2);
                        if (observableLIZ != null && (observableSubscribeOn = observableLIZ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14(this, (C620720OGd) c1ajb, (AbstractC620810OGm<Integer, C620830OGo>) c620800OGl, (C620800OGl<Integer>) 12), 20), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 70), 20))) != null) {
                            C0OGU.LIZ(disposableSubscribe, this.LJIIIIZZ);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C0OEQ.LIZJ().i("promotionIDs is empty, no need to continue");
                return;
            }
            ECLogService.ECLogger eCLoggerLIZJ2 = C0OEQ.LIZJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadRange params.loadSize: ");
            sb2.append(((Number) c620800OGl.LIZ).intValue());
            sb2.append(" this.params.pageSize: ");
            sb2.append(this.LJI.LIZIZ);
            sb2.append(" is error, loadMoreRequestParams: ");
            sb2.append(false);
            ILogger.DefaultImpls.e$default(eCLoggerLIZJ2, StringBuilderCache.release(sb2), null, 2, null);
        }
        listSubList = null;
        ExplainPlaybackRequest explainPlaybackRequest22 = new ExplainPlaybackRequest(promotionId, roomId, authorId, secAuthorId, sourcePage, entranceInfo, needAdaptAddr, carrierSource, modelType, enterScene, originFragmentId, enableMultiCard, pageSize, 0, listSubList);
        if (this.LJI.LIZIZ <= 0) {
        }
        ECLogService.ECLogger eCLoggerLIZJ22 = C0OEQ.LIZJ();
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("loadRange params.loadSize: ");
        sb22.append(((Number) c620800OGl.LIZ).intValue());
        sb22.append(" this.params.pageSize: ");
        sb22.append(this.LJI.LIZIZ);
        sb22.append(" is error, loadMoreRequestParams: ");
        sb22.append(false);
        ILogger.DefaultImpls.e$default(eCLoggerLIZJ22, StringBuilderCache.release(sb22), null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LJIJ(long r28, java.util.List r30, boolean r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C620720OGd.LJIJ(long, java.util.List, boolean):java.util.List");
    }

    public C620720OGd(InterfaceC620690OGa interfaceC620690OGa, C620730OGe requestParams, InterfaceC620740OGf callback, C0OGQ disposableScope) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LJFF = interfaceC620690OGa;
        this.LJI = requestParams;
        this.LJII = callback;
        this.LJIIIIZZ = disposableScope;
    }
}
