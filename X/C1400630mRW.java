package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.service.event.CloseHalfChatEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0mRW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400630mRW extends ViewModel implements InterfaceC1399150mP8 {
    public final C983003m5<Boolean> a;
    public final C983003m5<Boolean> b;
    public final C983003m5<Boolean> c;
    public final C983003m5<Boolean> d;
    public final C983003m5<Boolean> e;
    public final C983003m5<Boolean> f;
    public final C983003m5<Boolean> g;
    public final C983003m5<Boolean> h;
    public final C983003m5<Boolean> i;
    public final C983003m5<Boolean> j;
    public final C983003m5<Boolean> k;
    public final C983003m5<Boolean> l;

    @Override // X.InterfaceC1399150mP8
    public final C983003m5 jn() {
        return this.i;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
    }

    public C1400630mRW() {
        EventBusWrapper.register(this);
        this.a = new C983003m5<>();
        this.b = new C983003m5<>();
        new C983003m5();
        this.c = new C983003m5<>();
        this.d = new C983003m5<>();
        this.e = new C983003m5<>();
        new C983003m5();
        this.f = new C983003m5<>();
        this.g = new C983003m5<>();
        this.h = new C983003m5<>();
        this.i = new C983003m5<>();
        this.j = new C983003m5<>();
        this.k = new C983003m5<>();
        new C983003m5();
        this.l = new C983003m5<>();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveChatCloseEvent(CloseHalfChatEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.b.setValue(Boolean.FALSE);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveChatOpenEvent(C1400640mRX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.b.setValue(Boolean.TRUE);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDialogStatusChanged(C1121080fAd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        if (str != null) {
            switch (str.hashCode()) {
                case -1118022173:
                    if (str.equals("type_cf_more_window")) {
                        this.j.setValue(Boolean.valueOf(event.LIZ));
                        break;
                    }
                    break;
                case -873047439:
                    if (str.equals("type_cf_part_see_window")) {
                        this.k.setValue(Boolean.valueOf(event.LIZ));
                        break;
                    }
                    break;
                case -412102594:
                    if (str.equals("cf_invite_dialog_once")) {
                        this.c.setValue(Boolean.valueOf(event.LIZ));
                        break;
                    }
                    break;
                case -1022111:
                    if (str.equals("type_browse_record")) {
                        this.h.setValue(Boolean.valueOf(event.LIZ));
                        break;
                    }
                    break;
                case 79392999:
                    if (str.equals("type_moment_spring")) {
                        this.g.setValue(Boolean.valueOf(event.LIZ));
                        break;
                    }
                    break;
                case 168566528:
                    if (str.equals("type_cf_browse_record_window")) {
                        this.h.setValue(Boolean.valueOf(event.LIZ));
                        break;
                    }
                    break;
                case 381401092:
                    if (str.equals("cf_share_dialog")) {
                        this.f.setValue(Boolean.valueOf(event.LIZ));
                        break;
                    }
                    break;
                case 982913769:
                    if (str.equals("type_widget")) {
                        this.i.setValue(Boolean.valueOf(event.LIZ));
                        break;
                    }
                    break;
                case 1285715042:
                    if (str.equals("cf_invite_dialog")) {
                        this.d.setValue(Boolean.valueOf(event.LIZ));
                        break;
                    }
                    break;
                case 1464776650:
                    if (str.equals("type_dynamic_moment_window")) {
                        this.l.setValue(Boolean.valueOf(event.LIZ));
                        break;
                    }
                    break;
                case 1779810204:
                    if (str.equals("cf_im_reply_dialog")) {
                        this.e.setValue(Boolean.valueOf(event.LIZ));
                        break;
                    }
                    break;
            }
        }
        this.a.LIZ(Boolean.valueOf(event.LIZ));
    }
}
