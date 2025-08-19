package X;

import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataContextExtensionsKt;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06KC, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06KC extends LiveRecyclableWidget implements C06A0, C06FB {
    public InterfaceC1564405xf b;
    public LayerContext d;
    public boolean a = true;
    public LayerDescriptorList c = new LayerDescriptorList();

    public abstract void Jg(boolean z);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C06FB
    public final void pq() {
        Ig("reloadAllElement");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        Ig("onUnload");
        if (!(this.contentView instanceof FrameLayout)) {
            return;
        }
        this.b = null;
        this.c.clear();
    }

    @Override // X.C06FB
    public final void Dd() {
        Ig("unLoadAllElement");
        Iterator<LayerDescriptor<? extends LayerContext>> it = this.c.iterator();
        while (it.hasNext()) {
            LayerDescriptor<? extends LayerContext> next = it.next();
            LayerContext layerContext = this.d;
            if (layerContext != null) {
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor<com.bytedance.android.live.core.tetris.layer.LayerContext>");
                ElementType elementTypeLJIILLIIL = next.LJIILLIIL(layerContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unLoad ");
                sb.append(elementTypeLJIILLIIL);
                sb.append(" because of multi camera change.");
                ALogger.i("LiveMultiTab", StringBuilderCache.release(sb));
                InterfaceC1564405xf interfaceC1564405xf = this.b;
                if (interfaceC1564405xf != null) {
                    interfaceC1564405xf.Ha1(elementTypeLJIILLIIL);
                }
            }
        }
    }

    private final void Ig(String str) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(' ');
        sb.append(Ta());
        sb.append(" height");
        ViewGroup viewGroup = this.containerView;
        Integer numValueOf2 = null;
        if (viewGroup != null) {
            numValueOf = Integer.valueOf(viewGroup.getHeight());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("&width");
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            numValueOf2 = Integer.valueOf(viewGroup2.getWidth());
        }
        sb.append(numValueOf2);
        ALogger.i("BaseMatchNativeWidget", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC16048069z
    public final void kg(LayerDescriptorList descriptorList) {
        InterfaceC1162704Zy<InterfaceC1144304Sw<LayerConfig>> interfaceC1162704ZyLJJIJIIJIL;
        InterfaceC1144304Sw<LayerConfig> value;
        LayerConfig layerConfig;
        InterfaceC1144304Sw<Pair<Fragment, FragmentManager>> value2;
        Pair<Fragment, FragmentManager> pair;
        Fragment first;
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        if (this.b == null) {
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
            if (c07jvLJIJI != null && (interfaceC1162704ZyLJJIJIIJIL = c07jvLJIJI.LJJIJIIJIL()) != null && (value = interfaceC1162704ZyLJJIJIIJIL.getValue()) != null && (layerConfig = value.get()) != null) {
                this.d = layerConfig.LJ();
                InterfaceC1162704Zy<InterfaceC1144304Sw<Pair<Fragment, FragmentManager>>> interfaceC1162704ZyLJFF = c07jvLJIJI.LJFF();
                if (interfaceC1162704ZyLJFF != null && (value2 = interfaceC1162704ZyLJFF.getValue()) != null && (pair = value2.get()) != null && (first = pair.getFirst()) != null) {
                    C1525005rJ c1525005rJ = C1525005rJ.LIZ;
                    View view = this.contentView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
                    this.b = c1525005rJ.LIZJ((FrameLayout) view, first, layerConfig, null, "Match");
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        LayerDescriptorList layerDescriptorList = this.c;
        ArrayList arrayList = new ArrayList();
        Iterator<LayerDescriptor<? extends LayerContext>> it = descriptorList.iterator();
        while (it.hasNext()) {
            LayerDescriptor<? extends LayerContext> next = it.next();
            if (!this.c.contains((Object) next)) {
                arrayList.add(next);
            }
        }
        layerDescriptorList.addAll(arrayList);
        InterfaceC1564405xf interfaceC1564405xf = this.b;
        if (interfaceC1564405xf != null) {
            interfaceC1564405xf.Mm0(this.c);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        InterfaceC1162704Zy<InterfaceC1144304Sw<Pair<Fragment, FragmentManager>>> interfaceC1162704ZyLJFF;
        InterfaceC1144304Sw<Pair<Fragment, FragmentManager>> value;
        Pair<Fragment, FragmentManager> pair;
        Fragment first;
        C07JV c07jvLJIJI;
        Observable onValuePresent;
        C06KF value2;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        ViewGroup viewGroup;
        Ig("onLoad");
        View view = this.contentView;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.c = new LayerDescriptorList();
        MultiTabType multiTabTypeTa = Ta();
        if (PadConfigUtils.LIZJ() && (c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null)) != null) {
            InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII = c07jvLJIJI.LJII();
            if (interfaceC1162704ZyLJII != null && (observableOnValueChanged = interfaceC1162704ZyLJII.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 890), 581));
            }
            if (this.a) {
                InterfaceC1162704Zy<C06KF> interfaceC1162704ZyLJIILIIL = c07jvLJIJI.LJIILIIL();
                if (interfaceC1162704ZyLJIILIIL != null && (value2 = interfaceC1162704ZyLJIILIIL.getValue()) != null) {
                    long tabId = multiTabTypeTa.getTabId();
                    String title = multiTabTypeTa.getTitle();
                    View contentView = this.contentView;
                    Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                    value2.LJIIJJI(tabId, title, contentView, null);
                } else {
                    InterfaceC1162704Zy<C06KF> interfaceC1162704ZyLJIILIIL2 = c07jvLJIJI.LJIILIIL();
                    if (interfaceC1162704ZyLJIILIIL2 != null && (onValuePresent = DataContextExtensionsKt.getOnValuePresent(interfaceC1162704ZyLJIILIIL2)) != null) {
                        onValuePresent.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(multiTabTypeTa, (MultiTabType) this, (C06KC) null, (Function1<? super Boolean, Unit>) 22), 581));
                    }
                }
            }
        }
        C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.dataCenter, null);
        if (c07jvLJIJI2 != null && (interfaceC1162704ZyLJFF = c07jvLJIJI2.LJFF()) != null && (value = interfaceC1162704ZyLJFF.getValue()) != null && (pair = value.get()) != null && (first = pair.getFirst()) != null) {
            C16045069w c16045069w = (C16045069w) ((LinkedHashMap) C1546105ui.LIZIZ).get(Integer.valueOf(first.hashCode()));
            if (c16045069w != null) {
                MultiTabType multiTabTypeTa2 = Ta();
                c16045069w.LIZJ.put(multiTabTypeTa2, this);
                LayerDescriptorList layerDescriptorList = (LayerDescriptorList) ((LinkedHashMap) c16045069w.LIZIZ).get(multiTabTypeTa2);
                if (layerDescriptorList != null) {
                    kg(layerDescriptorList);
                }
            }
        }
    }
}
