package X;

import android.app.Application;
import android.content.res.Resources;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;

/* renamed from: X.18PZ, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18PZ extends INextRewardListener {
    public final /* synthetic */ C2230801CCt LIZ;

    public C18PZ(C2230801CCt c2230801CCt) {
        this.LIZ = c2230801CCt;
    }

    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
    public final INextRewardListener.IRequestNextInspireCallback getNextInspireCallback(INextRewardListener.RequestParams requestParams) {
        return new INextRewardListener.IRequestNextInspireCallback() { // from class: X.18Pa
            @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRequestNextInspireCallback
            public final void onError(int i, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestNextRewardInfo  no reward  multiMode:");
                sb.append(this.LIZ.LIZ.g);
                sb.append(" rewardAgainTimes:");
                sb.append(this.LIZ.LIZ.i);
                BdpLogger.i("G_Ad.Video.Impl", StringBuilderCache.release(sb));
            }
        };
    }

    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
    public final void requestNextRewardInfo(INextRewardListener.RequestParams requestParams, INextRewardListener.IRewardInfoCallback iRewardInfoCallback) throws Resources.NotFoundException {
        C2230801CCt c2230801CCt = this.LIZ;
        if (c2230801CCt.g && c2230801CCt.i > 0) {
            int rewardedTimes = requestParams.getRewardedTimes();
            if (rewardedTimes < 0) {
                rewardedTimes = 0;
            }
            C2230801CCt c2230801CCt2 = this.LIZ;
            if (rewardedTimes >= c2230801CCt2.i) {
                iRewardInfoCallback.onError(GeckoXAdapter.INVALID_BUCKET_ID, "no reward");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestNextRewardInfo  reward has done  hasRewardTimes:");
                sb.append(rewardedTimes);
                sb.append(" rewardAgainTimes:");
                sb.append(this.LIZ.i);
                BdpLogger.i("G_Ad.Video.Impl", StringBuilderCache.release(sb));
                return;
            }
            if (c2230801CCt2.l) {
                INextRewardListener.ResultParams resultParams = new INextRewardListener.ResultParams();
                resultParams.setRewardedTimes(rewardedTimes);
                Application application = BdpBaseApp.getApplication();
                String string = application.getResources().getString(R.string.__res_0x7f11581b);
                ArrayList<String> arrayList = this.LIZ.h;
                if (arrayList != null && arrayList.size() > 0 && this.LIZ.h.size() > rewardedTimes) {
                    string = this.LIZ.h.get(rewardedTimes);
                } else {
                    ArrayList<String> arrayList2 = this.LIZ.h;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        string = this.LIZ.h.get(this.LIZ.h.size() - 1);
                    }
                }
                String string2 = application.getString(R.string.__res_0x7f11581d, String.valueOf(this.LIZ.i - rewardedTimes));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(string2);
                sb2.append(string);
                resultParams.setTitle(StringBuilderCache.release(sb2));
                resultParams.setHasNextReward(true);
                iRewardInfoCallback.onSuccess(resultParams);
                return;
            }
            INextRewardListener.ResultParams resultParams2 = new INextRewardListener.ResultParams();
            resultParams2.setRewardedTimes(rewardedTimes);
            Application application2 = BdpBaseApp.getApplication();
            String string3 = application2.getResources().getString(R.string.__res_0x7f11581b);
            String string4 = application2.getResources().getString(R.string.__res_0x7f11581c);
            ArrayList<String> arrayList3 = this.LIZ.h;
            if (arrayList3 != null && arrayList3.size() > 0 && this.LIZ.h.size() > rewardedTimes) {
                string3 = this.LIZ.h.get(rewardedTimes);
            } else {
                ArrayList<String> arrayList4 = this.LIZ.h;
                if (arrayList4 != null && arrayList4.size() > 0) {
                    string3 = this.LIZ.h.get(this.LIZ.h.size() - 1);
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(string4);
            sb3.append(string3);
            resultParams2.setTitle(StringBuilderCache.release(sb3));
            resultParams2.setHasNextReward(true);
            iRewardInfoCallback.onSuccess(resultParams2);
            return;
        }
        iRewardInfoCallback.onError(GeckoXAdapter.INVALID_BUCKET_ID, "no reward");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("requestNextRewardInfo  no reward  multiMode:");
        sb4.append(this.LIZ.g);
        sb4.append(" rewardAgainTimes:");
        sb4.append(this.LIZ.i);
        BdpLogger.i("G_Ad.Video.Impl", StringBuilderCache.release(sb4));
    }
}
