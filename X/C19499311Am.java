package X;

import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar;

/* renamed from: X.11Am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19499311Am implements InterfaceC19500311Aw {
    public final /* synthetic */ PandaHeaderAvatar LIZ;

    @Override // X.InterfaceC19500311Aw
    public final void LIZ() {
        this.LIZ.LJLL();
        ALog.e("LiveLabelView", "liveLabelLoadCallback");
    }

    public C19499311Am(PandaHeaderAvatar pandaHeaderAvatar) {
        this.LIZ = pandaHeaderAvatar;
    }

    @Override // X.InterfaceC19500311Aw
    public final void onLoadFailed(Throwable th) {
        FrameLayout frameLayout = this.LIZ.p;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        FrameLayout frameLayout2 = this.LIZ.p;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        this.LIZ.LJZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFailed ");
        sb.append(th);
        ALog.e("LiveLabelView", StringBuilderCache.release(sb));
    }
}
