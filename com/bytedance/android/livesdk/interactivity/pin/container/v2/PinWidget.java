package com.bytedance.android.livesdk.interactivity.pin.container.v2;

import X.AbstractC1579410r5s;
import X.AbstractC1595570rVw;
import X.C04B2;
import X.C068O;
import X.C1577850r3M;
import X.C1577860r3N;
import X.C1580720r7z;
import X.C1595340rVZ;
import X.C1595380rVd;
import X.C1595440rVj;
import X.C1595460rVl;
import X.InterfaceC1162204Zt;
import X.InterfaceC1579420r5t;
import X.InterfaceC1593920rTH;
import X.InterfaceC1595260rVR;
import X.InterfaceC1595270rVS;
import X.InterfaceC1595330rVY;
import X.InterfaceC1595350rVa;
import X.InterfaceC1595370rVc;
import X.InterfaceC1595400rVf;
import X.InterfaceC1595610rW0;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import android.content.res.Resources;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.highlight.indicator.LiveDuxCarouselIndicator;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger;
import com.bytedance.android.livesdk.interactivity.pin.ui.HighlightViewPager;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PinWidget extends C068O implements InterfaceC1595260rVR, Observer<KVData> {
    public final InterfaceC1595270rVS b;
    public HighlightViewPager c;
    public LiveDuxCarouselIndicator d;
    public final List<InterfaceC1595610rW0> e;
    public final List<Pair<HighlightItem, InterfaceC1595330rVY>> f;
    public final C04B2 g;
    public C1595380rVd h;
    public C1595440rVj i;
    public C1595340rVZ j;
    public String k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C1595460rVl f6647m;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e43;
    }

    @Override // X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJa0;
        super.onCreate();
        this.c = (HighlightViewPager) findViewById(R.id.gol);
        this.d = (LiveDuxCarouselIndicator) findViewById(R.id.goq);
        HighlightViewPager highlightViewPager = this.c;
        if (highlightViewPager == null) {
            return;
        }
        this.j = new C1595340rVZ(this.b);
        C1595380rVd c1595380rVd = new C1595380rVd(this, highlightViewPager);
        this.h = c1595380rVd;
        highlightViewPager.addOnPageChangeListener(c1595380rVd);
        ((InterfaceC918970Zue) this.b.LJIIJ().observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 817), 364));
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_anchor_broadcast_end", this);
            dataCenter.observe("cmd_change_interactivity_component_visibility", this);
        }
        InterfaceC1593920rTH interfaceC1593920rTHLIZ = C1580720r7z.LIZ();
        if (interfaceC1593920rTHLIZ != null && (interfaceC1162204ZtJa0 = interfaceC1593920rTHLIZ.ja0()) != null) {
            interfaceC1162204ZtJa0.setValue(Boolean.TRUE);
        }
        this.b.LIZLLL(this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() throws Resources.NotFoundException {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJa0;
        this.b.LIZJ(this);
        super.onDestroy();
        ((ArrayList) this.f).clear();
        HighlightViewPager highlightViewPager = this.c;
        if (highlightViewPager != null) {
            highlightViewPager.setBackground(null);
        }
        HighlightViewPager highlightViewPager2 = this.c;
        if (highlightViewPager2 != null) {
            highlightViewPager2.clearOnPageChangeListeners();
        }
        HighlightViewPager highlightViewPager3 = this.c;
        if (highlightViewPager3 != null) {
            highlightViewPager3.setAdapter(null);
        }
        C1595440rVj c1595440rVj = this.i;
        if (c1595440rVj != null) {
            Disposable disposable = c1595440rVj.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            c1595440rVj.LJ = null;
        }
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ((InterfaceC1595330rVY) pair.getSecond()).LIZLLL(this.b, (HighlightItem) pair.getFirst());
        }
        ((ArrayList) this.e).clear();
        C1595340rVZ c1595340rVZ = this.j;
        if (c1595340rVZ != null) {
            c1595340rVZ.LIZ(CollectionsKt__CollectionsKt.emptyList());
        }
        C1595340rVZ c1595340rVZ2 = this.j;
        if (c1595340rVZ2 != null) {
            ((LinkedHashMap) c1595340rVZ2.LIZIZ).clear();
        }
        this.j = null;
        this.k = null;
        this.l = null;
        InterfaceC1593920rTH interfaceC1593920rTHLIZ = C1580720r7z.LIZ();
        if (interfaceC1593920rTHLIZ != null && (!interfaceC1593920rTHLIZ.oR0()) && (interfaceC1162204ZtJa0 = interfaceC1593920rTHLIZ.ja0()) != null) {
            interfaceC1162204ZtJa0.setValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0rVl] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0rVk] */
    public PinWidget(PinContainerHighlightProcessor pinContainer) {
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        this.b = pinContainer;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new C04B2(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B2FFFFFF"));
        final ?? r1 = new InterfaceC1579420r5t<AbstractC1595570rVw>() { // from class: X.0rVk
            @Override // X.InterfaceC1579420r5t
            public final void LIZ(Boolean bool, Object obj) {
                ViewGroup viewGroup = this.LIZ.containerView;
                if (viewGroup != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewGroup);
                }
            }

            @Override // X.InterfaceC1579420r5t
            public final void LIZIZ(Boolean bool, Object obj) {
                ViewGroup viewGroup = this.LIZ.containerView;
                if (viewGroup != null) {
                    UtilityKotlinExtentionsKt.LJIJI(viewGroup);
                }
            }
        };
        this.f6647m = new AbstractC1579410r5s<AbstractC1595570rVw>(r1) { // from class: X.0rVl
            public final Set<AbstractC1595570rVw> LJFF = SetsKt__SetsKt.setOf((Object[]) new AbstractC1595570rVw[]{new AbstractC1595570rVw() { // from class: X.0rVy
                public static final String LIZJ = "PublicScreenStretch";

                @Override // X.AbstractC1579430r5u
                public final String LIZIZ() {
                    return LIZJ;
                }
            }, C1595580rVx.LIZIZ});
            public final Set<AbstractC1595570rVw> LJI = SetsKt__SetsKt.emptySet();

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1595570rVw> LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1595570rVw> LIZJ() {
                return this.LJI;
            }
        };
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        PinType pinTypeLJIILIIL;
        long messageId;
        String commentContent;
        C1577850r3M c1577850r3MLIZIZ;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            Object obj2 = null;
            if (iHashCode != -1677062600) {
                if (iHashCode == -826138222 && key.equals("cmd_change_interactivity_component_visibility")) {
                    Object data = kVData.getData();
                    if (data instanceof C1577860r3N) {
                        obj2 = data;
                    }
                    C1577860r3N c1577860r3N = (C1577860r3N) obj2;
                    if (c1577860r3N != null && (c1577850r3MLIZIZ = c1577860r3N.LIZIZ(AbstractC1595570rVw.class)) != null) {
                        LJ(c1577850r3MLIZIZ.LIZ, c1577850r3MLIZIZ.LIZIZ);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!key.equals("cmd_anchor_broadcast_end")) {
                return;
            }
            if (DataCenterExtensionsKt.isAnchor(this.b.getDataCenter(), false)) {
                Iterator it = ((ArrayList) this.f).iterator();
                while (it.hasNext()) {
                    HighlightItem highlightItem = (HighlightItem) ((Pair) it.next()).getFirst();
                    InterfaceC1595400rVf interfaceC1595400rVfLJI = this.b.LJI(highlightItem);
                    if (interfaceC1595400rVfLJI != null) {
                        pinTypeLJIILIIL = interfaceC1595400rVfLJI.LJIILIIL();
                        InterfaceC1595370rVc interfaceC1595370rVcLJIIJJI = interfaceC1595400rVfLJI.LJIIJJI(highlightItem);
                        if (interfaceC1595370rVcLJIIJJI != null) {
                            messageId = interfaceC1595370rVcLJIIJJI.getMessageId();
                            commentContent = interfaceC1595370rVcLJIIJJI.getCommentContent();
                            if (commentContent == null) {
                            }
                            PinContainerAppLogger pinContainerAppLogger = PinContainerAppLogger.LIZ;
                            boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(this.dataCenter, false);
                            List<InterfaceC1595350rVa> listLJIIIIZZ = this.b.LJIIIIZZ(pinTypeLJIILIIL);
                            pinContainerAppLogger.getClass();
                            PinContainerAppLogger.LJFF(pinTypeLJIILIIL, messageId, commentContent, zIsAnchor, "live_end", listLJIIIIZZ, highlightItem);
                        }
                        commentContent = "";
                        PinContainerAppLogger pinContainerAppLogger2 = PinContainerAppLogger.LIZ;
                        boolean zIsAnchor2 = DataCenterExtensionsKt.isAnchor(this.dataCenter, false);
                        List<InterfaceC1595350rVa> listLJIIIIZZ2 = this.b.LJIIIIZZ(pinTypeLJIILIIL);
                        pinContainerAppLogger2.getClass();
                        PinContainerAppLogger.LJFF(pinTypeLJIILIIL, messageId, commentContent, zIsAnchor2, "live_end", listLJIIIIZZ2, highlightItem);
                    } else {
                        pinTypeLJIILIIL = null;
                    }
                    messageId = 0;
                    commentContent = "";
                    PinContainerAppLogger pinContainerAppLogger22 = PinContainerAppLogger.LIZ;
                    boolean zIsAnchor22 = DataCenterExtensionsKt.isAnchor(this.dataCenter, false);
                    List<InterfaceC1595350rVa> listLJIIIIZZ22 = this.b.LJIIIIZZ(pinTypeLJIILIIL);
                    pinContainerAppLogger22.getClass();
                    PinContainerAppLogger.LJFF(pinTypeLJIILIIL, messageId, commentContent, zIsAnchor22, "live_end", listLJIIIIZZ22, highlightItem);
                }
            }
            C1595340rVZ c1595340rVZ = this.j;
            if (c1595340rVZ == null) {
                return;
            }
            c1595340rVZ.LIZ(CollectionsKt__CollectionsKt.emptyList());
        }
    }
}
