package X;

import com.bytedance.android.live.liveinteract.animation.InteractFlyMicAnimationTask;
import com.bytedance.android.live.liveinteract.animation.glflymic.GLFlyMicAnimationTask;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671750QGk {
    public final C0QGU LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final List<String> LIZLLL;
    public Object LJ;
    public int LJFF;
    public final ArrayList<InterfaceC1895150zJ8> LJI;
    public final int LJII;
    public GiftTrayInfo LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        C1895010zIu c1895010zIu;
        ArrayList arrayList = new ArrayList();
        int i = this.LJII;
        if (1 <= i) {
            int i2 = 1;
            while (true) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LIZ);
                sb.append(this.LJFF);
                C0QGU c0qgu = this.LIZ;
                c0qgu.LIZLLL++;
                sb.append(c0qgu.LIZLLL);
                String strRelease = StringBuilderCache.release(sb);
                int i3 = this.LJFF;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                c1895010zIu = null;
                            } else if (C0Q6W.LLFFF() && C0Q6W.LJIIIIZZ()) {
                                GLFlyMicAnimationTask gLFlyMicAnimationTask = new GLFlyMicAnimationTask(strRelease, this.LJFF);
                                List<String> toUserIDs = this.LIZLLL;
                                Intrinsics.checkNotNullParameter(toUserIDs, "toUserIDs");
                                ((ArrayList) gLFlyMicAnimationTask.LJIIIIZZ).clear();
                                ((ArrayList) gLFlyMicAnimationTask.LJIIIIZZ).addAll(toUserIDs);
                                Intrinsics.checkNotNullParameter(this.LIZIZ, "from");
                                gLFlyMicAnimationTask.LJI = true;
                                Object obj = this.LJ;
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji");
                                ITalkRoomInteractEmoji talkRoomInteractEmoji = (ITalkRoomInteractEmoji) obj;
                                Intrinsics.checkNotNullParameter(talkRoomInteractEmoji, "talkRoomInteractEmoji");
                                gLFlyMicAnimationTask.LJ = talkRoomInteractEmoji;
                                c1895010zIu = gLFlyMicAnimationTask;
                            } else {
                                InteractFlyMicAnimationTask interactFlyMicAnimationTask = new InteractFlyMicAnimationTask(strRelease, 3);
                                List<String> toUserIDs2 = this.LIZLLL;
                                Intrinsics.checkNotNullParameter(toUserIDs2, "toUserIDs");
                                ((ArrayList) interactFlyMicAnimationTask.LJ).clear();
                                ((ArrayList) interactFlyMicAnimationTask.LJ).addAll(toUserIDs2);
                                Intrinsics.checkNotNullParameter(this.LIZIZ, "from");
                                interactFlyMicAnimationTask.LJIIIZ = true;
                                GiftTrayInfo giftTrayInfo = this.LJIIIIZZ;
                                if (giftTrayInfo != null) {
                                    interactFlyMicAnimationTask.LJII = giftTrayInfo;
                                }
                                Object obj2 = this.LJ;
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji");
                                interactFlyMicAnimationTask.LJIILIIL((ITalkRoomInteractEmoji) obj2);
                                c1895010zIu = interactFlyMicAnimationTask;
                            }
                        } else if (C0Q6W.LLFFF() && C0Q6W.LJIIIIZZ()) {
                            GLFlyMicAnimationTask gLFlyMicAnimationTask2 = new GLFlyMicAnimationTask(strRelease, this.LJFF);
                            List<String> toUserIDs3 = this.LIZLLL;
                            Intrinsics.checkNotNullParameter(toUserIDs3, "toUserIDs");
                            ((ArrayList) gLFlyMicAnimationTask2.LJIIIIZZ).clear();
                            ((ArrayList) gLFlyMicAnimationTask2.LJIIIIZZ).addAll(toUserIDs3);
                            Intrinsics.checkNotNullParameter(this.LIZIZ, "from");
                            Object obj3 = this.LJ;
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji");
                            ITalkRoomInteractEmoji talkRoomInteractEmoji2 = (ITalkRoomInteractEmoji) obj3;
                            Intrinsics.checkNotNullParameter(talkRoomInteractEmoji2, "talkRoomInteractEmoji");
                            gLFlyMicAnimationTask2.LJ = talkRoomInteractEmoji2;
                            c1895010zIu = gLFlyMicAnimationTask2;
                        } else {
                            InteractFlyMicAnimationTask interactFlyMicAnimationTask2 = new InteractFlyMicAnimationTask(strRelease, this.LJFF);
                            List<String> toUserIDs4 = this.LIZLLL;
                            Intrinsics.checkNotNullParameter(toUserIDs4, "toUserIDs");
                            ((ArrayList) interactFlyMicAnimationTask2.LJ).clear();
                            ((ArrayList) interactFlyMicAnimationTask2.LJ).addAll(toUserIDs4);
                            Intrinsics.checkNotNullParameter(this.LIZIZ, "from");
                            GiftTrayInfo giftTrayInfo2 = this.LJIIIIZZ;
                            if (giftTrayInfo2 != null) {
                                interactFlyMicAnimationTask2.LJII = giftTrayInfo2;
                            }
                            Object obj4 = this.LJ;
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji");
                            interactFlyMicAnimationTask2.LJIILIIL((ITalkRoomInteractEmoji) obj4);
                            c1895010zIu = interactFlyMicAnimationTask2;
                        }
                    } else {
                        C1895020zIv c1895020zIv = new C1895020zIv(strRelease, this.LJFF);
                        String to = this.LIZJ;
                        Intrinsics.checkNotNullParameter(to, "to");
                        c1895020zIv.LJIIJ = to;
                        String from = this.LIZIZ;
                        Intrinsics.checkNotNullParameter(from, "from");
                        c1895020zIv.LJIIIZ = from;
                        Object obj5 = this.LJ;
                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex");
                        ITalkRoomDynamicEmojiFlex talkRoomDynamicEmoji = (ITalkRoomDynamicEmojiFlex) obj5;
                        Intrinsics.checkNotNullParameter(talkRoomDynamicEmoji, "talkRoomDynamicEmoji");
                        c1895020zIv.LJIIJJI = talkRoomDynamicEmoji;
                        c1895010zIu = c1895020zIv;
                    }
                } else {
                    C1895010zIu c1895010zIu2 = new C1895010zIu(strRelease, this.LJFF);
                    String from2 = this.LIZIZ;
                    Intrinsics.checkNotNullParameter(from2, "from");
                    c1895010zIu2.LJII = from2;
                    String to2 = this.LIZJ;
                    Intrinsics.checkNotNullParameter(to2, "to");
                    c1895010zIu2.LJIIIIZZ = to2;
                    Object obj6 = this.LJ;
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex");
                    ITalkRoomDynamicEmojiFlex talkRoomDynamicEmoji2 = (ITalkRoomDynamicEmojiFlex) obj6;
                    Intrinsics.checkNotNullParameter(talkRoomDynamicEmoji2, "talkRoomDynamicEmoji");
                    c1895010zIu2.LJIIIZ = talkRoomDynamicEmoji2;
                    c1895010zIu = c1895010zIu2;
                }
                Iterator<InterfaceC1895150zJ8> it = this.LJI.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC1895150zJ8 next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    InterfaceC1895150zJ8 interfaceC1895150zJ8 = next;
                    if (c1895010zIu != null) {
                        c1895010zIu.LJFF(interfaceC1895150zJ8);
                    }
                }
                this.LJI.clear();
                if (c1895010zIu != null) {
                    C0QGU c0qgu2 = this.LIZ;
                    c0qgu2.getClass();
                    c1895010zIu.LJ(c0qgu2.LIZJ);
                    c0qgu2.LIZIZ.LIZIZ(c1895010zIu);
                }
                arrayList.add(c1895010zIu);
                if (i2 != i) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public C671750QGk(C0QGU interactAnimation) {
        Intrinsics.checkNotNullParameter(interactAnimation, "interactAnimation");
        this.LIZ = interactAnimation;
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = new ArrayList();
        this.LJFF = 3;
        this.LJI = new ArrayList<>();
        this.LJII = 1;
    }
}
