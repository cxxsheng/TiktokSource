package X;

import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Grq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349831Grq {
    public static InterfaceC2349871Gru LIZ(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        int i = C1364560lVL.LIZ[playMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return new InterfaceC2349871Gru() { // from class: X.1Grr
                    @Override // X.InterfaceC2349871Gru
                    public final InterfaceC2200501AxZ LIZ(InterfaceC2349761Grj interfaceC2349761Grj) {
                        List<InterfaceC2200501AxZ> listLIZIZ;
                        if (interfaceC2349761Grj != null && (listLIZIZ = interfaceC2349761Grj.LIZIZ()) != null) {
                            return (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2349761Grj.getCurrentIndex());
                        }
                        return null;
                    }

                    @Override // X.InterfaceC2349871Gru
                    public final InterfaceC2200501AxZ LIZIZ(InterfaceC2349761Grj interfaceC2349761Grj) {
                        List<InterfaceC2200501AxZ> listLIZIZ;
                        if (interfaceC2349761Grj != null && (listLIZIZ = interfaceC2349761Grj.LIZIZ()) != null) {
                            return (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2349761Grj.getCurrentIndex() - 1);
                        }
                        return null;
                    }

                    @Override // X.InterfaceC2349871Gru
                    public final InterfaceC2200501AxZ LIZJ(InterfaceC2349761Grj interfaceC2349761Grj) {
                        List<InterfaceC2200501AxZ> listLIZIZ;
                        if (interfaceC2349761Grj != null && (listLIZIZ = interfaceC2349761Grj.LIZIZ()) != null) {
                            return (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2349761Grj.getCurrentIndex() + 1);
                        }
                        return null;
                    }
                };
            }
            return new InterfaceC2349871Gru() { // from class: X.1Grp
                @Override // X.InterfaceC2349871Gru
                public final InterfaceC2200501AxZ LIZ(InterfaceC2349761Grj interfaceC2349761Grj) {
                    List<InterfaceC2200501AxZ> listLIZIZ;
                    if (interfaceC2349761Grj != null && (listLIZIZ = interfaceC2349761Grj.LIZIZ()) != null) {
                        return (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2349761Grj.getCurrentIndex());
                    }
                    return null;
                }

                @Override // X.InterfaceC2349871Gru
                public final InterfaceC2200501AxZ LIZIZ(InterfaceC2349761Grj interfaceC2349761Grj) {
                    int currentIndex;
                    if (interfaceC2349761Grj == null) {
                        return null;
                    }
                    if (interfaceC2349761Grj.getCurrentIndex() - 1 < 0) {
                        currentIndex = CollectionsKt__CollectionsKt.getLastIndex(interfaceC2349761Grj.LIZIZ());
                    } else {
                        currentIndex = interfaceC2349761Grj.getCurrentIndex() - 1;
                    }
                    return (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(interfaceC2349761Grj.LIZIZ(), currentIndex);
                }

                @Override // X.InterfaceC2349871Gru
                public final InterfaceC2200501AxZ LIZJ(InterfaceC2349761Grj interfaceC2349761Grj) {
                    int currentIndex;
                    if (interfaceC2349761Grj == null) {
                        return null;
                    }
                    if (interfaceC2349761Grj.getCurrentIndex() + 1 > CollectionsKt__CollectionsKt.getLastIndex(interfaceC2349761Grj.LIZIZ())) {
                        currentIndex = 0;
                    } else {
                        currentIndex = interfaceC2349761Grj.getCurrentIndex() + 1;
                    }
                    return (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(interfaceC2349761Grj.LIZIZ(), currentIndex);
                }
            };
        }
        return new InterfaceC2349871Gru() { // from class: X.1Grs
            @Override // X.InterfaceC2349871Gru
            public final InterfaceC2200501AxZ LIZ(InterfaceC2349761Grj interfaceC2349761Grj) {
                List<InterfaceC2200501AxZ> listLIZIZ;
                if (interfaceC2349761Grj != null && (listLIZIZ = interfaceC2349761Grj.LIZIZ()) != null) {
                    return (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2349761Grj.getCurrentIndex());
                }
                return null;
            }

            @Override // X.InterfaceC2349871Gru
            public final InterfaceC2200501AxZ LIZIZ(InterfaceC2349761Grj interfaceC2349761Grj) {
                List<InterfaceC2200501AxZ> listLIZIZ;
                if (interfaceC2349761Grj != null && (listLIZIZ = interfaceC2349761Grj.LIZIZ()) != null) {
                    return (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2349761Grj.getCurrentIndex() - 1);
                }
                return null;
            }

            @Override // X.InterfaceC2349871Gru
            public final InterfaceC2200501AxZ LIZJ(InterfaceC2349761Grj interfaceC2349761Grj) {
                List<InterfaceC2200501AxZ> listLIZIZ;
                if (interfaceC2349761Grj != null && (listLIZIZ = interfaceC2349761Grj.LIZIZ()) != null) {
                    return (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2349761Grj.getCurrentIndex() + 1);
                }
                return null;
            }
        };
    }
}
