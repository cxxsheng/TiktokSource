package X;

import O.O;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.ObserveUserType;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.core.ProfileLoadFailedType;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.10TV, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10TV {
    public final LinkedHashSet<C10TV> a = new LinkedHashSet<>();
    public C10TZ b;
    public long c;

    public abstract void LJJIIZI();

    public abstract String LJJIJIL();

    public abstract View LJJJJZ();

    public abstract View LJJJJZI(ViewGroup viewGroup, FragmentActivity fragmentActivity);

    public abstract void LJJJZ(User user);

    public abstract void LJJLI(User user);

    public boolean LJJLIIIJ() {
        return this instanceof C19273910Lu;
    }

    public final C565660M0j LJJJJI() {
        return LJJJIL().g;
    }

    public final ProfileBubbleManager LJJJJIZL() {
        return LJJIZ().q;
    }

    public final boolean LJJJLIIL() {
        return LJJIZ().a;
    }

    public final boolean LJJJLZIJ() {
        return LJJIZ().i;
    }

    public final FragmentActivity LJJIJIIJI() {
        return LJJIZ().LJFF();
    }

    public final Bundle LJJIJIIJIL() {
        return LJJIZ().LJII();
    }

    public final String LJJIJL() {
        if (LJJJLIIL()) {
            return "personal_homepage";
        }
        return "others_homepage";
    }

    public final JSONObject LJJIJLIJ() {
        return LJJIZ().LJIIJJI();
    }

    public final C19290610Sf LJJIL() {
        return LJJIZ().LJIILIIL();
    }

    public final C10TZ LJJIZ() {
        C10TZ c10tz = this.b;
        if (c10tz != null) {
            return c10tz;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pandaZoo");
        return null;
    }

    public final BasePandaFragment LJJJIL() {
        return LJJIZ().LJIIL();
    }

    public final Aweme LJJJJLI() {
        return LJJIZ().LJIILLIIL();
    }

    public final C19348710g6 LJJJJLL() {
        return LJJIZ().LJIJJ();
    }

    public final boolean LJJJLL() {
        return LJJIZ().LJJI();
    }

    public final boolean isViewValid() {
        return LJJJIL().isViewValid();
    }

    public final C10PX LJJJJL() {
        UserPandaFragment userPandaFragment;
        BasePandaFragment basePandaFragmentLJIIL = LJJIZ().LJIIL();
        if (!(basePandaFragmentLJIIL instanceof UserPandaFragment) || (userPandaFragment = (UserPandaFragment) basePandaFragmentLJIIL) == null) {
            return null;
        }
        return userPandaFragment.f11914O;
    }

    public final void LJJIFFI() {
        Aweme aweme;
        try {
            long jNanoTime = System.nanoTime();
            LJJIIZI();
            C192232102h c192232102hVV = LJJJIL().vV();
            if (c192232102hVV != null) {
                c192232102hVV.LIZ(System.nanoTime() - jNanoTime, C19305410Xx.LIZ(this), LJJIJIL(), "panda_clear_data");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.co.pan4", "cal8cled", "java/lang/Throwable", ProfileManager.VERSION);
            boolean zLJJJLIIL = LJJJLIIL();
            if (LJJJJLL() == null) {
                aweme = null;
            } else {
                C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
                Intrinsics.checkNotNull(c19348710g6LJJJJLL);
                aweme = c19348710g6LJJJJLL.LIZIZ;
            }
            C19305410Xx.LIZIZ(th, this, zLJJJLIIL, null, aweme);
        }
        Iterator<C10TV> it = this.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C10TV next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJIFFI();
        }
    }

    public final <T extends C10TV> T LJJIJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) LJJIZ().LIZLLL(clazz);
    }

    public final void LJJLIIIJJI(Observer<ProfileLoadFailedType> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C10TZ c10tzLJJIZ = LJJIZ();
        c10tzLJJIZ.getClass();
        LifecycleOwner lifecycleOwnerLJIJJLI = c10tzLJJIZ.LJIJJLI();
        if (lifecycleOwnerLJIJJLI != null) {
            c10tzLJJIZ.e.h.observe(lifecycleOwnerLJIJJLI, observer);
        }
    }

    public final void LJJLIIIJILLIZJL(LifecycleObserver lifecycleObserver) {
        Intrinsics.checkNotNullParameter(lifecycleObserver, "lifecycleObserver");
        C10TZ c10tzLJJIZ = LJJIZ();
        c10tzLJJIZ.getClass();
        if (c10tzLJJIZ.o.containsKey(this)) {
            CrashlyticsWrapper.catchException(new RuntimeException("One Panda One Lifecycle Observer"));
        } else {
            if (c10tzLJJIZ.LJFF() == null) {
                return;
            }
            c10tzLJJIZ.o.put(this, lifecycleObserver);
            Lifecycle lifecycle = c10tzLJJIZ.LJIIL().getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            lifecycle.addObserver(lifecycleObserver);
        }
    }

    public final void LJJLIIIJLLLLLLLZ(final Observer<C19289910Ry> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        final C10TZ c10tzLJJIZ = LJJIZ();
        c10tzLJJIZ.getClass();
        if (c10tzLJJIZ.LJFF() != null && c10tzLJJIZ.LJIJJLI() != null) {
            FragmentActivity fragmentActivityLJFF = c10tzLJJIZ.LJFF();
            Intrinsics.checkNotNull(fragmentActivityLJFF);
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivityLJFF, new Runnable() { // from class: X.10TW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C10TZ c10tz = c10tzLJJIZ;
                    MutableLiveData<C19289910Ry> mutableLiveData = c10tz.e.b;
                    LifecycleOwner lifecycleOwnerLJIJJLI = c10tz.LJIJJLI();
                    Intrinsics.checkNotNull(lifecycleOwnerLJIJJLI);
                    mutableLiveData.observe(lifecycleOwnerLJIJJLI, observer);
                }
            });
        }
    }

    public final void LJJII(User user) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(user, "user");
        try {
            long jNanoTime = System.nanoTime();
            LJJJZ(user);
            C192232102h c192232102hVV = LJJJIL().vV();
            if (c192232102hVV != null) {
                c192232102hVV.LIZ(System.nanoTime() - jNanoTime, C19305410Xx.LIZ(this), LJJIJIL(), "panda_load_full_user");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.co.pan4", "cal8lofuus", "java/lang/Throwable", ProfileManager.VERSION);
            boolean zLJJJLIIL = LJJJLIIL();
            if (LJJJJLL() == null) {
                aweme = null;
            } else {
                C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
                Intrinsics.checkNotNull(c19348710g6LJJJJLL);
                aweme = c19348710g6LJJJJLL.LIZIZ;
            }
            C19305410Xx.LIZIZ(th, this, zLJJJLIIL, user, aweme);
        }
        Iterator<C10TV> it = this.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C10TV next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJII(user);
        }
    }

    public final void LJJIII(User user) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(user, "user");
        try {
            long jNanoTime = System.nanoTime();
            LJJLI(user);
            C192232102h c192232102hVV = LJJJIL().vV();
            if (c192232102hVV != null) {
                c192232102hVV.LIZ(System.nanoTime() - jNanoTime, C19305410Xx.LIZ(this), LJJIJIL(), "panda_load_simple_user");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.co.pan4", "cal8losimus", "java/lang/Throwable", ProfileManager.VERSION);
            boolean zLJJJLIIL = LJJJLIIL();
            if (LJJJJLL() == null) {
                aweme = null;
            } else {
                C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
                Intrinsics.checkNotNull(c19348710g6LJJJJLL);
                aweme = c19348710g6LJJJJLL.LIZIZ;
            }
            C19305410Xx.LIZIZ(th, this, zLJJJLIIL, user, aweme);
        }
        Iterator<C10TV> it = this.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C10TV next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJIII(user);
        }
    }

    public final void LJJLIIJ(final Observer<PandaEventViewModel.PageVisibleChangedEvent> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        final C10TZ c10tzLJJIZ = LJJIZ();
        c10tzLJJIZ.getClass();
        final HashMap<C10TV, Observer<PandaEventViewModel.PageVisibleChangedEvent>> map = c10tzLJJIZ.f3918m;
        final MutableLiveData mutableLiveData = c10tzLJJIZ.l;
        if (mutableLiveData == null) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("livedata is null"));
            return;
        }
        if (map != null && map.containsKey(this)) {
            CrashlyticsWrapper.catchException(new RuntimeException("One Panda One VisibleState Observer"));
            return;
        }
        FragmentActivity fragmentActivityLJFF = c10tzLJJIZ.LJFF();
        if (fragmentActivityLJFF == null) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivityLJFF, new Runnable() { // from class: X.0XZ5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwnerLJIJJLI = c10tzLJJIZ.LJIJJLI();
                if (lifecycleOwnerLJIJJLI != null) {
                    HashMap<C10TV, Observer<Object>> map2 = map;
                    C10TV c10tv = this;
                    Observer<Object> observer2 = observer;
                    LiveData<Object> liveData = mutableLiveData;
                    if (map2 != null) {
                        map2.put(c10tv, observer2);
                    }
                    liveData.observe(lifecycleOwnerLJIJJLI, observer2);
                }
            }
        });
    }

    public final void LJJLIL(Observer<BreakPointUpdate> callback) {
        MutableLiveData<BreakPointUpdate> mutableLiveData;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C10TZ c10tzLJJIZ = LJJIZ();
        if (IPadUIService.LIZ.getInstance().LJIILJJIL()) {
            BasePandaFragment basePandaFragmentLJIIL = c10tzLJJIZ.LJIIL();
            try {
                PandaEventViewModel pandaEventViewModel = c10tzLJJIZ.e;
                if (pandaEventViewModel != null && (mutableLiveData = pandaEventViewModel.g) != null) {
                    mutableLiveData.observe(basePandaFragmentLJIIL, callback);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.co.pan3", "obswisicha1", "java/lang/Throwable", ProfileManager.VERSION);
                PandaLog.LIZJ("Router", O.C("observeWindowSizeChanged ", th.getMessage()), th);
            }
        }
    }

    public final void LJJLIIIJLJLI(ObserveUserType type, Observer<C107A> observer) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C10TZ c10tzLJJIZ = LJJIZ();
        c10tzLJJIZ.getClass();
        LifecycleOwner lifecycleOwnerLJIJJLI = c10tzLJJIZ.LJIJJLI();
        if (lifecycleOwnerLJIJJLI != null) {
            try {
                int i = C19292710Ta.LIZIZ[type.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            c10tzLJJIZ.e.d.observe(lifecycleOwnerLJIJJLI, observer);
                            c10tzLJJIZ.e.e.observe(lifecycleOwnerLJIJJLI, observer);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    c10tzLJJIZ.e.e.observe(lifecycleOwnerLJIJJLI, observer);
                    return;
                }
                c10tzLJJIZ.e.d.observe(lifecycleOwnerLJIJJLI, observer);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.co.pan3", "obssorhiwus", "java/lang/Throwable", ProfileManager.VERSION);
                PandaLog.LIZJ("Router", th.getMessage(), th);
            }
        }
    }

    public static void LJJIIJ(C10TV c10tv, Class clazz, InterfaceC565670M0k ability) {
        BasePandaFragment lifecycleOwner = c10tv.LJJJIL();
        c10tv.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C565660M0j c565660M0jLJJJJI = c10tv.LJJJJI();
        if (c565660M0jLJJJJI != null) {
            c565660M0jLJJJJI.LIZ(clazz, ability, lifecycleOwner);
        }
    }

    public final <T extends C10TV> T LJJLIIIIJ(Class<T> clazz, FragmentActivity activity, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(activity, "activity");
        long jNanoTime = System.nanoTime();
        try {
            T tNewInstance = clazz.newInstance();
            if (tNewInstance != null) {
                LJJIZ().LIZ(tNewInstance);
                this.a.add(tNewInstance);
            }
            Intrinsics.checkNotNull(tNewInstance);
            try {
                tNewInstance.LJJJJZI(viewGroup, activity);
                this.c += System.nanoTime() - jNanoTime;
                C192232102h c192232102hVV = LJJJIL().vV();
                if (c192232102hVV != null) {
                    c192232102hVV.LIZ((System.nanoTime() - jNanoTime) - tNewInstance.c, C19305410Xx.LIZ(this), tNewInstance.LJJIJIL(), "panda_init_view");
                    return tNewInstance;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.co.pan4", "maknepan1andinv", "java/lang/Throwable", ProfileManager.VERSION);
                PandaLog.LIZJ("PandaZoo", "makeNewPandaAndInitView: error", th);
                C19305410Xx.LIZIZ(th, tNewInstance, LJJJLIIL(), null, null);
            }
            return tNewInstance;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.co.pan4", "maknepan1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pan.co.pan4", "maknepan1", "java/lang/InstantiationException", ProfileManager.VERSION);
            throw new RuntimeException(e2);
        }
    }
}
