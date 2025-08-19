package com.bytedance.android.live.effect.sticker.viewmodel;

import X.AbstractC1432810nHQ;
import X.C1424270n3e;
import X.C1425210n5A;
import X.C1431410nFA;
import X.C1431880nFv;
import X.C1432260nGX;
import X.C1432400nGl;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1424630n4E;
import X.InterfaceC1431790nFm;
import X.InterfaceC1616790s4A;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class StickerDialogUIViewModel extends AbstractC1432810nHQ {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final LiveEffectContextFactoryDelegate$Type c;
    public final LiveEffectScene d;
    public final String e;
    public final List<InterfaceC1424630n4E> f;
    public final InterfaceC1431790nFm g;
    public final C1432400nGl h;
    public final Lazy i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5789m;
    public final MutableLiveData<Sticker> n;
    public final Map<String, String> o;
    public final MutableLiveData<Integer> p;
    public final MutableLiveData<Integer> q;
    public final Map<String, HashMap<String, C1431880nFv>> r;
    public C1425210n5A s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5790t;

    public final InterfaceC1616790s4A<Unit> Zk1() {
        return (InterfaceC1616790s4A) this.k.LIZ(this, u[1]);
    }

    public final InterfaceC1162204Zt<Boolean> al1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, u[0]);
    }

    public final StickerDataViewModel bl1() {
        return (StickerDataViewModel) C1431410nFA.LIZ(this.d, StickerDataViewModel.class);
    }

    public final InterfaceC1616790s4A<Sticker> cl1() {
        return (InterfaceC1616790s4A) this.f5789m.LIZ(this, u[3]);
    }

    public final InterfaceC1616790s4A<Sticker> dl1() {
        return (InterfaceC1616790s4A) this.l.LIZ(this, u[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerDialogUIViewModel.class, "searchPageStatus", "getSearchPageStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StickerDialogUIViewModel.class, "hideDialogEvent", "getHideDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StickerDialogUIViewModel.class, "stickerDownloadStartEvent", "getStickerDownloadStartEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StickerDialogUIViewModel.class, "stickerDownloadCompleteEvent", "getStickerDownloadCompleteEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void hl1(Sticker sticker) {
        String effectId;
        if (C1424270n3e.LIZ.getValue().booleanValue()) {
            Sticker value = this.n.getValue();
            String effectId2 = null;
            if (value != null) {
                effectId = value.getEffectId();
            } else {
                effectId = null;
            }
            if (sticker != null) {
                effectId2 = sticker.getEffectId();
            }
            if (Intrinsics.areEqual(effectId, effectId2)) {
                return;
            }
        }
        this.n.setValue(sticker);
    }

    public final void el1(C1431880nFv c1431880nFv, String str, String str2) {
        C1432260nGX.LJIIJJI(String.valueOf(c1431880nFv.LIZ), false, c1431880nFv.LIZIZ + 1, str, this.c, this.d.getPage(), null, c1431880nFv.LIZJ, str2);
    }

    public final void fl1(String tabKey, String tabName, String subTabName) {
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(subTabName, "subTabName");
        HashMap map = (HashMap) ((LinkedHashMap) this.r).get(tabKey);
        if (map != null) {
            Collection<C1431880nFv> collectionValues = map.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (C1431880nFv c1431880nFv : collectionValues) {
                Intrinsics.checkNotNull(c1431880nFv);
                el1(c1431880nFv, tabName, subTabName);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gl1(android.content.Context r18, com.bytedance.android.livesdkapi.depend.model.Sticker r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel.gl1(android.content.Context, com.bytedance.android.livesdkapi.depend.model.Sticker, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StickerDialogUIViewModel(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, String panel, Sticker sticker, List<? extends InterfaceC1424630n4E> stickerApplyInterceptorList, InterfaceC1431790nFm interfaceC1431790nFm, C1432400nGl showTraceInfo) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(stickerApplyInterceptorList, "stickerApplyInterceptorList");
        Intrinsics.checkNotNullParameter(showTraceInfo, "showTraceInfo");
        this.c = type;
        this.d = scene;
        this.e = panel;
        this.f = stickerApplyInterceptorList;
        this.g = interfaceC1431790nFm;
        this.h = showTraceInfo;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 560));
        this.j = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.l = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f5789m = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.n = new MutableLiveData<>(sticker);
        this.o = new LinkedHashMap();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new LinkedHashMap();
    }
}
