package com.bytedance.android.live.liveinteract.animation.glflymic;

import X.AbstractC1895050zIy;
import X.AbstractC1895190zJC;
import X.C0Q6W;
import X.C0QHI;
import X.C671890QGy;
import X.InterfaceC1891990zE2;
import X.InterfaceC1895210zJE;
import Y.AConsumerS124S0100000_37;
import com.bytedance.android.live.core.gl.layer.AnimationLayer;
import com.bytedance.android.live.core.gl.layer.AnimationLayers;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TaskState;
import com.bytedance.android.livesdk.config.InteractGiftEmojiConfig;
import com.bytedance.memoryx.StringBuilderCache;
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
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes32.dex */
public final class GLFlyMicAnimationTask extends AbstractC1895050zIy {
    public InterfaceC1891990zE2 LIZLLL;
    public ITalkRoomInteractEmoji LJ;
    public final Map<String, Integer> LJFF;
    public boolean LJI;
    public final CompositeDisposable LJII;
    public final List<String> LJIIIIZZ;
    public final Set<InterfaceC1895210zJE> LJIIIZ;
    public final Set<InterfaceC1895210zJE> LJIIJ;

    @Override // X.InterfaceC671790QGo
    public final int LIZ() {
        return 3;
    }

    @Override // X.InterfaceC671790QGo
    public final void LIZJ() {
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC671790QGo
    public final String getToUserId() {
        return "";
    }

    @Override // X.InterfaceC671790QGo
    public final long LIZIZ() {
        return ((InteractGiftEmojiConfig) C0Q6W.H1.getValue(null, C0Q6W.LIZ[369])).getThrottle();
    }

    @Override // X.InterfaceC671790QGo
    public final void recycle() {
        IInteractEmojiAnim receiverEmoji;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji = this.LJ;
        if (iTalkRoomInteractEmoji != null && (receiverEmoji = iTalkRoomInteractEmoji.getReceiverEmoji()) != null) {
            receiverEmoji.getSoundUrl();
        }
        Iterator it = CollectionsKt___CollectionsKt.toList(this.LJIIIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1895210zJE) it.next()).stop();
        }
        this.LJIIIZ.clear();
        this.LJII.dispose();
        this.LIZJ.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC671790QGo
    public final void startAnimation() {
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji;
        IInteractEmojiAnim receiverEmoji;
        IInteractEmojiAnim pathEmoji;
        IInteractEmojiAnim senderEmoji;
        int timeOffset;
        int timeOffset2;
        IInteractEmojiAnim receiverEmoji2;
        IInteractEmojiAnim pathEmoji2;
        if (this.LIZLLL != null && (iTalkRoomInteractEmoji = this.LJ) != null) {
            int type = 1;
            if (iTalkRoomInteractEmoji.getRevenueData() != null && (!r0.LIZLLL.LIZIZ.isEmpty())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startAnimation: ");
                sb.append(this.LJ);
                ALogger.d("InteractAnimation.GLFlyMicAnimationTask", StringBuilderCache.release(sb));
                ((LinkedHashMap) this.LJFF).clear();
                if (((ArrayList) this.LJIIIIZZ).size() > 1) {
                    ITalkRoomInteractEmoji iTalkRoomInteractEmoji2 = this.LJ;
                    if (iTalkRoomInteractEmoji2 != null && (pathEmoji2 = iTalkRoomInteractEmoji2.getPathEmoji()) != null) {
                        timeOffset = pathEmoji2.getTimeOffset();
                    } else {
                        timeOffset = 0;
                    }
                    ITalkRoomInteractEmoji iTalkRoomInteractEmoji3 = this.LJ;
                    if (iTalkRoomInteractEmoji3 != null && (receiverEmoji2 = iTalkRoomInteractEmoji3.getReceiverEmoji()) != null) {
                        timeOffset2 = receiverEmoji2.getTimeOffset();
                    } else {
                        timeOffset2 = 0;
                    }
                    int iMax = Math.max(timeOffset, timeOffset2);
                    Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
                    while (it.hasNext()) {
                        this.LJFF.put(it.next(), Integer.valueOf(RangesKt___RangesKt.random(new IntRange(0, iMax), Random.Default)));
                    }
                }
                ITalkRoomInteractEmoji iTalkRoomInteractEmoji4 = this.LJ;
                if (iTalkRoomInteractEmoji4 != null && (senderEmoji = iTalkRoomInteractEmoji4.getSenderEmoji()) != null) {
                    AbstractC1895190zJC abstractC1895190zJCLJIIJJI = LJIIJJI(3);
                    if (abstractC1895190zJCLJIIJJI != null) {
                        abstractC1895190zJCLJIIJJI.LIZ();
                    }
                    this.LJII.add(Observable.timer(senderEmoji.getStart(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(abstractC1895190zJCLJIIJJI, 47), 8)));
                }
                ITalkRoomInteractEmoji iTalkRoomInteractEmoji5 = this.LJ;
                if (iTalkRoomInteractEmoji5 != null && (pathEmoji = iTalkRoomInteractEmoji5.getPathEmoji()) != null) {
                    if (pathEmoji.getType() != 0) {
                        type = pathEmoji.getType();
                    }
                    AbstractC1895190zJC abstractC1895190zJCLJIIJJI2 = LJIIJJI(type);
                    if (abstractC1895190zJCLJIIJJI2 != null) {
                        abstractC1895190zJCLJIIJJI2.LIZ();
                    }
                    this.LJII.add(Observable.timer(pathEmoji.getStart(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(abstractC1895190zJCLJIIJJI2, 48), 8)));
                }
                ITalkRoomInteractEmoji iTalkRoomInteractEmoji6 = this.LJ;
                if (iTalkRoomInteractEmoji6 != null && (receiverEmoji = iTalkRoomInteractEmoji6.getReceiverEmoji()) != null) {
                    AbstractC1895190zJC abstractC1895190zJCLJIIJJI3 = LJIIJJI(4);
                    if (abstractC1895190zJCLJIIJJI3 != null) {
                        abstractC1895190zJCLJIIJJI3.LIZ();
                    }
                    this.LJII.add(Observable.timer(receiverEmoji.getStart(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(abstractC1895190zJCLJIIJJI3, 49), 8)));
                }
            }
        }
    }

    @Override // X.InterfaceC671790QGo
    public final void LJ(InterfaceC1891990zE2 interfaceC1891990zE2) {
        if (interfaceC1891990zE2 == null) {
            return;
        }
        this.LIZLLL = interfaceC1891990zE2;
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

    public final AbstractC1895190zJC LJIIJJI(int i) {
        C671890QGy revenueData;
        IInteractEmojiAnim pathEmoji;
        AnimationLayers animationLayersEg;
        C671890QGy revenueData2;
        IInteractEmojiAnim pathEmoji2;
        AnimationLayers animationLayersEg2;
        C671890QGy revenueData3;
        IInteractEmojiAnim senderEmoji;
        AnimationLayers animationLayersEg3;
        C671890QGy revenueData4;
        IInteractEmojiAnim receiverEmoji;
        AnimationLayers animationLayersEg4;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji = this.LJ;
        AnimationLayer frontendLayer = null;
        if (iTalkRoomInteractEmoji == null || iTalkRoomInteractEmoji.getRevenueData() == null) {
            return null;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    ITalkRoomInteractEmoji iTalkRoomInteractEmoji2 = this.LJ;
                    if (iTalkRoomInteractEmoji2 != null) {
                        revenueData4 = iTalkRoomInteractEmoji2.getRevenueData();
                    } else {
                        revenueData4 = null;
                    }
                    Intrinsics.checkNotNull(revenueData4);
                    ITalkRoomInteractEmoji iTalkRoomInteractEmoji3 = this.LJ;
                    if (iTalkRoomInteractEmoji3 != null) {
                        receiverEmoji = iTalkRoomInteractEmoji3.getReceiverEmoji();
                    } else {
                        receiverEmoji = null;
                    }
                    Intrinsics.checkNotNull(receiverEmoji);
                    InterfaceC1891990zE2 interfaceC1891990zE2 = this.LIZLLL;
                    if (interfaceC1891990zE2 != null && (animationLayersEg4 = interfaceC1891990zE2.Eg()) != null) {
                        frontendLayer = animationLayersEg4.getFrontendLayer();
                    }
                    return new GLMicSeatAnimationTasklet(revenueData4, receiverEmoji, frontendLayer, this.LIZLLL, this.LJFF, this.LIZ, this.LIZIZ, this.LJI, new GLFlyMicAnimationTask$buildTasklet$4(this));
                }
                ITalkRoomInteractEmoji iTalkRoomInteractEmoji4 = this.LJ;
                if (iTalkRoomInteractEmoji4 != null) {
                    revenueData3 = iTalkRoomInteractEmoji4.getRevenueData();
                } else {
                    revenueData3 = null;
                }
                Intrinsics.checkNotNull(revenueData3);
                ITalkRoomInteractEmoji iTalkRoomInteractEmoji5 = this.LJ;
                if (iTalkRoomInteractEmoji5 != null) {
                    senderEmoji = iTalkRoomInteractEmoji5.getSenderEmoji();
                } else {
                    senderEmoji = null;
                }
                Intrinsics.checkNotNull(senderEmoji);
                InterfaceC1891990zE2 interfaceC1891990zE22 = this.LIZLLL;
                if (interfaceC1891990zE22 != null && (animationLayersEg3 = interfaceC1891990zE22.Eg()) != null) {
                    frontendLayer = animationLayersEg3.getFrontendLayer();
                }
                return new GLWebPAnimationTasklet(revenueData3, senderEmoji, frontendLayer, this.LIZLLL, new GLFlyMicAnimationTask$buildTasklet$3(this));
            }
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji6 = this.LJ;
            if (iTalkRoomInteractEmoji6 != null) {
                revenueData2 = iTalkRoomInteractEmoji6.getRevenueData();
            } else {
                revenueData2 = null;
            }
            Intrinsics.checkNotNull(revenueData2);
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji7 = this.LJ;
            if (iTalkRoomInteractEmoji7 != null) {
                pathEmoji2 = iTalkRoomInteractEmoji7.getPathEmoji();
            } else {
                pathEmoji2 = null;
            }
            Intrinsics.checkNotNull(pathEmoji2);
            InterfaceC1891990zE2 interfaceC1891990zE23 = this.LIZLLL;
            if (interfaceC1891990zE23 != null && (animationLayersEg2 = interfaceC1891990zE23.Eg()) != null) {
                frontendLayer = animationLayersEg2.getFrontendLayer();
            }
            return new GLPathAnimationTasklet(revenueData2, pathEmoji2, frontendLayer, this.LIZLLL, this.LJFF, new GLFlyMicAnimationTask$buildTasklet$2(this));
        }
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji8 = this.LJ;
        if (iTalkRoomInteractEmoji8 != null) {
            revenueData = iTalkRoomInteractEmoji8.getRevenueData();
        } else {
            revenueData = null;
        }
        Intrinsics.checkNotNull(revenueData);
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji9 = this.LJ;
        if (iTalkRoomInteractEmoji9 != null) {
            pathEmoji = iTalkRoomInteractEmoji9.getPathEmoji();
        } else {
            pathEmoji = null;
        }
        Intrinsics.checkNotNull(pathEmoji);
        InterfaceC1891990zE2 interfaceC1891990zE24 = this.LIZLLL;
        if (interfaceC1891990zE24 != null && (animationLayersEg = interfaceC1891990zE24.Eg()) != null) {
            frontendLayer = animationLayersEg.getFrontendLayer();
        }
        return new GLIconMoveAnimationTasklet(revenueData, pathEmoji, frontendLayer, this.LIZLLL, this.LJFF, new GLFlyMicAnimationTask$buildTasklet$1(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLFlyMicAnimationTask(String taskId, int i) {
        super(taskId, i);
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LJFF = new LinkedHashMap();
        this.LJII = new CompositeDisposable();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new LinkedHashSet();
        this.LJIIJ = new LinkedHashSet();
    }

    public final void LJIIL(InterfaceC1895210zJE interfaceC1895210zJE, boolean z) {
        int i;
        int i2;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji;
        C671890QGy revenueData;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji2;
        C671890QGy revenueData2;
        if (z) {
            if (this.LJIIIZ.size() == 0 && this.LJIIJ.size() == 0 && (iTalkRoomInteractEmoji2 = this.LJ) != null && (revenueData2 = iTalkRoomInteractEmoji2.getRevenueData()) != null) {
                C0QHI c0qhi = revenueData2.LIZ;
                if (c0qhi != null) {
                    c0qhi.LIZJ(revenueData2.LIZIZ, TaskState.START);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTaskletStart.GiftInfo:");
                sb.append(revenueData2.LIZIZ);
                ALogger.i("InteractAnimation.InteractFlyMicAnimationTask", StringBuilderCache.release(sb));
            }
            this.LJIIIZ.add(interfaceC1895210zJE);
            return;
        }
        this.LJIIIZ.remove(interfaceC1895210zJE);
        this.LJIIJ.add(interfaceC1895210zJE);
        if (this.LJIIIZ.size() != 0) {
            return;
        }
        int size = this.LJIIJ.size();
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji3 = this.LJ;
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
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji4 = this.LJ;
        if (iTalkRoomInteractEmoji4 != null && iTalkRoomInteractEmoji4.getPathEmoji() != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i4 = i + i2;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji5 = this.LJ;
        if (iTalkRoomInteractEmoji5 == null || iTalkRoomInteractEmoji5.getReceiverEmoji() == null) {
            i3 = 0;
        }
        if (size != i4 + i3 || (iTalkRoomInteractEmoji = this.LJ) == null || (revenueData = iTalkRoomInteractEmoji.getRevenueData()) == null) {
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
