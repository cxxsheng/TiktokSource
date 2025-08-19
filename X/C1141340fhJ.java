package X;

import android.content.Context;
import android.graphics.Point;
import android.os.Trace;
import android.util.Pair;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.internal.Preconditions;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0fhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141340fhJ {
    public static Integer LIZLLL;
    public final WeakReference<View> LIZ;
    public final List<InterfaceC1141330fhI> LIZIZ = new ArrayList();
    public ViewTreeObserverOnPreDrawListenerC1141320fhH LIZJ;

    public View getView() {
        return this.LIZ.get();
    }

    public void clearCallbacksAndListener() {
        View view = getView();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this.LIZJ);
            }
        }
        this.LIZJ = null;
        ((ArrayList) this.LIZIZ).clear();
    }

    public Pair<Integer, Integer> getSize() {
        View view = getView();
        if (view == null) {
            return null;
        }
        int iLIZJ = LIZJ(view);
        int iLIZIZ = LIZIZ(view);
        if (iLIZJ <= 0 && iLIZJ != Integer.MIN_VALUE) {
            return null;
        }
        if (iLIZIZ <= 0 && iLIZIZ != Integer.MIN_VALUE) {
            return null;
        }
        return new Pair<>(Integer.valueOf(iLIZJ), Integer.valueOf(iLIZIZ));
    }

    public void removeCallback(InterfaceC1141330fhI interfaceC1141330fhI) {
        ((ArrayList) this.LIZIZ).remove(interfaceC1141330fhI);
    }

    public C1141340fhJ(View view) {
        this.LIZ = new WeakReference<>(view);
    }

    public static int LIZIZ(View view) {
        int i;
        int paddingTop = view.getPaddingTop() + view.getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i = layoutParams.height;
        } else {
            i = 0;
        }
        return LIZ(view.getHeight(), i, paddingTop, view);
    }

    public static int LIZJ(View view) {
        int i;
        int paddingLeft = view.getPaddingLeft() + view.getPaddingRight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i = layoutParams.width;
        } else {
            i = 0;
        }
        return LIZ(view.getWidth(), i, paddingLeft, view);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0fhH] */
    public void getSize(InterfaceC1141330fhI interfaceC1141330fhI) {
        View view = getView();
        if (view == null) {
            return;
        }
        int iLIZJ = LIZJ(view);
        int iLIZIZ = LIZIZ(view);
        if ((iLIZJ > 0 || iLIZJ == Integer.MIN_VALUE) && (iLIZIZ > 0 || iLIZIZ == Integer.MIN_VALUE)) {
            interfaceC1141330fhI.onSizeReady(iLIZJ, iLIZIZ);
            return;
        }
        if (!((ArrayList) this.LIZIZ).contains(interfaceC1141330fhI)) {
            ((ArrayList) this.LIZIZ).add(interfaceC1141330fhI);
        }
        if (this.LIZJ == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.LIZJ = new ViewTreeObserver.OnPreDrawListener(this) { // from class: X.0fhH
                public final WeakReference<C1141340fhJ> a;

                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    return com_facebook_imagepipeline_SizeDeterminer$SizeDeterminerLayoutListener_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(this);
                }

                public boolean com_facebook_imagepipeline_SizeDeterminer$SizeDeterminerLayoutListener__onPreDraw$___twin___() {
                    View view2;
                    C1141340fhJ c1141340fhJ = this.a.get();
                    if (c1141340fhJ != null && !((ArrayList) c1141340fhJ.LIZIZ).isEmpty() && (view2 = c1141340fhJ.getView()) != null) {
                        int iLIZJ2 = C1141340fhJ.LIZJ(view2);
                        int iLIZIZ2 = C1141340fhJ.LIZIZ(view2);
                        if ((iLIZJ2 > 0 || iLIZJ2 == Integer.MIN_VALUE) && (iLIZIZ2 > 0 || iLIZIZ2 == Integer.MIN_VALUE)) {
                            Iterator it = new ArrayList(c1141340fhJ.LIZIZ).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1141330fhI) it.next()).onSizeReady(iLIZJ2, iLIZIZ2);
                            }
                            c1141340fhJ.clearCallbacksAndListener();
                        }
                    }
                    return true;
                }

                {
                    this.a = new WeakReference<>(this);
                }

                public static boolean com_facebook_imagepipeline_SizeDeterminer$SizeDeterminerLayoutListener_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(ViewTreeObserverOnPreDrawListenerC1141320fhH viewTreeObserverOnPreDrawListenerC1141320fhH) {
                    boolean zCom_facebook_imagepipeline_SizeDeterminer$SizeDeterminerLayoutListener__onPreDraw$___twin___ = viewTreeObserverOnPreDrawListenerC1141320fhH.com_facebook_imagepipeline_SizeDeterminer$SizeDeterminerLayoutListener__onPreDraw$___twin___();
                    if (!zCom_facebook_imagepipeline_SizeDeterminer$SizeDeterminerLayoutListener__onPreDraw$___twin___) {
                        String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1141320fhH.class.getName());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("predraw false ");
                        sb.append(strCheckClassName);
                        Trace.beginSection(StringBuilderCache.release(sb));
                        OnPreDrawLancet.cancelCount++;
                        C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("predraw false ");
                        sb2.append(strCheckClassName);
                        ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                        if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                            OnPreDrawLancet.cancelCount = 0;
                            int i = OnPreDrawLancet.reportCount;
                            OnPreDrawLancet.reportCount = i + 1;
                            if (i % ReportExperiment.MASK_REPORT == 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("OnPreDrawLancet ");
                                sb3.append(strCheckClassName);
                                Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                            }
                        }
                        Trace.endSection();
                        return zCom_facebook_imagepipeline_SizeDeterminer$SizeDeterminerLayoutListener__onPreDraw$___twin___;
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return zCom_facebook_imagepipeline_SizeDeterminer$SizeDeterminerLayoutListener__onPreDraw$___twin___;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, this.LIZJ);
        }
    }

    public static int LIZ(int i, int i2, int i3, View view) {
        int i4 = i2 - i3;
        if (i4 > 0) {
            return i4;
        }
        int i5 = i - i3;
        if (i5 > 0) {
            return i5;
        }
        if (!view.isLayoutRequested() && i2 == -2) {
            Context context = view.getContext();
            if (LIZLLL == null) {
                Object systemService = context.getSystemService("window");
                Preconditions.checkNotNull(systemService);
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                LIZLLL = Integer.valueOf(Math.max(point.x, point.y));
            }
            return LIZLLL.intValue();
        }
        return 0;
    }
}
