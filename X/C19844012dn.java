package X;

import O.O;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.NoNullRepeatList;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.feed.network.GsonProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.12dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19844012dn {
    public static volatile C19844012dn LIZIZ;
    public final Map<Class<?>, C19844112do<?>> LIZ;

    public C19844012dn() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.LIZ = concurrentHashMap;
        concurrentHashMap.put(InterfaceC2284511ENi.class, new C19844112do(new InterfaceC19843812dl<InterfaceC2284511ENi>() { // from class: X.12dp
            /* JADX WARN: Type inference failed for: r1v0, types: [R, X.1ENh] */
            @Override // X.InterfaceC19843812dl
            public final C19843712dk<InterfaceC2284511ENi> LIZ(C19843712dk<InterfaceC2284511ENi> c19843712dk) {
                final C1636780saP c1636780saP = new C1636780saP();
                c19843712dk.LIZ = new InterfaceC2284511ENi(c1636780saP) { // from class: X.1ENh
                    public final Map<FeedDataKey, C2284551ENm> LIZ = new ConcurrentHashMap();
                    public final PublishSubject<FeedDataKey> LIZIZ;
                    public final List<C1E34> LIZJ;
                    public final NoNullRepeatList LIZLLL;

                    @Override // X.InterfaceC2284511ENi
                    public final void LIZIZ(C1E34 c1e34) {
                        ((LinkedList) this.LIZJ).add(c1e34);
                    }

                    @Override // X.InterfaceC2284511ENi
                    public final void LIZJ(C2284451ENc c2284451ENc) {
                        this.LIZLLL.remove(c2284451ENc);
                    }

                    @Override // X.InterfaceC2284511ENi
                    public final void LIZLLL(InterfaceC2284581ENp interfaceC2284581ENp) {
                        this.LIZLLL.add(interfaceC2284581ENp);
                    }

                    @Override // X.InterfaceC2284511ENi
                    public final void LJ(C1E34 c1e34) {
                        ((LinkedList) this.LIZJ).remove(c1e34);
                    }

                    @Override // X.InterfaceC2284511ENi
                    public final InterfaceC2284521ENj LJFF(FeedDataKey feedDataKey) {
                        C2284551ENm c2284551ENm = (C2284551ENm) ((ConcurrentHashMap) this.LIZ).get(feedDataKey);
                        if (c2284551ENm != null) {
                            return c2284551ENm.LIZ;
                        }
                        return null;
                    }

                    {
                        BehaviorSubject.createDefault(Boolean.FALSE);
                        this.LIZIZ = PublishSubject.create();
                        PublishSubject.create();
                        this.LIZJ = new LinkedList();
                        this.LIZLLL = new NoNullRepeatList();
                    }

                    @Override // X.InterfaceC2284511ENi
                    public final void LJI(FeedDataKey feedDataKey, String str) {
                        C2284551ENm c2284551ENm = (C2284551ENm) ((ConcurrentHashMap) this.LIZ).get(feedDataKey);
                        if (c2284551ENm != null) {
                            c2284551ENm.LIZ.deleteItem(str);
                        }
                        Iterator<T> it = this.LIZLLL.iterator();
                        while (it.hasNext()) {
                            InterfaceC2284581ENp interfaceC2284581ENp = (InterfaceC2284581ENp) it.next();
                            if (interfaceC2284581ENp != null) {
                                interfaceC2284581ENp.LIZ();
                            }
                        }
                    }

                    @Override // X.InterfaceC2284511ENi
                    public final void LJII(FeedDataKey feedDataKey, InterfaceC2284521ENj interfaceC2284521ENj) {
                        if (feedDataKey != null && interfaceC2284521ENj != null) {
                            C2284551ENm c2284551ENm = (C2284551ENm) ((ConcurrentHashMap) this.LIZ).get(feedDataKey);
                            if (c2284551ENm == null) {
                                c2284551ENm = new C2284551ENm(interfaceC2284521ENj);
                                ((ConcurrentHashMap) this.LIZ).put(feedDataKey, c2284551ENm);
                                this.LIZIZ.onNext(feedDataKey);
                            }
                            if (c2284551ENm.LIZ != interfaceC2284521ENj) {
                                c2284551ENm.LIZ = interfaceC2284521ENj;
                            }
                            c2284551ENm.LIZIZ++;
                        }
                    }

                    @Override // X.InterfaceC2284511ENi
                    public final boolean LJIIIIZZ(FeedDataKey feedDataKey, InterfaceC2284521ENj interfaceC2284521ENj) {
                        if (feedDataKey == null || interfaceC2284521ENj == null) {
                            return false;
                        }
                        C2284551ENm c2284551ENm = (C2284551ENm) ((ConcurrentHashMap) this.LIZ).get(feedDataKey);
                        if (c2284551ENm != null) {
                            int i = c2284551ENm.LIZIZ - 1;
                            c2284551ENm.LIZIZ = i;
                            if (i <= 0) {
                                ((ConcurrentHashMap) this.LIZ).remove(feedDataKey);
                            }
                            if (c2284551ENm.LIZIZ != 0) {
                                return false;
                            }
                        }
                        return true;
                    }

                    @Override // X.InterfaceC2284511ENi
                    public final void LIZ(String str, List<FeedItem> list, FeedExtra feedExtra, boolean z) {
                        if (Lists.notEmpty(this.LIZJ)) {
                            Iterator<C1E34> it = this.LIZJ.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ(str, list, feedExtra, z);
                            }
                        }
                    }
                };
                c19843712dk.LIZIZ = true;
                return c19843712dk;
            }
        }));
        concurrentHashMap.put(InterfaceC2284591ENq.class, new C19844112do(new InterfaceC19843812dl<InterfaceC2284591ENq>() { // from class: X.12dr
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.1EN3] */
            @Override // X.InterfaceC19843812dl
            public final C19843712dk<InterfaceC2284591ENq> LIZ(C19843712dk<InterfaceC2284591ENq> c19843712dk) {
                c19843712dk.LIZ = new C1EN3();
                c19843712dk.LIZIZ = true;
                return c19843712dk;
            }
        }));
        concurrentHashMap.put(Gson.class, new C19844112do(new GsonProvider()));
    }

    public static <T> T LIZIZ(Class<T> cls) {
        if (LIZIZ == null) {
            synchronized (C19844012dn.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C19844012dn();
                }
            }
        }
        return (T) LIZIZ.LIZ(cls);
    }

    public final <T> T LIZ(final Class<T> cls) {
        C19844112do c19844112do = (C19844112do) ((ConcurrentHashMap) this.LIZ).get(cls);
        if (c19844112do == null) {
            c19844112do = new C19844112do(new InterfaceC19843812dl() { // from class: X.12dq
                /* JADX WARN: Type inference failed for: r0v6, types: [R, java.lang.Object] */
                @Override // X.InterfaceC19843812dl
                public final C19843712dk LIZ(C19843712dk c19843712dk) {
                    Class cls2 = cls;
                    try {
                        c19843712dk.LIZ = cls2.newInstance();
                        return c19843712dk;
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.f.ser.fee108", "lam31pro23", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        throw new RuntimeException(O.C("Requested class isn't registered in FeedImplProvider and its nullary constructor isn't accessible: ", cls2.getName(), ".\n Forgot to register in FeedImplProvider or FlavorImplProvider?"));
                    } catch (InstantiationException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.f.ser.fee108", "lam31pro23", "java/lang/InstantiationException", ProfileManager.VERSION);
                        throw new RuntimeException(O.C("Requested class isn't registered in FeedImplProvider and doesn't have public non-param constructor: ", cls2.getName(), ".\n Forgot to register in FeedImplProvider or FlavorImplProvider?"));
                    }
                }
            });
            ((ConcurrentHashMap) this.LIZ).put(cls, c19844112do);
        }
        InterfaceC19843812dl<T> interfaceC19843812dl = c19844112do.LIZ;
        C19843712dk<T> c19843712dk = new C19843712dk<>();
        interfaceC19843812dl.LIZ(c19843712dk);
        if (c19843712dk.LIZIZ) {
            if (c19844112do.LIZIZ == null) {
                synchronized (C19844012dn.class) {
                    if (c19844112do.LIZIZ == null) {
                        c19844112do.LIZIZ = c19843712dk.LIZ;
                    }
                }
            }
            return (T) c19844112do.LIZIZ;
        }
        return c19843712dk.LIZ;
    }
}
