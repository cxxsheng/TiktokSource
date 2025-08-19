package com.bytedance.android.anniex.detect.snapshot;

import X.C0LTY;
import X.C475100IdN;
import X.C547630LTa;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.snapshot.PixelCopyStep$execute$2", f = "PixelCopyStep.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PixelCopyStep$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0LTY>, Object> {
    public final /* synthetic */ StringBuilder $captureLog;
    public final /* synthetic */ C547630LTa $context;
    public int label;
    public final /* synthetic */ PixelCopyStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelCopyStep$execute$2(C547630LTa c547630LTa, PixelCopyStep pixelCopyStep, StringBuilder sb, Continuation<? super PixelCopyStep$execute$2> continuation) {
        super(2, continuation);
        this.$context = c547630LTa;
        this.this$0 = pixelCopyStep;
        this.$captureLog = sb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PixelCopyStep$execute$2(this.$context, this.this$0, this.$captureLog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0LTY> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.this$0, this.$captureLog, null);
            this.label = 1;
            obj = BuildersKt.withContext(immediate, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.bytedance.android.anniex.detect.snapshot.PixelCopyStep$execute$2$1", f = "PixelCopyStep.kt", i = {0}, l = {49}, m = "invokeSuspend", n = {"start"}, s = {"J$0"})
    /* renamed from: com.bytedance.android.anniex.detect.snapshot.PixelCopyStep$execute$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0LTY>, Object> {
        public final /* synthetic */ StringBuilder $captureLog;
        public final /* synthetic */ C547630LTa $context;
        public long J$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ PixelCopyStep this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C547630LTa c547630LTa, PixelCopyStep pixelCopyStep, StringBuilder sb, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = c547630LTa;
            this.this$0 = pixelCopyStep;
            this.$captureLog = sb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.this$0, this.$captureLog, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0LTY> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r2v6, types: [X.024K] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            long jCurrentTimeMillis;
            final StringBuilder sb;
            C547630LTa c547630LTa;
            Activity activity;
            Map<String, Object> pageGlobalPropsByActivity;
            Object orThrow = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    jCurrentTimeMillis = this.J$0;
                    c547630LTa = (C547630LTa) this.L$1;
                    sb = (StringBuilder) this.L$0;
                    ResultKt.throwOnFailure(orThrow);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(orThrow);
                View view = this.$context.LIZ.get();
                if (view == null) {
                    HybridLogger.INSTANCE.e("AnnieXBlankDetect", "View is null", null, null);
                    return new C0LTY(false, "WeakRef View is null");
                }
                if (view.isAttachedToWindow() && view.getWidth() > 0 && view.getHeight() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    HybridLogger.INSTANCE.e("AnnieXBlankDetect", "View is not attached", null, null);
                }
                jCurrentTimeMillis = System.currentTimeMillis();
                View view2 = this.$context.LIZ.get();
                if (view2 != null) {
                    PixelCopyStep pixelCopyStep = this.this$0;
                    sb = this.$captureLog;
                    c547630LTa = this.$context;
                    float f = pixelCopyStep.LIZIZ;
                    Context context = view2.getContext();
                    float fMin = 1.0f;
                    if (f > 0.0f && (context instanceof Activity) && (pageGlobalPropsByActivity = GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(context)) != null) {
                        Object obj2 = pageGlobalPropsByActivity.get("screenWidth");
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) obj2).intValue();
                        Intrinsics.checkNotNull(pageGlobalPropsByActivity.get("screenHeight"), "null cannot be cast to non-null type kotlin.Int");
                        fMin = Math.min(f / Math.min(iIntValue, ((Integer) r0).intValue()), 1.0f);
                    }
                    this.L$0 = sb;
                    this.L$1 = c547630LTa;
                    this.J$0 = jCurrentTimeMillis;
                    this.label = 1;
                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    try {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view2, iArr);
                        int i2 = iArr[0];
                        int i3 = iArr[1];
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) (view2.getWidth() * fMin), 1);
                        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((int) (view2.getHeight() * fMin), 1);
                        Rect rect = new Rect(i2, i3, view2.getWidth() + i2, view2.getHeight() + i3);
                        Context context2 = view2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "view.context");
                        while (true) {
                            if (context2 instanceof ContextWrapper) {
                                if (context2 instanceof Activity) {
                                    activity = (Activity) context2;
                                    break;
                                }
                                context2 = ((ContextWrapper) context2).getBaseContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "ctx.baseContext");
                            } else {
                                activity = null;
                                break;
                            }
                        }
                        if (activity == null) {
                            sb.append("PixelCopy error: Activity not found");
                            sb.append('\n');
                            Result.m1866constructorimpl(null);
                            safeContinuation.resumeWith(null);
                        } else {
                            final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iCoerceAtLeast, iCoerceAtLeast2, Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(scaledWidth… Bitmap.Config.ARGB_8888)");
                            new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).scale(fMin, fMin);
                            Window window = activity.getWindow();
                            ?? r2 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.024K
                                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                public final void onPixelCopyFinished(int i4) {
                                    if (i4 == 0) {
                                        StringBuilder sb2 = sb;
                                        sb2.append("PixelCopy SUCCESS and scaled at draw time");
                                        sb2.append('\n');
                                        Continuation<Bitmap> continuation = safeContinuation;
                                        Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                        Result.m1866constructorimpl(bitmap);
                                        continuation.resumeWith(bitmap);
                                        return;
                                    }
                                    StringBuilder sb3 = sb;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("PixelCopy FAILED: ");
                                    sb4.append(i4);
                                    sb3.append(StringBuilderCache.release(sb4));
                                    sb3.append('\n');
                                    Continuation<Bitmap> continuation2 = safeContinuation;
                                    Result.m1866constructorimpl(null);
                                    continuation2.resumeWith(null);
                                }
                            };
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "DetectorUtilsKt_captureAViewBitmap");
                            C475100IdN.LIZ(window, rect, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, r2, transmitHandler);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann1.detect.detection.DetectorUtilsKt", "captureAViewBitmap", "java/lang/Exception", ProfileManager.VERSION);
                        HybridLogger hybridLogger = HybridLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("captureAViewBitmap exception:");
                        sb2.append(e.getMessage());
                        hybridLogger.e("AnnieXBlankDetect", StringBuilderCache.release(sb2), null, null);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("PixelCopy EXCEPTION: ");
                        sb3.append(e.getMessage());
                        sb.append(StringBuilderCache.release(sb3));
                        sb.append('\n');
                        Result.m1866constructorimpl(null);
                        safeContinuation.resumeWith(null);
                    }
                    orThrow = safeContinuation.getOrThrow();
                    if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (orThrow == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return new C0LTY(false, "view  context is null");
                }
            }
            Bitmap bitmap = (Bitmap) orThrow;
            if (bitmap == null) {
                HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("capture result is null, ");
                sb4.append((Object) sb);
                hybridLogger2.e("AnnieXBlankDetect", StringBuilderCache.release(sb4), null, null);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("capture result is null,");
                sb5.append((Object) sb);
                return new C0LTY(false, StringBuilderCache.release(sb5));
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("capture took ");
            sb6.append(jCurrentTimeMillis2);
            sb6.append("ms");
            sb.append(StringBuilderCache.release(sb6));
            sb.append('\n');
            bitmap.setHasAlpha(false);
            c547630LTa.LIZIZ = bitmap;
            c547630LTa.LIZJ.LIZIZ = Boxing.boxLong(jCurrentTimeMillis2);
            c547630LTa.LIZJ.LIZ = true;
            HybridLogger.INSTANCE.getClass();
            HybridLogger.LIZIZ("AnnieXBlankDetect", "截图完成", null, null);
            return new C0LTY(true, null);
        }
    }
}
