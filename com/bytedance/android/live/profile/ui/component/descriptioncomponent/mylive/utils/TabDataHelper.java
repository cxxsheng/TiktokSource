package com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive.utils;

import X.C12M5;
import X.C956170ase;
import X.InterfaceC956270aso;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.base.model.user.MyLiveTab;
import com.bytedance.android.live.base.model.user.MyLiveTabData;
import com.bytedance.android.live.base.model.user.MyLiveTabItem;
import com.bytedance.android.live.base.model.user.MyLiveUIConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.profile.repository.NewProfileApi;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class TabDataHelper {
    public MyLiveTab LIZ;
    public C956170ase LIZIZ;
    public final Lazy LIZJ;
    public MyLiveTab.Extra LIZLLL;
    public Disposable LJ;
    public final List<InterfaceC956270aso> LJFF;

    public final void LIZJ() {
        boolean z;
        Disposable disposableSubscribe;
        Single<C12M5<MyLiveTabData>> singleQueryMoreTabsInfo;
        Single<C12M5<MyLiveTabData>> singleSubscribeOn;
        Single<C12M5<MyLiveTabData>> singleObserveOn;
        MyLiveTab.Extra extra = this.LIZLLL;
        if (extra != null && extra.getHasMore()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ALogger.i("TabDataHelper", "queryMore, there's no more ");
            return;
        }
        Disposable disposable = this.LJ;
        if (disposable != null && !disposable.isDisposed()) {
            ALogger.i("TabDataHelper", "is requesting");
            return;
        }
        MyLiveTab.Extra extra2 = this.LIZLLL;
        if (extra2 == null) {
            return;
        }
        NewProfileApi newProfileApi = (NewProfileApi) LiveClient.get().getService(NewProfileApi.class);
        if (newProfileApi != null && (singleQueryMoreTabsInfo = newProfileApi.queryMoreTabsInfo(this.LIZ.getBizName(), extra2.getNextQueryIndex())) != null && (singleSubscribeOn = singleQueryMoreTabsInfo.subscribeOn(Schedulers.io())) != null && (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = singleObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 120), 35), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, BuildConfig.VERSION_CODE), 35));
        } else {
            disposableSubscribe = null;
        }
        this.LJ = disposableSubscribe;
    }

    public TabDataHelper(MyLiveTab data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(410));
        this.LIZLLL = this.LIZ.getExtra();
        this.LJFF = new ArrayList();
    }

    public final List<MyLiveTabItem> LIZ(String str, List<MyLiveTabItem> list) {
        String str2;
        ArrayList arrayList = new ArrayList();
        MyLiveTabItem myLiveTabItem = null;
        if (list != null) {
            int i = 0;
            MyLiveTabItem myLiveTabItem2 = null;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MyLiveTabItem myLiveTabItem3 = (MyLiveTabItem) obj;
                MyLiveUIConfig uiConfig = myLiveTabItem3.getUiConfig();
                if (uiConfig != null) {
                    str2 = uiConfig.group;
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(str2, str)) {
                    LIZLLL(myLiveTabItem2, false, true);
                    MyLiveTabItem myLiveTabItem4 = new MyLiveTabItem();
                    myLiveTabItem4.setLocalId(-101);
                    arrayList.add(myLiveTabItem4);
                    LIZLLL(myLiveTabItem3, true, false);
                }
                arrayList.add(myLiveTabItem3);
                MyLiveUIConfig uiConfig2 = myLiveTabItem3.getUiConfig();
                if (uiConfig2 != null) {
                    str = uiConfig2.group;
                } else {
                    str = null;
                }
                myLiveTabItem2 = myLiveTabItem3;
                i = i2;
            }
            myLiveTabItem = myLiveTabItem2;
        }
        MyLiveTab.Extra extra = this.LIZLLL;
        if (extra != null && extra.getHasMore()) {
            LIZLLL(myLiveTabItem, false, true);
            MyLiveTabItem myLiveTabItem5 = new MyLiveTabItem();
            myLiveTabItem5.setLocalId(-100);
            arrayList.add(myLiveTabItem5);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LIZIZ(int r15, java.util.List r16) {
        /*
            r14 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r13 = r16.iterator()
            r3 = 0
            r8 = 0
        Lb:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto Leb
            java.lang.Object r6 = r13.next()
            int r12 = r8 + 1
            if (r8 >= 0) goto L1c
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L1c:
            com.bytedance.android.live.base.model.user.MyLiveTabItem r6 = (com.bytedance.android.live.base.model.user.MyLiveTabItem) r6
            java.lang.Integer r2 = r6.getLocalId()
            if (r2 == 0) goto L47
            int r1 = r2.intValue()
            r0 = -100
            if (r1 != r0) goto L36
            X.0asZ r0 = new X.0asZ
            r0.<init>(r3)
            r4.add(r0)
        L34:
            r8 = r12
            goto Lb
        L36:
            int r1 = r2.intValue()
            r0 = -101(0xffffffffffffff9b, float:NaN)
            if (r1 != r0) goto L47
            X.0asa r0 = new X.0asa
            r0.<init>()
            r4.add(r0)
            goto L34
        L47:
            int r8 = r8 + r15
            com.bytedance.android.live.base.model.user.LiveDSLContainer r0 = r6.getDslItem()
            r9 = 0
            if (r0 == 0) goto Le8
            com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel r11 = r0.getDslModel()
        L53:
            java.lang.Integer r0 = r6.getLocalId()
            r5 = -1
            if (r0 != 0) goto L67
            if (r11 == 0) goto Le6
            long r1 = r11.getId()
            int r0 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto Le6
        L67:
            int r10 = r0.intValue()
        L6b:
            java.util.Map r0 = r6.getRadius()
            if (r0 == 0) goto Le4
            java.lang.String r1 = "radius"
            java.util.Map r0 = r6.getRadius()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r0)
        L7f:
            X.0asc r7 = new X.0asc
            if (r11 == 0) goto L89
            java.lang.String r1 = r11.getDslData()
            if (r1 != 0) goto L8b
        L89:
            java.lang.String r1 = ""
        L8b:
            com.bytedance.android.live.base.model.user.MyLiveUIConfig r0 = r6.getUiConfig()
            if (r0 == 0) goto Le2
            java.lang.String r0 = r0.group
        L93:
            r7.<init>(r1, r8, r10, r0)
            if (r11 == 0) goto La0
            long r0 = r11.getId()
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
        La0:
            r7.LJ = r9
            if (r2 == 0) goto La7
            r7.LIZ(r2)
        La7:
            com.bytedance.android.live.base.model.user.MyLiveTab r0 = r14.LIZ
            java.lang.String r1 = r0.getBizName()
            java.lang.String r0 = "tab_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r7.LIZ(r0)
            r4.add(r7)
            com.bytedance.android.live.base.model.user.LiveDSLContainer r0 = r6.getDslItem()
            if (r0 == 0) goto L34
            com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel r2 = r0.getDslModel()
            if (r2 == 0) goto L34
            kotlin.Lazy r0 = r14.LIZJ
            java.lang.Object r1 = r0.getValue()
            X.0asd r1 = (X.InterfaceC956160asd) r1
            X.0ase r0 = r14.LIZIZ
            if (r0 == 0) goto Ld9
            int r5 = r0.LLLLIL(r7)
        Ld9:
            X.0ask r0 = X.C956320ast.LIZIZ(r2)
            r1.LIZIZ(r5, r0)
            goto L34
        Le2:
            r0 = r9
            goto L93
        Le4:
            r2 = r9
            goto L7f
        Le6:
            r10 = -1
            goto L6b
        Le8:
            r11 = r9
            goto L53
        Leb:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive.utils.TabDataHelper.LIZIZ(int, java.util.List):java.util.List");
    }

    public static void LIZLLL(MyLiveTabItem myLiveTabItem, boolean z, boolean z2) {
        if (myLiveTabItem == null) {
            return;
        }
        if (myLiveTabItem.getRadius() == null) {
            myLiveTabItem.setRadius(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("top", "0"), TuplesKt.to("bottom", "0")));
        }
        Map<String, String> radius = myLiveTabItem.getRadius();
        if (radius != null) {
            if (z) {
                radius.put("top", "12");
            }
            if (z2) {
                radius.put("bottom", "12");
            }
        }
    }
}
