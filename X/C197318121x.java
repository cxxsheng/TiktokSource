package X;

import Y.AConsumerS126S0100000_39;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.gamecp.cloudgame_impl.jsb.GetXPlayDownloadInfoResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.121x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197318121x extends AbstractC1412980mlR<AnonymousClass1222, GetXPlayDownloadInfoResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C197318121x(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, io.reactivex.disposables.Disposable] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        DownloadProvider downloadProvider;
        BehaviorSubject<C19720011yt> behaviorSubject;
        AnonymousClass1222 params = (AnonymousClass1222) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C19758012Bz c19758012Bz = this.a.get();
        if (c19758012Bz != null && (downloadProvider = (DownloadProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(DownloadProvider.class))) != null && (behaviorSubject = downloadProvider.n.LIZLLL) != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = behaviorSubject.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS262S0300000_39(this, (C197318121x) objectRef, (Ref.ObjectRef<Disposable>) params, (AnonymousClass1222) 19), 115), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, (C197318121x) objectRef, (Ref.ObjectRef<Disposable>) MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 115));
        } else {
            C197347123a.LIZ("GetXPlayDownloadInfoMethod", "getXPlayDownloadInfo error, downloadInfoStream null");
            GetXPlayDownloadInfoResultModel getXPlayDownloadInfoResultModel = new GetXPlayDownloadInfoResultModel();
            getXPlayDownloadInfoResultModel.LIZ(GetXPlayDownloadInfoResultModel.Code.Failed);
            finishWithResult(getXPlayDownloadInfoResultModel);
        }
    }
}
