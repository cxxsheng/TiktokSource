package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.rips2.RipsCore;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279931E5s extends C2279971E5w {
    public final CopyOnWriteArrayList<RipsServiceLogic> LJFF;
    public final CopyOnWriteArrayList<RipsServiceLogic> LJI;
    public final CopyOnWriteArrayList<RipsServiceLogic> LJII;
    public final List<RipsServiceLogic> LJIIIIZZ;

    @Override // X.C2279971E5w
    public final void LIZJ() {
        Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            ((RipsServiceLogic) it.next()).onBootFinished();
        }
        Iterator<RipsServiceLogic> it2 = this.LJII.iterator();
        while (it2.hasNext()) {
            it2.next().onBootFinished();
        }
        super.LIZJ();
    }

    public final List<Object> LIZLLL(List<C1E62> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (final C1E62 c1e62 : list) {
            arrayList.add(new C0MRO() { // from class: X.1E5p
                public final TaskPriority LIZ = TaskPriority.Low;

                @Override // X.C0MRO
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.C0MRO
                public final TaskPriority getTaskPriority() {
                    return this.LIZ;
                }

                @Override // X.C0MRO
                public final String run() throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
                    RipsServiceLogic ripsServiceLogic;
                    boolean z;
                    boolean z2 = true;
                    try {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        C1E62 c1e622 = c1e62;
                        if (c1e622.LIZJ != null) {
                            Constructor<?>[] constructors = c1e622.LIZ.getConstructors();
                            Intrinsics.checkNotNullExpressionValue(constructors, "it.serviceClazz.constructors");
                            for (Constructor<?> constructor : constructors) {
                                Intrinsics.checkNotNullExpressionValue(constructor, "constructor");
                                if (constructor.getParameterTypes().length == 2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    Object objNewInstance = constructor.newInstance(this.LIZLLL.LIZ.getRipsContext(), c1e62.LIZJ);
                                    if (objNewInstance != null) {
                                        ripsServiceLogic = (RipsServiceLogic) objNewInstance;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.rips2.RipsServiceLogic");
                                    }
                                }
                            }
                            throw new NoSuchElementException("Array contains no element matching the predicate.");
                        }
                        Object objNewInstance2 = c1e622.LIZ.getConstructors()[0].newInstance(this.LIZLLL.LIZ.getRipsContext());
                        if (objNewInstance2 != null) {
                            ripsServiceLogic = (RipsServiceLogic) objNewInstance2;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.rips2.RipsServiceLogic");
                        }
                        ripsServiceLogic.markServiceType$rips_release(c1e62.LIZIZ);
                        RipsServiceLogic.ServiceType serviceType = c1e62.LIZIZ;
                        if (serviceType == RipsServiceLogic.ServiceType.Basic) {
                            this.LJFF.add(ripsServiceLogic);
                        } else if (serviceType == RipsServiceLogic.ServiceType.Business) {
                            this.LJI.add(ripsServiceLogic);
                        } else if (serviceType == RipsServiceLogic.ServiceType.BusinessAfterFirstFrame) {
                            this.LJII.add(ripsServiceLogic);
                        }
                        String taskName = ripsServiceLogic.getClass().getSimpleName();
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        C19527011Ld c19527011Ld = this.LJ.LJIILJJIL;
                        Intrinsics.checkNotNullExpressionValue(taskName, "taskName");
                        c19527011Ld.LIZJ(jElapsedRealtime2, "rips_exec_service_task_detail", taskName);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TaskName:");
                        sb.append(taskName);
                        sb.append(", Time = ");
                        sb.append(jElapsedRealtime2);
                        return StringBuilderCache.release(sb);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rips2.RootTaskChoreographer$provideServiceTask$$inlined$map$lambda$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("create service logic error: ");
                        sb2.append(e);
                        sb2.append(',');
                        sb2.append(" class is ");
                        sb2.append(c1e62.LIZ);
                        sb2.append(", type is ");
                        sb2.append(c1e62.LIZIZ);
                        sb2.append(',');
                        sb2.append(" has config ");
                        if (c1e62.LIZJ == null) {
                            z2 = false;
                        }
                        sb2.append(z2);
                        sb2.append(',');
                        sb2.append(" constructors size is ");
                        sb2.append(c1e62.LIZ.getConstructors().length);
                        sb2.append(',');
                        sb2.append(" declaredConstructors size is ");
                        sb2.append(c1e62.LIZ.getDeclaredConstructors().length);
                        throw new RuntimeException(StringBuilderCache.release(sb2));
                    }
                }
            });
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2279931E5s(C2279881E5n metaInfo, RipsCore ripsCore) {
        super(metaInfo, ripsCore);
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Intrinsics.checkNotNullParameter(ripsCore, "ripsCore");
        this.LJFF = new CopyOnWriteArrayList<>();
        this.LJI = new CopyOnWriteArrayList<>();
        this.LJII = new CopyOnWriteArrayList<>();
        this.LJIIIIZZ = new ArrayList();
    }
}
