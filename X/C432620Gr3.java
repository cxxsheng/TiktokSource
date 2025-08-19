package X;

import com.bef.effectsdk.BuildConfig;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvApi;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432620Gr3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ArrayList list, int i, boolean z, Function1 successCallback, Function1 errorCallback) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        LIZIZ(list, i, z, C432630Gr4.LIZ(true), successCallback, errorCallback);
    }

    public static void LIZIZ(final ArrayList list, final int i, final boolean z, String sdkVersion, final Function1 successCallback, final Function1 errorCallback) {
        final Integer numValueOf;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        if (list.isEmpty()) {
            errorCallback.invoke(new Throwable("list is empty"));
            return;
        }
        C368470EPy c368470EPy = (C368470EPy) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (c368470EPy != null) {
            numValueOf = Integer.valueOf(c368470EPy.LIZJ());
        } else {
            numValueOf = null;
        }
        MvApi mvApi = (MvApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", MvApi.class, 1202, null);
        String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), list);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        String strLIZ = C1GAI.LIZ(6);
        C432630Gr4.LIZIZ();
        mvApi.getMergedMvDetail(json, sdkVersion, strLIZ, i, BuildConfig.VERSION_NAME, z, C424470Gdu.LIZ(), C423010GbY.LIZ()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C086M>() { // from class: X.0Gr2
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                errorCallback.invoke(e);
                Integer num = numValueOf;
                boolean z2 = z;
                ArrayList<C368470EPy> arrayList = list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<C368470EPy> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Long.valueOf(it.next().LIZIZ()));
                }
                TemplateMonitor.LJIILJJIL(false, num, z2, arrayList2.toString(), i, -1, C1785210wRo.LIZ(e), "");
            }

            @Override // io.reactivex.Observer
            public final void onNext(C086M c086m) {
                boolean z2;
                String strLIZ2;
                C086M response = c086m;
                Intrinsics.checkNotNullParameter(response, "response");
                successCallback.invoke(response);
                ArrayList<C423250Gbw> arrayListLIZLLL = response.LIZLLL();
                if (arrayListLIZLLL != null && !arrayListLIZLLL.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    Integer num = numValueOf;
                    boolean z3 = z;
                    ArrayList<C368470EPy> arrayList = list;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator<C368470EPy> it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Long.valueOf(it.next().LIZIZ()));
                    }
                    TemplateMonitor.LJIILJJIL(true, num, z3, arrayList2.toString(), i, 0, "", "");
                    return;
                }
                Integer num2 = numValueOf;
                boolean z4 = z;
                ArrayList<C368470EPy> arrayList3 = list;
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator<C368470EPy> it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Long.valueOf(it2.next().LIZIZ()));
                }
                String string = arrayList4.toString();
                int i2 = i;
                Integer numLIZIZ = response.LIZIZ();
                String strLIZJ = response.LIZJ();
                C086J c086jLIZ = response.LIZ();
                if (c086jLIZ != null) {
                    strLIZ2 = c086jLIZ.LIZ();
                } else {
                    strLIZ2 = null;
                }
                TemplateMonitor.LJIILJJIL(false, num2, z4, string, i2, numLIZIZ, strLIZJ, strLIZ2);
            }
        });
    }
}
