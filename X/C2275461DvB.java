package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.State;
import com.bytedance.scene.logger.LoggerManager;
import com.bytedance.scene.navigation.ActivityStatusRecord;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.scene.navigation.Record;
import com.bytedance.scene.utlity.SceneInternalException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: X.1DvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2275461DvB implements InterfaceC2274691Dtw, InterfaceC2276271DwU {
    public static final RunnableC2276161DwJ LJIIZILJ = new Runnable() { // from class: X.1DwJ
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
        }
    };
    public final NavigationScene LIZ;
    public final NavigationScene LIZJ;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public C2275581DvN LJIIJJI;
    public final boolean LJIIL;
    public final C2275081DuZ LIZIZ = new C2275081DuZ();
    public HandlerC2276151DwI LIZLLL = null;
    public final ArrayDeque<InterfaceC2276221DwP> LJ = new ArrayDeque<>();
    public long LJFF = -1;
    public final C2276091DwC LJI = new C2276091DwC();
    public final List<C2268911Dkc<LifecycleOwner, InterfaceC2276231DwQ>> LJII = new ArrayList();
    public boolean LJIIJ = false;
    public final Set<String> LJIILIIL = new HashSet();
    public int LJIILJJIL = 0;
    public int LJIILL = 0;
    public boolean LJIILLIIL = false;

    public final Record LIZLLL() {
        return this.LIZIZ.LIZIZ();
    }

    public final List<Record> LJ() {
        return this.LIZIZ.LIZJ();
    }

    public final C2275581DvN LJIIL() {
        if (this.LJIIJJI == null) {
            this.LJIIJJI = new C2275581DvN();
        }
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIJI() {
        LJIIL().LIZIZ(new Runnable() { // from class: X.1A9H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    @Override // X.InterfaceC2274691Dtw
    public final boolean LJIJJ() {
        if (((ArrayList) this.LIZIZ.LIZ).size() > 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2274691Dtw
    public final Scene getCurrentScene() {
        Record recordLIZIZ = this.LIZIZ.LIZIZ();
        if (recordLIZIZ != null) {
            return recordLIZIZ.a;
        }
        return null;
    }

    public final boolean LIZ() {
        if (this.LIZ.getState().value >= State.ACTIVITY_CREATED.value) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2274691Dtw
    public final void pop() {
        LoggerManager.getInstance().LIZ("NavigationSceneManager", "pop");
        LJJIJIL(new C2276011Dw4(this, null));
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIIZILJ() {
        C2276091DwC c2276091DwC = this.LJI;
        if (((ArrayList) c2276091DwC.LIZ).size() != 0) {
            ArrayList arrayList = new ArrayList(c2276091DwC.LIZ);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2275201Dul c2275201Dul = (C2275201Dul) it.next();
                it.remove();
                c2275201Dul.LIZ();
            }
            ((ArrayList) c2276091DwC.LIZ).removeAll(arrayList);
        }
        AbstractC2276241DwR.LIZ();
    }

    @Override // X.InterfaceC2274691Dtw
    public final boolean LJJIIJ() {
        ArrayList arrayList = new ArrayList(this.LJII);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2268911Dkc c2268911Dkc = (C2268911Dkc) arrayList.get(size);
            if (((LifecycleOwner) c2268911Dkc.LIZ).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && ((InterfaceC2276231DwQ) c2268911Dkc.LIZIZ).onBackPressed()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJIIJZLJL() {
        if (this.LJ.size() != 0 && LIZ()) {
            LoggerManager.getInstance().LIZ("NavigationSceneManager", "executePendingOperation");
            LJIIL().LIZIZ(new Runnable() { // from class: X.1Dva
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    boolean z2;
                    if (System.currentTimeMillis() - this.a.LJFF > 800) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ArrayList arrayList = new ArrayList(this.a.LJ);
                    for (int i = 0; i < arrayList.size(); i++) {
                        InterfaceC2276221DwP interfaceC2276221DwP = (InterfaceC2276221DwP) arrayList.get(i);
                        C2275461DvB c2275461DvB = this.a;
                        if (i < arrayList.size() - 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c2275461DvB.LJIILLIIL = z2 | z;
                        String strLJIIJJI = this.a.LJIIJJI("NavigationManager executePendingOperation");
                        this.a.LIZIZ(interfaceC2276221DwP, C2275461DvB.LJIIZILJ);
                        this.a.LJIILIIL(strLJIIJJI);
                        this.a.LJIILLIIL = false;
                    }
                    this.a.LJ.removeAll(arrayList);
                    if (this.a.LJ.size() <= 0) {
                        C2275461DvB c2275461DvB2 = this.a;
                        c2275461DvB2.LJFF = -1L;
                        c2275461DvB2.LJIIJ = true;
                        return;
                    }
                    throw new IllegalStateException("why mPendingActionList still have item?");
                }
            });
        }
    }

    @Override // X.InterfaceC2274691Dtw
    public final List<Scene> LJJIIZ() {
        List<Record> listLIZJ = this.LIZIZ.LIZJ();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLIZJ).iterator();
        while (it.hasNext()) {
            arrayList.add(((Record) it.next()).a);
        }
        return arrayList;
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJII() {
        if (this.LJIIIIZZ && this.LJIIJ && ((HashSet) this.LJIILIIL).isEmpty() && this.LJ.isEmpty() && LJIIL().LIZIZ.size() <= 0) {
            this.LJIIJ = false;
            LoggerManager.getInstance().LIZ("NavigationSceneManager", "recycleInvisibleScenes");
            ArrayList arrayList = (ArrayList) this.LIZIZ.LIZJ();
            int size = arrayList.size() - 1;
            int i = size;
            while (true) {
                if (i < 0) {
                    break;
                }
                if (!((Record) arrayList.get(i)).b) {
                    size = i;
                    break;
                }
                i--;
            }
            while (true) {
                size--;
                if (size >= 0) {
                    Record record = (Record) arrayList.get(size);
                    Scene scene = record.a;
                    State state = scene.getState();
                    if (state == State.ACTIVITY_CREATED || state == State.VIEW_CREATED) {
                        if (scene.isSceneRestoreEnabled()) {
                            Bundle bundle = new Bundle();
                            scene.dispatchSaveInstanceState(bundle);
                            record.g = bundle;
                            View view = scene.getView();
                            LJFF(this.LIZ, scene, State.NONE, null, true, null);
                            C2273811DsW.LJFF(view);
                            record.a = C2275081DuZ.LIZ(this.LIZ.requireActivity(), size, record, this.LIZ.b);
                            LoggerManager loggerManager = LoggerManager.getInstance();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("recycle scene ");
                            sb.append(scene);
                            sb.append(" ");
                            sb.append(state.getName());
                            loggerManager.LIZ("NavigationSceneManager", StringBuilderCache.release(sb));
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC2274691Dtw
    public final Record LJIJJLI(Scene scene) {
        return this.LIZIZ.LIZLLL(scene);
    }

    public final void LJJIJIIJIL(ActivityStatusRecord activityStatusRecord) {
        activityStatusRecord.LIZ(this.LIZ.getActivity());
    }

    public final void LJIIIIZZ(Scene scene) {
        if (!this.LIZ.c.LJIIJJI || !(scene instanceof InterfaceC2276251DwS) || scene.getState() != State.STARTED) {
            return;
        }
        LJIIJ(scene, false);
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIILIIL(String str) {
        if (((HashSet) this.LJIILIIL).remove(str)) {
            if (((HashSet) this.LJIILIIL).size() == 0) {
                this.LJIILJJIL = 0;
                return;
            }
            return;
        }
        throw new SceneInternalException("suppressTag not found");
    }

    public final void LJIIIZ(Scene scene) {
        if (!this.LIZ.c.LJIIJJI || !(scene instanceof InterfaceC2276251DwS) || scene.getState() != State.RESUMED) {
            return;
        }
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(scene.requireActivity())) {
            this.LIZ.LLLIIIIL();
        } else {
            LJIIJ(scene, true);
            this.LIZ.LLLIIIIL();
        }
    }

    @Override // X.InterfaceC2274691Dtw
    public final String LJIIJJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        int i = this.LJIILJJIL;
        this.LJIILJJIL = i + 1;
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (((HashSet) this.LJIILIIL).add(strRelease)) {
            return strRelease;
        }
        throw new SceneInternalException("suppressTag already exists");
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIILLIIL(InterfaceC2276231DwQ interfaceC2276231DwQ) {
        C2268911Dkc c2268911Dkc;
        int size = ((ArrayList) this.LJII).size() - 1;
        while (true) {
            if (size >= 0) {
                c2268911Dkc = (C2268911Dkc) ((ArrayList) this.LJII).get(size);
                if (c2268911Dkc.LIZIZ == interfaceC2276231DwQ) {
                    break;
                } else {
                    size--;
                }
            } else {
                c2268911Dkc = null;
                break;
            }
        }
        ((ArrayList) this.LJII).remove(c2268911Dkc);
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIJ(final State state) {
        if (this.LJIIL && this.LJIIJJI == null) {
            String strLJIIJJI = LJIIJJI("NavigationManager dispatchChildrenState");
            LJJIJL(state, true, true, null);
            LJIILIIL(strLJIIJJI);
            return;
        }
        LJIIL().LIZIZ(new Runnable() { // from class: X.1Dvw
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b = true;
            public final /* synthetic */ boolean c = true;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJIIJJI2 = this.d.LJIIJJI("NavigationManager dispatchChildrenState");
                final C2275461DvB c2275461DvB = this.d;
                final State state2 = state;
                final boolean z = this.b;
                final boolean z2 = this.c;
                c2275461DvB.LIZIZ(new InterfaceC2276221DwP(state2, z, z2) { // from class: X.1DwG
                    public final State LIZ;
                    public final boolean LIZIZ;
                    public final boolean LIZJ;

                    @Override // X.InterfaceC2276221DwP
                    public final void execute(Runnable runnable) {
                        this.LIZLLL.LJJIJL(this.LIZ, this.LIZIZ, this.LIZJ, runnable);
                    }

                    {
                        this.LIZ = state2;
                        this.LIZIZ = z;
                        this.LIZJ = z2;
                    }
                }, C2275461DvB.LJIIZILJ);
                this.d.LJIILIIL(strLJIIJJI2);
            }
        });
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJ(final State state) {
        if (this.LJIIL && this.LJIIJJI == null) {
            String strLJIIJJI = LJIIJJI("NavigationManager dispatchCurrentChildState");
            LJJIJLIJ(state, null);
            LJIILIIL(strLJIIJJI);
            return;
        }
        LJIIL().LIZIZ(new Runnable() { // from class: X.1Dvv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJIIJJI2 = this.b.LJIIJJI("NavigationManager dispatchCurrentChildState");
                final C2275461DvB c2275461DvB = this.b;
                final State state2 = state;
                c2275461DvB.LIZIZ(new InterfaceC2276221DwP(state2) { // from class: X.1DwH
                    public final State LIZ;

                    @Override // X.InterfaceC2276221DwP
                    public final void execute(Runnable runnable) {
                        this.LIZIZ.LJJIJLIJ(this.LIZ, runnable);
                    }

                    {
                        this.LIZ = state2;
                    }
                }, C2275461DvB.LJIIZILJ);
                this.b.LJIILIIL(strLJIIJJI2);
            }
        });
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJI(final C673800QOh c673800QOh) {
        LoggerManager.getInstance().LIZ("NavigationSceneManager", "pop with PopOptions");
        if (c673800QOh.LIZIZ) {
            final C2275581DvN c2275581DvNLJIIL = LJIIL();
            LJJIJIL(new InterfaceC2276221DwP(this, c2275581DvNLJIIL, c673800QOh) { // from class: X.1Dw5
                public final InterfaceC2276271DwU LIZ;
                public final C2275581DvN LIZIZ;
                public final C673800QOh LIZJ;

                @Override // X.InterfaceC2276221DwP
                public final void execute(Runnable runnable) {
                    ((C2275461DvB) this.LIZ).LJ();
                    this.LIZJ.getClass();
                    final InterfaceC2276271DwU interfaceC2276271DwU = this.LIZ;
                    final C2275581DvN c2275581DvN = this.LIZIZ;
                    final C673800QOh c673800QOh2 = this.LIZJ;
                    final AbstractC2275091Dua abstractC2275091Dua = c673800QOh2.LIZ;
                    new InterfaceC2276221DwP(interfaceC2276271DwU, c2275581DvN, abstractC2275091Dua, c673800QOh2) { // from class: X.1Dw6
                        public final InterfaceC2276271DwU LIZ;
                        public final C2275581DvN LIZIZ;
                        public final AbstractC2275091Dua LIZJ;
                        public final C673800QOh LIZLLL;

                        @Override // X.InterfaceC2276221DwP
                        public final void execute(Runnable runnable2) {
                            new C2275671DvW(this.LIZ, this.LIZIZ, this.LIZJ, 1, this.LIZLLL).execute(runnable2);
                        }

                        {
                            this.LIZ = interfaceC2276271DwU;
                            this.LIZIZ = c2275581DvN;
                            this.LIZLLL = c673800QOh2;
                            this.LIZJ = abstractC2275091Dua;
                        }
                    }.execute(runnable);
                }

                {
                    this.LIZ = this;
                    this.LIZIZ = c2275581DvNLJIIL;
                    this.LIZJ = c673800QOh;
                }
            });
        } else {
            LJJIJIL(new InterfaceC2276221DwP(c673800QOh) { // from class: X.1Dvx
                public final C673800QOh LIZ;

                @Override // X.InterfaceC2276221DwP
                public final void execute(Runnable runnable) {
                    this.LIZIZ.LIZIZ.LIZJ();
                    this.LIZ.getClass();
                    new C2276011Dw4(this.LIZIZ, this.LIZ.LIZ).execute(runnable);
                }

                {
                    this.LIZ = c673800QOh;
                }
            });
        }
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJIFFI(final Scene scene) {
        LoggerManager loggerManager = LoggerManager.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove ");
        sb.append(scene);
        loggerManager.LIZ("NavigationSceneManager", StringBuilderCache.release(sb));
        LJJIJIL(new InterfaceC2276221DwP(scene) { // from class: X.1DvT
            public final Scene LIZ;

            @Override // X.InterfaceC2276221DwP
            public final void execute(Runnable runnable) {
                if (this.LIZIZ.getCurrentScene() == this.LIZ) {
                    new C2276011Dw4(this.LIZIZ, null).execute(runnable);
                    return;
                }
                ArrayList arrayList = (ArrayList) this.LIZIZ.LIZIZ.LIZJ();
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    Record record = (Record) arrayList.get(size);
                    if (record.a == this.LIZ) {
                        if (size == arrayList.size() - 2) {
                            this.LIZIZ.LJIIZILJ();
                        }
                        State state = this.LIZ.getState();
                        C2275461DvB c2275461DvB = this.LIZIZ;
                        c2275461DvB.LJFF(c2275461DvB.LIZ, this.LIZ, State.NONE, null, false, null);
                        this.LIZIZ.LIZIZ.LJ(record);
                        if (size > 0) {
                            Record record2 = (Record) arrayList.get(size - 1);
                            C2275461DvB c2275461DvB2 = this.LIZIZ;
                            if (c2275461DvB2.LJIIIIZZ) {
                                if (state == State.STARTED || state == State.RESUMED) {
                                    c2275461DvB2.LJFF(c2275461DvB2.LIZ, record2.a, state, record2.g, false, null);
                                    record2.g = null;
                                }
                            } else {
                                c2275461DvB2.LJFF(c2275461DvB2.LIZ, record2.a, state, null, false, null);
                            }
                        }
                    }
                }
                runnable.run();
            }

            {
                this.LIZ = scene;
            }
        });
    }

    public C2275461DvB(NavigationScene navigationScene) {
        this.LJIIJJI = null;
        this.LJIIL = false;
        this.LIZ = navigationScene;
        this.LIZJ = navigationScene;
        this.LJIIIIZZ = navigationScene.c.LJFF;
        this.LJIIIZ = navigationScene.isSeparateCreateFromCreateView();
        boolean z = navigationScene.LLLFF().LJIIL;
        this.LJIIL = z;
        if (z) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = new C2275581DvN();
        }
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIILL(Bundle bundle) {
        Record recordLIZLLL = LIZLLL();
        if (recordLIZLLL != null) {
            recordLIZLLL.LIZJ();
        }
        this.LIZIZ.LJI(bundle);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it = ((ArrayList) this.LIZIZ.LIZJ()).iterator();
        while (it.hasNext()) {
            Record record = (Record) it.next();
            Scene scene = record.a;
            if (this.LJIIIIZZ && record.g != null && scene.getState() == State.NONE) {
                arrayList.add(record.g);
            } else if (scene.isSceneRestoreEnabled()) {
                Bundle bundle2 = new Bundle();
                scene.dispatchSaveInstanceState(bundle2);
                arrayList.add(bundle2);
            }
        }
        bundle.putParcelableArrayList("bd-scene-nav:navigation_scene_manager", arrayList);
    }

    public final void LJJIJIL(final InterfaceC2276221DwP interfaceC2276221DwP) {
        if (LIZ()) {
            if (((HashSet) this.LJIILIIL).size() <= 0 && this.LJIILL <= 0) {
                LJIIL().LIZIZ(new AbstractRunnableC2276191DwM() { // from class: X.1Dvu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strLJIIJJI = this.b.LJIIJJI("NavigationManager execute operation directly");
                        this.b.LIZIZ(interfaceC2276221DwP, C2275461DvB.LJIIZILJ);
                        this.b.LJIILIIL(strLJIIJJI);
                        this.b.LJIIJ = true;
                    }
                });
                return;
            }
            AbstractRunnableC2276191DwM abstractRunnableC2276191DwM = new AbstractRunnableC2276191DwM() { // from class: X.1DvO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2275461DvB c2275461DvB = this.b;
                    c2275461DvB.LJIILL--;
                    if (((HashSet) c2275461DvB.LJIILIIL).size() <= 0) {
                        if (this.b.LIZ()) {
                            String strLJIIJJI = this.b.LJIIJJI("NavigationManager execute operation by Handler.post()");
                            this.b.LIZIZ(interfaceC2276221DwP, C2275461DvB.LJIIZILJ);
                            this.b.LJIILIIL(strLJIIJJI);
                            this.b.LJIIJ = true;
                            return;
                        }
                        this.b.LJ.addLast(interfaceC2276221DwP);
                        this.b.LJFF = System.currentTimeMillis();
                        return;
                    }
                    String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, this.b.LJIILIIL);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("miss endSuppressStackOperation(), mIsNavigationStateChangeInProgress content ");
                    sb.append(strJoin);
                    throw new SceneInternalException(StringBuilderCache.release(sb));
                }
            };
            this.LJIILL++;
            C2275581DvN c2275581DvNLJIIL = LJIIL();
            c2275581DvNLJIIL.getClass();
            C20342614c1.LIZ();
            c2275581DvNLJIIL.LIZIZ.add(abstractRunnableC2276191DwM);
            c2275581DvNLJIIL.LIZ.post(c2275581DvNLJIIL.LIZLLL);
            return;
        }
        this.LJ.addLast(interfaceC2276221DwP);
        this.LJFF = System.currentTimeMillis();
    }

    @Override // X.InterfaceC2274691Dtw
    public final void onWindowFocusChanged(final boolean z) {
        if (!this.LIZ.c.LJIIJJI) {
            return;
        }
        LoggerManager loggerManager = LoggerManager.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWindowFocusChanged ");
        sb.append(z);
        loggerManager.LIZ("NavigationSceneManager", StringBuilderCache.release(sb));
        if (LJIIL().LIZIZ.size() > 0) {
            LoggerManager.getInstance().LIZ("NavigationSceneManager", "sync window focus by SceneMessageQueue");
            AbstractRunnableC2276191DwM abstractRunnableC2276191DwM = new AbstractRunnableC2276191DwM() { // from class: X.1DwF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.onWindowFocusChanged(z);
                }
            };
            C2275581DvN c2275581DvNLJIIL = LJIIL();
            c2275581DvNLJIIL.getClass();
            C20342614c1.LIZ();
            c2275581DvNLJIIL.LIZIZ.add(abstractRunnableC2276191DwM);
            c2275581DvNLJIIL.LIZ.post(c2275581DvNLJIIL.LIZLLL);
            return;
        }
        Scene currentScene = getCurrentScene();
        if (currentScene instanceof InterfaceC2276251DwS) {
            LJIIJ(currentScene, z);
            return;
        }
        ArrayList arrayList = new ArrayList(LJJIIZ());
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) instanceof InterfaceC2276251DwS) {
                return;
            }
        }
        LoggerManager.getInstance().LIZ("NavigationSceneManager", "uninstall useless WindowFocusChangeListener");
        NavigationScene navigationScene = this.LIZ;
        if (!navigationScene.c.LJIIJJI || !navigationScene.p || navigationScene.getView() == null) {
            return;
        }
        navigationScene.p = false;
        navigationScene.getView().getViewTreeObserver().removeOnWindowFocusChangeListener(navigationScene.q);
        navigationScene.q = null;
    }

    public static State LIZJ(State state, State state2) {
        if (state.value > state2.value) {
            return state2;
        }
        return state;
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIILJJIL(LifecycleOwner lifecycleOwner, InterfaceC2276231DwQ interfaceC2276231DwQ) {
        ((ArrayList) this.LJII).add(new C2268911Dkc(lifecycleOwner, interfaceC2276231DwQ));
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJIJ(Scene scene, C2274001Dsp c2274001Dsp) {
        Record recordLIZLLL = this.LIZIZ.LIZLLL(scene);
        if (recordLIZLLL != null) {
            recordLIZLLL.e = c2274001Dsp;
            return;
        }
        throw new IllegalArgumentException("Scene is not found in stack");
    }

    public final void LIZIZ(InterfaceC2276221DwP interfaceC2276221DwP, Runnable runnable) {
        try {
            interfaceC2276221DwP.execute(runnable);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sce.navigation.NavigationSceneManager", "exeope1saf1", "java/lang/Throwable", ProfileManager.VERSION);
            if (this.LIZLLL == null) {
                HandlerC2276151DwI handlerC2276151DwI = new HandlerC2276151DwI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(handlerC2276151DwI, "NavigationSceneManager_executeOperationSafely_mThrowableHandler");
                this.LIZLLL = handlerC2276151DwI;
            }
            this.LIZLLL.post(new Runnable() { // from class: X.0lBT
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
    public final void LJIIJ(Scene scene, boolean z) {
        NavigationScene navigationScene = this.LIZ;
        if (!navigationScene.c.LJIIJJI || !(scene instanceof InterfaceC2276251DwS)) {
            return;
        }
        Record recordLJIJJLI = navigationScene.d.LJIJJLI(scene);
        if (recordLJIJJLI.k == z) {
            return;
        }
        ((InterfaceC2276251DwS) scene).LIZ();
        recordLJIJJLI.k = z;
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJIII(final Scene scene, final boolean z) {
        if (scene != null) {
            LoggerManager loggerManager = LoggerManager.getInstance();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeTranslucent ");
            sb.append(scene.toString());
            loggerManager.LIZ("NavigationSceneManager", StringBuilderCache.release(sb));
            LJJIJIL(new InterfaceC2276221DwP(scene, z) { // from class: X.1DvJ
                public final Scene LIZ;
                public final boolean LIZIZ;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r11v0 */
                /* JADX WARN: Type inference failed for: r11v1, types: [android.os.Bundle, java.lang.Runnable] */
                /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Runnable] */
                /* JADX WARN: Type inference failed for: r11v3 */
                /* JADX WARN: Type inference failed for: r11v4 */
                @Override // X.InterfaceC2276221DwP
                public final void execute(Runnable runnable) throws Resources.NotFoundException {
                    State state;
                    Drawable drawableLIZLLL;
                    this.LIZJ.LJIIZILJ();
                    if (this.LIZJ.LIZ()) {
                        Record recordLJIJJLI = this.LIZJ.LJIJJLI(this.LIZ);
                        if (recordLJIJJLI == null) {
                            runnable.run();
                            return;
                        }
                        boolean z2 = recordLJIJJLI.b;
                        boolean z3 = this.LIZIZ;
                        if (z2 == z3) {
                            runnable.run();
                            return;
                        }
                        recordLJIJJLI.b = z3;
                        ?? r11 = 0;
                        if (recordLJIJJLI.f) {
                            View view = this.LIZ.getView();
                            if (this.LIZIZ) {
                                drawableLIZLLL = null;
                            } else {
                                C2275461DvB c2275461DvB = this.LIZJ;
                                Scene scene2 = this.LIZ;
                                int i = c2275461DvB.LIZ.c.LJ;
                                if (i > 0) {
                                    drawableLIZLLL = scene2.requireSceneContext().getResources().getDrawable(i);
                                } else {
                                    drawableLIZLLL = C2273811DsW.LIZLLL(scene2.requireSceneContext());
                                }
                            }
                            view.setBackgroundDrawable(drawableLIZLLL);
                        }
                        ArrayList arrayList = (ArrayList) this.LIZJ.LIZIZ.LIZJ();
                        if (arrayList.size() == 1) {
                            runnable.run();
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = 0;
                        boolean z4 = false;
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            Record record = (Record) arrayList.get(size);
                            if (!z4) {
                                if (record == recordLJIJJLI) {
                                    z4 = true;
                                }
                            } else {
                                arrayList2.add(record);
                                if (!record.b) {
                                    break;
                                }
                            }
                        }
                        if (arrayList2.size() > 1) {
                            Collections.reverse(arrayList2);
                        }
                        State state2 = recordLJIJJLI.a.getState();
                        if (this.LIZIZ) {
                            state = State.STARTED;
                        } else {
                            state = State.ACTIVITY_CREATED;
                        }
                        State stateLIZJ = C2275461DvB.LIZJ(state2, state);
                        while (i2 < arrayList2.size()) {
                            Record record2 = (Record) arrayList2.get(i2);
                            if (this.LIZJ.LJIIIIZZ && record2.a.getView() == null) {
                                C2275461DvB c2275461DvB2 = this.LIZJ;
                                c2275461DvB2.LJFF(c2275461DvB2.LIZ, record2.a, stateLIZJ, record2.g, false, r11);
                                record2.g = r11;
                            } else {
                                C2275461DvB c2275461DvB3 = this.LIZJ;
                                stateLIZJ = stateLIZJ;
                                Bundle bundle = r11;
                                r11 = r11;
                                c2275461DvB3.LJFF(c2275461DvB3.LIZ, record2.a, stateLIZJ, bundle, false, r11);
                            }
                            i2++;
                            r11 = r11;
                        }
                        runnable.run();
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Can't change translucent, current NavigationScene state ");
                    sb2.append(this.LIZJ.LIZ.getState().name);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }

                {
                    this.LIZ = scene;
                    this.LIZIZ = z;
                }
            });
            return;
        }
        throw new NullPointerException("scene can't be null");
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJIIZI(final Class cls, final C2275051DuW c2275051DuW) {
        LoggerManager loggerManager = LoggerManager.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popTo ");
        sb.append(cls);
        loggerManager.LIZ("NavigationSceneManager", StringBuilderCache.release(sb));
        LJJIJIL(new InterfaceC2276221DwP(cls, c2275051DuW) { // from class: X.1DvX
            public final Class<? extends Scene> LIZ;
            public final AbstractC2275091Dua LIZIZ;

            @Override // X.InterfaceC2276221DwP
            public final void execute(Runnable runnable) {
                ArrayList arrayList = (ArrayList) this.LIZJ.LIZIZ.LIZJ();
                int i = 0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((Record) arrayList.get(size)).a.getClass() == this.LIZ) {
                        if (i == 0) {
                            runnable.run();
                            return;
                        } else {
                            new C2275501DvF(this.LIZJ, this.LIZIZ, i).execute(runnable);
                            return;
                        }
                    }
                    i++;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Cant find ");
                sb2.append(this.LIZ.getSimpleName());
                sb2.append(" in backStack");
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }

            {
                this.LIZ = cls;
                this.LIZIZ = c2275051DuW;
            }
        });
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJIJIIJI(Scene scene, C2268891Dka c2268891Dka) {
        if (scene != null) {
            if (c2268891Dka.LJ) {
                LoggerManager loggerManager = LoggerManager.getInstance();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("push ");
                sb.append(scene.toString());
                sb.append(" by post");
                loggerManager.LIZ("NavigationSceneManager", StringBuilderCache.release(sb));
                LJJIJIL(new C2275631DvS(this, LJIIL(), scene, c2268891Dka));
                return;
            }
            LoggerManager loggerManager2 = LoggerManager.getInstance();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("push ");
            sb2.append(scene.toString());
            loggerManager2.LIZ("NavigationSceneManager", StringBuilderCache.release(sb2));
            LJJIJIL(new C2275481DvD(this, scene, c2268891Dka));
            return;
        }
        throw new NullPointerException("scene can't be null");
    }

    public final void LJJIJLIJ(State state, Runnable runnable) {
        State state2;
        if (LIZLLL() == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        ArrayList arrayList = (ArrayList) this.LIZIZ.LIZJ();
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            Record record = (Record) arrayList.get(size);
            if (size == arrayList.size() - 1) {
                LJFF(this.LIZ, record.a, state, null, true, runnable);
                if (!record.b) {
                    break;
                }
            } else {
                if (state == State.RESUMED) {
                    state2 = State.STARTED;
                } else {
                    state2 = State.STARTED;
                    if (state != state2 && state != (state2 = State.ACTIVITY_CREATED) && state != (state2 = State.VIEW_CREATED)) {
                        state2 = null;
                    }
                }
                LJFF(this.LIZ, record.a, state2, null, true, runnable);
                if (!record.b) {
                    break;
                }
            }
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void LJJIJL(State state, boolean z, boolean z2, Runnable runnable) {
        if (LIZLLL() == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<Record> listLIZJ = this.LIZIZ.LIZJ();
        if (z) {
            ArrayList arrayList = new ArrayList(listLIZJ);
            Collections.reverse(arrayList);
            listLIZJ = arrayList;
        }
        for (int i = 0; i < listLIZJ.size(); i++) {
            LJFF(this.LIZ, listLIZJ.get(i).a, state, null, z2, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIL(Context context, Bundle bundle, InterfaceC709770Rm0 interfaceC709770Rm0, State state) {
        this.LIZIZ.LJFF(context, bundle, interfaceC709770Rm0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("bd-scene-nav:navigation_scene_manager");
        List<Record> listLIZJ = this.LIZIZ.LIZJ();
        int i = 0;
        if (this.LJIIIIZZ) {
            ArrayList arrayList = (ArrayList) listLIZJ;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    if (!((Record) arrayList.get(size)).b) {
                        break;
                    }
                } else {
                    size = 0;
                    break;
                }
            }
            for (int i2 = size; i2 <= arrayList.size() - 1; i2++) {
                Record record = (Record) arrayList.get(i2);
                LJFF(this.LIZ, record.a, state, (Bundle) parcelableArrayList.get(i2), false, null);
                if (i2 == arrayList.size() - 1) {
                    LJJIJIIJIL(record.c);
                }
            }
            while (i < size) {
                ((Record) arrayList.get(i)).g = (Bundle) parcelableArrayList.get(i);
                i++;
            }
            return;
        }
        while (true) {
            ArrayList arrayList2 = (ArrayList) listLIZJ;
            if (i <= arrayList2.size() - 1) {
                LJFF(this.LIZ, ((Record) arrayList2.get(i)).a, state, (Bundle) parcelableArrayList.get(i), false, null);
                i++;
            } else {
                return;
            }
        }
    }

    public final void LJFF(NavigationScene navigationScene, Scene scene, State state, Bundle bundle, boolean z, Runnable runnable) {
        if (this.LJIIIZ) {
            LJII(navigationScene, scene, state, bundle, z, runnable);
        } else {
            LJI(navigationScene, scene, state, bundle, z, runnable);
        }
    }

    public static void LJI(NavigationScene navigationScene, Scene scene, State state, Bundle bundle, boolean z, Runnable runnable) {
        State state2 = scene.getState();
        if (state2 == state) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (state2.value < state.value) {
            int i = C2274721Dtz.LIZ[state2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            scene.dispatchResume();
                            ((C2275461DvB) navigationScene.d).LJIIIZ(scene);
                            LJI(navigationScene, scene, state, bundle, z, runnable);
                            return;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unreachable state case ");
                            sb.append(state2.getName());
                            throw new SceneInternalException(StringBuilderCache.release(sb));
                        }
                    }
                    scene.getView().setVisibility(0);
                    scene.dispatchStart();
                    LJI(navigationScene, scene, state, bundle, z, runnable);
                    return;
                }
                scene.dispatchActivityCreated(bundle);
                LJI(navigationScene, scene, state, bundle, z, runnable);
                return;
            }
            scene.dispatchAttachActivity(navigationScene.requireActivity());
            scene.dispatchAttachScene(navigationScene);
            scene.dispatchCreate(bundle);
            FrameLayout frameLayout = navigationScene.e;
            scene.dispatchCreateView(bundle, frameLayout);
            if (!z) {
                if (scene.getView().getBackground() == null) {
                    Record recordLJIJJLI = navigationScene.d.LJIJJLI(scene);
                    if (!recordLJIJJLI.b) {
                        C2274671Dtu c2274671Dtu = navigationScene.c;
                        if (c2274671Dtu.LIZLLL) {
                            int i2 = c2274671Dtu.LJ;
                            if (i2 > 0) {
                                scene.getView().setBackgroundDrawable(scene.requireSceneContext().getResources().getDrawable(i2));
                            } else {
                                scene.getView().setBackgroundDrawable(C2273811DsW.LIZLLL(scene.requireSceneContext()));
                            }
                            recordLJIJJLI.f = true;
                        }
                    }
                }
                if (bundle != null) {
                    frameLayout.addView(scene.getView(), C2274621Dtp.LIZ(navigationScene, navigationScene.c, scene));
                } else {
                    frameLayout.addView(scene.getView());
                }
            }
            scene.getView().setVisibility(8);
            LJI(navigationScene, scene, state, bundle, z, runnable);
            return;
        }
        int i3 = C2274721Dtz.LIZ[state2.ordinal()];
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 != 4) {
                    if (i3 == 5) {
                        scene.dispatchPause();
                        ((C2275461DvB) navigationScene.d).LJIIIIZZ(scene);
                        LJI(navigationScene, scene, state, bundle, z, runnable);
                        return;
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("unreachable state case ");
                        sb2.append(state2.getName());
                        throw new SceneInternalException(StringBuilderCache.release(sb2));
                    }
                }
                scene.dispatchStop();
                if (!z) {
                    scene.getView().setVisibility(8);
                }
                LJI(navigationScene, scene, state, bundle, z, runnable);
                return;
            }
            if (state == State.VIEW_CREATED) {
                throw new IllegalArgumentException("cant switch state ACTIVITY_CREATED to VIEW_CREATED");
            }
        }
        if (scene instanceof InterfaceC2276251DwS) {
            C20342614c1.LIZ();
            WeakHashMap<Scene, C2269231Dl8> weakHashMap = C2269221Dl7.LIZ;
            if (weakHashMap.size() > 0) {
                weakHashMap.remove(scene);
            }
        }
        View view = scene.getView();
        scene.dispatchDestroyView();
        if (!z) {
            C2273811DsW.LJFF(view);
        }
        scene.dispatchDestroy();
        scene.dispatchDetachScene();
        scene.dispatchDetachActivity();
        LJI(navigationScene, scene, state, bundle, z, runnable);
    }

    public static void LJII(NavigationScene navigationScene, Scene scene, State state, Bundle bundle, boolean z, Runnable runnable) {
        State state2 = scene.getState();
        if (state2 == state) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (state2.value < state.value) {
            int i = C2274721Dtz.LIZ[state2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 6) {
                                FrameLayout frameLayout = navigationScene.e;
                                scene.dispatchCreateView(bundle, frameLayout);
                                if (!z) {
                                    if (scene.getView().getBackground() == null) {
                                        Record recordLJIJJLI = navigationScene.d.LJIJJLI(scene);
                                        if (!recordLJIJJLI.b) {
                                            C2274671Dtu c2274671Dtu = navigationScene.c;
                                            if (c2274671Dtu.LIZLLL) {
                                                int i2 = c2274671Dtu.LJ;
                                                if (i2 > 0) {
                                                    scene.getView().setBackgroundDrawable(scene.requireSceneContext().getResources().getDrawable(i2));
                                                } else {
                                                    scene.getView().setBackgroundDrawable(C2273811DsW.LIZLLL(scene.requireSceneContext()));
                                                }
                                                recordLJIJJLI.f = true;
                                            }
                                        }
                                    }
                                    if (bundle != null) {
                                        frameLayout.addView(scene.getView(), C2274621Dtp.LIZ(navigationScene, navigationScene.c, scene));
                                    } else {
                                        frameLayout.addView(scene.getView());
                                    }
                                }
                                scene.getView().setVisibility(8);
                                LJII(navigationScene, scene, state, bundle, z, runnable);
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unreachable state case ");
                            sb.append(state2.getName());
                            throw new SceneInternalException(StringBuilderCache.release(sb));
                        }
                        scene.dispatchResume();
                        ((C2275461DvB) navigationScene.d).LJIIIZ(scene);
                        LJII(navigationScene, scene, state, bundle, z, runnable);
                        return;
                    }
                    scene.getView().setVisibility(0);
                    scene.dispatchStart();
                    LJII(navigationScene, scene, state, bundle, z, runnable);
                    return;
                }
                scene.dispatchActivityCreated(bundle);
                LJII(navigationScene, scene, state, bundle, z, runnable);
                return;
            }
            scene.dispatchAttachActivity(navigationScene.requireActivity());
            scene.dispatchAttachScene(navigationScene);
            scene.dispatchCreate(bundle);
            LJII(navigationScene, scene, state, bundle, z, runnable);
            return;
        }
        int i3 = C2274721Dtz.LIZ[state2.ordinal()];
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 == 6) {
                            scene.dispatchDestroy();
                            scene.dispatchDetachScene();
                            scene.dispatchDetachActivity();
                            LJII(navigationScene, scene, state, bundle, z, runnable);
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("unreachable state case ");
                        sb2.append(state2.getName());
                        throw new SceneInternalException(StringBuilderCache.release(sb2));
                    }
                    scene.dispatchPause();
                    ((C2275461DvB) navigationScene.d).LJIIIIZZ(scene);
                    LJII(navigationScene, scene, state, bundle, z, runnable);
                    return;
                }
                scene.dispatchStop();
                if (!z) {
                    scene.getView().setVisibility(8);
                }
                LJII(navigationScene, scene, state, bundle, z, runnable);
                return;
            }
            if (state == State.VIEW_CREATED) {
                throw new IllegalArgumentException("cant switch state ACTIVITY_CREATED to VIEW_CREATED");
            }
        }
        if (scene instanceof InterfaceC2276251DwS) {
            C20342614c1.LIZ();
            WeakHashMap<Scene, C2269231Dl8> weakHashMap = C2269221Dl7.LIZ;
            if (weakHashMap.size() > 0) {
                weakHashMap.remove(scene);
            }
        }
        View view = scene.getView();
        scene.dispatchDestroyView();
        if (!z) {
            C2273811DsW.LJFF(view);
        }
        LJII(navigationScene, scene, state, bundle, z, runnable);
    }
}
