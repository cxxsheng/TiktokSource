package com.bytedance.android.live.broadcast.widget.livepreview;

import X.C1263304qC;
import X.C1263504qE;
import X.C1621630sBy;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class SinglePageShootModeWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] w;
    public RecyclerView q;
    public C1263304qC r;
    public AnonymousClass1 s;
    public final String p = "SinglePageShootModeWidget";

    /* renamed from: t, reason: collision with root package name */
    public final LinearSnapHelper f5708t = new LinearSnapHelper();
    public final Lazy u = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveEventViewModel.class);
    public final List<C1263504qE> v = CollectionsKt__CollectionsKt.mutableListOf(new C1263504qE("文字", null, false, 6), new C1263504qE("相机", null, false, 6), new C1263504qE("模板", null, false, 6), new C1263504qE("开直播", null, true, 2));

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SinglePageShootModeWidget.class, "startLiveEventViewModel", "getStartLiveEventViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveEventViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        w = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0126, code lost:
    
        r13.v.add(new X.C1263504qE("开直播", null, true, 2));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0092  */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager, com.bytedance.android.live.broadcast.widget.livepreview.SinglePageShootModeWidget$onCreate$1] */
    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.livepreview.SinglePageShootModeWidget.onCreate():void");
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        if (liveMode == null) {
            return;
        }
        if (liveMode == LiveMode.AUDIO) {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                recyclerView.setBackground(C1621630sBy.LJIIJJI(R.color.transparent));
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.q;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setBackground(C1621630sBy.LJIIJJI(R.color.__res_0x7f0621bf));
    }
}
