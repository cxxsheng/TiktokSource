package X;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.national_task_impl.flybox.FlyBoxLongLinkManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19X6, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19X6 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;

    public C19X6(Activity activity, String str) {
        this.a = activity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
        if (iBulletServiceCreateIBulletServicebyMonsterPlugin != null) {
            Activity activity = this.a;
            Intrinsics.checkNotNull(activity);
            String str = this.b;
            Bundle bundle = new Bundle();
            bundle.putFloat("font_scale", 1.0f);
            iBulletServiceCreateIBulletServicebyMonsterPlugin.open(activity, str, bundle);
        }
        FlyBoxLongLinkManager.LJFF = true;
    }
}
