package com.bytedance.android.live.revlink.impl.multianchor.feed.wm;

import X.AnonymousClass1702;
import X.C1043403vp;
import X.C1621630sBy;
import X.C171D;
import X.C17AV;
import X.C17B4;
import X.C17BR;
import X.C17CK;
import X.C17CT;
import X.C17CY;
import X.C17DT;
import X.C17DX;
import X.C20956516sq;
import X.C20971516vG;
import X.C20996316zG;
import X.C21028017Al;
import X.C21028817At;
import X.C21029017Av;
import X.InterfaceC20974216vh;
import X.InterfaceC210062172b;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.revlink.impl.multianchor.feed.viewstate.FeedMultiPlayMode;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FeedMultiWindowManager implements InterfaceC20974216vh {
    public final FrameLayout a;
    public final C21029017Av b;
    public final C17BR c;
    public final boolean d;
    public final MutableLiveData<List<C20971516vG>> e;
    public final Context f;
    public final C21028817At g;
    public final C17CY h;
    public final C17CT i;
    public final C17B4 j;
    public final ArrayList<C1043403vp> k;
    public IRoom l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6097m;
    public final C20996316zG n;
    public C21028017Al o;
    public C171D p;
    public InterfaceC210062172b q;
    public View r;
    public C17AV s;

    @Override // X.InterfaceC20974216vh
    public final void Kd() {
        LIZLLL();
        LIZ();
    }

    public final void LIZ() {
        FeedMultiPlayMode feedMultiPlayMode;
        C21028017Al c21028017Al = this.o;
        FrameLayout frameLayout = null;
        if (c21028017Al != null) {
            feedMultiPlayMode = c21028017Al.LJ;
        } else {
            feedMultiPlayMode = null;
        }
        boolean z = false;
        if (feedMultiPlayMode == FeedMultiPlayMode.BREAK_THROUGH) {
            C17AV c17av = this.s;
            if (c17av != null) {
                frameLayout = c17av.LIZJ;
            }
            if (LIZIZ(new C17DT() { // from class: X.17DU
            }) || C20956516sq.LIZ.LIZ()) {
                z = true;
            }
            LIZJ(frameLayout, z);
            return;
        }
        LIZJ(null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.feed.wm.FeedMultiWindowManager.LIZLLL():void");
    }

    public final boolean LIZIZ(C17DT c17dt) {
        InterfaceC210062172b interfaceC210062172b;
        AnonymousClass1702 anonymousClass1702 = AnonymousClass1702.LIZ;
        if (!anonymousClass1702.LIZ().getFeedHubLoadEnable() || !anonymousClass1702.LIZ().getFeedNativeControl() || this.d || ((interfaceC210062172b = this.q) != null && interfaceC210062172b.LIZLLL(c17dt.LIZ))) {
            return true;
        }
        return false;
    }

    public final void LIZJ(View view, boolean z) {
        C171D c171d;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        C21028017Al c21028017Al = this.o;
        if (c21028017Al == null || (c171d = this.p) == null) {
            return;
        }
        C17CK layoutState = this.g.LIZ(this.b.LJIIIIZZ.LIZ, c21028017Al, c171d, new FeedMultiWindowManager$setBreakThroughBar$layoutState$1(this));
        C17B4 c17b4 = this.j;
        c17b4.getClass();
        Intrinsics.checkNotNullParameter(layoutState, "layoutState");
        if (!PadConfigUtils.LIZ() && !FoldScreenUtils.LJFF()) {
            if (view == null) {
                View view2 = c17b4.LIZJ;
                if (view2 != null && (frameLayout3 = c17b4.LIZ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout3, view2);
                }
                c17b4.LIZJ = null;
            } else {
                C17DX c17dx = layoutState.LJFF;
                if (c17dx != null && c17dx.LIZ && z) {
                    View view3 = c17b4.LIZJ;
                    if (view3 != null && (frameLayout2 = c17b4.LIZ) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, view3);
                    }
                    FrameLayout frameLayout4 = c17b4.LIZ;
                    if (frameLayout4 != null) {
                        frameLayout4.addView(view);
                    }
                    c17b4.LIZJ = view;
                    c17b4.LIZ(layoutState);
                } else {
                    View view4 = c17b4.LIZJ;
                    if (view4 != null && (frameLayout = c17b4.LIZ) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view4);
                    }
                    c17b4.LIZJ = null;
                }
            }
        }
        this.r = view;
    }

    public FeedMultiWindowManager(FrameLayout container, C21029017Av feedMultiLayout, C17BR machine, boolean z) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(feedMultiLayout, "feedMultiLayout");
        Intrinsics.checkNotNullParameter(machine, "machine");
        this.a = container;
        this.b = feedMultiLayout;
        this.c = machine;
        this.d = z;
        MutableLiveData<List<C20971516vG>> mutableLiveData = new MutableLiveData<>();
        this.e = mutableLiveData;
        Context context = container.getContext();
        context = context == null ? C1621630sBy.LJI() : context;
        this.f = context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.g = new C21028817At(context, feedMultiLayout);
        this.h = new C17CY(container);
        this.i = new C17CT(context, container);
        this.j = new C17B4(container);
        this.k = new ArrayList<>();
        this.n = new C20996316zG(context, container, mutableLiveData);
    }
}
