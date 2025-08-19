package com.bytedance.android.live.ktv.common.music.control;

import X.C652010Pb2;
import X.C652410Pbg;
import X.InterfaceC652430Pbi;
import X.InterfaceC652440Pbj;
import X.InterfaceC652450Pbk;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.music.control.BaseMusicControlNode;
import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.CutMusicControlNode;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvMusicControlManager implements InterfaceC652430Pbi {
    public static final Lazy<KtvMusicControlManager> LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS312S0000000_15.get$arr$(61));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(KtvMusicControlManager$callbackMap$2.INSTANCE);
    public final MusicControlChain LIZIZ;
    public Function1<? super IMusicControlNode, Unit> LIZJ;

    public final Map<IMusicControlNode, List<InterfaceC652450Pbk>> LJFF() {
        return (Map) this.LIZ.getValue();
    }

    public KtvMusicControlManager() {
        MusicControlChain musicControlChain = new MusicControlChain(this);
        this.LIZIZ = musicControlChain;
        musicControlChain.LIZ(IMusicControlNode.OperationType.ADD_MUSIC, new InterfaceC652440Pbj() { // from class: X.0Pbd
            @Override // X.InterfaceC652440Pbj
            public final boolean LIZ(IMusicControlNode node, CopyOnWriteArrayList<IMusicControlNode> waitingList, CopyOnWriteArrayList<IMusicControlNode> runningList) {
                Long lValueOf;
                Long lValueOf2;
                KtvMusic music;
                KtvMusic music2;
                Long lValueOf3;
                Long lValueOf4;
                KtvMusic music3;
                KtvMusic music4;
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(waitingList, "waitingList");
                Intrinsics.checkNotNullParameter(runningList, "runningList");
                boolean z = false;
                if (runningList.isEmpty()) {
                    return false;
                }
                if (!(runningList.get(0) instanceof C652340PbZ) || !(node instanceof C652340PbZ)) {
                    return true;
                }
                int size = runningList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    IMusicControlNode iMusicControlNode = runningList.get(i);
                    if (iMusicControlNode instanceof C652340PbZ) {
                        MusicPanel musicPanel = ((BaseMusicControlNode) iMusicControlNode).LIZ;
                        if (musicPanel != null && (music4 = musicPanel.getMusic()) != null) {
                            lValueOf3 = Long.valueOf(music4.getId());
                        } else {
                            lValueOf3 = null;
                        }
                        MusicPanel musicPanel2 = ((BaseMusicControlNode) node).LIZ;
                        if (musicPanel2 != null && (music3 = musicPanel2.getMusic()) != null) {
                            lValueOf4 = Long.valueOf(music3.getId());
                        } else {
                            lValueOf4 = null;
                        }
                        if (Intrinsics.areEqual(lValueOf3, lValueOf4)) {
                            waitingList.remove(node);
                            z = true;
                            break;
                        }
                    }
                    i++;
                }
                if (!waitingList.isEmpty()) {
                    Iterator<IMusicControlNode> it = waitingList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        IMusicControlNode next = it.next();
                        if (next instanceof C652340PbZ) {
                            MusicPanel musicPanel3 = ((BaseMusicControlNode) next).LIZ;
                            if (musicPanel3 != null && (music2 = musicPanel3.getMusic()) != null) {
                                lValueOf = Long.valueOf(music2.getId());
                            } else {
                                lValueOf = null;
                            }
                            MusicPanel musicPanel4 = ((BaseMusicControlNode) node).LIZ;
                            if (musicPanel4 != null && (music = musicPanel4.getMusic()) != null) {
                                lValueOf2 = Long.valueOf(music.getId());
                            } else {
                                lValueOf2 = null;
                            }
                            if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                                waitingList.remove(node);
                            }
                        }
                    }
                }
                return z;
            }
        });
        musicControlChain.LIZ(IMusicControlNode.OperationType.CUT_MUSIC, new InterfaceC652440Pbj() { // from class: X.0Pbe
            public final boolean LIZ = ((Boolean) C668970Q5s.LLJJI.getValue(null, C668970Q5s.LIZ[138])).booleanValue();

            @Override // X.InterfaceC652440Pbj
            public final boolean LIZ(IMusicControlNode node, CopyOnWriteArrayList<IMusicControlNode> waitingList, CopyOnWriteArrayList<IMusicControlNode> runningList) {
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(waitingList, "waitingList");
                Intrinsics.checkNotNullParameter(runningList, "runningList");
                boolean z = true;
                boolean z2 = !runningList.isEmpty();
                Iterator<IMusicControlNode> it = runningList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    IMusicControlNode next = it.next();
                    if (next instanceof C652360Pbb) {
                        if (next == null) {
                            break;
                        }
                    }
                }
                z = false;
                if (this.LIZ) {
                    return z;
                }
                return z2;
            }
        });
        musicControlChain.LIZ(IMusicControlNode.OperationType.PAUSE_MUSIC, new InterfaceC652440Pbj() { // from class: X.0Pbf
            public final boolean LIZ = ((Boolean) C668970Q5s.LLJJI.getValue(null, C668970Q5s.LIZ[138])).booleanValue();

            @Override // X.InterfaceC652440Pbj
            public final boolean LIZ(IMusicControlNode node, CopyOnWriteArrayList<IMusicControlNode> waitingList, CopyOnWriteArrayList<IMusicControlNode> runningList) {
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(waitingList, "waitingList");
                Intrinsics.checkNotNullParameter(runningList, "runningList");
                boolean z = true;
                boolean z2 = !runningList.isEmpty();
                Iterator<IMusicControlNode> it = runningList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    IMusicControlNode next = it.next();
                    if (next instanceof C652370Pbc) {
                        if (next == null) {
                            break;
                        }
                    }
                }
                z = false;
                if (this.LIZ) {
                    return z;
                }
                return z2;
            }
        });
    }

    public final void LJ() {
        LJFF().clear();
        MusicControlChain musicControlChain = this.LIZIZ;
        musicControlChain.LIZLLL().clear();
        Iterator<IMusicControlNode> it = musicControlChain.LIZJ().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            IMusicControlNode next = it.next();
            next.LIZ();
            musicControlChain.LIZJ().remove(next);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicControlChain#clear，");
        sb.append(musicControlChain.LIZJ().size());
        C652010Pb2.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC652430Pbi
    public final void LIZIZ(IMusicControlNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNodeProcessOverTime ;; node == ");
        sb.append(node.getClass());
        ALogger.i("KtvMusicControlManager", StringBuilderCache.release(sb));
        LJFF().remove(node);
        this.LIZIZ.LJFF(node);
    }

    public final void LIZLLL(CutMusicControlNode node, InterfaceC652450Pbk interfaceC652450Pbk) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (interfaceC652450Pbk != null) {
            LJI(node, interfaceC652450Pbk);
        }
        this.LIZIZ.LIZIZ(node);
        Function1<? super IMusicControlNode, Unit> function1 = this.LIZJ;
        if (function1 != null) {
            function1.invoke(node);
        }
    }

    public final void LJI(BaseMusicControlNode node, InterfaceC652450Pbk callback) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<InterfaceC652450Pbk> arrayList = LJFF().get(node);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(callback);
        LJFF().put(node, arrayList);
    }

    @Override // X.InterfaceC652430Pbi
    public final void LIZJ(C652410Pbg result, IMusicControlNode node) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(node, "node");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNodeProcessFail ;; mId == ");
        sb.append(result.LIZIZ.getMusic().getId());
        ALogger.i("KtvMusicControlManager", StringBuilderCache.release(sb));
        this.LIZIZ.LJFF(node);
        if (LJFF().isEmpty()) {
            return;
        }
        List<InterfaceC652450Pbk> list = LJFF().get(node);
        if (list != null && !list.isEmpty()) {
            Iterator<InterfaceC652450Pbk> it = list.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(result);
            }
            LJFF().remove(node);
            return;
        }
        LJFF().remove(node);
    }

    @Override // X.InterfaceC652430Pbi
    public final void LIZ(C652410Pbg result, BaseMusicControlNode node) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(node, "node");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNodeProcessSuccess ;; mId == ");
        sb.append(result.LIZIZ.getMusic().getId());
        sb.append(" ;; name == ");
        sb.append(result.LIZIZ.getMusic().getTitle());
        sb.append(" ;; node == ");
        sb.append(node);
        ALogger.i("KtvMusicControlManager", StringBuilderCache.release(sb));
        this.LIZIZ.LJFF(node);
        if (LJFF().isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onNodeProcessSuccess ;; callbackMap.isEmpty() ;; name == ");
            sb2.append(result.LIZIZ.getMusic().getTitle());
            ALogger.i("KtvMusicControlManager", StringBuilderCache.release(sb2));
            return;
        }
        List<InterfaceC652450Pbk> list = LJFF().get(node);
        if (list != null && !list.isEmpty()) {
            Iterator<InterfaceC652450Pbk> it = list.iterator();
            while (it.hasNext()) {
                it.next().LIZ(result);
            }
            LJFF().remove(node);
            return;
        }
        LJFF().remove(node);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onNodeProcessSuccess ;; callbackList.isNullOrEmpty() ;; name == ");
        sb3.append(result.LIZIZ.getMusic().getTitle());
        ALogger.i("KtvMusicControlManager", StringBuilderCache.release(sb3));
    }
}
