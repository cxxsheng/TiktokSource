package X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710830uVq {
    public static final Field LIZIZ;
    public static final C1710830uVq LIZ = new C1710830uVq();
    public static final ConcurrentHashMap<Thread, Context> LIZJ = new ConcurrentHashMap<>();
    public static int LIZLLL = 100;

    static {
        Field declaredField;
        try {
            declaredField = View.class.getDeclaredField("mContext");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.fac.lay6", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            declaredField = null;
        }
        LIZIZ = declaredField;
    }

    public static FrameLayout LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) UExKt.dp(6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }

    public final Context LIZJ(Context context) {
        Context contextLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getApplication().LJIILIIL(context) && !platformAbility.getFont().LJIIIZ(context)) {
                synchronized (this) {
                    ConcurrentHashMap<Thread, Context> concurrentHashMap = LIZJ;
                    contextLIZ = concurrentHashMap.get(ThreadMethodProxy.currentThread());
                    if (contextLIZ == null) {
                        int i = LIZLLL;
                        LIZLLL = i + 1;
                        contextLIZ = LIZ(i, context);
                        concurrentHashMap.put(ThreadMethodProxy.currentThread(), contextLIZ);
                    }
                }
                return contextLIZ;
            }
            return context;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.fac.lay6", "gnecon5", "java/lang/Exception", ProfileManager.VERSION);
            return context;
        }
    }

    public static void LIZLLL(FragmentActivity fragmentActivity, View view) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            Field field = LIZIZ;
            if (view instanceof ViewStub) {
                ((ViewStub) view).setLayoutInflater(LayoutInflater.from(fragmentActivity).cloneInContext(fragmentActivity));
            }
            if (field != null) {
                field.setAccessible(true);
                field.set(view, fragmentActivity);
                field.setAccessible(false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.fac.lay6", "rep", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJ(FragmentActivity activity, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        synchronized (view) {
            LIZLLL(activity, view);
            if (view instanceof ViewGroup) {
                int childCount = ((ViewGroup) view).getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) view, i);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                    LJ(activity, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
        }
    }

    public static Context LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getApplication().LJIILIIL(context) && !platformAbility.getFont().LJIIIZ(context)) {
                Configuration configuration = new Configuration(context.getResources().getConfiguration());
                C1711320uWd c1711320uWd = C1710810uVo.LIZ;
                Object objLIZ = c1711320uWd.LIZ(configuration);
                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Int");
                c1711320uWd.LIZIZ(configuration, Integer.valueOf(((Integer) objLIZ).intValue() + i));
                Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration);
                Object objLIZ2 = C1710810uVo.LIZIZ.LIZ(context, new Object[0]);
                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.Int");
                return new ContextThemeWrapper(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, ((Integer) objLIZ2).intValue());
            }
            return context;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.fac.lay6", "ccon5", "java/lang/Exception", ProfileManager.VERSION);
            return context;
        }
    }

    public static void LJFF(int i, View self, View target, ViewGroup parent, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        int iIndexOfChild = parent.indexOfChild(self);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(parent, self);
        parent.addView(target, iIndexOfChild, layoutParams);
        target.setId(i);
        SceneContextHookUtil.setViewInvokePoint(target, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.LayoutUtils.replaceSelfWithView()");
    }
}
