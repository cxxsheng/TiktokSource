package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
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

/* renamed from: X.1Dv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2275441Dv9 implements InterfaceC2274691Dtw {
    public static final RunnableC2276171DwK LJIIL = new Runnable() { // from class: X.1DwK
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
        }
    };
    public final NavigationScene LIZ;
    public final C2275081DuZ LIZIZ = new C2275081DuZ();
    public final NavigationScene LIZJ;
    public final HandlerC2276151DwI LIZLLL;
    public final ArrayDeque<InterfaceC2276201DwN> LJ;
    public long LJFF;
    public final C2276101DwD LJI;
    public final List<C2268911Dkc<LifecycleOwner, InterfaceC2276231DwQ>> LJII;
    public final Set<String> LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;

    @Override // X.InterfaceC2274691Dtw
    public final void LJIJI() {
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJII() {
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
        LoggerManager.getInstance().LIZ("NavigationSceneManagerV1", "pop");
        LIZLLL(new C2276061Dw9(this, null));
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIIZILJ() {
        C2276101DwD c2276101DwD = this.LJI;
        if (((ArrayList) c2276101DwD.LIZ).size() != 0) {
            ArrayList arrayList = new ArrayList(c2276101DwD.LIZ);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2275201Dul c2275201Dul = (C2275201Dul) it.next();
                it.remove();
                c2275201Dul.LIZ();
            }
            ((ArrayList) c2276101DwD.LIZ).removeAll(arrayList);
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
    public final void LJJIIJZLJL() {
        boolean z;
        boolean z2;
        if (this.LJ.size() != 0 && LIZ()) {
            LoggerManager.getInstance().LIZ("NavigationSceneManagerV1", "executePendingOperation");
            if (System.currentTimeMillis() - this.LJFF > 800) {
                z = true;
            } else {
                z = false;
            }
            ArrayList arrayList = new ArrayList(this.LJ);
            for (int i = 0; i < arrayList.size(); i++) {
                InterfaceC2276201DwN interfaceC2276201DwN = (InterfaceC2276201DwN) arrayList.get(i);
                if (i < arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.LJIIJJI = z2 | z;
                String strLJIIJJI = LJIIJJI("NavigationManager executePendingOperation");
                LIZIZ(interfaceC2276201DwN);
                LJIILIIL(strLJIIJJI);
                this.LJIIJJI = false;
            }
            this.LJ.removeAll(arrayList);
            if (this.LJ.size() <= 0) {
                this.LJFF = -1L;
                return;
            }
            throw new IllegalStateException("why mPendingActionList still have item?");
        }
    }

    @Override // X.InterfaceC2274691Dtw
    public final Record LJIJJLI(Scene scene) {
        return this.LIZIZ.LIZLLL(scene);
    }

    @Override // X.InterfaceC2274691Dtw
    public final void onWindowFocusChanged(boolean z) {
        throw new IllegalStateException("onWindowFocusChanged is not supported");
    }

    public final void LIZIZ(InterfaceC2276201DwN interfaceC2276201DwN) {
        try {
            interfaceC2276201DwN.execute();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sce.navigation.NavigationSceneManagerV1", "exeope1saf1", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZLLL.post(new Runnable() { // from class: X.0lBU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    throw th;
                }
            });
            throw th;
        }
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIILIIL(String str) {
        if (((HashSet) this.LJIIIIZZ).remove(str)) {
            if (((HashSet) this.LJIIIIZZ).size() == 0) {
                this.LJIIIZ = 0;
                return;
            }
            return;
        }
        throw new SceneInternalException("suppressTag not found");
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIJ(final State state) {
        String strLJIIJJI = LJIIJJI("NavigationManager dispatchChildrenState");
        LIZIZ(new InterfaceC2276201DwN(state) { // from class: X.1Dvf
            public final State LIZ;
            public final boolean LIZIZ = true;

            @Override // X.InterfaceC2276201DwN
            public final void execute() {
                if (this.LIZJ.LIZIZ.LIZIZ() == null) {
                    return;
                }
                List<Record> listLIZJ = this.LIZJ.LIZIZ.LIZJ();
                if (this.LIZIZ) {
                    ArrayList arrayList = new ArrayList(listLIZJ);
                    Collections.reverse(arrayList);
                    listLIZJ = arrayList;
                }
                for (int i = 0; i < listLIZJ.size(); i++) {
                    C2275441Dv9.LIZJ(this.LIZJ.LIZ, listLIZJ.get(i).a, this.LIZ, null, true, null);
                }
            }

            {
                this.LIZ = state;
            }
        });
        LJIILIIL(strLJIIJJI);
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJ(final State state) {
        String strLJIIJJI = LJIIJJI("NavigationManager dispatchCurrentChildState");
        LIZIZ(new InterfaceC2276201DwN(state) { // from class: X.1Dvd
            public final State LIZ;

            @Override // X.InterfaceC2276201DwN
            public final void execute() {
                State state2;
                RunnableC2276171DwK runnableC2276171DwK = C2275441Dv9.LJIIL;
                if (this.LIZIZ.LIZIZ.LIZIZ() == null) {
                    return;
                }
                List<Record> listLIZJ = this.LIZIZ.LIZIZ.LIZJ();
                State state3 = this.LIZ;
                ArrayList arrayList = (ArrayList) listLIZJ;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Record record = (Record) arrayList.get(size);
                    if (size == arrayList.size() - 1) {
                        C2275441Dv9.LIZJ(this.LIZIZ.LIZ, record.a, state3, null, true, runnableC2276171DwK);
                        if (!record.b) {
                            return;
                        }
                    } else {
                        if (state3 == State.RESUMED) {
                            state2 = State.STARTED;
                        } else {
                            state2 = State.STARTED;
                            if (state3 != state2 && state3 != (state2 = State.ACTIVITY_CREATED) && state3 != (state2 = State.VIEW_CREATED)) {
                                state2 = null;
                            }
                        }
                        C2275441Dv9.LIZJ(this.LIZIZ.LIZ, record.a, state2, null, true, runnableC2276171DwK);
                        if (!record.b) {
                            return;
                        }
                    }
                }
            }

            {
                this.LIZ = state;
            }
        });
        LJIILIIL(strLJIIJJI);
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJJI(final C673800QOh c673800QOh) {
        LoggerManager.getInstance().LIZ("NavigationSceneManagerV1", "pop with PopOptions");
        LIZLLL(new InterfaceC2276201DwN(c673800QOh) { // from class: X.1Dvz
            public final C673800QOh LIZ;

            @Override // X.InterfaceC2276201DwN
            public final void execute() {
                this.LIZIZ.LIZIZ.LIZJ();
                this.LIZ.getClass();
                new C2276061Dw9(this.LIZIZ, this.LIZ.LIZ).execute();
            }

            {
                this.LIZ = c673800QOh;
            }
        });
    }

    @Override // X.InterfaceC2274691Dtw
    public final String LJIIJJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        int i = this.LJIIIZ;
        this.LJIIIZ = i + 1;
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (((HashSet) this.LJIIIIZZ).add(strRelease)) {
            return strRelease;
        }
        throw new SceneInternalException("suppressTag already exists");
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIILL(Bundle bundle) {
        this.LIZIZ.LJI(bundle);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it = ((ArrayList) this.LIZIZ.LIZJ()).iterator();
        while (it.hasNext()) {
            Scene scene = ((Record) it.next()).a;
            if (scene.isSceneRestoreEnabled()) {
                Bundle bundle2 = new Bundle();
                scene.dispatchSaveInstanceState(bundle2);
                arrayList.add(bundle2);
            }
        }
        bundle.putParcelableArrayList("bd-scene-nav:navigation_scene_manager", arrayList);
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
    public final void LJJIFFI(final Scene scene) {
        LoggerManager loggerManager = LoggerManager.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove ");
        sb.append(scene);
        loggerManager.LIZ("NavigationSceneManagerV1", StringBuilderCache.release(sb));
        LIZLLL(new InterfaceC2276201DwN(scene) { // from class: X.1Dvc
            public final Scene LIZ;

            @Override // X.InterfaceC2276201DwN
            public final void execute() {
                Record record;
                if (this.LIZIZ.getCurrentScene() == this.LIZ) {
                    new C2276061Dw9(this.LIZIZ, null).execute();
                    return;
                }
                ArrayList arrayList = (ArrayList) this.LIZIZ.LIZIZ.LIZJ();
                int size = arrayList.size();
                do {
                    size--;
                    if (size >= 0) {
                        record = (Record) arrayList.get(size);
                    } else {
                        return;
                    }
                } while (record.a != this.LIZ);
                if (size == arrayList.size() - 2) {
                    this.LIZIZ.LJIIZILJ();
                }
                State state = this.LIZ.getState();
                C2275441Dv9.LIZJ(this.LIZIZ.LIZ, this.LIZ, State.NONE, null, false, null);
                this.LIZIZ.LIZIZ.LJ(record);
                if (size > 0) {
                    C2275441Dv9.LIZJ(this.LIZIZ.LIZ, ((Record) arrayList.get(size - 1)).a, state, null, false, null);
                }
            }

            {
                this.LIZ = scene;
            }
        });
    }

    public C2275441Dv9(NavigationScene navigationScene) {
        HandlerC2276151DwI handlerC2276151DwI = new HandlerC2276151DwI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(handlerC2276151DwI, "NavigationSceneManagerV1_<init>_mHandler");
        this.LIZLLL = handlerC2276151DwI;
        this.LJ = new ArrayDeque<>();
        this.LJFF = -1L;
        this.LJI = new C2276101DwD();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new HashSet();
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
        this.LJIIJJI = false;
        this.LIZ = navigationScene;
        this.LIZJ = navigationScene;
    }

    public final void LIZLLL(final InterfaceC2276201DwN interfaceC2276201DwN) {
        if (LIZ()) {
            if (((HashSet) this.LJIIIIZZ).size() <= 0 && this.LJIIJ <= 0) {
                String strLJIIJJI = LJIIJJI("NavigationManager execute operation directly");
                LIZIZ(interfaceC2276201DwN);
                LJIILIIL(strLJIIJJI);
                return;
            }
            Runnable runnable = new Runnable() { // from class: X.1DvP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    r1.LJIIJ--;
                    if (((HashSet) this.b.LJIIIIZZ).size() <= 0) {
                        if (this.b.LIZ()) {
                            String strLJIIJJI2 = this.b.LJIIJJI("NavigationManager execute operation by Handler.post()");
                            this.b.LIZIZ(interfaceC2276201DwN);
                            this.b.LJIILIIL(strLJIIJJI2);
                            return;
                        } else {
                            this.b.LJ.addLast(interfaceC2276201DwN);
                            this.b.LJFF = System.currentTimeMillis();
                            return;
                        }
                    }
                    String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, this.b.LJIIIIZZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("miss endSuppressStackOperation(), mIsNavigationStateChangeInProgress content ");
                    sb.append(strJoin);
                    throw new SceneInternalException(StringBuilderCache.release(sb));
                }
            };
            this.LJIIJ++;
            HandlerC2276151DwI handlerC2276151DwI = this.LIZLLL;
            handlerC2276151DwI.getClass();
            Message messageObtain = Message.obtain(handlerC2276151DwI, runnable);
            if (handlerC2276151DwI.r) {
                messageObtain.setAsynchronous(true);
            }
            handlerC2276151DwI.sendMessage(messageObtain);
            return;
        }
        this.LJ.addLast(interfaceC2276201DwN);
        this.LJFF = System.currentTimeMillis();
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

    @Override // X.InterfaceC2274691Dtw
    public final void LJJIII(final Scene scene, final boolean z) {
        if (scene != null) {
            LoggerManager loggerManager = LoggerManager.getInstance();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeTranslucent ");
            sb.append(scene.toString());
            loggerManager.LIZ("NavigationSceneManagerV1", StringBuilderCache.release(sb));
            LIZLLL(new InterfaceC2276201DwN(scene, z) { // from class: X.1DvL
                public final Scene LIZ;
                public final boolean LIZIZ;

                @Override // X.InterfaceC2276201DwN
                public final void execute() throws Resources.NotFoundException {
                    State state;
                    Drawable drawableLIZLLL;
                    this.LIZJ.LJIIZILJ();
                    if (this.LIZJ.LIZ()) {
                        Record recordLJIJJLI = this.LIZJ.LJIJJLI(this.LIZ);
                        if (recordLJIJJLI == null) {
                            return;
                        }
                        boolean z2 = recordLJIJJLI.b;
                        boolean z3 = this.LIZIZ;
                        if (z2 == z3) {
                            return;
                        }
                        recordLJIJJLI.b = z3;
                        if (recordLJIJJLI.f) {
                            View view = this.LIZ.getView();
                            if (this.LIZIZ) {
                                drawableLIZLLL = null;
                            } else {
                                C2275441Dv9 c2275441Dv9 = this.LIZJ;
                                Scene scene2 = this.LIZ;
                                int i = c2275441Dv9.LIZ.c.LJ;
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
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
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
                        if (state2.value > state.value) {
                            state2 = state;
                        }
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            C2275441Dv9.LIZJ(this.LIZJ.LIZ, ((Record) arrayList2.get(i2)).a, state2, null, false, null);
                        }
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
        loggerManager.LIZ("NavigationSceneManagerV1", StringBuilderCache.release(sb));
        LIZLLL(new InterfaceC2276201DwN(cls, c2275051DuW) { // from class: X.1DvY
            public final Class<? extends Scene> LIZ;
            public final AbstractC2275091Dua LIZIZ;

            @Override // X.InterfaceC2276201DwN
            public final void execute() {
                ArrayList arrayList = (ArrayList) this.LIZJ.LIZIZ.LIZJ();
                int i = 0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((Record) arrayList.get(size)).a.getClass() == this.LIZ) {
                        if (i == 0) {
                            return;
                        }
                        new C2275511DvG(this.LIZJ, this.LIZIZ, i).execute();
                        return;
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
            LoggerManager loggerManager = LoggerManager.getInstance();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("push ");
            sb.append(scene.toString());
            loggerManager.LIZ("NavigationSceneManagerV1", StringBuilderCache.release(sb));
            LIZLLL(new C2275521DvH(this, scene, c2268891Dka));
            return;
        }
        throw new NullPointerException("scene can't be null");
    }

    @Override // X.InterfaceC2274691Dtw
    public final void LJIL(Context context, Bundle bundle, InterfaceC709770Rm0 interfaceC709770Rm0, State state) {
        this.LIZIZ.LJFF(context, bundle, interfaceC709770Rm0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("bd-scene-nav:navigation_scene_manager");
        List<Record> listLIZJ = this.LIZIZ.LIZJ();
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) listLIZJ;
            if (i <= arrayList.size() - 1) {
                LIZJ(this.LIZ, ((Record) arrayList.get(i)).a, State.ACTIVITY_CREATED, (Bundle) parcelableArrayList.get(i), false, null);
                i++;
            } else {
                return;
            }
        }
    }

    public static void LIZJ(NavigationScene navigationScene, Scene scene, State state, Bundle bundle, boolean z, RunnableC2276171DwK runnableC2276171DwK) {
        State state2 = scene.getState();
        if (state2 == state) {
            return;
        }
        if (state2.value < state.value) {
            int i = C2274741Du1.LIZ[state2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            scene.dispatchResume();
                            LIZJ(navigationScene, scene, state, bundle, z, runnableC2276171DwK);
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
                    LIZJ(navigationScene, scene, state, bundle, z, runnableC2276171DwK);
                    return;
                }
                scene.dispatchActivityCreated(bundle);
                LIZJ(navigationScene, scene, state, bundle, z, runnableC2276171DwK);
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
                frameLayout.addView(scene.getView());
            }
            scene.getView().setVisibility(8);
            LIZJ(navigationScene, scene, state, bundle, z, runnableC2276171DwK);
            return;
        }
        int i3 = C2274741Du1.LIZ[state2.ordinal()];
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 != 4) {
                    if (i3 == 5) {
                        scene.dispatchPause();
                        LIZJ(navigationScene, scene, state, bundle, z, runnableC2276171DwK);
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
                LIZJ(navigationScene, scene, state, bundle, z, runnableC2276171DwK);
                return;
            }
            if (state == State.VIEW_CREATED) {
                throw new IllegalArgumentException("cant switch state ACTIVITY_CREATED to VIEW_CREATED");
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
        LIZJ(navigationScene, scene, state, bundle, z, runnableC2276171DwK);
    }
}
