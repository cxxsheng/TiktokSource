package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0B9C, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B9C extends AbsPreviewWidget {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f1383t;
    public final String p;
    public AbstractC1444290nZw q;
    public final Map<Integer, Integer> r;
    public final Lazy s;

    public C0B9C() {
        this(0);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        ((LinkedHashMap) this.r).clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0B9C.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        f1383t = new KProperty[]{propertyReference1Impl};
    }

    public C0B9C(int i) {
        this.p = "PreviewTitleTypeChangeWidget";
        this.r = new LinkedHashMap();
        this.s = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    }

    public final void Bh(int i) {
        View viewFindViewById;
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (viewFindViewById = interfaceC1445080nbD.findViewById(i)) != null) {
            this.r.put(Integer.valueOf(i), Integer.valueOf(viewFindViewById.getVisibility()));
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void uh(AbstractC1444290nZw curTitleType) {
        Intrinsics.checkNotNullParameter(curTitleType, "curTitleType");
        if (curTitleType instanceof C1444350na2) {
            ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.s, this, f1383t[0])).mm1().setValue(Boolean.TRUE);
            zh(true);
            Ah(true);
        } else if (this.q instanceof C1444350na2) {
            ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.s, this, f1383t[0])).mm1().setValue(Boolean.FALSE);
            zh(false);
            Ah(false);
        }
        this.q = curTitleType;
    }

    public final void Ah(boolean z) {
        View viewFindViewById;
        if (z) {
            Bh(R.id.xo4);
            Bh(R.id.uki);
            Bh(R.id.ukh);
            Bh(R.id.uio);
            Bh(R.id.uk8);
            Bh(R.id.uk7);
            Bh(R.id.y0__res_0x7f0aa314);
            Bh(R.id.lug);
            Bh(R.id._1b__res_0x7f0ab21c);
            Bh(R.id.fkf);
            Bh(R.id.fke);
            Bh(R.id._0tv_res_0x7f0aae96);
            return;
        }
        for (Map.Entry entry : ((LinkedHashMap) this.r).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            if (interfaceC1445080nbD != null && (viewFindViewById = interfaceC1445080nbD.findViewById(iIntValue)) != null) {
                viewFindViewById.setVisibility(iIntValue2);
            }
        }
        ((LinkedHashMap) this.r).clear();
    }

    public final void zh(boolean z) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        View viewFindViewById4;
        View viewFindViewById5;
        Boolean boolValueOf;
        View viewFindViewById6;
        View viewFindViewById7;
        View viewFindViewById8;
        View viewFindViewById9;
        View viewFindViewById10;
        if (z) {
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            if (interfaceC1445080nbD != null && (viewFindViewById10 = interfaceC1445080nbD.findViewById(R.id.r_0_res_0x7f0a78ee)) != null) {
                viewFindViewById10.setVisibility(0);
            }
            InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
            if (interfaceC1445080nbD2 != null && (viewFindViewById9 = interfaceC1445080nbD2.findViewById(R.id.r_1_res_0x7f0a78ef)) != null) {
                viewFindViewById9.setVisibility(0);
            }
            RoomCreateInfo value = Jg().kl1().getValue();
            if (value != null) {
                boolValueOf = Boolean.valueOf(value.D);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                InterfaceC1445080nbD interfaceC1445080nbD3 = this.f;
                if (interfaceC1445080nbD3 != null && (viewFindViewById8 = interfaceC1445080nbD3.findViewById(R.id.od1)) != null) {
                    viewFindViewById8.setVisibility(0);
                }
                InterfaceC1445080nbD interfaceC1445080nbD4 = this.f;
                if (interfaceC1445080nbD4 != null && (viewFindViewById7 = interfaceC1445080nbD4.findViewById(R.id.b_d_res_0x7f0a12ab)) != null) {
                    viewFindViewById7.setVisibility(0);
                }
                InterfaceC1445080nbD interfaceC1445080nbD5 = this.f;
                if (interfaceC1445080nbD5 != null && (viewFindViewById6 = interfaceC1445080nbD5.findViewById(R.id.b_2_res_0x7f0a12c4)) != null) {
                    viewFindViewById6.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1445080nbD interfaceC1445080nbD6 = this.f;
        if (interfaceC1445080nbD6 != null && (viewFindViewById5 = interfaceC1445080nbD6.findViewById(R.id.od1)) != null) {
            viewFindViewById5.setVisibility(8);
        }
        InterfaceC1445080nbD interfaceC1445080nbD7 = this.f;
        if (interfaceC1445080nbD7 != null && (viewFindViewById4 = interfaceC1445080nbD7.findViewById(R.id.b_d_res_0x7f0a12ab)) != null) {
            viewFindViewById4.setVisibility(8);
        }
        InterfaceC1445080nbD interfaceC1445080nbD8 = this.f;
        if (interfaceC1445080nbD8 != null && (viewFindViewById3 = interfaceC1445080nbD8.findViewById(R.id.b_2_res_0x7f0a12c4)) != null) {
            viewFindViewById3.setVisibility(8);
        }
        InterfaceC1445080nbD interfaceC1445080nbD9 = this.f;
        if (interfaceC1445080nbD9 != null && (viewFindViewById2 = interfaceC1445080nbD9.findViewById(R.id.r_0_res_0x7f0a78ee)) != null) {
            viewFindViewById2.setVisibility(8);
        }
        InterfaceC1445080nbD interfaceC1445080nbD10 = this.f;
        if (interfaceC1445080nbD10 == null || (viewFindViewById = interfaceC1445080nbD10.findViewById(R.id.r_1_res_0x7f0a78ef)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }
}
