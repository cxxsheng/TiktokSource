package X;

import com.ss.android.excitingvideo.morereward.INextRewardListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18PX, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18PX extends INextRewardListener {
    public static final /* synthetic */ int LIZJ = 0;
    public final InterfaceC1149120ftr LIZ;
    public final Map<Integer, C19761912Dm> LIZIZ;

    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
    public final INextRewardListener.IRequestNextInspireCallback getNextInspireCallback(INextRewardListener.RequestParams requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        return new INextRewardListener.IRequestNextInspireCallback() { // from class: X.18PN
            @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRequestNextInspireCallback
            public final void onError(int i, String str) {
            }

            @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRequestNextInspireCallback
            public final void onSuccess(C1759260vlx requestNextSuccessParam) {
                Intrinsics.checkNotNullParameter(requestNextSuccessParam, "requestNextSuccessParam");
            }
        };
    }

    public C18PX(C19761912Dm c19761912Dm, InterfaceC1149120ftr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = new LinkedHashMap();
    }

    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
    public final void requestNextRewardInfo(INextRewardListener.RequestParams requestParams, INextRewardListener.IRewardInfoCallback callback) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LIZIZ(requestParams.getRewardedTimes(), new C18PW(callback, this, requestParams));
    }
}
