package X;

import android.view.KeyEvent;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650960PYl {
    public static void LIZJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        for (KeyEvent.Callback callback : UtilityKotlinExtentionsKt.LJII(parent)) {
            if (callback instanceof ViewGroup) {
                LIZJ((ViewGroup) callback);
            }
            if (callback instanceof InterfaceC650950PYk) {
                ((InterfaceC650950PYk) callback).onVHPaused();
            }
        }
    }

    public static void LIZLLL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        for (KeyEvent.Callback callback : UtilityKotlinExtentionsKt.LJII(parent)) {
            if (callback instanceof ViewGroup) {
                LIZLLL((ViewGroup) callback);
            }
            if (callback instanceof InterfaceC650950PYk) {
                ((InterfaceC650950PYk) callback).onVHResume();
            }
        }
    }

    public static void LJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        for (KeyEvent.Callback callback : UtilityKotlinExtentionsKt.LJII(parent)) {
            if (callback instanceof ViewGroup) {
                LJ((ViewGroup) callback);
            }
            if (callback instanceof InterfaceC650950PYk) {
                ((InterfaceC650950PYk) callback).onVHSelected();
            }
        }
    }

    public static void LJFF(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        for (KeyEvent.Callback callback : UtilityKotlinExtentionsKt.LJII(parent)) {
            if (callback instanceof ViewGroup) {
                LJFF((ViewGroup) callback);
            }
            if (callback instanceof InterfaceC650950PYk) {
                ((InterfaceC650950PYk) callback).onVHUnSelected();
            }
        }
    }

    public static void LIZ(ViewGroup parent, String logMsg) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(logMsg, "logMsg");
        for (KeyEvent.Callback callback : UtilityKotlinExtentionsKt.LJII(parent)) {
            if (callback instanceof ViewGroup) {
                LIZ((ViewGroup) callback, logMsg);
            }
            if (callback instanceof InterfaceC650950PYk) {
                ((InterfaceC650950PYk) callback).attachFromWindow(logMsg);
            }
        }
    }

    public static void LIZIZ(ViewGroup parent, String logMsg) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(logMsg, "logMsg");
        for (KeyEvent.Callback callback : UtilityKotlinExtentionsKt.LJII(parent)) {
            if (callback instanceof ViewGroup) {
                LIZIZ((ViewGroup) callback, logMsg);
            }
            if (callback instanceof InterfaceC650950PYk) {
                ((InterfaceC650950PYk) callback).detachFromWindow(logMsg);
            }
        }
    }
}
