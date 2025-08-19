package X;

import android.content.Context;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.ui.LivePureVideoPlayFragment;
import io.reactivex.disposables.Disposable;
import java.util.List;

/* renamed from: X.0kQZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1323160kQZ {
    LivePureVideoPlayFragment LIZ(Context context, Aweme aweme, long j, int i);

    ViewOnClickListenerC1323100kQT LIZIZ(Context context, Aweme aweme, long j, int i);

    ViewOnClickListenerC1323120kQV getLivePureVideoPlayerView(Context context, int i, int i2, long j);

    Disposable queryAweme(long j, IMiddlewareHostBusiness.AwemeQueryCallBack awemeQueryCallBack);

    Disposable queryBatchAweme(List<Long> list, IMiddlewareHostBusiness.AwemeQueryCallBack awemeQueryCallBack);
}
