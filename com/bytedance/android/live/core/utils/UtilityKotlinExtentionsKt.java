package com.bytedance.android.live.core.utils;

import X.C0PDH;
import X.C1606010rmm;
import Y.AOSubscribeS364S0200000_15;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Base64;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.animator.AnimatorBuilder;
import com.bytedance.android.live.liveinteract.animator.LiveAnimator;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class UtilityKotlinExtentionsKt {
    public static final TransmitHandler LIZ;

    public static final JSONObject json() {
        return new JSONObject();
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UtilityKotlinExtentionsKt_<clinit>_uiHandler");
        LIZ = transmitHandler;
    }

    public static final Context LJIIIIZZ() {
        Context context = C1606010rmm.LIZ;
        if (context == null) {
            context = null;
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]), null, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Application) {
                    context = (Application) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.UtilityKotlinExtentionsKt", "getApplication", "java/lang/Throwable", ProfileManager.VERSION);
            }
            Intrinsics.checkNotNull(context);
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    public static final int LJIIJ(int i) {
        return (int) LJIIIZ(i);
    }

    public static final int LJIIL(int i) {
        return (int) LJIIJJI(i);
    }

    public static final <T> WeakReference<T> weakRef(T t2) {
        return new WeakReference<>(t2);
    }

    public static final Sequence<View> LJII(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        return SequencesKt__SequenceBuilderKt.sequence(new UtilityKotlinExtentionsKt$children$1(viewGroup, null));
    }

    public static final int LJIILIIL(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIIZZ(), i);
    }

    public static final void LJIJI(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.setViewVisibility(view, 8);
    }

    public static final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.setViewVisibility(view, 4);
    }

    public static final void LJIL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.setViewVisibility(view, 0);
    }

    public static final void LJJ(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<this>");
        constraintLayout.setAlpha(1.0f);
    }

    public static void LJI(final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        final float f = 0.5f;
        final long j = 200;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.0BTQ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                Integer numValueOf;
                if (motionEvent != null) {
                    numValueOf = Integer.valueOf(motionEvent.getAction());
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        if (view.isEnabled() && Intrinsics.areEqual(view.getTag(), Boolean.TRUE)) {
                            AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(view2);
                            animatorBuilderLIZ.LIZJ("alpha", 1.0f, f);
                            animatorBuilderLIZ.LIZ.LIZIZ = j;
                            animatorBuilderLIZ.LJ();
                        }
                    } else if (numValueOf.intValue() == 1) {
                        if (view.isEnabled() && Intrinsics.areEqual(view.getTag(), Boolean.TRUE)) {
                            AnimatorBuilder animatorBuilderLIZ2 = LiveAnimator.LIZ(view2);
                            animatorBuilderLIZ2.LIZJ("alpha", f, 1.0f);
                            animatorBuilderLIZ2.LIZ.LIZIZ = j;
                            animatorBuilderLIZ2.LJ();
                            return false;
                        }
                    } else if (numValueOf.intValue() == 3 && view.isEnabled() && Intrinsics.areEqual(view.getTag(), Boolean.TRUE)) {
                        AnimatorBuilder animatorBuilderLIZ3 = LiveAnimator.LIZ(view2);
                        animatorBuilderLIZ3.LIZJ("alpha", f, 1.0f);
                        animatorBuilderLIZ3.LIZ.LIZIZ = j;
                        animatorBuilderLIZ3.LJ();
                        return false;
                    }
                }
                return false;
            }
        });
    }

    public static final float LJIIIZ(float f) {
        return (LJIIIIZZ().getResources().getDisplayMetrics().density * f) + 0.5f;
    }

    public static final float LJIIJJI(float f) {
        return (f / LJIIIIZZ().getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static final boolean LJIILJJIL(IImageModel iImageModel) {
        List<String> urls;
        if (iImageModel == null || (urls = iImageModel.getUrls()) == null || urls.isEmpty()) {
            return true;
        }
        return false;
    }

    public static final ViewGroup LJIILLIIL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    public static Function0 LJJI(final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final Ref.LongRef longRef = new Ref.LongRef();
        final long j = 500;
        return new Function0<Unit>() { // from class: com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt$throttle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                Ref.LongRef longRef2 = longRef;
                if (jUptimeMillis - longRef2.element > j) {
                    longRef2.element = jUptimeMillis;
                    block.invoke();
                }
                return Unit.INSTANCE;
            }
        };
    }

    public static final float getSp(float f) {
        return TypedValue.applyDimension(2, f, LJIIIIZZ().getResources().getDisplayMetrics());
    }

    public static final Unit removeFromParent(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup viewGroupLJIILLIIL = LJIILLIIL(view);
        if (viewGroupLJIILLIIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, view);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final String LIZIZ(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        String strEncodeToString = Base64.encodeToString(byteArray, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public static final <V> JSONObject LJIILL(Pair<String, ? extends V>... pairs) throws JSONException {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        JSONObject jSONObject = new JSONObject();
        for (Pair<String, ? extends V> pair : pairs) {
            jSONObject.put(pair.getFirst(), pair.getSecond());
        }
        return jSONObject;
    }

    public static final void LJJIFFI(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final void LJJII(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    public static final void LJ(long j, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        LJIL(view);
        view.animate().alpha(1.0f).setDuration(j).start();
    }

    public static final void LJFF(final View view, long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().alpha(0.0f).setDuration(j).withEndAction(new Runnable() { // from class: X.0QHi
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean a = false;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a) {
                    UtilityKotlinExtentionsKt.LJIJI(view);
                } else {
                    UtilityKotlinExtentionsKt.LJIJJ(view);
                }
            }
        }).start();
    }

    public static final void LJIJJLI(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            UIUtils.setViewVisibility(view, 0);
        } else {
            UIUtils.setViewVisibility(view, 8);
        }
    }

    public static final void LIZ(Uri.Builder builder, Map map) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : map.entrySet()) {
            builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public static final <T> void LIZJ(T t2, Function1<? super C0PDH<T>, Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        final WeakReference weakReference = new WeakReference(t2);
        Observable.create(new AOSubscribeS364S0200000_15(task, new Object(weakReference) { // from class: X.0PDH
            {
                Intrinsics.checkNotNullParameter(weakReference, "weakRef");
            }
        }, 0)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe();
    }

    public static final void LIZLLL(Collection collection, ToolbarButton toolbarButton, boolean z) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        if (!collection.contains(toolbarButton)) {
            if (z) {
                collection.add(toolbarButton);
                return;
            }
        } else if (z) {
            return;
        }
        collection.remove(toolbarButton);
    }

    public static final void LJIIZILJ(long j, boolean z, boolean z2, final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (j <= 0) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && !z2) {
                action.invoke();
                return;
            } else if (z) {
                LIZ.postAtTime(new Runnable(action) { // from class: X.0Otm
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(action, "function");
                        this.a = action;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.a.invoke();
                    }
                }, 2L);
                return;
            } else {
                LIZ.post(new Runnable(action) { // from class: X.0Otm
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(action, "function");
                        this.a = action;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.a.invoke();
                    }
                });
                return;
            }
        }
        LIZ.postDelayed(new Runnable(action) { // from class: X.0Otm
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(action, "function");
                this.a = action;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        }, j);
    }
}
