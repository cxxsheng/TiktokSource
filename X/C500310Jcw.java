package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.presenter.AvatarAndNewUserVideoComposerPresenter;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS2S1320000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Jcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500310Jcw {
    public static final void LIZ(final Bitmap bitmap, final FragmentActivity fragmentActivity, final String str, final boolean z, final boolean z2, final Function1 callback, final String str2, final boolean z3, final boolean z4) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (fragmentActivity != null && bitmap != null) {
            Lazy lazy = AvatarAndNewUserVideoComposerPresenter.LIZ;
            AvatarAndNewUserVideoComposerPresenter.LIZLLL(fragmentActivity, "profilephoto", new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.familiar.presenter.AvatarVideoComposerKt$loadAvatarStoryComposer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str3, String str4) {
                    final String leftEffectId = str3;
                    final String rightEffectId = str4;
                    Intrinsics.checkNotNullParameter(leftEffectId, "leftEffectId");
                    Intrinsics.checkNotNullParameter(rightEffectId, "rightEffectId");
                    final Bitmap bitmap2 = bitmap;
                    final Context context = fragmentActivity;
                    final String str5 = str;
                    final boolean z5 = z;
                    final boolean z6 = z2;
                    final Function1<VideoComposer, Unit> function1 = callback;
                    final String str6 = str2;
                    final boolean z7 = z3;
                    final boolean z8 = z4;
                    Task.callInBackground(new Callable() { // from class: X.0JdP
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Pair] */
                        /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Pair] */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Bitmap bitmapLIZLLL = C2293861Ejl.LIZLLL(bitmap2);
                            String strLIZJ = AvatarAndNewUserVideoComposerPresenter.LIZJ(bitmapLIZLLL);
                            String strLIZIZ = AvatarAndNewUserVideoComposerPresenter.LIZIZ(context, bitmapLIZLLL);
                            int[] iArrLIZ = AvatarAndNewUserVideoComposerPresenter.LIZ(bitmapLIZLLL);
                            Context context2 = context;
                            Intrinsics.checkNotNullParameter(context2, "context");
                            IExternalService.Companion companion = IExternalService.Companion;
                            String shootDir = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).socialExpressService().getShootDir();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(shootDir);
                            sb.append("origin_transparent.png");
                            String strRelease = StringBuilderCache.release(sb);
                            boolean zLIZJ = FileUtils.LIZJ(strRelease);
                            Integer numValueOf = Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H);
                            if (!zLIZJ) {
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                objectRef.element = new Pair(1920, numValueOf);
                                companion.loadPlugin().then(new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<Pair<Integer, Integer>>) context2, (Context) 103));
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((Number) ((Pair) objectRef.element).getFirst()).intValue(), ((Number) ((Pair) objectRef.element).getSecond()).intValue(), Bitmap.Config.ARGB_8888);
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.setHasAlpha(true);
                                new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawColor(0, PorterDuff.Mode.CLEAR);
                                C2293861Ejl.LJIILIIL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strRelease, Bitmap.CompressFormat.PNG, 90);
                            }
                            C0L7X c0l7x = new C0L7X(str5, AvatarAndNewUserVideoComposerPresenter.LJ(bitmap2), z5, z6, strLIZJ, strRelease, strLIZIZ, Integer.valueOf(ArraysKt___ArraysKt.first(iArrLIZ)), Integer.valueOf(ArraysKt___ArraysKt.last(iArrLIZ)), leftEffectId, rightEffectId);
                            Function1<VideoComposer, Unit> function12 = function1;
                            Context context3 = context;
                            String str7 = str6;
                            boolean z9 = z7;
                            boolean z10 = z8;
                            Intrinsics.checkNotNullParameter(context3, "context");
                            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                            objectRef2.element = new Pair(numValueOf, 1920);
                            companion.loadPlugin().then(new ALambdaS485S0200000_12(objectRef2, (Ref.ObjectRef<Pair<Integer, Integer>>) context3, (Context) 105));
                            function12.invoke(VideoComposerDslKt.videoComposer(new ALambdaS2S1320000_12(c0l7x, (C0L7X) z9, z10, (boolean) context3, (Context) objectRef2, (Ref.ObjectRef<Pair<Integer, Integer>>) str7, (String) 1)));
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
