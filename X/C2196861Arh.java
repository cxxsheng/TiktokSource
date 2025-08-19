package X;

import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Arh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196861Arh {
    public static AbstractC2196831Are LIZ(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        int i = C1363570lTk.LIZ[playMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new AbstractC2196831Are() { // from class: X.1Arj
                        @Override // X.InterfaceC2195671Apm
                        public final C2194581Ao1 LIZJ(InterfaceC2195061Aon interfaceC2195061Aon) {
                            List<C2194581Ao1> listLIZIZ;
                            if (interfaceC2195061Aon != null && (listLIZIZ = interfaceC2195061Aon.LIZIZ()) != null) {
                                return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2195061Aon.getCurrentIndex());
                            }
                            return null;
                        }

                        @Override // X.InterfaceC2195671Apm
                        public final C2194581Ao1 LIZ(InterfaceC2195061Aon interfaceC2195061Aon, int i2) {
                            if (interfaceC2195061Aon == null) {
                                return null;
                            }
                            int iLIZLLL = AbstractC2196831Are.LIZLLL(interfaceC2195061Aon, i2);
                            List<C2194581Ao1> listLIZIZ = interfaceC2195061Aon.LIZIZ();
                            if (listLIZIZ == null) {
                                return null;
                            }
                            return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, iLIZLLL - 1);
                        }

                        @Override // X.InterfaceC2195671Apm
                        public final C2194581Ao1 LIZIZ(InterfaceC2195061Aon interfaceC2195061Aon, int i2) {
                            if (interfaceC2195061Aon == null) {
                                return null;
                            }
                            int iLIZLLL = AbstractC2196831Are.LIZLLL(interfaceC2195061Aon, i2);
                            List<C2194581Ao1> listLIZIZ = interfaceC2195061Aon.LIZIZ();
                            if (listLIZIZ == null) {
                                return null;
                            }
                            return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, iLIZLLL + 1);
                        }
                    };
                }
                return new AbstractC2196831Are() { // from class: X.1Ari
                    @Override // X.InterfaceC2195671Apm
                    public final C2194581Ao1 LIZJ(InterfaceC2195061Aon interfaceC2195061Aon) {
                        List<C2194581Ao1> listLIZIZ;
                        if (interfaceC2195061Aon != null && (listLIZIZ = interfaceC2195061Aon.LIZIZ()) != null) {
                            return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2195061Aon.getCurrentIndex());
                        }
                        return null;
                    }

                    @Override // X.InterfaceC2195671Apm
                    public final C2194581Ao1 LIZ(InterfaceC2195061Aon interfaceC2195061Aon, int i2) {
                        if (interfaceC2195061Aon == null) {
                            return null;
                        }
                        int iLIZLLL = AbstractC2196831Are.LIZLLL(interfaceC2195061Aon, i2) - 1;
                        if (iLIZLLL < 0) {
                            iLIZLLL = CollectionsKt__CollectionsKt.getLastIndex(interfaceC2195061Aon.LIZIZ());
                        }
                        return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(interfaceC2195061Aon.LIZIZ(), iLIZLLL);
                    }

                    @Override // X.InterfaceC2195671Apm
                    public final C2194581Ao1 LIZIZ(InterfaceC2195061Aon interfaceC2195061Aon, int i2) {
                        if (interfaceC2195061Aon == null) {
                            return null;
                        }
                        int iLIZLLL = AbstractC2196831Are.LIZLLL(interfaceC2195061Aon, i2) + 1;
                        if (iLIZLLL > CollectionsKt__CollectionsKt.getLastIndex(interfaceC2195061Aon.LIZIZ())) {
                            iLIZLLL = 0;
                        }
                        return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(interfaceC2195061Aon.LIZIZ(), iLIZLLL);
                    }
                };
            }
            return new AbstractC2196831Are() { // from class: X.1Arf
                @Override // X.InterfaceC2195671Apm
                public final C2194581Ao1 LIZJ(InterfaceC2195061Aon interfaceC2195061Aon) {
                    List<C2194581Ao1> listLIZIZ;
                    if (interfaceC2195061Aon != null && (listLIZIZ = interfaceC2195061Aon.LIZIZ()) != null) {
                        return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2195061Aon.getCurrentIndex());
                    }
                    return null;
                }

                @Override // X.InterfaceC2195671Apm
                public final C2194581Ao1 LIZ(InterfaceC2195061Aon interfaceC2195061Aon, int i2) {
                    if (interfaceC2195061Aon == null) {
                        return null;
                    }
                    int lastIndex = -1;
                    int iLIZLLL = AbstractC2196831Are.LIZLLL(interfaceC2195061Aon, i2) - 1;
                    if (iLIZLLL < 0) {
                        if (!interfaceC2195061Aon.getHasMore()) {
                            lastIndex = CollectionsKt__CollectionsKt.getLastIndex(interfaceC2195061Aon.LIZIZ());
                        }
                    } else {
                        lastIndex = iLIZLLL;
                    }
                    return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(interfaceC2195061Aon.LIZIZ(), lastIndex);
                }

                @Override // X.InterfaceC2195671Apm
                public final C2194581Ao1 LIZIZ(InterfaceC2195061Aon interfaceC2195061Aon, int i2) {
                    if (interfaceC2195061Aon == null) {
                        return null;
                    }
                    int iLIZLLL = AbstractC2196831Are.LIZLLL(interfaceC2195061Aon, i2) + 1;
                    if (iLIZLLL > CollectionsKt__CollectionsKt.getLastIndex(interfaceC2195061Aon.LIZIZ())) {
                        if (!interfaceC2195061Aon.getHasMore()) {
                            iLIZLLL = 0;
                        } else {
                            iLIZLLL = -1;
                        }
                    }
                    return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(interfaceC2195061Aon.LIZIZ(), iLIZLLL);
                }
            };
        }
        return new AbstractC2196831Are() { // from class: X.1Arg
            @Override // X.InterfaceC2195671Apm
            public final C2194581Ao1 LIZJ(InterfaceC2195061Aon interfaceC2195061Aon) {
                List<C2194581Ao1> listLIZIZ;
                if (interfaceC2195061Aon != null && (listLIZIZ = interfaceC2195061Aon.LIZIZ()) != null) {
                    return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2195061Aon.getCurrentIndex());
                }
                return null;
            }

            @Override // X.InterfaceC2195671Apm
            public final C2194581Ao1 LIZ(InterfaceC2195061Aon interfaceC2195061Aon, int i2) {
                if (interfaceC2195061Aon == null) {
                    return null;
                }
                int lastIndex = -1;
                int iLIZLLL = AbstractC2196831Are.LIZLLL(interfaceC2195061Aon, i2) - 1;
                if (iLIZLLL < 0) {
                    if (!interfaceC2195061Aon.getHasMore()) {
                        lastIndex = CollectionsKt__CollectionsKt.getLastIndex(interfaceC2195061Aon.LIZIZ());
                    }
                } else {
                    lastIndex = iLIZLLL;
                }
                return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(interfaceC2195061Aon.LIZIZ(), lastIndex);
            }

            @Override // X.InterfaceC2195671Apm
            public final C2194581Ao1 LIZIZ(InterfaceC2195061Aon interfaceC2195061Aon, int i2) {
                if (interfaceC2195061Aon == null) {
                    return null;
                }
                int iLIZLLL = AbstractC2196831Are.LIZLLL(interfaceC2195061Aon, i2) + 1;
                if (iLIZLLL > CollectionsKt__CollectionsKt.getLastIndex(interfaceC2195061Aon.LIZIZ())) {
                    if (!interfaceC2195061Aon.getHasMore()) {
                        iLIZLLL = 0;
                    } else {
                        iLIZLLL = -1;
                    }
                }
                return (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(interfaceC2195061Aon.LIZIZ(), iLIZLLL);
            }
        };
    }
}
