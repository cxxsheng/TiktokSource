package X;

import android.os.Message;
import com.bytedance.android.horizon.view.HorizonViewPager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0t2U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1654190t2U extends C818150VwQ {
    public Boolean a;

    public abstract boolean T();

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        C978530bSi c978530bSi = C978530bSi.LIZ;
        int iHashCode = hashCode() + 992481654;
        c978530bSi.getClass();
        QmiHandler.removeMessages2(C978530bSi.LIZIZ, iHashCode);
        U(false);
    }

    public final void U(boolean z) {
        Aweme aweme;
        HorizonViewPager horizonViewPager;
        boolean zBooleanValue;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (C21629519e6.LJJJJI(aweme) && (horizonViewPager = (HorizonViewPager) getQuery().find(R.id.yk4).find(R.id.wjc).viewNullable()) != null) {
            if (z) {
                horizonViewPager.setDisableScrollOfKotlin(true);
                return;
            }
            Boolean bool = this.a;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            horizonViewPager.setDisableScrollOfKotlin(zBooleanValue);
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        Runnable runnable = new Runnable() { // from class: X.0t2T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoItemParams videoItemParams = this.a.videoItemParams;
                if (videoItemParams != null && videoItemParams.mFeedContext.feedViewPagerContext().LJIIIIZZ() == videoItemParams.selectPosition && this.a.T()) {
                    this.a.U(true);
                }
            }
        };
        C978530bSi c978530bSi = C978530bSi.LIZ;
        int iHashCode = hashCode() + 992481654;
        c978530bSi.getClass();
        TransmitHandler transmitHandler = C978530bSi.LIZIZ;
        QmiHandler.removeMessages2(transmitHandler, iHashCode);
        int iHashCode2 = hashCode() + 992481654;
        Message messageObtain = Message.obtain(transmitHandler, runnable);
        messageObtain.what = iHashCode2;
        transmitHandler.sendMessageDelayed(messageObtain, 0L);
    }
}
