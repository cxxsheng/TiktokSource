package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicLiveCoreInfo;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.UILayout;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21047917Ic extends C068O implements C17JR {
    public final InterfaceC21054217Kn b;
    public final InterfaceC21048517Ii c;
    public final CompositeDisposable d;
    public C21050017Ix e;
    public UILayout f;
    public Map<Long, String> g;
    public Map<Long, String> h;
    public int i;
    public int j;
    public int k;
    public UILayout l;

    @Override // X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C17JR
    public final C21050017Ix J8() {
        return this.e;
    }

    @Override // X.C17JR
    public final UILayout LJI() {
        return this.f;
    }

    @Override // X.C17JR
    public final UILayout getDefaultUILayout() {
        return this.l;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.d.clear();
    }

    public final void Ig() {
        String str;
        InterfaceC21048517Ii interfaceC21048517Ii;
        String str2;
        InterfaceC21048517Ii interfaceC21048517Ii2;
        Map<Long, String> map = this.h;
        if (map != null && (str2 = map.get(Long.valueOf(this.i))) != null && (interfaceC21048517Ii2 = this.c) != null) {
            interfaceC21048517Ii2.LJIJJLI(str2, "");
        }
        Map<Long, String> map2 = this.g;
        if (map2 != null && (str = map2.get(Long.valueOf(this.i))) != null && (interfaceC21048517Ii = this.c) != null) {
            interfaceC21048517Ii.LJIJJ(str, "handlePushModeChange");
        }
    }

    @Override // X.C17JR
    public final void Ic() {
        int i;
        int i2;
        Map<Long, String> map;
        String str;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIILJJIL = this.b.LJIILJJIL();
        if (mediaMultiAnchorWindowV2LJIILJJIL != null && (layoutParams2 = mediaMultiAnchorWindowV2LJIILJJIL.getLayoutParams()) != null) {
            i = layoutParams2.width;
        } else {
            i = -1;
        }
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIILJJIL2 = this.b.LJIILJJIL();
        if (mediaMultiAnchorWindowV2LJIILJJIL2 != null && (layoutParams = mediaMultiAnchorWindowV2LJIILJJIL2.getLayoutParams()) != null) {
            i2 = layoutParams.height;
        } else {
            i2 = 0;
        }
        if ((i != this.j || i2 != this.k) && (map = this.g) != null && (str = map.get(Long.valueOf(this.i))) != null) {
            InterfaceC21048517Ii interfaceC21048517Ii = this.c;
            if (interfaceC21048517Ii != null) {
                interfaceC21048517Ii.LJIL(str, "adjustWindowList", 0, 0, null);
            }
            this.k = i2;
            this.j = i;
        }
    }

    @Override // X.C17JR
    public final void Gb(int i) {
        if (i == this.i) {
            return;
        }
        this.i = i;
        Ig();
    }

    @Override // X.C17JR
    public final void g3(SeiAppData seiAppData) {
        UILayout uILayout;
        C21050017Ix c17j2;
        C21043217Gh c21043217GhLIZ = seiAppData.LIZ();
        if (c21043217GhLIZ != null) {
            if (c21043217GhLIZ.LIZIZ() == 1) {
                uILayout = UILayout.Enlarge;
            } else {
                uILayout = UILayout.Normal;
            }
            this.f = uILayout;
            int i = C17JE.LIZ[uILayout.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    c17j2 = new C17J3();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                c17j2 = new C17J2();
            }
            this.e = c17j2;
        }
    }

    public C21047917Ic(InterfaceC21054217Kn windowManager, InterfaceC21048517Ii interfaceC21048517Ii) {
        Intrinsics.checkNotNullParameter(windowManager, "windowManager");
        this.b = windowManager;
        this.c = interfaceC21048517Ii;
        this.d = new CompositeDisposable();
        this.e = new C17J2();
        UILayout uILayout = UILayout.Normal;
        this.f = uILayout;
        this.i = -1;
        this.j = -1;
        this.l = uILayout;
    }

    @Override // X.C17JR
    public final void E3(UILayout uiLayout, String source, boolean z) {
        C21050017Ix c17j2;
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        Intrinsics.checkNotNullParameter(source, "source");
        this.f = uiLayout;
        int i = C17JE.LIZ[uiLayout.ordinal()];
        if (i != 1) {
            if (i == 2) {
                c17j2 = new C17J3();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            c17j2 = new C17J2();
        }
        this.e = c17j2;
        if (z) {
            this.b.LJIIL(uiLayout, source);
        }
    }

    public final void Jg(String source, String logID, Map map, Map map2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(logID, "logID");
        this.g = map;
        this.h = map2;
        ArrayList arrayList = new ArrayList();
        for (MultiAnchorLinkmicLiveCoreInfo.AnchorPushStreamMode anchorPushStreamMode : MultiAnchorLinkmicLiveCoreInfo.AnchorPushStreamMode.values()) {
            if (anchorPushStreamMode != MultiAnchorLinkmicLiveCoreInfo.AnchorPushStreamMode.AnchorPushStreamModeUnknown && (map2 == null || (str = (String) map2.get(Long.valueOf(anchorPushStreamMode.ordinal()))) == null || str.length() == 0 || map == null || (str2 = (String) map.get(Long.valueOf(anchorPushStreamMode.ordinal()))) == null || str2.length() == 0)) {
                arrayList.add(Integer.valueOf(anchorPushStreamMode.ordinal()));
            }
        }
        arrayList.size();
        Ig();
    }
}
