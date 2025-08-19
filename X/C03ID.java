package X;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;

/* renamed from: X.03ID, reason: invalid class name */
/* loaded from: classes12.dex */
public interface C03ID {
    boolean JudgeFreezeScreenDectorIsEnable();

    void getCurrentPosition(Function0<Integer> function0);

    void getKeyViewLocation(String str, Function0<Rect> function0);

    void setFreezeDetectorLocationChecker(String str, Function0<Boolean> function0);

    void setFreezeScreenRectValue(String str, Rect rect);

    void setIsCleanModeOn(Function0<Boolean> function0);

    void setIsFreezeDetectorCanCheck(String str, Function0<Boolean> function0);
}
