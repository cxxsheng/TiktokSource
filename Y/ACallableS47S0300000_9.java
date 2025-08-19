package Y;

import X.C1771850w6G;
import X.C1776250wDM;
import X.C1G59;
import X.C898510Z6o;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.closefriends.recorder.beauty.MomentBeautyRepoImpl;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.story.shootvideo.send.IMStoryPublisher;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ACallableS47S0300000_9 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$3(ACallableS47S0300000_9 aCallableS47S0300000_9) {
        try {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog((Context) aCallableS47S0300000_9.l0);
            asyncServiceAsyncSpi.execute(new ALambdaS235S0300000_12((Context) aCallableS47S0300000_9.l0, (Context) aCallableS47S0300000_9.l1, (Uri) aCallableS47S0300000_9.l2, (Ref.ObjectRef<File>) 45));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.ChooseMediaHelper$handleCropActivityResult$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("ChooseMediaHelper", e);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS47S0300000_9 aCallableS47S0300000_9) {
        String message;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareFromEditPage >>>  video compiler error : ");
        Throwable th = (Throwable) aCallableS47S0300000_9.l0;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
        ((IMStoryPublisher) aCallableS47S0300000_9.l1).LIZ((Runnable) aCallableS47S0300000_9.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS47S0300000_9 aCallableS47S0300000_9) {
        String strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadEffectList  onSuccess :");
        List list = (List) aCallableS47S0300000_9.l0;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(82), 31, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        C1771850w6G.LJI("moment_beauty_repo", StringBuilderCache.release(sb));
        List<Effect> list2 = (List) aCallableS47S0300000_9.l0;
        if (list2 != null) {
            MomentBeautyRepoImpl momentBeautyRepoImpl = (MomentBeautyRepoImpl) aCallableS47S0300000_9.l1;
            for (Effect effect : list2) {
                momentBeautyRepoImpl.LIZIZ.add(effect.getEffectId());
                momentBeautyRepoImpl.LIZJ.put(effect.getEffectId(), effect);
            }
        }
        if (((MomentBeautyRepoImpl) aCallableS47S0300000_9.l1).LIZIZ.containsAll((List) aCallableS47S0300000_9.l2)) {
            ((MomentBeautyRepoImpl) aCallableS47S0300000_9.l1).LIZ((List) aCallableS47S0300000_9.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$1(ACallableS47S0300000_9 aCallableS47S0300000_9) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aCallableS47S0300000_9.l0;
        List<Aweme> awemeList = ((DynamicPatch) aCallableS47S0300000_9.l1).getAwemeList();
        T t2 = 0;
        t2 = 0;
        if (awemeList != null && (!awemeList.isEmpty())) {
            t2 = awemeList.get(0);
        }
        objectRef.element = t2;
        Aweme aweme = (Aweme) ((Ref.ObjectRef) aCallableS47S0300000_9.l0).element;
        if (aweme != null) {
            C898510Z6o c898510Z6o = (C898510Z6o) aCallableS47S0300000_9.l2;
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (iAwemeServiceLJIJI != null) {
                iAwemeServiceLJIJI.LLIIIZ(aweme);
            }
            IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
            if (iRequestIdServiceLJ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme.getAid());
                sb.append('9');
                iRequestIdServiceLJ.LIZJ(0, StringBuilderCache.release(sb), c898510Z6o.a);
            }
        }
        return ((DynamicPatch) aCallableS47S0300000_9.l1).getAwemeListRaw();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$2(ACallableS47S0300000_9 aCallableS47S0300000_9) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aCallableS47S0300000_9.l0;
        List<Aweme> awemeList = ((DynamicPatch) aCallableS47S0300000_9.l1).getAwemeList();
        T t2 = 0;
        t2 = 0;
        if (awemeList != null && (!awemeList.isEmpty())) {
            t2 = awemeList.get(0);
        }
        objectRef.element = t2;
        Aweme aweme = (Aweme) ((Ref.ObjectRef) aCallableS47S0300000_9.l0).element;
        if (aweme != null) {
            C898510Z6o c898510Z6o = (C898510Z6o) aCallableS47S0300000_9.l2;
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (iAwemeServiceLJIJI != null) {
                iAwemeServiceLJIJI.LLIIIZ(aweme);
            }
            IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
            if (iRequestIdServiceLJ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme.getAid());
                sb.append('9');
                iRequestIdServiceLJ.LIZJ(0, StringBuilderCache.release(sb), c898510Z6o.a);
            }
        }
        return ((DynamicPatch) aCallableS47S0300000_9.l1).getAwemeListRaw();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS47S0300000_9(Object obj, Context context, Uri uri, Ref.ObjectRef<File> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = context;
        this.l2 = uri;
    }
}
