package X;

import android.content.Intent;
import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718040RzL implements InterfaceC718050RzM {
    public final /* synthetic */ ActivityEventComponent LIZ;

    @Override // X.InterfaceC718050RzM
    public final void onBackPressed() {
        this.LIZ.t0().onBackPressed();
    }

    @Override // X.InterfaceC718050RzM
    public final void onFinish() {
        this.LIZ.t0().onFinish();
    }

    public C718040RzL(ActivityEventComponent activityEventComponent) {
        this.LIZ = activityEventComponent;
    }

    @Override // X.InterfaceC718050RzM
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.LIZ.t0().onConfigurationChanged(newConfig);
    }

    @Override // X.InterfaceC718050RzM
    public final void onNewIntent(Intent intent) {
        this.LIZ.t0().onNewIntent(intent);
    }

    @Override // X.InterfaceC718050RzM
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.LIZ.t0().onTouchEvent(motionEvent);
    }

    @Override // X.InterfaceC718050RzM
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        return this.LIZ.t0().onKeyDown(i, keyEvent);
    }

    @Override // X.InterfaceC718050RzM
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return this.LIZ.t0().onKeyLongPress(i, keyEvent);
    }

    @Override // X.InterfaceC718050RzM
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        return this.LIZ.t0().onKeyUp(i, keyEvent);
    }

    @Override // X.InterfaceC718050RzM
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return this.LIZ.t0().onActivityResult(i, i2, intent);
    }
}
