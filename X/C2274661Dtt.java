package X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.State;
import com.bytedance.scene.exceptions.IllegalLifecycleException;
import com.bytedance.scene.exceptions.PreviousExceptionMistakenlyForceCaughtException;
import com.bytedance.scene.group.GroupRecord;
import com.bytedance.scene.utlity.SceneInternalException;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.1Dtt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2274661Dtt {
    public static final HashMap<Scene, C2275201Dul> LJIIIZ = new HashMap<>();
    public static final RunnableC2274871DuE LJIIJ = new Runnable() { // from class: X.1DuE
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
        }
    };
    public final AbstractC2274651Dts LIZ;
    public ViewGroup LIZIZ;
    public final C2274731Du0 LIZJ = new C2274731Du0();
    public final TransmitHandler LIZLLL;
    public final Set<Pair<Scene, String>> LJ;
    public Throwable LJFF;
    public boolean LJI;
    public boolean LJII;
    public final List<AbstractC2274791Du6> LJIIIIZZ;

    public final List<Scene> LJII() {
        C2274731Du0 c2274731Du0 = this.LIZJ;
        c2274731Du0.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<GroupRecord> it = c2274731Du0.LIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final GroupRecord LJFF(Scene scene) {
        return this.LIZJ.LIZ(scene);
    }

    public static void LJ(AbstractC2274681Dtv abstractC2274681Dtv) {
        try {
            abstractC2274681Dtv.LIZ(LJIIJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sce.gr.GroupSceneManager$Operation", "executeSafely", "java/lang/Throwable", ProfileManager.VERSION);
            abstractC2274681Dtv.LJFF.LIZLLL.post(new Runnable() { // from class: X.0lBS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    throw th;
                }
            });
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC2274891DuG LJI(Scene scene) {
        if (scene == 0) {
            return null;
        }
        if (scene instanceof InterfaceC2274891DuG) {
            return (InterfaceC2274891DuG) scene;
        }
        Scene parentScene = scene.getParentScene();
        if (parentScene == null) {
            return null;
        }
        return LJI(parentScene);
    }

    public final boolean LIZJ(Scene scene) {
        List listUnmodifiableList = Collections.unmodifiableList(this.LIZJ.LIZ);
        for (int i = 0; i < listUnmodifiableList.size(); i++) {
            if (((GroupRecord) listUnmodifiableList.get(i)).b == scene) {
                return true;
            }
        }
        return false;
    }

    public C2274661Dtt(AbstractC2274651Dts abstractC2274651Dts) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GroupSceneManager_<init>_mHandler");
        this.LIZLLL = transmitHandler;
        this.LJ = new HashSet();
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = new ArrayList();
        this.LIZ = abstractC2274651Dts;
    }

    public final void LIZIZ(Scene scene) {
        Iterator it = ((HashSet) this.LJ).iterator();
        while (it.hasNext()) {
            if (((Pair) it.next()).first == scene) {
                if (this.LJFF != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cant add/remove/show/hide ");
                    sb.append(scene.getClass().getCanonicalName());
                    sb.append(" before it finish previous add/remove/show/hide operation or in its lifecycle method, last exception ");
                    throw new PreviousExceptionMistakenlyForceCaughtException(StringBuilderCache.release(sb), this.LJFF);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Cant add/remove/show/hide ");
                sb2.append(scene.getClass().getCanonicalName());
                sb2.append(" before it finish previous add/remove/show/hide operation or in its lifecycle method");
                throw new IllegalLifecycleException(StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(Scene scene) {
        Iterator it = ((HashSet) this.LJ).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (pair.first == scene) {
                if (pair.second != 0) {
                    LJI(this.LIZ.getParentScene()).LJIILIIL((String) pair.second);
                }
                ((HashSet) this.LJ).remove(pair);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Target scene ");
        sb.append(scene.getClass().getCanonicalName());
        sb.append(" is not tracked");
        throw new SceneInternalException(StringBuilderCache.release(sb));
    }

    public final void LIZ(Scene scene) {
        String strLJIIJJI;
        Iterator it = ((HashSet) this.LJ).iterator();
        while (it.hasNext()) {
            if (((Pair) it.next()).first == scene) {
                if (this.LJFF != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Target scene ");
                    sb.append(scene.getClass().getCanonicalName());
                    sb.append(" is already tracked, last exception ");
                    throw new PreviousExceptionMistakenlyForceCaughtException(StringBuilderCache.release(sb), this.LJFF);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Target scene ");
                sb2.append(scene.getClass().getCanonicalName());
                sb2.append(" is already tracked");
                throw new SceneInternalException(StringBuilderCache.release(sb2));
            }
        }
        InterfaceC2274891DuG interfaceC2274891DuGLJI = LJI(this.LIZ.getParentScene());
        if (interfaceC2274891DuGLJI != null) {
            strLJIIJJI = interfaceC2274891DuGLJI.LJIIJJI(scene.toString());
        } else {
            strLJIIJJI = null;
        }
        ((HashSet) this.LJ).add(Pair.create(scene, strLJIIJJI));
    }

    public static void LJIIJJI(Scene scene, int i) {
        View view = scene.getView();
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    public final void LJIIIZ(AbstractC2274651Dts abstractC2274651Dts, Scene scene, State state, boolean z, Runnable runnable) {
        try {
            if (this.LJI) {
                LJIIJ(abstractC2274651Dts, scene, state, z, runnable);
            } else {
                LJIIIIZZ(abstractC2274651Dts, scene, state, z, runnable);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sce.gr.GroupSceneManager", "moveStateSafely", "java/lang/Throwable", ProfileManager.VERSION);
            this.LJFF = th;
            this.LIZLLL.post(new Runnable() { // from class: X.0lBR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    throw th;
                }
            });
            throw th;
        }
    }

    public static void LJIIIIZZ(AbstractC2274651Dts abstractC2274651Dts, Scene scene, State state, boolean z, Runnable runnable) throws Resources.NotFoundException {
        State state2 = scene.getState();
        if (state2 == state) {
            runnable.run();
            return;
        }
        if (state2.value < state.value) {
            int i = C2274711Dty.LIZ[state2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            scene.dispatchResume();
                            LJIIIIZZ(abstractC2274651Dts, scene, state, z, runnable);
                            return;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unreachable state case ");
                            sb.append(state2.getName());
                            throw new SceneInternalException(StringBuilderCache.release(sb));
                        }
                    }
                    scene.dispatchStart();
                    LJIIIIZZ(abstractC2274651Dts, scene, state, z, runnable);
                    return;
                }
                GroupRecord groupRecordLJFF = abstractC2274651Dts.getGroupSceneManager().LJFF(scene);
                scene.dispatchActivityCreated(groupRecordLJFF.g);
                groupRecordLJFF.g = null;
                LJIIIIZZ(abstractC2274651Dts, scene, state, z, runnable);
                return;
            }
            scene.dispatchAttachActivity(abstractC2274651Dts.requireActivity());
            scene.dispatchAttachScene(abstractC2274651Dts);
            GroupRecord groupRecordLJFF2 = abstractC2274651Dts.getGroupSceneManager().LJFF(scene);
            Bundle bundle = groupRecordLJFF2.g;
            scene.dispatchCreate(bundle);
            ViewGroup viewGroupFindContainerById = abstractC2274651Dts.findContainerById(abstractC2274651Dts.getGroupSceneManager().LIZJ.LIZ(scene).a);
            scene.dispatchCreateView(bundle, viewGroupFindContainerById);
            viewGroupFindContainerById.addView(scene.getView());
            if (groupRecordLJFF2.d) {
                LJIIJJI(scene, 8);
            }
            LJIIIIZZ(abstractC2274651Dts, scene, state, z, runnable);
            return;
        }
        int i2 = C2274711Dty.LIZ[state2.ordinal()];
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        scene.dispatchPause();
                        LJIIIIZZ(abstractC2274651Dts, scene, state, z, runnable);
                        return;
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("unreachable state case ");
                        sb2.append(state2.getName());
                        throw new SceneInternalException(StringBuilderCache.release(sb2));
                    }
                }
                scene.dispatchStop();
                LJIIIIZZ(abstractC2274651Dts, scene, state, z, runnable);
                return;
            }
            if (state == State.VIEW_CREATED) {
                throw new IllegalArgumentException("cant switch state ACTIVITY_CREATED to VIEW_CREATED");
            }
        }
        View view = scene.getView();
        scene.dispatchDestroyView();
        if (z) {
            C2273811DsW.LJFF(view);
        }
        scene.dispatchDestroy();
        scene.dispatchDetachScene();
        scene.dispatchDetachActivity();
        LJIIIIZZ(abstractC2274651Dts, scene, state, z, runnable);
    }

    public static void LJIIJ(AbstractC2274651Dts abstractC2274651Dts, Scene scene, State state, boolean z, Runnable runnable) throws Resources.NotFoundException {
        State state2 = scene.getState();
        if (state2 == state) {
            runnable.run();
            return;
        }
        if (state2.value < state.value) {
            int i = C2274711Dty.LIZ[state2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 6) {
                                GroupRecord groupRecordLJFF = abstractC2274651Dts.getGroupSceneManager().LJFF(scene);
                                Bundle bundle = groupRecordLJFF.g;
                                ViewGroup viewGroupFindContainerById = abstractC2274651Dts.findContainerById(abstractC2274651Dts.getGroupSceneManager().LIZJ.LIZ(scene).a);
                                scene.dispatchCreateView(bundle, viewGroupFindContainerById);
                                viewGroupFindContainerById.addView(scene.getView());
                                if (groupRecordLJFF.d) {
                                    LJIIJJI(scene, 8);
                                }
                                LJIIJ(abstractC2274651Dts, scene, state, z, runnable);
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unreachable state case ");
                            sb.append(state2.getName());
                            throw new SceneInternalException(StringBuilderCache.release(sb));
                        }
                        scene.dispatchResume();
                        LJIIJ(abstractC2274651Dts, scene, state, z, runnable);
                        return;
                    }
                    scene.dispatchStart();
                    LJIIJ(abstractC2274651Dts, scene, state, z, runnable);
                    return;
                }
                GroupRecord groupRecordLJFF2 = abstractC2274651Dts.getGroupSceneManager().LJFF(scene);
                scene.dispatchActivityCreated(groupRecordLJFF2.g);
                groupRecordLJFF2.g = null;
                LJIIJ(abstractC2274651Dts, scene, state, z, runnable);
                return;
            }
            scene.dispatchAttachActivity(abstractC2274651Dts.requireActivity());
            scene.dispatchAttachScene(abstractC2274651Dts);
            scene.dispatchCreate(abstractC2274651Dts.getGroupSceneManager().LJFF(scene).g);
            LJIIJ(abstractC2274651Dts, scene, state, z, runnable);
            return;
        }
        int i2 = C2274711Dty.LIZ[state2.ordinal()];
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        if (i2 == 6) {
                            scene.dispatchDestroy();
                            scene.dispatchDetachScene();
                            scene.dispatchDetachActivity();
                            LJIIJ(abstractC2274651Dts, scene, state, z, runnable);
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("unreachable state case ");
                        sb2.append(state2.getName());
                        throw new SceneInternalException(StringBuilderCache.release(sb2));
                    }
                    scene.dispatchPause();
                    LJIIJ(abstractC2274651Dts, scene, state, z, runnable);
                    return;
                }
                scene.dispatchStop();
                LJIIJ(abstractC2274651Dts, scene, state, z, runnable);
                return;
            }
            if (state == State.VIEW_CREATED) {
                throw new IllegalArgumentException("cant switch state ACTIVITY_CREATED to VIEW_CREATED");
            }
        }
        View view = scene.getView();
        scene.dispatchDestroyView();
        if (z) {
            C2273811DsW.LJFF(view);
        }
        LJIIJ(abstractC2274651Dts, scene, state, z, runnable);
    }
}
