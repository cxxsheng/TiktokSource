package com.bytedance.android.live.matchroom;

import X.C04QF;
import X.C06OT;
import X.C06OV;
import X.C06TM;
import X.C07F3;
import X.C07F5;
import X.C07F6;
import X.C07F9;
import X.C07FA;
import X.C07FC;
import X.C07FE;
import X.C07Y6;
import X.C1621630sBy;
import X.C1628110sMQ;
import X.C1628130sMS;
import X.C1637570sbg;
import X.C1732106jc;
import X.C1871607Ep;
import X.C274780Aj3;
import X.C936980aNh;
import X.C945080aal;
import Y.AConsumerS91S0100000_3;
import Y.AUListenerS37S0110000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LIVE_LANDSCAPE_OPT_CONFIG;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.matchroom.IPlayerPosition;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class MatchRoomLandScapeAnimUtil {
    public static boolean LIZIZ;
    public static int LIZLLL;
    public static PublishSubject<Integer> LJ;
    public static AnimatorSet LJFF;
    public static C07F5 LJI;
    public static final PublishSubject<Object> LJII;
    public static final PublishSubject<Object> LJIIIIZZ;
    public static Boolean LJIIIZ;
    public static Disposable LJIIJ;
    public static int LJIIJJI;
    public static WeakReference<IPlayerPosition> LJIIL;
    public static final Lazy LJIILIIL;
    public static final Lazy LJIILJJIL;
    public static final int LJIILL;
    public static final C06TM LJIILLIIL;
    public static WeakReference<View> LJIIZILJ;
    public static C07F6 LJIJ;
    public static final Rect LJIJI;
    public static long LJIJJ;
    public static WeakReference<FragmentActivity> LJIJJLI;
    public static float LJIL;
    public static float LJJ;
    public static final Lazy LJJI;
    public static boolean LJJIFFI;
    public static final Map<String, C07FA> LJJII;
    public static float LJJIII;
    public static float LJJIIJ;
    public static float LJJIIJZLJL;
    public static final C07F9 LJJIIZ;
    public static final MatchRoomLandScapeAnimUtil LIZ = new MatchRoomLandScapeAnimUtil();
    public static LinkedHashMap<String, C07F5> LIZJ = new LinkedHashMap<>();

    public static String LJJIFFI(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "UNKNOWN" : "ANIM_STATE_RUNNING_HIDE" : "ANIM_STATE_SHOW" : "ANIM_STATE_RUNNING_SHOW" : "ANIM_STATE_HIDE";
    }

    public final void resetState() {
        LJIILLIIL(0);
    }

    public static boolean LIZ() {
        if (LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE.getValue().LJFF() && LIZLLL == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try dismissDialog while current state:");
            sb.append(LJJIFFI(LIZLLL));
            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public final void cancelAnimatorAndRestPlayerView() {
        if (!new SettingKey<Boolean>() { // from class: X.07FB
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        LJFF.cancel();
        LJIILLIIL(0);
        LJJIII = 1.0f;
        LJJIIJ = 0.0f;
        LJJIIJZLJL = 0.0f;
        LJIILIIL();
    }

    public static void LJIIJ() {
        WeakReference<View> weakReference;
        View view;
        if (LIZIZ && LIZLLL == 2 && (weakReference = LJIIZILJ) != null && (view = weakReference.get()) != null) {
            ALogger.i("MatchRoomAnimUtil", "receive onPlayerFirstFrameRefresh");
            Rect rect = LJIJI;
            int i = rect.right - rect.left;
            int right = view.getRight() - view.getLeft();
            if (Math.abs(i - right) > 10) {
                int i2 = (right - i) / 2;
                rect.left -= i2;
                rect.right += i2;
                C07F5 c07f5 = LJI;
                if (c07f5 != null) {
                    MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = LIZ;
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    matchRoomLandScapeAnimUtil.getClass();
                    LJIIIIZZ(c07f5, listEmptyList);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("player position change after firstFrame(");
                    sb.append(i);
                    sb.append(" -> ");
                    sb.append(right);
                    sb.append("), reset and doDialogShowAnim");
                    ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            ALogger.i("MatchRoomAnimUtil", "player position not change, skip");
        }
    }

    public static void LJIILIIL() {
        View view;
        View view2;
        View view3;
        WeakReference<IPlayerPosition> weakReference = LJIIL;
        if (weakReference != null) {
            IPlayerPosition iPlayerPosition = weakReference.get();
            if (iPlayerPosition != null) {
                iPlayerPosition.reset();
            }
            WeakReference<View> weakReference2 = LJIIZILJ;
            if (weakReference2 != null && (view3 = weakReference2.get()) != null) {
                view3.setAlpha(1.0f);
            }
        } else {
            WeakReference<View> weakReference3 = LJIIZILJ;
            if (weakReference3 != null && (view = weakReference3.get()) != null) {
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            }
        }
        Iterator it = ((LinkedHashMap) LJJII).entrySet().iterator();
        while (it.hasNext()) {
            C07FA c07fa = (C07FA) ((Map.Entry) it.next()).getValue();
            WeakReference<View> weakReference4 = c07fa.LIZ;
            if (weakReference4 != null && (view2 = weakReference4.get()) != null) {
                view2.setScaleX(c07fa.LIZJ);
                view2.setScaleY(c07fa.LIZJ);
                view2.setTranslationX(c07fa.LIZIZ);
            }
        }
    }

    static {
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LJ = publishSubjectCreate;
        LJFF = new AnimatorSet();
        PublishSubject<Object> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        LJII = publishSubjectCreate2;
        PublishSubject<Object> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        LJIIIIZZ = publishSubjectCreate3;
        LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(39));
        LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(38));
        LJIILL = C1621630sBy.LIZJ(34.0f);
        LJIILLIIL = C06TM.a;
        LJIJI = new Rect();
        LJIL = 1.0f;
        LJJ = 1.0f;
        LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(40));
        LJJII = new LinkedHashMap();
        LJJIII = 1.0f;
        LJJIIZ = C07F9.a;
    }

    public final void LJJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start focusFallBack Count, currentWindowFocusState = ");
        sb.append(LJIIIZ);
        sb.append(", mState = ");
        sb.append(LJJIFFI(LIZLLL));
        sb.append(", fallBackCount = ");
        sb.append(LJIIJJI);
        ALogger.w("MatchRoomAnimUtil", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(LJIIIZ, Boolean.FALSE) && LIZLLL != 0) {
            Disposable disposable = LJIIJ;
            if (disposable != null) {
                disposable.dispose();
            }
            LJIIJJI = 0;
            return;
        }
        Boolean bool = LJIIIZ;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) && LIZLLL == 0) {
            Disposable disposable2 = LJIIJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            LJIIJJI = 0;
            return;
        }
        if (Intrinsics.areEqual(LJIIIZ, bool2) && LIZLLL != 0) {
            int i = LJIIJJI;
            if (i >= 3) {
                ALogger.e("MatchRoomAnimUtil", "startFallBackCount do fallback !!!!");
                LJII(this, null, false, null, 15);
                LIZJ.clear();
                LJIIJJI = 0;
                LJIIIZ("dialog_hide_fallback", "");
                return;
            }
            LJIIJJI = i + 1;
            Observable<Long> observableTimer = Observable.timer(2000L, TimeUnit.MILLISECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            LJIIJ = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(42), 44));
        }
    }

    public final void LJI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        dismissDialog(key, false, null);
    }

    public static void LJIILJJIL(FragmentActivity fragmentActivity) {
        WeakReference<FragmentActivity> weakReference;
        FragmentActivity fragmentActivity2;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        LJIJJLI = new WeakReference<>(fragmentActivity);
        if (C07FC.LIZ.getValue().booleanValue() && (weakReference = LJIJJLI) != null && (fragmentActivity2 = weakReference.get()) != null && (window = fragmentActivity2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnWindowFocusChangeListener(LJJIIZ);
        }
    }

    public static void LJIILL(boolean z) {
        if (LIZIZ != z && z) {
            PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
            Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
            LJ = publishSubjectCreate;
        }
        LIZIZ = z;
        if (z) {
            LIZJ.clear();
            LIZJ = new LinkedHashMap<>();
            LJIIJJI = 0;
        } else {
            LJIILIIL();
            LJIIJJI = 0;
        }
    }

    public final void setPlayerPosition(IPlayerPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayerPosition : ");
        sb.append(Integer.valueOf(position.hashCode()));
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
        LJIIL = new WeakReference<>(position);
    }

    public static void LJIIL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (LIZJ.get(key) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---- removeDialogFromMap: ");
            sb.append(key);
            sb.append(" has already remove, skip ---- ");
            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
            return;
        }
        LIZJ.remove(key);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("---- removeDialogFromMap: remove [");
        sb2.append(key);
        sb2.append("], now size:");
        sb2.append(LIZJ.size());
        sb2.append(" ---- ");
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb2));
    }

    public static void LJIILLIIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mState Change from ");
        sb.append(LJJIFFI(LIZLLL));
        sb.append(" to ");
        sb.append(LJJIFFI(i));
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
        LIZLLL = i;
        if (i == 0) {
            LIZJ.clear();
            ALogger.i("MatchRoomAnimUtil", "---- clear dialogMap cuz state Change ----");
        }
        LJ.onNext(Integer.valueOf(LIZLLL));
    }

    public static void LJIIZILJ(View view) {
        WeakReference<View> weakReference = LJIIZILJ;
        Integer numValueOf = null;
        if (weakReference != null && weakReference.get() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPlayerContainer : skip set ");
            if (view != null) {
                numValueOf = Integer.valueOf(view.hashCode());
            }
            sb.append(numValueOf);
            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
            return;
        }
        LJIIZILJ = new WeakReference<>(view);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setPlayerContainer : ");
        if (view != null) {
            numValueOf = Integer.valueOf(view.hashCode());
        }
        sb2.append(numValueOf);
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb2));
    }

    public static void LJIJ(C07F6 c07f6) {
        Integer numValueOf = null;
        if (LJIJ == null) {
            LJIJ = c07f6;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setScaleCallback : ");
            C07F6 c07f62 = LJIJ;
            if (c07f62 != null) {
                numValueOf = Integer.valueOf(c07f62.hashCode());
            }
            sb.append(numValueOf);
            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setScaleCallback : skip set ");
        C07F6 c07f63 = LJIJ;
        if (c07f63 != null) {
            numValueOf = Integer.valueOf(c07f63.hashCode());
        }
        sb2.append(numValueOf);
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb2));
    }

    public static void LJIIJJI(long j) {
        FragmentActivity fragmentActivity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        if (LJIJJ != j && j != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseRoomId :  nowRoomid = ");
            sb.append(LJIJJ);
            sb.append(" ___ needreleaseRoomid = ");
            sb.append(j);
            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
            return;
        }
        ALogger.w("MatchRoomAnimUtil", BuildConfig.BUILD_TYPE);
        if (new SettingKey<Boolean>() { // from class: X.07FD
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            if (LIZIZ) {
                LJIILL(false);
            }
        } else {
            LJIILL(false);
            LJIILIIL();
        }
        LJIILLIIL(0);
        LJIIZILJ = null;
        ((LinkedHashMap) LJJII).clear();
        LJFF.cancel();
        LJFF = new AnimatorSet();
        LIZJ.clear();
        LJIJ = null;
        C07F3.LIZLLL().LIZ.removeObserver(LJIILLIIL);
        if (C07FC.LIZ.getValue().booleanValue()) {
            WeakReference<FragmentActivity> weakReference = LJIJJLI;
            if (weakReference != null && (fragmentActivity = weakReference.get()) != null && (window = fragmentActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnWindowFocusChangeListener(LJJIIZ);
            }
            Disposable disposable = LJIIJ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    public static void LJIIIZ(String str, String str2) {
        C04QF c04qfLJI = C936980aNh.LJI();
        if (c04qfLJI != null) {
            c04qfLJI.sendLog("livesdk_match_land_anim_state_change", MapsKt__MapsKt.mapOf(TuplesKt.to("type", str), TuplesKt.to("dialogKey", str2)), new C274780Aj3(), C1871607Ep.LIZ);
        }
    }

    public static void LJIIIIZZ(C07F5 c07f5, List list) {
        View view;
        int iLJJI;
        boolean z;
        Animator animatorLIZIZ;
        final View view2;
        float f;
        FragmentActivity fragmentActivity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        LJI = c07f5;
        WeakReference<View> weakReference = LJIIZILJ;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        int iIntValue = c07f5.LIZIZ;
        if (iIntValue <= 0) {
            iIntValue = ((Number) LJIILIIL.getValue()).intValue();
        }
        WeakReference<FragmentActivity> weakReference2 = LJIJJLI;
        if (weakReference2 != null && (fragmentActivity = weakReference2.get()) != null && (window = fragmentActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            iLJJI = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth();
        } else {
            iLJJI = C1621630sBy.LJJI();
        }
        int iIntValue2 = (iLJJI - iIntValue) - ((Number) LJIILJJIL.getValue()).intValue();
        int i = LJIILL;
        int i2 = iIntValue2 - i;
        if (view == null) {
            LJIIIZ("show_dialog_null", c07f5.LIZ);
            ALogger.e("MatchRoomAnimUtil", "doDialogShowAnim failed, null playerView");
        } else {
            if (view.getScaleX() >= 1.0f) {
                LJJIII = view.getScaleX();
                LJJIIJ = view.getTranslationX();
                LJJIIJZLJL = view.getTranslationY();
            }
            if (LIZLLL == 0) {
                Rect rect = LJIJI;
                view.getGlobalVisibleRect(rect);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doDialogShowAnim refresh playerContainerShowStateRect:[");
                sb.append(rect);
                sb.append(']');
                ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
            }
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth == 0 && (measuredWidth = view.getWidth()) == 0) {
                Rect rect2 = LJIJI;
                measuredWidth = rect2.right - rect2.left;
            }
            float f2 = i2;
            Rect rect3 = LJIJI;
            float fWidth = ((f2 / 2.0f) + i) - ((rect3.width() / 2) + rect3.left);
            float f3 = measuredWidth;
            float f4 = (f2 * 1.0f) / f3;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doDialogShowAnim, before crateAnimator\nanim params:fullWidth = ");
            sb2.append(iLJJI);
            sb2.append(", transSize = ");
            sb2.append(iIntValue);
            sb2.append(", originalWidth = ");
            sb2.append(measuredWidth);
            sb2.append(", targetWidth = ");
            sb2.append(i2);
            sb2.append(", playerRect:");
            sb2.append(rect3);
            sb2.append("\ntranslationXDest = ");
            sb2.append(fWidth);
            sb2.append(", targetScale = ");
            sb2.append(f4);
            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb2));
            MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = LIZ;
            float translationX = view.getTranslationX();
            String str = c07f5.LIZ;
            if (str == null) {
                str = "";
            }
            matchRoomLandScapeAnimUtil.getClass();
            Animator animatorLIZLLL = LIZLLL(view, true, translationX, fWidth, true, str);
            Animator animatorLJFF = LJFF(view.getTranslationY(), 0.0f, view, true);
            if (((Boolean) LJJI.getValue()).booleanValue()) {
                z = true;
                animatorLIZIZ = LIZJ(view, true, view.getScaleX(), f4, view.getScaleY(), f4);
            } else {
                z = true;
                animatorLIZIZ = LIZIZ(view.getScaleX(), f4, view, true, true);
            }
            arrayList.add(animatorLIZLLL);
            arrayList.add(animatorLJFF);
            arrayList.add(animatorLIZIZ);
            Map<String, C07FA> map = LJJII;
            if (!map.isEmpty()) {
                for (final Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    C07FA c07fa = (C07FA) entry.getValue();
                    WeakReference<View> weakReference3 = c07fa.LIZ;
                    if (weakReference3 != null && (view2 = weakReference3.get()) != null) {
                        if (LIZLLL == 0) {
                            c07fa.LIZIZ = view2.getTranslationX();
                            c07fa.LIZJ = view2.getScaleX();
                        }
                        if (c07fa.LIZLLL) {
                            f = ((i2 + 5) * 1.0f) / f3;
                        } else {
                            f = f4;
                        }
                        MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil2 = LIZ;
                        float translationX2 = view2.getTranslationX();
                        String str2 = c07f5.LIZ;
                        if (str2 == null) {
                            str2 = "";
                        }
                        matchRoomLandScapeAnimUtil2.getClass();
                        Animator animatorLIZLLL2 = LIZLLL(view2, z, translationX2, fWidth, false, str2);
                        Animator animatorLIZIZ2 = LIZIZ(view2.getScaleX(), f, view2, z, false);
                        if (c07fa.LIZLLL || c07fa.LJ) {
                            if (c07fa.LJ) {
                                view2.setOutlineProvider(new C07Y6());
                            } else {
                                final Rect rect4 = LJIJI;
                                view2.setOutlineProvider(new ViewOutlineProvider(rect4) { // from class: X.07Y5
                                    public final Rect LIZ;

                                    {
                                        Intrinsics.checkNotNullParameter(rect4, "playerVisibleRect");
                                        this.LIZ = rect4;
                                    }

                                    @Override // android.view.ViewOutlineProvider
                                    public final void getOutline(View view3, Outline outline) {
                                        if (view3 != null) {
                                            Rect rect5 = new Rect();
                                            rect5.set(this.LIZ);
                                            rect5.left -= 5;
                                            rect5.right += 5;
                                            rect5.top -= 5;
                                            rect5.bottom += 5;
                                            if (outline != null) {
                                                outline.setRoundRect(rect5, 0.0f);
                                            }
                                        }
                                    }
                                });
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("add outlineProvider for ");
                            sb3.append((String) entry.getKey());
                            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb3));
                            TimonTransmit.android_animation_Animator_addListener(animatorLIZLLL2, new Animator.AnimatorListener() { // from class: X.04vM
                                public DelegateAnimatorListener _d_p;
                                public boolean a;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    this.a = true;
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    view2.setClipToOutline(true);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    if (!this.a) {
                                        view2.setClipToOutline(true);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("show end clipToOutline[true] onAnimationEnd for ");
                                        sb4.append(entry.getKey());
                                        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb4));
                                    }
                                }
                            });
                        }
                        arrayList.add(animatorLIZLLL2);
                        arrayList.add(animatorLIZIZ2);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("add animator for ");
                        sb4.append((String) entry.getKey());
                        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb4));
                    }
                }
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("start doDialogShowAnim,size = ");
        sb5.append(arrayList.size());
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb5));
        if (LIZLLL != 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("just before showAnim: now state:");
            sb6.append(LJJIFFI(LIZLLL));
            sb6.append(",cancel lastAnimator");
            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb6));
            LJFF.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        LJFF = animatorSet;
        animatorSet.playTogether(arrayList);
        LJFF.start();
        LJIIIZ("show_dialog", c07f5.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJI(String key, Dialog dialog, Integer num) {
        int actualContentWidth;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!LIZIZ) {
            return;
        }
        if (LIZLLL != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showDialog: now state:");
            sb.append(LJJIFFI(LIZLLL));
            sb.append(",cancel lastAnimator");
            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
            LJFF.cancel();
        }
        if (dialog != 0) {
            int iIntValue = -1;
            if (dialog instanceof C07FE) {
                actualContentWidth = ((C07FE) dialog).getActualContentWidth();
                if (actualContentWidth <= 0) {
                }
                LJJ(key, dialog, actualContentWidth);
            }
            actualContentWidth = -1;
            if (num != null) {
                if (num.intValue() != -1) {
                    iIntValue = num.intValue();
                    actualContentWidth = iIntValue;
                }
            } else {
                actualContentWidth = iIntValue;
            }
            LJJ(key, dialog, actualContentWidth);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJJ(String key, DialogFragment dialogFragment, Integer num) {
        int actualContentWidth;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!LIZIZ) {
            return;
        }
        if (LIZLLL != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show dialogFragment: now state:");
            sb.append(LJJIFFI(LIZLLL));
            sb.append(",cancel lastAnimator");
            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
            LJFF.cancel();
        }
        if (dialogFragment != 0 && dialogFragment.getDialog() != null) {
            int iIntValue = -1;
            if (dialogFragment instanceof C07FE) {
                actualContentWidth = ((C07FE) dialogFragment).getActualContentWidth();
                if (actualContentWidth <= 0) {
                }
                LJJ(key, dialogFragment.getDialog(), actualContentWidth);
            }
            actualContentWidth = -1;
            if (num != null) {
                if (num.intValue() != -1) {
                    iIntValue = num.intValue();
                    actualContentWidth = iIntValue;
                }
            } else {
                actualContentWidth = iIntValue;
            }
            LJJ(key, dialogFragment.getDialog(), actualContentWidth);
        }
    }

    public static void LJJ(final String str, final Dialog dialog, final int i) {
        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showdialog ");
        sb.append(str);
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
        if (dialog != null && dialog.getWindow() != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                window2.setWindowAnimations(R.style.__res_0x7f120c1e);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setAlpha(0.0f);
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.07F4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        LinkedHashMap<String, C07F5> linkedHashMap;
                        C07F6 c07f6 = MatchRoomLandScapeAnimUtil.LJIJ;
                        if (c07f6 != null) {
                            c07f6.LIZ(true);
                        }
                        RxBus.LIZJ().LIZ(new C1732106jc(false));
                        MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
                        matchRoomLandScapeAnimUtil.getClass();
                        if (MatchRoomLandScapeAnimUtil.LJJIFFI && C06OT.LIZ.getValue().booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        RxBus.LIZJ().LIZ(new C06OV(false, z));
                        int measuredWidth = i;
                        if (measuredWidth <= 0) {
                            measuredWidth = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredWidth();
                        }
                        float f = measuredWidth * 1.0f;
                        View view = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                        String str2 = str;
                        matchRoomLandScapeAnimUtil.getClass();
                        Animator animatorLIZLLL = MatchRoomLandScapeAnimUtil.LIZLLL(view, true, f, 0.0f, false, str2);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(400L);
                        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                        Intrinsics.checkNotNull(objectAnimatorOfFloat);
                        C07F5 c07f5 = new C07F5();
                        String str3 = str;
                        Dialog dialog2 = dialog;
                        Intrinsics.checkNotNullParameter(str3, "<set-?>");
                        c07f5.LIZ = str3;
                        c07f5.LIZIZ = (int) f;
                        dialog2.hashCode();
                        if (MatchRoomLandScapeAnimUtil.LIZJ.get(c07f5.LIZ) != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("---- addDialog2Map: map already has key:");
                            sb2.append(c07f5.LIZ);
                            sb2.append(", replace ----");
                            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb2));
                        }
                        MatchRoomLandScapeAnimUtil.LIZJ.put(c07f5.LIZ, c07f5);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("---- addDialog2Map: add [");
                        sb3.append(c07f5.LIZ);
                        sb3.append("] to map, now size:");
                        sb3.append(MatchRoomLandScapeAnimUtil.LIZJ.size());
                        sb3.append(" ----");
                        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb3));
                        if (LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE.getValue().LJFF() && (linkedHashMap = MatchRoomLandScapeAnimUtil.LIZJ) != null && linkedHashMap.size() > 0) {
                            boolean z2 = true;
                            for (Map.Entry<String, C07F5> entry : MatchRoomLandScapeAnimUtil.LIZJ.entrySet()) {
                                if (entry != null && entry.getValue() != null && entry.getValue().LIZIZ > c07f5.LIZIZ) {
                                    z2 = false;
                                }
                            }
                            if (!z2) {
                                ALogger.i("MatchRoomAnimUtil", "showdialog enablePlayerScaleBugfixV2 22222222");
                                if (LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE.getValue().LJI()) {
                                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Animator[]{animatorLIZLLL, objectAnimatorOfFloat});
                                    MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil2 = MatchRoomLandScapeAnimUtil.LIZ;
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    MatchRoomLandScapeAnimUtil.LJFF = animatorSet;
                                    animatorSet.playTogether(listListOf);
                                    MatchRoomLandScapeAnimUtil.LJFF.start();
                                    ALogger.i("MatchRoomAnimUtil", "showdialog enablePlayerScaleBugfixV2 333333");
                                    return;
                                }
                                return;
                            }
                        }
                        ALogger.i("MatchRoomAnimUtil", "showdialog canShowAnim 11111");
                        MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil3 = MatchRoomLandScapeAnimUtil.LIZ;
                        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Animator[]{animatorLIZLLL, objectAnimatorOfFloat});
                        matchRoomLandScapeAnimUtil3.getClass();
                        MatchRoomLandScapeAnimUtil.LJIIIIZZ(c07f5, listListOf2);
                    }
                });
            }
        }
    }

    public final void dismissDialog(String key, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("---- dismissDialog 1111 ----  ");
        sb.append(key);
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
        if (!LIZIZ) {
            return;
        }
        LJIIL(key);
        ALogger.i("MatchRoomAnimUtil", "---- dismissDialog 11111111111111 ---- ");
        if (LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE.getValue().LJII()) {
            if (LIZ() && LIZJ.size() > 0) {
                return;
            }
        } else if (LIZ()) {
            return;
        }
        ALogger.i("MatchRoomAnimUtil", "---- dismissDialog 1111222222211111 ---- ");
        if (LIZLLL == 2) {
            if (!LIZJ.isEmpty()) {
                ALogger.i("MatchRoomAnimUtil", "try dismissDialog while some dialog still showing, skip");
                return;
            } else {
                ALogger.i("MatchRoomAnimUtil", "---- dismissDialog 2222 ---- ");
                LJII(this, key, z, function0, 1);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("try dismissDialog while current state:");
        sb2.append(LJJIFFI(LIZLLL));
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb2));
        if (LIZLLL != 0) {
            LJFF.cancel();
            LJII(this, key, z, function0, 1);
        }
    }

    public static Animator LJFF(float f, float f2, View view, boolean z) {
        IPlayerPosition iPlayerPosition;
        TimeInterpolator c1628110sMQ;
        TimeInterpolator c1628110sMQ2;
        WeakReference<IPlayerPosition> weakReference = LJIIL;
        if (weakReference != null) {
            iPlayerPosition = weakReference.get();
        } else {
            iPlayerPosition = null;
        }
        if (iPlayerPosition != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
            valueAnimatorOfFloat.setDuration(400L);
            if (z) {
                c1628110sMQ2 = new C1628130sMS();
            } else {
                c1628110sMQ2 = new C1628110sMQ();
            }
            valueAnimatorOfFloat.setInterpolator(c1628110sMQ2);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.07FG
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animator) {
                    WeakReference<IPlayerPosition> weakReference2;
                    IPlayerPosition iPlayerPosition2;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    Object animatedValue = animator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    if (!Float.isNaN(fFloatValue) && (weakReference2 = MatchRoomLandScapeAnimUtil.LJIIL) != null && (iPlayerPosition2 = weakReference2.get()) != null) {
                        iPlayerPosition2.updateTranslateY(fFloatValue);
                    }
                }
            });
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            return valueAnimatorOfFloat;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        objectAnimatorOfFloat.setDuration(400L);
        if (z) {
            c1628110sMQ = new C1628130sMS();
        } else {
            c1628110sMQ = new C1628110sMQ();
        }
        objectAnimatorOfFloat.setInterpolator(c1628110sMQ);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public static Animator LIZIZ(float f, float f2, View view, boolean z, boolean z2) {
        TimeInterpolator c1628110sMQ;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(400L);
        if (z) {
            c1628110sMQ = new C1628130sMS();
        } else {
            c1628110sMQ = new C1628110sMQ();
        }
        valueAnimatorOfFloat.setInterpolator(c1628110sMQ);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS37S0110000_3(view, z2, 0));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public static void LJII(MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil, String str, boolean z, Function0 function0, int i) {
        List listEmptyList;
        boolean z2;
        final View view;
        String str2;
        Animator animatorLIZIZ;
        final View view2;
        String str3;
        String str4;
        final Function0 function02 = function0;
        final boolean z3 = z;
        String str5 = str;
        if ((i & 1) != 0) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = null;
        }
        if ((i & 2) != 0) {
            str5 = null;
        }
        boolean z4 = false;
        if ((i & 4) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            function02 = null;
        }
        matchRoomLandScapeAnimUtil.getClass();
        ALogger.i("MatchRoomAnimUtil", "---- dismissDialog 444 ---- ");
        if (LJJIFFI && C06OT.LIZ.getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        RxBus.LIZJ().LIZ(new C06OV(true, z2));
        WeakReference<View> weakReference = LJIIZILJ;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listEmptyList);
        if (view == null) {
            if (str5 == null) {
                str4 = "";
            } else {
                str4 = str5;
            }
            LJIIIZ("hide_dialog_null", str4);
            ALogger.e("MatchRoomAnimUtil", "doDialogHideAnim failed, null playerView");
        }
        ALogger.i("MatchRoomAnimUtil", "---- dismissDialog 333 ---- ");
        if (view != null) {
            float scaleX = view.getScaleX();
            float translationX = view.getTranslationX();
            float translationY = view.getTranslationY();
            MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil2 = LIZ;
            float f = LJJIIJ;
            if (str5 == null) {
                str2 = "";
            } else {
                str2 = str5;
            }
            matchRoomLandScapeAnimUtil2.getClass();
            Animator animatorLIZLLL = LIZLLL(view, false, translationX, f, true, str2);
            Animator animatorLJFF = LJFF(translationY, LJJIIJZLJL, view, false);
            if (((Boolean) LJJI.getValue()).booleanValue()) {
                view = view;
                z4 = false;
                animatorLIZIZ = LIZJ(view, false, view.getScaleX(), LJIL, view.getScaleY(), LJJ);
            } else {
                animatorLIZIZ = LIZIZ(scaleX, LJJIII, view, false, true);
            }
            arrayList.add(animatorLIZLLL);
            arrayList.add(animatorLJFF);
            arrayList.add(animatorLIZIZ);
            Map<String, C07FA> map = LJJII;
            if (!map.isEmpty()) {
                for (final Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    C07FA c07fa = (C07FA) entry.getValue();
                    WeakReference<View> weakReference2 = c07fa.LIZ;
                    if (weakReference2 != null && (view2 = weakReference2.get()) != null) {
                        MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil3 = LIZ;
                        float translationX2 = view2.getTranslationX();
                        float f2 = c07fa.LIZIZ;
                        if (str5 == null) {
                            str3 = "";
                        } else {
                            str3 = str5;
                        }
                        matchRoomLandScapeAnimUtil3.getClass();
                        Animator animatorLIZLLL2 = LIZLLL(view2, z4, translationX2, f2, z4, str3);
                        Animator animatorLIZIZ2 = LIZIZ(view2.getScaleX(), c07fa.LIZJ, view2, z4, z4);
                        if (c07fa.LIZLLL || c07fa.LJ) {
                            TimonTransmit.android_animation_Animator_addListener(animatorLIZLLL2, new Animator.AnimatorListener() { // from class: X.04vL
                                public DelegateAnimatorListener _d_p;
                                public boolean a;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    this.a = true;
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    view2.setClipToOutline(true);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    if (!this.a) {
                                        MatchRoomLandScapeAnimUtil.LIZ.getClass();
                                        if (MatchRoomLandScapeAnimUtil.LIZLLL == 0) {
                                            view2.setClipToOutline(false);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("hide end clipToOutline[false] onAnimationEnd for ");
                                            sb.append(entry.getKey());
                                            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
                                        }
                                    }
                                }
                            });
                        }
                        arrayList.add(animatorLIZLLL2);
                        arrayList.add(animatorLIZIZ2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("add animator for ");
                        sb.append((String) entry.getKey());
                        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
                    }
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start doDialogHideAnim,size = ");
        sb2.append(arrayList.size());
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb2));
        AnimatorSet animatorSet = new AnimatorSet();
        LJFF = animatorSet;
        animatorSet.playTogether(arrayList);
        if (z3) {
            TimonTransmit.android_animation_Animator_addListener(LJFF, new Animator.AnimatorListener() { // from class: X.05I8
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    View view3;
                    View view4;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    TimonTransmit.android_animation_Animator_removeListener(MatchRoomLandScapeAnimUtil.LJFF, this);
                    if (z3 && (view3 = view) != null) {
                        Object parent = view3.getParent();
                        if ((parent instanceof FrameLayout) && (view4 = (View) parent) != null) {
                            float width = view4.getWidth();
                            float height = view4.getHeight();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("doDialogHideAnim$onAnimationEnd(), parentWidth is ");
                            sb3.append(width);
                            sb3.append(", parentHeight is ");
                            sb3.append(height);
                            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb3));
                            float f3 = 2;
                            float f4 = width / f3;
                            if (Math.abs(view3.getPivotX() - f4) > 1.0f || Math.abs(view3.getPivotY() - (height / f3)) > 1.0f) {
                                ALogger.i("MatchRoomAnimUtil", "doDialogHideAnim$onAnimationEnd(), pivotX and pivotY are set to half of parent size.");
                                view3.setPivotX(f4);
                                view3.setPivotY(height / f3);
                            }
                            float f5 = 0;
                            if (Math.abs(view3.getTranslationX() - f5) > 1.0f) {
                                ALogger.i("MatchRoomAnimUtil", "doDialogHideAnim$onAnimationEnd(), translationX is set to 0.");
                                view3.setTranslationX(0.0f);
                            }
                            if (Math.abs(view3.getTranslationY() - f5) > 1.0f) {
                                ALogger.i("MatchRoomAnimUtil", "doDialogHideAnim$onAnimationEnd(), translationY is set to 0.");
                                view3.setTranslationY(0.0f);
                            }
                        }
                    }
                }
            });
        }
        TimonTransmit.android_animation_Animator_addListener(LJFF, new AnimatorListenerAdapter() { // from class: X.05I9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TimonTransmit.android_animation_Animator_removeListener(MatchRoomLandScapeAnimUtil.LJFF, this);
                Function0<Unit> function03 = function02;
                if (function03 != null) {
                    function03.invoke();
                }
            }
        });
        LJFF.start();
        if (str5 == null) {
            str5 = "";
        }
        LJIIIZ("hide_dialog", str5);
        C07F6 c07f6 = LJIJ;
        if (c07f6 != null) {
            c07f6.LIZ(z4);
        }
        if (!LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE.getValue().LJIIL()) {
            RxBus.LIZJ().LIZ(new C1732106jc(true));
        }
    }

    public static Animator LIZJ(final View view, boolean z, final float f, final float f2, final float f3, final float f4) {
        TimeInterpolator c1628110sMQ;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(400L);
        if (z) {
            c1628110sMQ = new C1628130sMS();
        } else {
            c1628110sMQ = new C1628110sMQ();
        }
        valueAnimatorOfFloat.setInterpolator(c1628110sMQ);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.07FH
            public final /* synthetic */ boolean e = true;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animator) {
                IPlayerPosition iPlayerPosition;
                Intrinsics.checkNotNullParameter(animator, "animator");
                float f5 = f;
                float f6 = f2 - f5;
                Object animatedValue = animator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = f5 + (f6 * ((Float) animatedValue).floatValue());
                float f7 = f3;
                float f8 = f4 - f7;
                Object animatedValue2 = animator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue2 = f7 + (f8 * ((Float) animatedValue2).floatValue());
                if (!Float.isNaN(fFloatValue) && !Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue2) && !Float.isInfinite(fFloatValue2)) {
                    WeakReference<IPlayerPosition> weakReference = MatchRoomLandScapeAnimUtil.LJIIL;
                    if (weakReference != null && (iPlayerPosition = weakReference.get()) != null && this.e) {
                        iPlayerPosition.updateScale(fFloatValue, fFloatValue2);
                        return;
                    }
                    View view2 = view;
                    view2.setScaleX(fFloatValue);
                    view2.setScaleY(fFloatValue2);
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public static Animator LIZLLL(final View view, final boolean z, float f, float f2, boolean z2, final String str) {
        TimeInterpolator c1628110sMQ;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        WeakReference<IPlayerPosition> weakReference;
        TimeInterpolator c1628110sMQ2;
        if (z2 && (weakReference = LJIIL) != null && weakReference.get() != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
            valueAnimatorOfFloat.setDuration(400L);
            if (z) {
                c1628110sMQ2 = new C1628130sMS();
            } else {
                c1628110sMQ2 = new C1628110sMQ();
            }
            valueAnimatorOfFloat.setInterpolator(c1628110sMQ2);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.07FI
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animator) {
                    WeakReference<IPlayerPosition> weakReference2;
                    IPlayerPosition iPlayerPosition;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    Object animatedValue = animator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    if (!Float.isNaN(fFloatValue) && (weakReference2 = MatchRoomLandScapeAnimUtil.LJIIL) != null && (iPlayerPosition = weakReference2.get()) != null) {
                        iPlayerPosition.updateTranslateX(fFloatValue);
                    }
                }
            });
            valueAnimator2 = valueAnimatorOfFloat;
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
            objectAnimatorOfFloat.setDuration(400L);
            if (z) {
                c1628110sMQ = new C1628130sMS();
            } else {
                c1628110sMQ = new C1628110sMQ();
            }
            objectAnimatorOfFloat.setInterpolator(c1628110sMQ);
            valueAnimator2 = objectAnimatorOfFloat;
            valueAnimator = objectAnimatorOfFloat;
            if (z2) {
            }
            Intrinsics.checkNotNull(valueAnimator);
            return valueAnimator;
        }
        TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener(view, str, z) { // from class: X.07F7
            public DelegateAnimatorListener _d_p;
            public boolean a;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ View c;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAnimationCancel isCancel:");
                sb.append(this.a);
                ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
                this.a = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                int i;
                Intrinsics.checkNotNullParameter(animation, "animation");
                MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
                if (this.b) {
                    i = 1;
                } else {
                    i = 3;
                }
                matchRoomLandScapeAnimUtil.getClass();
                MatchRoomLandScapeAnimUtil.LJIILLIIL(i);
                this.c.setOutlineProvider(new C07Y6());
                this.c.setClipToOutline(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                int i;
                View view2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.a) {
                    MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
                    if (this.b) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                    matchRoomLandScapeAnimUtil.getClass();
                    MatchRoomLandScapeAnimUtil.LJIILLIIL(i);
                    if (!this.b) {
                        WeakReference<View> weakReference2 = MatchRoomLandScapeAnimUtil.LJIIZILJ;
                        if (weakReference2 != null && (view2 = weakReference2.get()) != null) {
                            view2.getGlobalVisibleRect(MatchRoomLandScapeAnimUtil.LJIJI);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAnimationEnd refresh playerContainerShowStateRect:[");
                        sb.append(MatchRoomLandScapeAnimUtil.LJIJI);
                        sb.append(']');
                        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
                    }
                    if (MatchRoomLandScapeAnimUtil.LIZLLL == 0) {
                        this.c.setClipToOutline(false);
                    }
                }
                if (LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE.getValue().LJIIL()) {
                    RxBus.LIZJ().LIZ(new C1732106jc(!this.b));
                }
            }

            {
                this.b = z;
            }
        });
        valueAnimator = valueAnimator2;
        Intrinsics.checkNotNull(valueAnimator);
        return valueAnimator;
    }

    public static void addOtherContainer$default(MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil, String key, View view, boolean z, boolean z2, boolean z3, int i, Object obj) {
        WeakReference<View> weakReference;
        final View view2;
        final boolean z4 = z3;
        final boolean z5 = z2;
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z5 = false;
        }
        if ((i & 16) != 0) {
            z4 = false;
        }
        matchRoomLandScapeAnimUtil.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start addOtherContainer for ");
        sb.append(key);
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
        Map<String, C07FA> map = LJJII;
        final C07FA c07fa = new C07FA();
        WeakReference<View> weakReference2 = new WeakReference<>(view);
        c07fa.LIZ = weakReference2;
        c07fa.LIZLLL = z;
        c07fa.LJ = z4;
        if (LIZIZ && LIZLLL == 2) {
            final View view3 = weakReference2.get();
            if (view3 != null && (weakReference = LJIIZILJ) != null && (view2 = weakReference.get()) != null) {
                TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.07F8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        float translationX;
                        float scaleX;
                        C07FA c07fa2 = c07fa;
                        if (z5) {
                            translationX = 0.0f;
                        } else {
                            translationX = view3.getTranslationX();
                        }
                        c07fa2.LIZIZ = translationX;
                        C07FA c07fa3 = c07fa;
                        if (z5) {
                            scaleX = 1.0f;
                        } else {
                            scaleX = view3.getScaleX();
                        }
                        c07fa3.LIZJ = scaleX;
                        view3.setTranslationX(view2.getTranslationX());
                        view3.setScaleY(view2.getScaleY());
                        view3.setScaleX(view2.getScaleX());
                        if (z4) {
                            view3.setOutlineProvider(new C07Y6());
                            view3.setClipToOutline(true);
                        }
                    }
                });
            } else {
                return;
            }
        }
        map.put(key, c07fa);
    }
}
