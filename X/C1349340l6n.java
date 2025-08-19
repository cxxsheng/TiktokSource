package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.ml.video.ab.LongVideoPreloadExperiment;
import com.ss.android.ugc.aweme.model.AwemeDetail;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349340l6n {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZIZ(final String aid, final String relatedAwemeSource, final String scene) {
        final int i = 65;
        final FragmentActivity fragmentActivity = null;
        final boolean z = false;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(relatedAwemeSource, "relatedAwemeSource");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0l6m
            /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
            
                if (r3 != null) goto L28;
             */
            @Override // io.reactivex.ObservableOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.ObservableEmitter<com.ss.android.ugc.aweme.feed.model.Aweme> r10) {
                /*
                    Method dump skipped, instructions count: 267
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1349330l6m.subscribe(io.reactivex.ObservableEmitter):void");
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static Aweme LIZ(FragmentActivity fragmentActivity, String str, String str2) {
        AwemeDetail awemeDetailLJJJ;
        String imprId;
        String imprId2 = null;
        if (!LongVideoPreloadExperiment.LIZ() || !Intrinsics.areEqual("long_video", str2) || (awemeDetailLJJJ = IRelatedVideoService.Companion.get().LJJJ(str)) == null) {
            return null;
        }
        Aweme awemeLJJLIIIJLJLI = awemeDetailLJJJ.LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null) {
            C454070HkY.LIZ().removePushDislikeBarData();
            LogPbBean logPb = awemeDetailLJJJ.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            awemeLJJLIIIJLJLI.setRequestId(imprId);
            if (!C015T.LIZ()) {
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(awemeLJJLIIIJLJLI.getAid());
                sb.append('0');
                String strRelease = StringBuilderCache.release(sb);
                LogPbBean logPb2 = awemeDetailLJJJ.getLogPb();
                if (logPb2 != null) {
                    imprId2 = logPb2.getImprId();
                }
                iRequestIdServiceLJ.LIZJ(0, strRelease, imprId2);
            }
            C1333220kgn.LIZIZ(fragmentActivity).Yk1("/aweme/v1/aweme/detail/", awemeDetailLJJJ);
        }
        return awemeLJJLIIIJLJLI;
    }
}
