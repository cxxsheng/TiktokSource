package Y;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEModelDownloader;
import com.bytedance.ies.nle.editor_jni.NLEResourceDownloadCallback;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.CutsameResourceHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.SmartMovieHelper;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class AOSubscribeS48S0201000_18 implements ObservableOnSubscribe {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Pair<Integer, NLEModel>> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS48S0201000_18 aOSubscribeS48S0201000_18, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((NLEModel) aOSubscribeS48S0201000_18.l0) == null) {
            it.tryOnError(new IllegalArgumentException("nleModel is null"));
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        NLEModelDownloader nLEModelDownloader = (NLEModelDownloader) CutsameResourceHelper.LJ.getValue();
        NLEModel nLEModel = (NLEModel) aOSubscribeS48S0201000_18.l0;
        int i = aOSubscribeS48S0201000_18.i2;
        final Function1 function1 = (Function1) aOSubscribeS48S0201000_18.l1;
        nLEModelDownloader.fetch(nLEModel, i, false, false, new NLEResourceDownloadCallback() { // from class: X.0Toy
            @Override // com.bytedance.ies.nle.editor_jni.NLEResourceDownloadCallback
            public final void onFailure(String str, int i2, String str2) {
            }

            @Override // com.bytedance.ies.nle.editor_jni.NLEResourceDownloadCallback
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.ies.nle.editor_jni.NLEResourceDownloadCallback
            public final void onNeedFetch(ArrayList<String> arrayList) {
                int size;
                Ref.IntRef intRef2 = intRef;
                if (arrayList != null) {
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                intRef2.element = size;
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(intRef.element));
                }
            }

            @Override // com.bytedance.ies.nle.editor_jni.NLEResourceDownloadCallback
            public final void onSuccess(NLEModel nLEModel2) {
                if (nLEModel2 == null) {
                    it.tryOnError(new IllegalArgumentException("nleModel is null"));
                } else {
                    it.onNext(TuplesKt.to(Integer.valueOf(intRef.element), nLEModel2));
                    it.onComplete();
                }
                ((NLEModelDownloader) CutsameResourceHelper.LJ.getValue()).removeNLEResourceDownloadCallback(this);
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS48S0201000_18 aOSubscribeS48S0201000_18, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((NLEModel) aOSubscribeS48S0201000_18.l0) == null) {
            it.tryOnError(new IllegalArgumentException("nleModel is null"));
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        NLEModelDownloader nLEModelDownloader = (NLEModelDownloader) SmartMovieHelper.LJ.getValue();
        NLEModel nLEModel = (NLEModel) aOSubscribeS48S0201000_18.l0;
        int i = aOSubscribeS48S0201000_18.i2;
        final Function1 function1 = (Function1) aOSubscribeS48S0201000_18.l1;
        nLEModelDownloader.fetch(nLEModel, i, false, false, new NLEResourceDownloadCallback() { // from class: X.0Toz
            @Override // com.bytedance.ies.nle.editor_jni.NLEResourceDownloadCallback
            public final void onFailure(String str, int i2, String str2) {
            }

            @Override // com.bytedance.ies.nle.editor_jni.NLEResourceDownloadCallback
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.ies.nle.editor_jni.NLEResourceDownloadCallback
            public final void onNeedFetch(ArrayList<String> arrayList) {
                int size;
                Ref.IntRef intRef2 = intRef;
                if (arrayList != null) {
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                intRef2.element = size;
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(intRef.element));
                }
            }

            @Override // com.bytedance.ies.nle.editor_jni.NLEResourceDownloadCallback
            public final void onSuccess(NLEModel nLEModel2) {
                if (nLEModel2 == null) {
                    it.tryOnError(new IllegalArgumentException("nleModel is null"));
                } else {
                    it.onNext(TuplesKt.to(Integer.valueOf(intRef.element), nLEModel2));
                    it.onComplete();
                }
                ((NLEModelDownloader) SmartMovieHelper.LJ.getValue()).removeNLEResourceDownloadCallback(this);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS48S0201000_18(NLEModel nLEModel, NLEModel nLEModel2, int i, Function1<? super Integer, Unit> function1) {
        this.$t = function1;
        this.l0 = nLEModel;
        this.i2 = nLEModel2;
        this.l1 = i;
    }
}
