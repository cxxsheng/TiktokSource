package X;

import Y.ACallableS122S0200000_27;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;

/* renamed from: X.0Fw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C410300Fw9 extends C0G80<BatchDetailList> {
    public int a;
    public Map<String, AwemeRawAd> b;

    public C410300Fw9(int i) {
        this.a = i;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length >= 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS122S0200000_27(this, objArr, 3), 0);
        return true;
    }

    @Override // X.C0G80
    public final void handleData(BatchDetailList batchDetailList) {
        AwemeRawAd awemeRawAd;
        BatchDetailList batchDetailList2 = batchDetailList;
        if (batchDetailList2 != null && batchDetailList2.getItems() != null) {
            super.handleData(batchDetailList2);
            int size = batchDetailList2.getItems().size();
            for (int i = 0; i < size; i++) {
                Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(batchDetailList2.getItems().get(i));
                String requestId = batchDetailList2.getRequestId();
                if (TextUtils.isEmpty(requestId) && batchDetailList2.getLogPbBean() != null) {
                    requestId = batchDetailList2.getLogPbBean().getImprId();
                }
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(awemeLLIIIZ.getAid());
                sb.append(this.a);
                iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), requestId);
                batchDetailList2.getItems().set(i, awemeLLIIIZ);
                Map<String, AwemeRawAd> map = this.b;
                if (map != null && (awemeRawAd = map.get(awemeLLIIIZ.getAid())) != null) {
                    AwemeRawAdExtensions.LJIJI(awemeLLIIIZ, awemeRawAd);
                    awemeLLIIIZ.setAd(true);
                    VideoControl videoControl = awemeLLIIIZ.getVideoControl();
                    if (videoControl != null) {
                        videoControl.draftProgressBar = 0;
                    }
                }
            }
            return;
        }
        CrashlyticsWrapper.log(6, "BatchDetailModel", "data is null or items null!");
        if (this.a == 7000) {
            super.handleData(batchDetailList2);
        }
    }
}
