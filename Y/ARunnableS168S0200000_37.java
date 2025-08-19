package Y;

import X.C1652010syy;
import X.C1874360ylb;
import X.C1874800ymJ;
import X.C1874860ymP;
import X.C1875090ymm;
import X.C1875110ymo;
import X.C1875690ynk;
import X.InterfaceC1874890ymS;
import X.InterfaceC1885960z4J;
import X.WindowCallbackC1907300zcj;
import android.content.Context;
import android.view.MotionEvent;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleObserver;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftGroupComboViewNew;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creationkit.domainservice.extractor.SingleFrameFeatureExtractor;
import com.bytedance.creationkit.domainservice.extractor.VEFeatureExtractor;
import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ChatDiggLayout;
import com.ss.android.vesdk.utils.DigestUtils;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ARunnableS168S0200000_37 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$10(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        super/*androidx.lifecycle.LifecycleRegistry*/.addObserver((LifecycleObserver) aRunnableS168S0200000_37.l1);
    }

    public static final void run$9(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        super/*androidx.lifecycle.LifecycleRegistry*/.removeObserver((LifecycleObserver) aRunnableS168S0200000_37.l1);
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$11(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        ((InterfaceC1885960z4J) aRunnableS168S0200000_37.l0).LIZ();
    }

    public static final void run$0(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        ((LiveGiftGroupComboViewNew) aRunnableS168S0200000_37.l0).LIZJ((Runnable) aRunnableS168S0200000_37.l1);
    }

    public static final void run$1(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        C1652010syy c1652010syy = (C1652010syy) aRunnableS168S0200000_37.l0;
        Runnable runnable = (Runnable) aRunnableS168S0200000_37.l1;
        c1652010syy.e = 2;
        c1652010syy.LJI(runnable);
    }

    public static final void run$14(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        ((C1874800ymJ) aRunnableS168S0200000_37.l0).LJI((C1874360ylb) aRunnableS168S0200000_37.l1);
    }

    public static final void run$2(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        ((C1652010syy) aRunnableS168S0200000_37.l0).LIZJ((Runnable) aRunnableS168S0200000_37.l1, false, false);
    }

    public static final void run$13(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        LynxBytedLottieView this$0 = (LynxBytedLottieView) aRunnableS168S0200000_37.l0;
        LottieComposition composition = (LottieComposition) aRunnableS168S0200000_37.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(composition, "$composition");
        ((LottieAnimationView) this$0.mView).setComposition(composition);
    }

    public static final void run$15(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) aRunnableS168S0200000_37.l0;
        markdownShadowNode.getContext().getEventEmitter().sendCustomEvent((LynxDetailEvent) aRunnableS168S0200000_37.l1);
    }

    public static final void run$16(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) aRunnableS168S0200000_37.l0;
        markdownShadowNode.getContext().getEventEmitter().sendCustomEvent((LynxDetailEvent) aRunnableS168S0200000_37.l1);
    }

    public static final void run$17(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) aRunnableS168S0200000_37.l0;
        markdownShadowNode.getContext().getEventEmitter().sendCustomEvent((LynxDetailEvent) aRunnableS168S0200000_37.l1);
    }

    public static final void run$18(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        WindowCallbackC1907300zcj this$0 = (WindowCallbackC1907300zcj) aRunnableS168S0200000_37.l0;
        MotionEvent _event = (MotionEvent) aRunnableS168S0200000_37.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(_event, "$_event");
        _event.getEventTime();
        this$0.getClass();
    }

    public static final void run$3(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        C1875090ymm this$0 = (C1875090ymm) aRunnableS168S0200000_37.l0;
        C1875110ymo this_apply = (C1875110ymo) aRunnableS168S0200000_37.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        synchronized (this$0.LIZIZ) {
            this_apply.LIZLLL();
        }
    }

    public static final void run$4(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        C1875090ymm this$0 = (C1875090ymm) aRunnableS168S0200000_37.l0;
        C1875110ymo this_apply = (C1875110ymo) aRunnableS168S0200000_37.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        synchronized (this$0.LIZIZ) {
            this_apply.LIZLLL();
        }
    }

    public static final void run$5(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        C1875090ymm this$0 = (C1875090ymm) aRunnableS168S0200000_37.l0;
        C1875110ymo this$1 = (C1875110ymo) aRunnableS168S0200000_37.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        synchronized (this$0.LIZIZ) {
            ((CopyOnWriteArrayList) this$0.LIZIZ).remove(this$1);
        }
    }

    public static final void run$6(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        C1875090ymm this$0 = (C1875090ymm) aRunnableS168S0200000_37.l0;
        C1875110ymo this$1 = (C1875110ymo) aRunnableS168S0200000_37.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        synchronized (this$0.LIZIZ) {
            ((CopyOnWriteArrayList) this$0.LIZIZ).remove(this$1);
        }
    }

    public static final void run$8(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        ChatDiggLayout chatDiggLayout = (ChatDiggLayout) aRunnableS168S0200000_37.l0;
        Context context = (Context) aRunnableS168S0200000_37.l1;
        chatDiggLayout.getClass();
        RemoteImageView remoteImageView = new RemoteImageView(context);
        chatDiggLayout.c = remoteImageView;
        remoteImageView.setVisibility(8);
        chatDiggLayout.b = (int) UIUtils.dip2Px(context, 320.0f);
        chatDiggLayout.a = (int) UIUtils.dip2Px(context, 160.0f);
    }

    public static final void run$12(ARunnableS168S0200000_37 aRunnableS168S0200000_37) {
        List featureInfos = (List) aRunnableS168S0200000_37.l0;
        C1875690ynk this$0 = (C1875690ynk) aRunnableS168S0200000_37.l1;
        Intrinsics.checkNotNullParameter(featureInfos, "$featureInfos");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt___CollectionsKt.filterNotNull(featureInfos).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this$0.LIZ.LIZJ().LIZ(arrayList);
        C1874860ymP.LIZ("asset_feature_info_repository ", Intrinsics.stringPlus("insertOrUpdate to db: size = ", Integer.valueOf(this$0.LIZ.LIZJ().getAll().size())));
    }

    public static final void run$7(ARunnableS168S0200000_37 aRunnableS168S0200000_37) throws NoSuchAlgorithmException {
        List<ILAImageBuffer> decodeImageBuffers;
        String strMd5Hex;
        Object objCreateFailure;
        SingleFrameFeatureExtractor this$0 = (SingleFrameFeatureExtractor) aRunnableS168S0200000_37.l0;
        ILAImageBuffer iLAImageBuffer = (ILAImageBuffer) aRunnableS168S0200000_37.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.LJII == null) {
            if (this$0.LIZIZ.isImage()) {
                InterfaceC1874890ymS interfaceC1874890ymSLIZ = VEFeatureExtractor.VEFeatureDatabase.LIZ();
                String localId = this$0.LIZIZ.getLocalId();
                Intrinsics.checkNotNullExpressionValue(localId, "asset.localId");
                FeatureInfo featureInfoLIZIZ = interfaceC1874890ymSLIZ.LIZIZ(localId);
                if (featureInfoLIZIZ == null) {
                    C1874860ymP.LIZLLL("SingleFrameFeature", Intrinsics.stringPlus("extractFromDB[] fail, image asset:", this$0.LIZIZ));
                } else {
                    C1874860ymP.LIZJ("SingleFrameFeature", Intrinsics.stringPlus("extractFromDB[] success, image asset:", this$0.LIZIZ));
                    this$0.LJII = featureInfoLIZIZ;
                    this$0.LIZLLL().countDown();
                    return;
                }
            } else {
                List<Long> singleFrameTimestamp = this$0.LIZIZ.getSingleFrameTimestamp();
                if (singleFrameTimestamp != null && !singleFrameTimestamp.isEmpty() && (decodeImageBuffers = this$0.LIZIZ.getDecodeImageBuffers()) != null && !decodeImageBuffers.isEmpty()) {
                    Intrinsics.checkNotNullExpressionValue(this$0.LIZIZ.getSingleFrameTimestamp(), "asset.singleFrameTimestamp");
                    if (!r0.isEmpty()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((Object) this$0.LIZIZ.getLocalId());
                        sb.append('_');
                        List<Long> singleFrameTimestamp2 = this$0.LIZIZ.getSingleFrameTimestamp();
                        Intrinsics.checkNotNullExpressionValue(singleFrameTimestamp2, "asset.singleFrameTimestamp");
                        sb.append(CollectionsKt___CollectionsKt.joinToString$default(singleFrameTimestamp2, null, null, null, 0, null, null, 63, null));
                        strMd5Hex = DigestUtils.md5Hex(StringBuilderCache.release(sb));
                        Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(\"${asset.localId}…mestamp.joinToString()}\")");
                    } else {
                        strMd5Hex = "";
                    }
                    FeatureInfo featureInfoLIZIZ2 = VEFeatureExtractor.VEFeatureDatabase.LIZ().LIZIZ(strMd5Hex);
                    if (featureInfoLIZIZ2 == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("extractFromDB[] fail, video，dbkey:");
                        sb2.append(strMd5Hex);
                        sb2.append(", asset:");
                        sb2.append(this$0.LIZIZ);
                        C1874860ymP.LIZLLL("SingleFrameFeature", StringBuilderCache.release(sb2));
                    } else {
                        C1874860ymP.LIZJ("SingleFrameFeature", Intrinsics.stringPlus("extractFromDB[] success, video asset:", this$0.LIZIZ));
                        this$0.LJII = featureInfoLIZIZ2;
                        this$0.LIZLLL().countDown();
                        return;
                    }
                }
            }
            this$0.LJIL = false;
            try {
                this$0.LIZJ(iLAImageBuffer);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cre8.dom1.ext10.sin27", "ext20", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1874860ymP.LIZIZ("SingleFrameFeature", Intrinsics.stringPlus("extractVEFeature catching error:", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
                if (iLAImageBuffer.isLastFrame()) {
                    this$0.LIZLLL().countDown();
                }
            }
        }
    }

    public ARunnableS168S0200000_37(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public ARunnableS168S0200000_37(WindowCallbackC1907300zcj windowCallbackC1907300zcj, int i, MotionEvent motionEvent, long j, long j2, int i2) {
        this.$t = i2;
        this.l0 = windowCallbackC1907300zcj;
        this.l1 = motionEvent;
    }
}
