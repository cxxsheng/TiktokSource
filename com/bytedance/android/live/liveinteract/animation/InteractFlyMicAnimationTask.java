package com.bytedance.android.live.liveinteract.animation;

import X.AbstractC1895050zIy;
import X.AbstractC1895190zJC;
import X.C0Q6W;
import X.C0QG7;
import X.C0QGD;
import X.C0QGG;
import X.C0QHI;
import X.C1885770z40;
import X.C1891890zDs;
import X.C1891900zDt;
import X.C1891980zE1;
import X.C671830QGs;
import X.C671890QGy;
import X.InterfaceC1883490z0K;
import X.InterfaceC1891990zE2;
import X.InterfaceC1895210zJE;
import Y.AConsumerS124S0100000_37;
import android.content.Context;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet;
import com.bytedance.android.live.liveinteract.animation.tasklet.PathEffectAnimationTasklet;
import com.bytedance.android.live.liveinteract.animation.tasklet.WebPAnimationTasklet;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TaskState;
import com.bytedance.android.livesdk.config.InteractGiftEmojiConfig;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes32.dex */
public final class InteractFlyMicAnimationTask extends AbstractC1895050zIy {
    public final String LIZLLL;
    public final List<String> LJ;
    public InterfaceC1891990zE2 LJFF;
    public ITalkRoomInteractEmoji LJI;
    public GiftTrayInfo LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public C1891980zE1 LJIIJ;
    public final Map<String, Integer> LJIIJJI;
    public final CompositeDisposable LJIIL;
    public final Set<InterfaceC1895210zJE> LJIILIIL;
    public final Set<InterfaceC1895210zJE> LJIILJJIL;

    @Override // X.InterfaceC671790QGo
    public final int LIZ() {
        return 3;
    }

    @Override // X.InterfaceC671790QGo
    public final void LIZJ() {
        this.LJFF = null;
    }

    @Override // X.InterfaceC671790QGo
    public final String getToUserId() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC671790QGo
    public final long LIZIZ() {
        return ((InteractGiftEmojiConfig) C0Q6W.H1.getValue(null, C0Q6W.LIZ[369])).getThrottle();
    }

    @Override // X.InterfaceC671790QGo
    public final void recycle() {
        IInteractEmojiAnim receiverEmoji;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji = this.LJI;
        if (iTalkRoomInteractEmoji != null && (receiverEmoji = iTalkRoomInteractEmoji.getReceiverEmoji()) != null) {
            receiverEmoji.getSoundUrl();
        }
        Iterator it = CollectionsKt___CollectionsKt.toList(this.LJIILIIL).iterator();
        while (it.hasNext()) {
            ((InterfaceC1895210zJE) it.next()).stop();
        }
        this.LJIILIIL.clear();
        this.LJIIL.dispose();
        this.LJIIIIZZ = true;
        this.LIZJ.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC671790QGo
    public final void startAnimation() {
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji;
        C671890QGy revenueData;
        String str;
        GiftMetaInfo giftMetaInfo;
        C671890QGy revenueData2;
        GiftMetaInfo giftMetaInfo2;
        C671890QGy revenueData3;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji2;
        C671890QGy revenueData4;
        C671830QGs c671830QGs;
        AbstractC1895190zJC abstractC1895190zJCLJIIJJI;
        long jLongValue;
        IInteractEmojiAnim receiverEmoji;
        IInteractEmojiAnim pathEmoji;
        IInteractEmojiAnim senderEmoji;
        int timeOffset;
        int timeOffset2;
        IInteractEmojiAnim receiverEmoji2;
        IInteractEmojiAnim pathEmoji2;
        if (this.LJFF != null && (iTalkRoomInteractEmoji = this.LJI) != null && (revenueData = iTalkRoomInteractEmoji.getRevenueData()) != null && (!revenueData.LIZLLL.LIZIZ.isEmpty())) {
            ((LinkedHashMap) this.LJIIJJI).clear();
            if (((ArrayList) this.LJ).size() > 1) {
                ITalkRoomInteractEmoji iTalkRoomInteractEmoji3 = this.LJI;
                if (iTalkRoomInteractEmoji3 != null && (pathEmoji2 = iTalkRoomInteractEmoji3.getPathEmoji()) != null) {
                    timeOffset = pathEmoji2.getTimeOffset();
                } else {
                    timeOffset = 0;
                }
                ITalkRoomInteractEmoji iTalkRoomInteractEmoji4 = this.LJI;
                if (iTalkRoomInteractEmoji4 != null && (receiverEmoji2 = iTalkRoomInteractEmoji4.getReceiverEmoji()) != null) {
                    timeOffset2 = receiverEmoji2.getTimeOffset();
                } else {
                    timeOffset2 = 0;
                }
                int iMax = Math.max(timeOffset, timeOffset2);
                Iterator it = ((ArrayList) this.LJ).iterator();
                while (it.hasNext()) {
                    this.LJIIJJI.put(it.next(), Integer.valueOf(RangesKt___RangesKt.random(new IntRange(0, iMax), Random.Default)));
                }
            }
            CompositeDisposable compositeDisposable = this.LJIIL;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            compositeDisposable.add(Observable.timer(ImSdkSlowDbOpCostLimitSettings.DEFAULT, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 41), 6)));
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji5 = this.LJI;
            if (iTalkRoomInteractEmoji5 != null && (senderEmoji = iTalkRoomInteractEmoji5.getSenderEmoji()) != null) {
                this.LJIIL.add(Observable.timer(senderEmoji.getStart(), timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 42), 6)));
            }
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji6 = this.LJI;
            if (iTalkRoomInteractEmoji6 != null && (pathEmoji = iTalkRoomInteractEmoji6.getPathEmoji()) != null) {
                this.LJIIL.add(Observable.timer(pathEmoji.getStart(), timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, pathEmoji, 11), 6)));
            }
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji7 = this.LJI;
            if (iTalkRoomInteractEmoji7 != null && (receiverEmoji = iTalkRoomInteractEmoji7.getReceiverEmoji()) != null) {
                this.LJIIL.add(Observable.timer(receiverEmoji.getStart(), timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 43), 6)));
            }
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji8 = this.LJI;
            Intrinsics.checkNotNull(iTalkRoomInteractEmoji8);
            IInteractEmojiAnim receiverEmoji3 = iTalkRoomInteractEmoji8.getReceiverEmoji();
            if (receiverEmoji3 != null && receiverEmoji3.getReshape() && this.LJIIIZ) {
                CompositeDisposable compositeDisposable2 = this.LJIIL;
                ITalkRoomInteractEmoji iTalkRoomInteractEmoji9 = this.LJI;
                Intrinsics.checkNotNull(iTalkRoomInteractEmoji9);
                IInteractEmojiAnim receiverEmoji4 = iTalkRoomInteractEmoji9.getReceiverEmoji();
                Intrinsics.checkNotNull(receiverEmoji4);
                Long reshapeStart = receiverEmoji4.getReshapeStart();
                if (reshapeStart != null) {
                    jLongValue = reshapeStart.longValue();
                } else {
                    jLongValue = 0;
                }
                compositeDisposable2.add(Observable.timer(jLongValue, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 44), 6)));
            }
            if (this.LJII != null && (iTalkRoomInteractEmoji2 = this.LJI) != null && (revenueData4 = iTalkRoomInteractEmoji2.getRevenueData()) != null && (c671830QGs = revenueData4.LIZLLL) != null && c671830QGs.LIZLLL && (abstractC1895190zJCLJIIJJI = LJIIJJI(5)) != null) {
                abstractC1895190zJCLJIIJJI.start();
            }
            C0QGG c0qgg = new C0QGG();
            if (this.LIZIZ == 4) {
                str = "normal-big";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            c0qgg.LIZJ = str;
            c0qgg.LIZ = "success";
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji10 = this.LJI;
            ILiteGiftProtocol gift = null;
            if (iTalkRoomInteractEmoji10 != null && (revenueData3 = iTalkRoomInteractEmoji10.getRevenueData()) != null) {
                giftMetaInfo = revenueData3.LIZIZ;
            } else {
                giftMetaInfo = null;
            }
            c0qgg.LJ = giftMetaInfo;
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji11 = this.LJI;
            if (iTalkRoomInteractEmoji11 != null && (revenueData2 = iTalkRoomInteractEmoji11.getRevenueData()) != null && (giftMetaInfo2 = revenueData2.LIZIZ) != null) {
                gift = giftMetaInfo2.getGift();
            }
            c0qgg.LIZIZ = gift;
            C0QG7.LIZLLL(new C0QGD(c0qgg));
        }
    }

    @Override // X.InterfaceC671790QGo
    public final boolean LIZLLL(InteractAnimationController interactAnimationController) {
        Intrinsics.checkNotNullParameter(interactAnimationController, "interactAnimationController");
        if (interactAnimationController.LJIIJ(1)) {
            interactAnimationController.LIZLLL(1);
        }
        if (interactAnimationController.LJIIJ(2)) {
            interactAnimationController.LIZLLL(2);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0zE1] */
    @Override // X.InterfaceC671790QGo
    public final void LJ(InterfaceC1891990zE2 interfaceC1891990zE2) {
        if (interfaceC1891990zE2 == null) {
            return;
        }
        this.LJFF = interfaceC1891990zE2;
        final Context context = interfaceC1891990zE2.I4().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJIIJ = new InterfaceC1883490z0K(context) { // from class: X.0zE1
            public final Context LIZ;

            @Override // X.InterfaceC1883490z0K
            public final HSImageView LIZ() {
                return new HSImageView(this.LIZ);
            }

            @Override // X.InterfaceC1883490z0K
            public final void LIZIZ(HSImageView hSImageView) {
                if (hSImageView == null) {
                    return;
                }
                hSImageView.setTag(null);
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ = context;
            }
        };
    }

    public final void LJIILIIL(ITalkRoomInteractEmoji talkRoomInteractEmoji) {
        IInteractEmojiAnim receiverEmoji;
        IImageModel iImageModelDynamicImage;
        IImageModel iImageModelDynamicImage2;
        Intrinsics.checkNotNullParameter(talkRoomInteractEmoji, "talkRoomInteractEmoji");
        this.LJI = talkRoomInteractEmoji;
        IInteractEmojiAnim pathEmoji = talkRoomInteractEmoji.getPathEmoji();
        if (pathEmoji != null && (iImageModelDynamicImage2 = pathEmoji.dynamicImage()) != null && iImageModelDynamicImage2.isValid()) {
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji = this.LJI;
            Intrinsics.checkNotNull(iTalkRoomInteractEmoji);
            IInteractEmojiAnim pathEmoji2 = iTalkRoomInteractEmoji.getPathEmoji();
            Intrinsics.checkNotNull(pathEmoji2);
            IImageModel iImageModelDynamicImage3 = pathEmoji2.dynamicImage();
            Intrinsics.checkNotNull(iImageModelDynamicImage3);
            C1885770z40.LIZ(iImageModelDynamicImage3);
        }
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji2 = this.LJI;
        if (iTalkRoomInteractEmoji2 != null && (receiverEmoji = iTalkRoomInteractEmoji2.getReceiverEmoji()) != null && (iImageModelDynamicImage = receiverEmoji.dynamicImage()) != null && iImageModelDynamicImage.isValid()) {
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji3 = this.LJI;
            Intrinsics.checkNotNull(iTalkRoomInteractEmoji3);
            IInteractEmojiAnim receiverEmoji2 = iTalkRoomInteractEmoji3.getReceiverEmoji();
            Intrinsics.checkNotNull(receiverEmoji2);
            IImageModel iImageModelDynamicImage4 = receiverEmoji2.dynamicImage();
            Intrinsics.checkNotNull(iImageModelDynamicImage4);
            C1885770z40.LIZ(iImageModelDynamicImage4);
        }
    }

    public final AbstractC1895190zJC LJIIJJI(int i) {
        C671890QGy revenueData;
        C671890QGy revenueData2;
        C671890QGy revenueData3;
        C671890QGy revenueData4;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji2;
        C671890QGy revenueData5;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji3 = this.LJI;
        IInteractEmojiAnim pathEmoji = null;
        if (iTalkRoomInteractEmoji3 == null || iTalkRoomInteractEmoji3.getRevenueData() == null) {
            return null;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5 || (iTalkRoomInteractEmoji = this.LJI) == null || iTalkRoomInteractEmoji.getRevenueData() == null || (iTalkRoomInteractEmoji2 = this.LJI) == null || iTalkRoomInteractEmoji2.getPathEmoji() == null || this.LJFF == null || this.LJIIJ == null) {
                            return null;
                        }
                        ITalkRoomInteractEmoji iTalkRoomInteractEmoji4 = this.LJI;
                        if (iTalkRoomInteractEmoji4 != null) {
                            revenueData5 = iTalkRoomInteractEmoji4.getRevenueData();
                        } else {
                            revenueData5 = null;
                        }
                        Intrinsics.checkNotNull(revenueData5);
                        ITalkRoomInteractEmoji iTalkRoomInteractEmoji5 = this.LJI;
                        if (iTalkRoomInteractEmoji5 != null) {
                            pathEmoji = iTalkRoomInteractEmoji5.getPathEmoji();
                        }
                        Intrinsics.checkNotNull(pathEmoji);
                        GiftTrayInfo giftTrayInfo = this.LJII;
                        InterfaceC1891990zE2 interfaceC1891990zE2 = this.LJFF;
                        Intrinsics.checkNotNull(interfaceC1891990zE2);
                        C1891980zE1 c1891980zE1 = this.LJIIJ;
                        Intrinsics.checkNotNull(c1891980zE1);
                        return new C1891900zDt(revenueData5, pathEmoji, giftTrayInfo, interfaceC1891990zE2, c1891980zE1);
                    }
                    ITalkRoomInteractEmoji iTalkRoomInteractEmoji6 = this.LJI;
                    if (iTalkRoomInteractEmoji6 != null) {
                        revenueData4 = iTalkRoomInteractEmoji6.getRevenueData();
                    } else {
                        revenueData4 = null;
                    }
                    Intrinsics.checkNotNull(revenueData4);
                    InterfaceC1891990zE2 interfaceC1891990zE22 = this.LJFF;
                    Intrinsics.checkNotNull(interfaceC1891990zE22);
                    ITalkRoomInteractEmoji iTalkRoomInteractEmoji7 = this.LJI;
                    if (iTalkRoomInteractEmoji7 != null) {
                        pathEmoji = iTalkRoomInteractEmoji7.getReceiverEmoji();
                    }
                    Intrinsics.checkNotNull(pathEmoji);
                    C1891980zE1 c1891980zE12 = this.LJIIJ;
                    Intrinsics.checkNotNull(c1891980zE12);
                    return new C1891890zDs(revenueData4, this, interfaceC1891990zE22, pathEmoji, c1891980zE12, this.LJIIJJI, this.LJIIIZ, this.LIZ, this.LIZIZ, false, new InteractFlyMicAnimationTask$buildTasklet$4(this));
                }
                ITalkRoomInteractEmoji iTalkRoomInteractEmoji8 = this.LJI;
                if (iTalkRoomInteractEmoji8 != null) {
                    revenueData3 = iTalkRoomInteractEmoji8.getRevenueData();
                } else {
                    revenueData3 = null;
                }
                Intrinsics.checkNotNull(revenueData3);
                InterfaceC1891990zE2 interfaceC1891990zE23 = this.LJFF;
                Intrinsics.checkNotNull(interfaceC1891990zE23);
                ITalkRoomInteractEmoji iTalkRoomInteractEmoji9 = this.LJI;
                if (iTalkRoomInteractEmoji9 != null) {
                    pathEmoji = iTalkRoomInteractEmoji9.getSenderEmoji();
                }
                Intrinsics.checkNotNull(pathEmoji);
                C1891980zE1 c1891980zE13 = this.LJIIJ;
                Intrinsics.checkNotNull(c1891980zE13);
                return new WebPAnimationTasklet(revenueData3, this, interfaceC1891990zE23, pathEmoji, c1891980zE13, new InteractFlyMicAnimationTask$buildTasklet$3(this));
            }
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji10 = this.LJI;
            if (iTalkRoomInteractEmoji10 != null) {
                revenueData2 = iTalkRoomInteractEmoji10.getRevenueData();
            } else {
                revenueData2 = null;
            }
            Intrinsics.checkNotNull(revenueData2);
            InterfaceC1891990zE2 interfaceC1891990zE24 = this.LJFF;
            Intrinsics.checkNotNull(interfaceC1891990zE24);
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji11 = this.LJI;
            if (iTalkRoomInteractEmoji11 != null) {
                pathEmoji = iTalkRoomInteractEmoji11.getPathEmoji();
            }
            Intrinsics.checkNotNull(pathEmoji);
            C1891980zE1 c1891980zE14 = this.LJIIJ;
            Intrinsics.checkNotNull(c1891980zE14);
            return new PathEffectAnimationTasklet(revenueData2, this, interfaceC1891990zE24, pathEmoji, c1891980zE14, this.LJIIJJI, new InteractFlyMicAnimationTask$buildTasklet$2(this));
        }
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji12 = this.LJI;
        if (iTalkRoomInteractEmoji12 != null) {
            revenueData = iTalkRoomInteractEmoji12.getRevenueData();
        } else {
            revenueData = null;
        }
        Intrinsics.checkNotNull(revenueData);
        InterfaceC1891990zE2 interfaceC1891990zE25 = this.LJFF;
        Intrinsics.checkNotNull(interfaceC1891990zE25);
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji13 = this.LJI;
        if (iTalkRoomInteractEmoji13 != null) {
            pathEmoji = iTalkRoomInteractEmoji13.getPathEmoji();
        }
        Intrinsics.checkNotNull(pathEmoji);
        C1891980zE1 c1891980zE15 = this.LJIIJ;
        Intrinsics.checkNotNull(c1891980zE15);
        return new IconMoveAnimationTasklet(revenueData, this, interfaceC1891990zE25, pathEmoji, c1891980zE15, this.LJIIJJI, new InteractFlyMicAnimationTask$buildTasklet$1(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractFlyMicAnimationTask(String taskId, int i) {
        super(taskId, i);
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LIZLLL = "";
        this.LJ = new ArrayList();
        this.LJIIJJI = new LinkedHashMap();
        this.LJIIL = new CompositeDisposable();
        this.LJIILIIL = new LinkedHashSet();
        this.LJIILJJIL = new LinkedHashSet();
    }

    public final void LJIIL(InterfaceC1895210zJE interfaceC1895210zJE, boolean z) {
        int i;
        int i2;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji;
        C671890QGy revenueData;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji2;
        C671890QGy revenueData2;
        if (z) {
            if (this.LJIILIIL.size() == 0 && this.LJIILJJIL.size() == 0 && (iTalkRoomInteractEmoji2 = this.LJI) != null && (revenueData2 = iTalkRoomInteractEmoji2.getRevenueData()) != null) {
                C0QHI c0qhi = revenueData2.LIZ;
                if (c0qhi != null) {
                    c0qhi.LIZJ(revenueData2.LIZIZ, TaskState.START);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTaskletStart.GiftInfo:");
                sb.append(revenueData2.LIZIZ);
                ALogger.i("InteractAnimation.InteractFlyMicAnimationTask", StringBuilderCache.release(sb));
            }
            this.LJIILIIL.add(interfaceC1895210zJE);
            return;
        }
        this.LJIILIIL.remove(interfaceC1895210zJE);
        this.LJIILJJIL.add(interfaceC1895210zJE);
        if (this.LJIILIIL.size() != 0) {
            return;
        }
        int size = this.LJIILJJIL.size();
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji3 = this.LJI;
        IInteractEmojiAnim senderEmoji = null;
        if (iTalkRoomInteractEmoji3 != null) {
            senderEmoji = iTalkRoomInteractEmoji3.getSenderEmoji();
        }
        int i3 = 1;
        if (senderEmoji != null) {
            i = 1;
        } else {
            i = 0;
        }
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji4 = this.LJI;
        if (iTalkRoomInteractEmoji4 != null && iTalkRoomInteractEmoji4.getPathEmoji() != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i4 = i + i2;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji5 = this.LJI;
        if (iTalkRoomInteractEmoji5 == null || iTalkRoomInteractEmoji5.getReceiverEmoji() == null) {
            i3 = 0;
        }
        if (size != i4 + i3 || (iTalkRoomInteractEmoji = this.LJI) == null || (revenueData = iTalkRoomInteractEmoji.getRevenueData()) == null) {
            return;
        }
        C0QHI c0qhi2 = revenueData.LIZ;
        if (c0qhi2 != null) {
            c0qhi2.LIZJ(revenueData.LIZIZ, TaskState.COMPLETE);
        }
        LJI(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onTaskletStop#GiftInfo:");
        sb2.append(revenueData.LIZIZ);
        ALogger.i("InteractAnimation.InteractFlyMicAnimationTask", StringBuilderCache.release(sb2));
    }
}
