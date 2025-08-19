package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.TypedValue;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.cathy.core.CathyInjectException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.14RJ, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14RJ extends ContextWrapper implements ByteXGenericLifecycleObserver {
    public final C14RI a;
    public final boolean b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme;
        if (this.b && (theme = this.a.LIZJ) != null) {
            return theme;
        }
        return super.getTheme();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C14RI c14ri = this.a;
        if (c14ri != null) {
            ((ConcurrentHashMap) c14ri.LIZLLL).clear();
            Resources.Theme theme = c14ri.LIZJ;
            if (theme != null) {
                ((ConcurrentHashMap) C14RI.LJ).remove(theme);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C14RJ(Context context, int i) {
        super(context);
        C14RK.LIZ().getClass();
        boolean z = C14RK.LIZLLL;
        this.b = z;
        if (z) {
            C14RI c14ri = new C14RI(context);
            this.a = c14ri;
            C14RK.LIZ().getClass();
            if (C14RK.LIZLLL) {
                try {
                    synchronized (context) {
                        Resources.Theme theme = (Resources.Theme) C14RL.LJI.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        C14RL.LJIILIIL.set(theme, context.getResources());
                        if (C14RL.LJIILJJIL >= 31) {
                            Field field = C14RL.LJFF;
                            if (field != null) {
                                field.set(theme, new Object());
                            } else {
                                throw new CathyInjectException("Theme.sLock field == null");
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C14RL.LIZ, theme, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C14RL.LIZJ, C14RL.LIZIZ.get(context.getResources()), new Object[0])});
                        Resources.Theme theme2 = context.getTheme();
                        if (theme2 != null) {
                            synchronized (theme2) {
                                theme.setTo(theme2);
                            }
                        }
                        theme.applyStyle(i, true);
                        c14ri.LIZJ = theme;
                        ((ConcurrentHashMap) C14RI.LJ).put(theme, c14ri);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cat15.co.DerivedThemeCache", "injectTheme", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setThemeForContext fail, id = ");
                    sb.append(i);
                    C14RF.LIZIZ("DerivedThemeCache", StringBuilderCache.release(sb), th);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setThemeForContext fail context = ");
                    sb2.append(context.getClass().getSimpleName());
                    sb2.append(", injectThemeId = ");
                    sb2.append(i);
                    StringBuilderCache.release(sb2);
                    C14RD c14rd = C14RF.LIZIZ;
                    if (c14rd != null) {
                        c14rd.LIZIZ();
                    }
                    C14RK.LIZ().getClass();
                    C14RK.LIZLLL = false;
                }
            }
            if (context instanceof LifecycleOwner) {
                ((LifecycleOwner) context).getLifecycle().addObserver(this);
            }
        }
    }

    public final void LIZ(int i, int[] iArr) {
        if (this.b) {
            C14RI c14ri = this.a;
            Resources.Theme theme = c14ri.LIZIZ;
            Context context = c14ri.LIZ;
            if (theme != null) {
                final Resources resources = context.getResources();
                TypedArray typedArray = new TypedArray(resources) { // from class: X.14RM
                    @Override // android.content.res.TypedArray
                    public final void recycle() {
                    }

                    {
                        try {
                            C639502Us.LIZIZ(TypedArray.class, "mResources").set(this, resources);
                            C639502Us.LIZIZ(TypedArray.class, "mMetrics").set(this, resources.getDisplayMetrics());
                            C639502Us.LIZIZ(TypedArray.class, "mAssets").set(this, resources.getAssets());
                            C639502Us.LIZIZ(TypedArray.class, "mValue").set(this, new TypedValue());
                        } catch (Throwable th) {
                            C14RF.LIZIZ("Cathy", "NoRecycleTypeArray <init> fail", th);
                            C14RD c14rd = C14RF.LIZIZ;
                            if (c14rd != null) {
                                c14rd.LIZIZ();
                            }
                        }
                    }
                };
                AssetManager assets = context.getResources().getAssets();
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C14RL.LJIIJJI, typedArray, new Object[]{Integer.valueOf(iArr.length)});
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C14RL.LJII, assets, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C14RL.LJ, theme, new Object[0]), Integer.valueOf(i), 0, null, iArr, C14RL.LJIIIZ.get(typedArray), C14RL.LJIIJ.get(typedArray)});
                    C14RL.LJIIIIZZ.set(typedArray, theme);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    CatcherTrace.reportThrowable(e, "c.b.cat15.co.DerivedThemeCache", "atca", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addToCache fail, context = ");
                    sb.append(context);
                    sb.append(", originTheme = ");
                    sb.append(c14ri.LIZIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    C14RG c14rg = C14RF.LIZ;
                    if (c14rg != null) {
                        c14rg.LIZ(strRelease, null);
                    }
                }
                synchronized (c14ri.LIZLLL) {
                    Map<C14RE, TypedArray> map = c14ri.LIZLLL;
                    C14RE c14re = new C14RE(iArr, i, 0);
                    if (C14RK.LIZ().LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("addToCache: ");
                        sb2.append(C14RC.LIZLLL(i, 0, iArr));
                        String strRelease2 = StringBuilderCache.release(sb2);
                        C14RG c14rg2 = C14RF.LIZ;
                        if (c14rg2 != null) {
                            c14rg2.LIZ(strRelease2, null);
                        }
                    }
                    ((ConcurrentHashMap) map).put(c14re, typedArray);
                }
            }
        }
    }
}
