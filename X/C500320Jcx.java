package X;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.ss.android.ugc.aweme.familiar.presenter.AvatarAndNewUserVideoComposerPresenter;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Jcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500320Jcx {
    public static final void LIZ(final Bitmap bitmap, final FragmentActivity fragmentActivity, final String str, final Function1 callback) {
        final boolean z = true;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (fragmentActivity != null && bitmap != null) {
            Lazy lazy = AvatarAndNewUserVideoComposerPresenter.LIZ;
            AvatarAndNewUserVideoComposerPresenter.LIZLLL(fragmentActivity, "newhuman", new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.familiar.presenter.NewUserVideoComposerKt$loadNewUserStoryComposer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                    final String leftEffectId = str2;
                    final String rightEffectId = str3;
                    Intrinsics.checkNotNullParameter(leftEffectId, "leftEffectId");
                    Intrinsics.checkNotNullParameter(rightEffectId, "rightEffectId");
                    final Bitmap bitmap2 = bitmap;
                    final Context context = fragmentActivity;
                    final String str4 = str;
                    final boolean z2 = z;
                    final Function1<VideoComposer, Unit> function1 = callback;
                    Task.callInBackground(new Callable() { // from class: X.0JdO
                        /* JADX WARN: Type inference failed for: r2v0, types: [T, kotlin.Pair] */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Bitmap bitmapLIZLLL = C2293861Ejl.LIZLLL(bitmap2);
                            String strLIZJ = AvatarAndNewUserVideoComposerPresenter.LIZJ(bitmapLIZLLL);
                            String strLIZIZ = AvatarAndNewUserVideoComposerPresenter.LIZIZ(context, bitmapLIZLLL);
                            C0L7W c0l7w = new C0L7W(str4, AvatarAndNewUserVideoComposerPresenter.LJ(bitmap2), z2, strLIZJ, strLIZIZ, leftEffectId, rightEffectId);
                            Function1<VideoComposer, Unit> function12 = function1;
                            Context context2 = context;
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = new Pair(Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H), 1920);
                            IExternalService.Companion.loadPlugin().then(new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<Pair<Integer, Integer>>) context2, (Context) 107));
                            function12.invoke(VideoComposerDslKt.videoComposer(new ALambdaS235S0300000_12(c0l7w, (C0L7W) context2, (Context) objectRef, (Ref.ObjectRef<Pair<Integer, Integer>>) 26)));
                            return Unit.INSTANCE;
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
        } else {
            callback.invoke(null);
        }
    }
}
