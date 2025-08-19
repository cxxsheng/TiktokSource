package com.bytedance.android.ec.hybrid.xelement.ecomgiftlist;

import X.C0O5I;
import X.C1CGA;
import Y.AActionS95S0101000_47;
import Y.AConsumerS134S0100000_47;
import Y.AFunctionS478S0100000_47;
import android.content.Context;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.host.api.hybrid.IECLynxHostService;
import com.bytedance.android.ec.host.api.ui.xelement.IECGiftListView;
import com.bytedance.android.ec.host.api.ui.xelement.LynxEcomHorizonListCardData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ECLynxGiftListView extends UISimpleView<IECGiftListView> {
    public static final C1CGA Companion = new Object() { // from class: X.1CGA
    };
    public final Lazy disposableList$delegate;

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        clearDisposable();
        super.destroy();
    }

    public final List<Disposable> getDisposableList() {
        return (List) this.disposableList$delegate.getValue();
    }

    public final void clearDisposable() {
        for (Disposable disposable : getDisposableList()) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        getDisposableList().clear();
    }

    @LynxProp(name = "datalist")
    public final void bind(ReadableArray dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        bindDataFromLynxAsync(dataList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "space")
    public final void spaceFromLynx(float f) {
        ((IECGiftListView) getView()).updateSpace(f);
    }

    public ECLynxGiftListView(LynxContext lynxContext) {
        super(lynxContext);
        this.disposableList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(7));
    }

    @LynxProp(name = "contentinset")
    public final void contentInsetFromLynx(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        HashMap<String, Object> hashMap = readableMap.toHashMap();
        Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
        transAsync(hashMap, IECGiftListView.ContentInset.class, new ALambdaS904S0100000_20(this, 2));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public IECGiftListView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IECLynxHostService iECLynxHostService = C0O5I.LIZ;
        if (iECLynxHostService != null) {
            IECGiftListView eCGiftListView = iECLynxHostService.getECGiftListView(context);
            if (eCGiftListView != null) {
                eCGiftListView.setStateChangeReporter(new AnonymousClass1(this));
            }
            return eCGiftListView;
        }
        return null;
    }

    @LynxProp(name = "videosize")
    public final void videoSizeFromLynx(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        HashMap<String, Object> hashMap = readableMap.toHashMap();
        Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
        transAsync(hashMap, IECGiftListView.VideoSize.class, new ALambdaS904S0100000_20(this, 3));
    }

    public final void bindDataFromLynxAsync(ReadableArray dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Disposable disposableLJJIJIIJI = Flowable.LJIL(dataList).map(new AFunctionS478S0100000_47((Function1) new ALambdaS931S0100000_47(this, 3), 0)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).LJJIJIIJI(new AConsumerS134S0100000_47((Function1) new ALambdaS904S0100000_20(this, 1), 0), new AConsumerS134S0100000_47((Function1) AFLambdaS356S0000000_4.get$arr$(35), 0), new AActionS95S0101000_47(getDisposableList().size(), this, 0));
        List<Disposable> disposableList = getDisposableList();
        Intrinsics.checkNotNull(disposableLJJIJIIJI);
        disposableList.add(disposableLJJIJIIJI);
    }

    public final List<LynxEcomHorizonListCardData> transformReadableMap(ReadableArray readableArray) {
        ArrayList<Object> arrayList = readableArray.toArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayList, "toArrayList(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<Object> it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof HashMap) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(transFromMap((HashMap) it2.next(), LynxEcomHorizonListCardData.class));
        }
        return arrayList3;
    }

    /* renamed from: com.bytedance.android.ec.hybrid.xelement.ecomgiftlist.ECLynxGiftListView$createView$1, reason: invalid class name */
    /* loaded from: classes42.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends Object>, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, ECLynxGiftListView.class, "setStateChangeReporter", "setStateChangeReporter(Ljava/lang/String;Ljava/util/Map;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke2(str, map);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0, Map<String, ? extends Object> p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((ECLynxGiftListView) this.receiver).setStateChangeReporter(p0, p1);
        }
    }

    public final <T> T transFromMap(HashMap<String, Object> map, Class<T> cls) {
        try {
            return (T) GsonUtil.fromJson(GsonUtil.toJson(map), cls);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.xe.eco6.ecl32", "tra5fma", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return cls.newInstance();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setStateChangeReporter(java.lang.String r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7) {
        /*
            r5 = this;
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            int r1 = r6.hashCode()
            r0 = -982489716(0xffffffffc570658c, float:-3846.3467)
            if (r1 == r0) goto L6a
            r0 = -301924039(0xffffffffee010139, float:-9.981261E27)
            if (r1 == r0) goto L5f
            r0 = 1506338761(0x59c8e7c9, float:7.0687307E15)
            if (r1 != r0) goto L75
            java.lang.String r0 = "onVideoScroll"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L75
            java.lang.String r1 = "videoscroll"
        L22:
            com.lynx.tasm.behavior.LynxContext r0 = r5.getLynxContext()
            if (r0 == 0) goto L7c
            com.lynx.tasm.EventEmitter r4 = r0.getEventEmitter()
            if (r4 == 0) goto L7c
            int r0 = r1.length()
            if (r0 <= 0) goto L7c
            com.lynx.tasm.event.LynxDetailEvent r3 = new com.lynx.tasm.event.LynxDetailEvent
            int r0 = r5.getSign()
            r3.<init>(r0, r1)
            java.util.Set r0 = r7.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L45:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            r3.addDetail(r1, r0)
            goto L45
        L5f:
            java.lang.String r0 = "onCardClick"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L75
            java.lang.String r1 = "cardclick"
            goto L22
        L6a:
            java.lang.String r0 = "onRadioClick"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L75
            java.lang.String r1 = "radioclick"
            goto L22
        L75:
            java.lang.String r1 = ""
            r7 = r2
            goto L22
        L79:
            r4.sendCustomEvent(r3)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.xelement.ecomgiftlist.ECLynxGiftListView.setStateChangeReporter(java.lang.String, java.util.Map):void");
    }

    private final <T> void transAsync(HashMap<String, Object> map, Class<T> cls, Function1<? super T, Unit> function1) {
        Disposable disposableLJJIJIIJI = Flowable.LJIL(map).map(new AFunctionS478S0100000_47((Function1) new ALambdaS518S0200000_46(this, (ECLynxGiftListView) cls, 0), 0)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).LJJIJIIJI(new AConsumerS134S0100000_47((Function1) new ALambdaS893S0100000_9((Function1) function1, 8), 0), new AConsumerS134S0100000_47((Function1) AFLambdaS356S0000000_4.get$arr$(36), 0), new AActionS95S0101000_47(getDisposableList().size(), this, 1));
        List<Disposable> disposableList = getDisposableList();
        Intrinsics.checkNotNull(disposableLJJIJIIJI);
        disposableList.add(disposableLJJIJIIJI);
    }
}
