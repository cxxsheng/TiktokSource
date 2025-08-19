package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GA6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GA6 {
    public static InterfaceC1002600c5X LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        int i = C0GA4.LIZ[pageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return new InterfaceC1002600c5X() { // from class: X.0c5a
                        public final C1002720c5j LIZ = new C1002730c5k() { // from class: X.0c5j
                            public final NearbyFeedStyle LIZIZ = NearbyFeedStyle.DUAL;
                            public final boolean LIZJ = true;
                            public final boolean LIZLLL = true;

                            @Override // X.InterfaceC994440bsN
                            public final boolean LIZ() {
                                return true;
                            }

                            @Override // X.InterfaceC994440bsN
                            public final boolean isFullScreen() {
                                return false;
                            }

                            @Override // X.InterfaceC994440bsN
                            public final boolean LIZIZ() {
                                return this.LIZJ;
                            }

                            @Override // X.InterfaceC994440bsN
                            public final NearbyFeedStyle LIZJ() {
                                return this.LIZIZ;
                            }

                            @Override // X.InterfaceC994440bsN
                            public final boolean LJI() {
                                return this.LIZLLL;
                            }
                        };
                        public final C1002710c5i LIZIZ = new C1002710c5i();
                        public final C1002610c5Y LIZJ = new C1002610c5Y("PAGE_GROUP_BUY_");

                        @Override // X.InterfaceC1002600c5X
                        public final boolean LIZIZ() {
                            return false;
                        }

                        @Override // X.InterfaceC1002600c5X
                        public final C1002610c5Y LIZ() {
                            return this.LIZJ;
                        }

                        @Override // X.InterfaceC1002600c5X
                        public final InterfaceC994440bsN LIZJ() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC1002600c5X
                        public final C1002710c5i getEventAbility() {
                            return this.LIZIZ;
                        }

                        @Override // X.InterfaceC1002600c5X
                        public final InterfaceC989500bkP LIZLLL() {
                            return new InterfaceC989500bkP() { // from class: X.0c5c
                                public final C1002660c5d LIZ = new InterfaceC989330bk8() { // from class: X.0c5d
                                    @Override // X.InterfaceC989330bk8
                                    public final int LIZ(FragmentActivity fragmentActivity) {
                                        return 0;
                                    }

                                    @Override // X.InterfaceC989330bk8
                                    public final int LIZIZ(FragmentActivity fragmentActivity) {
                                        return C996820bwD.LIZ();
                                    }
                                };

                                @Override // X.InterfaceC989500bkP
                                public final InterfaceC989330bk8 LIZ() {
                                    return this.LIZ;
                                }
                            };
                        }
                    };
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pageType: ");
                sb.append(pageType.name());
                sb.append(" 类型不支持!!!");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return new InterfaceC1002600c5X() { // from class: X.0c5b
                public final C1002740c5l LIZ = new C1002730c5k() { // from class: X.0c5l
                    public final NearbyFeedStyle LIZIZ = NearbyFeedStyle.DUAL;
                    public final boolean LIZJ = true;
                    public final boolean LIZLLL = true;

                    @Override // X.InterfaceC994440bsN
                    public final boolean LIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC994440bsN
                    public final boolean isFullScreen() {
                        return false;
                    }

                    @Override // X.InterfaceC994440bsN
                    public final boolean LIZIZ() {
                        return this.LIZJ;
                    }

                    @Override // X.InterfaceC994440bsN
                    public final NearbyFeedStyle LIZJ() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC994440bsN
                    public final boolean LJI() {
                        return this.LIZLLL;
                    }
                };
                public final C1002710c5i LIZIZ = new C1002710c5i();
                public final C1002610c5Y LIZJ = new C1002610c5Y("TAB_GROUP_BUY_");
                public final boolean LIZLLL = true;

                @Override // X.InterfaceC1002600c5X
                public final C1002610c5Y LIZ() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC1002600c5X
                public final boolean LIZIZ() {
                    return this.LIZLLL;
                }

                @Override // X.InterfaceC1002600c5X
                public final InterfaceC994440bsN LIZJ() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC1002600c5X
                public final C1002710c5i getEventAbility() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC1002600c5X
                public final InterfaceC989500bkP LIZLLL() {
                    return new InterfaceC989500bkP() { // from class: X.0c5e
                        public final C1002690c5g LIZ = new C1002700c5h() { // from class: X.0c5g
                        };

                        @Override // X.InterfaceC989500bkP
                        public final InterfaceC989330bk8 LIZ() {
                            return this.LIZ;
                        }
                    };
                }
            };
        }
        return new InterfaceC1002600c5X() { // from class: X.0c5Z
            public final NearbyFeedStyleManager LIZ = new NearbyFeedStyleManager(NearbyPageType.TAB_NEARBY);
            public final C1002710c5i LIZIZ = new C1002710c5i();
            public final C1002610c5Y LIZJ = new C1002610c5Y("");
            public final boolean LIZLLL = true;

            @Override // X.InterfaceC1002600c5X
            public final C1002610c5Y LIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1002600c5X
            public final boolean LIZIZ() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC1002600c5X
            public final InterfaceC994440bsN LIZJ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1002600c5X
            public final C1002710c5i getEventAbility() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1002600c5X
            public final InterfaceC989500bkP LIZLLL() {
                return new InterfaceC989500bkP() { // from class: X.0c5f
                    public final C1002700c5h LIZ = new C1002700c5h();

                    @Override // X.InterfaceC989500bkP
                    public final InterfaceC989330bk8 LIZ() {
                        return this.LIZ;
                    }
                };
            }
        };
    }
}
