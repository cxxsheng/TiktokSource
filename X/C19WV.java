package X;

import android.view.MotionEvent;
import com.ss.android.ugc.aweme.ability.ScrollLogScene;
import com.ss.android.ugc.aweme.ability.UploadReason;
import com.ss.android.ugc.aweme.ability.interf.IAbility;

/* renamed from: X.19WV, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C19WV extends IAbility {
    void Fb0(String str);

    void Lj(UploadReason uploadReason);

    void cg0(boolean z);

    void eJ(String str, ScrollLogScene scrollLogScene);

    void onMonitorTouchEvent(MotionEvent motionEvent, boolean z);

    boolean tG();
}
