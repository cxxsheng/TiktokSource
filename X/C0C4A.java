package X;

import com.bytedance.android.livesdk.config.LIVE_LOCAL_DEFAULT_THEME_RES;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C4A, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C4A {
    public final Map<Integer, C0C4E> LIZ = new LinkedHashMap();

    public final C0C4E LIZ(int i) {
        C0C4E c0c4e = (C0C4E) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i));
        if (c0c4e == null) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5 || i != 100) {
                                c0c4e = new C0C4E() { // from class: X.0C4D
                                    public final NextLiveData<IVoiceLiveTheme> LIZ = new NextLiveData<>();
                                    public final NextLiveData<IVoiceLiveTheme> LIZIZ = new NextLiveData<>();
                                    public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ;
                                    public final NextLiveData<Integer> LIZLLL;

                                    @Override // X.C0C4E
                                    public final NextLiveData<IVoiceLiveTheme> LIZ() {
                                        return this.LIZ;
                                    }

                                    @Override // X.C0C4E
                                    public final NextLiveData<IVoiceLiveTheme> LIZIZ() {
                                        return this.LIZIZ;
                                    }

                                    @Override // X.C0C4E
                                    public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ() {
                                        return this.LIZJ;
                                    }

                                    @Override // X.C0C4E
                                    public final NextLiveData<Integer> LIZLLL() {
                                        return this.LIZLLL;
                                    }

                                    {
                                        NextLiveData<ArrayList<IVoiceLiveTheme>> nextLiveData = new NextLiveData<>();
                                        this.LIZJ = nextLiveData;
                                        this.LIZLLL = new NextLiveData<>();
                                        nextLiveData.setValue(new ArrayList<>());
                                    }

                                    @Override // X.C0C4E
                                    public final IVoiceLiveTheme LJ() {
                                        IVoiceLiveTheme next;
                                        ArrayList<IVoiceLiveTheme> value = this.LIZJ.getValue();
                                        if (value != null) {
                                            Iterator<IVoiceLiveTheme> it = value.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    next = it.next();
                                                    if (Intrinsics.areEqual(next.getImageUri(), LIVE_LOCAL_DEFAULT_THEME_RES.INSTANCE.getValue().LIZ)) {
                                                        break;
                                                    }
                                                } else {
                                                    next = null;
                                                    break;
                                                }
                                            }
                                            IVoiceLiveTheme iVoiceLiveTheme = next;
                                            if (iVoiceLiveTheme != null) {
                                                return iVoiceLiveTheme;
                                            }
                                        }
                                        return LiveAudioBgConfig.defaultVoiceLiveTheme();
                                    }
                                };
                            } else {
                                c0c4e = new C0C4E() { // from class: X.0C4C
                                    public final NextLiveData<IVoiceLiveTheme> LIZ = new NextLiveData<>();
                                    public final NextLiveData<IVoiceLiveTheme> LIZIZ = new NextLiveData<>();
                                    public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ;
                                    public final NextLiveData<Integer> LIZLLL;

                                    @Override // X.C0C4E
                                    public final IVoiceLiveTheme LJ() {
                                        return null;
                                    }

                                    @Override // X.C0C4E
                                    public final NextLiveData<IVoiceLiveTheme> LIZ() {
                                        return this.LIZ;
                                    }

                                    @Override // X.C0C4E
                                    public final NextLiveData<IVoiceLiveTheme> LIZIZ() {
                                        return this.LIZIZ;
                                    }

                                    @Override // X.C0C4E
                                    public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ() {
                                        return this.LIZJ;
                                    }

                                    @Override // X.C0C4E
                                    public final NextLiveData<Integer> LIZLLL() {
                                        return this.LIZLLL;
                                    }

                                    {
                                        NextLiveData<ArrayList<IVoiceLiveTheme>> nextLiveData = new NextLiveData<>();
                                        this.LIZJ = nextLiveData;
                                        this.LIZLLL = new NextLiveData<>();
                                        nextLiveData.setValue(new ArrayList<>());
                                    }
                                };
                            }
                        } else {
                            c0c4e = new C0C4E() { // from class: X.0C48
                                public final NextLiveData<IVoiceLiveTheme> LIZ = new NextLiveData<>();
                                public final NextLiveData<IVoiceLiveTheme> LIZIZ = new NextLiveData<>();
                                public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ;
                                public final NextLiveData<Integer> LIZLLL;

                                @Override // X.C0C4E
                                public final IVoiceLiveTheme LJ() {
                                    return null;
                                }

                                @Override // X.C0C4E
                                public final NextLiveData<IVoiceLiveTheme> LIZ() {
                                    return this.LIZ;
                                }

                                @Override // X.C0C4E
                                public final NextLiveData<IVoiceLiveTheme> LIZIZ() {
                                    return this.LIZIZ;
                                }

                                @Override // X.C0C4E
                                public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ() {
                                    return this.LIZJ;
                                }

                                @Override // X.C0C4E
                                public final NextLiveData<Integer> LIZLLL() {
                                    return this.LIZLLL;
                                }

                                {
                                    NextLiveData<ArrayList<IVoiceLiveTheme>> nextLiveData = new NextLiveData<>();
                                    this.LIZJ = nextLiveData;
                                    this.LIZLLL = new NextLiveData<>();
                                    nextLiveData.setValue(new ArrayList<>());
                                }
                            };
                        }
                    } else {
                        c0c4e = new C0C4E() { // from class: X.0C4B
                            public final NextLiveData<IVoiceLiveTheme> LIZ = new NextLiveData<>();
                            public final NextLiveData<IVoiceLiveTheme> LIZIZ = new NextLiveData<>();
                            public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ;
                            public final NextLiveData<Integer> LIZLLL;

                            @Override // X.C0C4E
                            public final NextLiveData<IVoiceLiveTheme> LIZ() {
                                return this.LIZ;
                            }

                            @Override // X.C0C4E
                            public final NextLiveData<IVoiceLiveTheme> LIZIZ() {
                                return this.LIZIZ;
                            }

                            @Override // X.C0C4E
                            public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ() {
                                return this.LIZJ;
                            }

                            @Override // X.C0C4E
                            public final NextLiveData<Integer> LIZLLL() {
                                return this.LIZLLL;
                            }

                            @Override // X.C0C4E
                            public final IVoiceLiveTheme LJ() {
                                return C666940Pz7.LIZLLL();
                            }

                            {
                                NextLiveData<ArrayList<IVoiceLiveTheme>> nextLiveData = new NextLiveData<>();
                                this.LIZJ = nextLiveData;
                                this.LIZLLL = new NextLiveData<>();
                                nextLiveData.setValue(new ArrayList<>());
                            }
                        };
                    }
                } else {
                    c0c4e = new C0C4E() { // from class: X.0C4D
                        public final NextLiveData<IVoiceLiveTheme> LIZ = new NextLiveData<>();
                        public final NextLiveData<IVoiceLiveTheme> LIZIZ = new NextLiveData<>();
                        public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ;
                        public final NextLiveData<Integer> LIZLLL;

                        @Override // X.C0C4E
                        public final NextLiveData<IVoiceLiveTheme> LIZ() {
                            return this.LIZ;
                        }

                        @Override // X.C0C4E
                        public final NextLiveData<IVoiceLiveTheme> LIZIZ() {
                            return this.LIZIZ;
                        }

                        @Override // X.C0C4E
                        public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ() {
                            return this.LIZJ;
                        }

                        @Override // X.C0C4E
                        public final NextLiveData<Integer> LIZLLL() {
                            return this.LIZLLL;
                        }

                        {
                            NextLiveData<ArrayList<IVoiceLiveTheme>> nextLiveData = new NextLiveData<>();
                            this.LIZJ = nextLiveData;
                            this.LIZLLL = new NextLiveData<>();
                            nextLiveData.setValue(new ArrayList<>());
                        }

                        @Override // X.C0C4E
                        public final IVoiceLiveTheme LJ() {
                            IVoiceLiveTheme next;
                            ArrayList<IVoiceLiveTheme> value = this.LIZJ.getValue();
                            if (value != null) {
                                Iterator<IVoiceLiveTheme> it = value.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (Intrinsics.areEqual(next.getImageUri(), LIVE_LOCAL_DEFAULT_THEME_RES.INSTANCE.getValue().LIZ)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                IVoiceLiveTheme iVoiceLiveTheme = next;
                                if (iVoiceLiveTheme != null) {
                                    return iVoiceLiveTheme;
                                }
                            }
                            return LiveAudioBgConfig.defaultVoiceLiveTheme();
                        }
                    };
                }
            } else {
                c0c4e = new C0C4E() { // from class: X.0C49
                    public final NextLiveData<IVoiceLiveTheme> LIZ = new NextLiveData<>();
                    public final NextLiveData<IVoiceLiveTheme> LIZIZ = new NextLiveData<>();
                    public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ;
                    public final NextLiveData<Integer> LIZLLL;

                    @Override // X.C0C4E
                    public final IVoiceLiveTheme LJ() {
                        return null;
                    }

                    @Override // X.C0C4E
                    public final NextLiveData<IVoiceLiveTheme> LIZ() {
                        return this.LIZ;
                    }

                    @Override // X.C0C4E
                    public final NextLiveData<IVoiceLiveTheme> LIZIZ() {
                        return this.LIZIZ;
                    }

                    @Override // X.C0C4E
                    public final NextLiveData<ArrayList<IVoiceLiveTheme>> LIZJ() {
                        return this.LIZJ;
                    }

                    @Override // X.C0C4E
                    public final NextLiveData<Integer> LIZLLL() {
                        return this.LIZLLL;
                    }

                    {
                        NextLiveData<ArrayList<IVoiceLiveTheme>> nextLiveData = new NextLiveData<>();
                        this.LIZJ = nextLiveData;
                        this.LIZLLL = new NextLiveData<>();
                        nextLiveData.setValue(new ArrayList<>());
                    }
                };
            }
            this.LIZ.put(Integer.valueOf(i), c0c4e);
        }
        return c0c4e;
    }
}
