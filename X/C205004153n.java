package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils;
import com.bytedance.ug.sdk.luckydog.window.dialog.LuckyDogLowUpdateDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import org.json.JSONException;

/* renamed from: X.153n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C205004153n extends C153Z {
    public final /* synthetic */ LuckyDogLowUpdateDialog b;

    @Override // X.C153Z
    public final void LIZ() throws JSONException {
        AnonymousClass1535.LJFF((int) ((System.currentTimeMillis() - this.b.o) / 1000), this.b.l, "low_version", "update", "low_version");
        C043B.LIZ(new AnimatorListenerAdapter() { // from class: X.153o
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                LuckyDogLowUpdateDialog luckyDogLowUpdateDialog = this.a.b;
                LuckyDogUtils.openAppMarket(luckyDogLowUpdateDialog, luckyDogLowUpdateDialog.getPackageName());
                this.a.b.finish();
            }
        }, this.b.c);
        C151E.LJFF(this.b.l, "", "low_version click open", "low_version click open", true);
    }

    public C205004153n(LuckyDogLowUpdateDialog luckyDogLowUpdateDialog) {
        this.b = luckyDogLowUpdateDialog;
    }
}
