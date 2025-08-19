package X;

import X.C366901Nw;
import Y.AConsumerS113S0100000_26;
import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.common.absettings.ECVoiceSearchClickAppkeyExperiment;
import com.ss.android.ugc.aweme.search.common.absettings.ECVoiceSearchPressAppkeyExperiment;
import com.ss.android.ugc.aweme.search.common.repo.SearchRepo;
import com.ss.android.ugc.aweme.search.vos.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.vos.constant.VosSignalEnum;
import com.ss.android.ugc.aweme.search.vos.model.VosInitData;
import com.ss.android.ugc.aweme.search.vos.model.VosInitResponse;
import com.ss.android.ugc.aweme.search.vos.model.VosSugWord;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gXY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173730gXY extends ViewModel {
    public boolean a;
    public String b;
    public final String c = "";
    public String d = "";
    public final String e = "";
    public final NextLiveData<Boolean> f = new NextLiveData<>();
    public final NextLiveData<Boolean> g = new NextLiveData<>();
    public final NextLiveData<VosSignalEnum> h = new NextLiveData<>();
    public final NextLiveData<VosSignalEnum> i = new NextLiveData<>();
    public final NextLiveData<C783002uv> j = new NextLiveData<>();
    public final NextLiveData<InterfaceC1174050gY4> k;
    public final NextLiveData<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<Boolean> f2973m;
    public final NextLiveData<Boolean> n;
    public String o;
    public int p;
    public int q;
    public final NextLiveData<byte[]> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f2974t;
    public TouchModeEnum u;
    public final List<Disposable> v;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        C1174090gY8.LIZ(this.h, VosSignalEnum.CLEAR);
        Iterator<Disposable> it = this.v.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        ((ArrayList) this.v).clear();
    }

    public C1173730gXY() {
        new NextLiveData();
        this.k = new NextLiveData<>();
        this.l = new NextLiveData<>();
        this.f2973m = new NextLiveData<>();
        this.n = new NextLiveData<>();
        this.o = "";
        this.r = new NextLiveData<>();
        this.v = new ArrayList();
    }

    public static void Yk1(final C1173730gXY c1173730gXY) {
        c1173730gXY.getClass();
        final String str = "";
        Disposable disposableSubscribe = Single.fromObservable(SearchRepo.LIZLLL.getVoiceSearchInitParamsObservable("")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS113S0100000_26(new Function1<VosInitResponse, Unit>() { // from class: com.ss.android.ugc.aweme.search.vos.viewmodel.VosViewModel$fetchVoiceSearchSuggestWords$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(VosInitResponse vosInitResponse) {
                VosInitData data;
                List<VosSugWord> words;
                List<VosSugWord> words2;
                String text;
                String text2;
                VosInitResponse vosInitResponse2 = vosInitResponse;
                this.this$0.getClass();
                if (vosInitResponse2 != null && (data = vosInitResponse2.getData()) != null && (words = data.getWords()) != null && !words.isEmpty()) {
                    Iterator<T> it = words.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            VosSugWord vosSugWord = (VosSugWord) it.next();
                            if (vosSugWord == null || (text2 = vosSugWord.getText()) == null || StringsKt__StringsKt.isBlank(text2)) {
                                break;
                            }
                        } else {
                            VosInitData data2 = vosInitResponse2.getData();
                            if (data2 != null && (words2 = data2.getWords()) != null) {
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(words2, 10));
                                for (VosSugWord vosSugWord2 : words2) {
                                    if (vosSugWord2 == null || (text = vosSugWord2.getText()) == null) {
                                        text = "";
                                    }
                                    arrayList.add(text);
                                }
                                String bizType = str;
                                List<String> list = C366901Nw.LIZ;
                                Intrinsics.checkNotNullParameter(bizType, "bizType");
                                if (StringsKt__StringsKt.isBlank(bizType)) {
                                    C366901Nw.LIZ().storeStringArray("sug_words", (String[]) arrayList.toArray(new String[0]));
                                } else {
                                    Keva kevaLIZ = C366901Nw.LIZ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("sug_words_");
                                    sb.append(bizType);
                                    kevaLIZ.storeStringArray(StringBuilderCache.release(sb), (String[]) arrayList.toArray(new String[0]));
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 53), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(c1173730gXY, 676), 53));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((ArrayList) c1173730gXY.v).add(disposableSubscribe);
    }

    public final void Zk1(TouchModeEnum touchModeEnum) {
        int i;
        String str;
        String str2;
        this.u = touchModeEnum;
        if (touchModeEnum == null) {
            i = -1;
        } else {
            i = C1173590gXK.LIZ[touchModeEnum.ordinal()];
        }
        if (i != 1) {
            if (i == 2) {
                String bizType = this.c;
                Intrinsics.checkNotNullParameter(bizType, "bizType");
                Map map = (Map) ECVoiceSearchPressAppkeyExperiment.LIZIZ.getValue();
                if (map == null || (str2 = (String) map.get(bizType)) == null) {
                    if (Intrinsics.areEqual(bizType, "commodity_center")) {
                        str2 = "RLnHEhvmYR";
                    } else if (Intrinsics.areEqual(bizType, "history")) {
                        str2 = "YZdCFCUAqO";
                    } else {
                        str2 = "KDZjvSQBDy";
                    }
                }
                this.d = str2;
                return;
            }
            return;
        }
        String bizType2 = this.c;
        Intrinsics.checkNotNullParameter(bizType2, "bizType");
        Map map2 = (Map) ECVoiceSearchClickAppkeyExperiment.LIZIZ.getValue();
        if (map2 == null || (str = (String) map2.get(bizType2)) == null) {
            if (Intrinsics.areEqual(bizType2, "commodity_center")) {
                str = "LjHWQvBMqi";
            } else if (Intrinsics.areEqual(bizType2, "history")) {
                str = "WPqlWMSVtk";
            } else {
                str = "lEzupAApvl";
            }
        }
        this.d = str;
    }
}
