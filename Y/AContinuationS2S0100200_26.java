package Y;

import X.C1200360hEV;
import X.C1201480hGJ;
import X.C1201490hGK;
import X.C1201500hGL;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.DeepSeekStateManager;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputImageModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.component.ui.input.state.ImageUploadStatus;
import com.ss.android.ugc.aweme.search.component.ui.mob.SearchAiImageUploadMonitor;
import java.lang.ref.SoftReference;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AContinuationS2S0100200_26 implements Continuation {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS2S0100200_26 aContinuationS2S0100200_26, Task task) {
        Integer numLIZIZ;
        MutableLiveData<ImageUploadStatus> mutableLiveData;
        Integer numLIZIZ2;
        MutableLiveData<C1200360hEV> mutableLiveData2;
        MutableLiveData<ImageUploadStatus> mutableLiveData3;
        DeepSeekStateManager deepSeekStateManager;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<ImageUploadStatus> mutableLiveData5;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (task.isFaulted()) {
            SearchAiViewModel searchAiViewModelLIZIZ = ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LIZIZ();
            if (searchAiViewModelLIZIZ != null && (mutableLiveData5 = searchAiViewModelLIZIZ.P) != null) {
                mutableLiveData5.setValue(ImageUploadStatus.FAILED);
            }
            ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LJIIIZ.setValue(Boolean.TRUE);
            SearchAiImageUploadMonitor searchAiImageUploadMonitor = new SearchAiImageUploadMonitor();
            searchAiImageUploadMonitor.LJLJLJ(jCurrentTimeMillis - aContinuationS2S0100200_26.j1);
            searchAiImageUploadMonitor.LJLJL(aContinuationS2S0100200_26.j2 - aContinuationS2S0100200_26.j1);
            searchAiImageUploadMonitor.LJLJLLL(jCurrentTimeMillis - aContinuationS2S0100200_26.j2);
            searchAiImageUploadMonitor.LJLL(1);
            searchAiImageUploadMonitor.post();
        } else if (!task.isCancelled()) {
            ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LJIIIIZZ = (C1201480hGJ) task.getResult();
            C1201480hGJ c1201480hGJ = ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LJIIIIZZ;
            if (c1201480hGJ != null && (numLIZIZ2 = c1201480hGJ.LIZIZ()) != null && numLIZIZ2.intValue() == 0) {
                if (task.isCompleted()) {
                    SearchAiViewModel searchAiViewModelLIZIZ2 = ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LIZIZ();
                    if (searchAiViewModelLIZIZ2 != null && (deepSeekStateManager = searchAiViewModelLIZIZ2.F) != null) {
                        SearchAiViewModel searchAiViewModelLIZIZ3 = deepSeekStateManager.LIZIZ();
                        if (searchAiViewModelLIZIZ3 != null && (mutableLiveData4 = searchAiViewModelLIZIZ3.k) != null && Intrinsics.areEqual(mutableLiveData4.getValue(), Boolean.TRUE)) {
                            ToastUtils.INSTANCE.showToast(deepSeekStateManager.LIZ, "图片暂不支持深度模式，已自动退出", 0);
                        }
                        deepSeekStateManager.LIZ();
                    }
                    SearchAiViewModel searchAiViewModelLIZIZ4 = ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LIZIZ();
                    if (searchAiViewModelLIZIZ4 != null && (mutableLiveData3 = searchAiViewModelLIZIZ4.P) != null) {
                        mutableLiveData3.setValue(ImageUploadStatus.NORMAL);
                    }
                    ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LJFF.setVisibility(8);
                    ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LJI.setVisibility(8);
                    SearchAiViewModel searchAiViewModelLIZIZ5 = ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LIZIZ();
                    if (searchAiViewModelLIZIZ5 != null && (mutableLiveData2 = searchAiViewModelLIZIZ5.x) != null) {
                        mutableLiveData2.setValue(new C1200360hEV(new SoftReference(((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LJIIL), ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LIZ()));
                    }
                    SearchAiImageUploadMonitor searchAiImageUploadMonitor2 = new SearchAiImageUploadMonitor();
                    searchAiImageUploadMonitor2.LJLJLJ(jCurrentTimeMillis - aContinuationS2S0100200_26.j1);
                    searchAiImageUploadMonitor2.LJLJL(aContinuationS2S0100200_26.j2 - aContinuationS2S0100200_26.j1);
                    searchAiImageUploadMonitor2.LJLJLLL(jCurrentTimeMillis - aContinuationS2S0100200_26.j2);
                    searchAiImageUploadMonitor2.LJLL(0);
                    searchAiImageUploadMonitor2.post();
                    return task;
                }
            } else {
                SearchAiViewModel searchAiViewModelLIZIZ6 = ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LIZIZ();
                if (searchAiViewModelLIZIZ6 != null && (mutableLiveData = searchAiViewModelLIZIZ6.P) != null) {
                    mutableLiveData.setValue(ImageUploadStatus.FAILED);
                }
                ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LJIIIZ.setValue(Boolean.TRUE);
                SearchAiImageUploadMonitor searchAiImageUploadMonitor3 = new SearchAiImageUploadMonitor();
                searchAiImageUploadMonitor3.LJLJLJ(jCurrentTimeMillis - aContinuationS2S0100200_26.j1);
                searchAiImageUploadMonitor3.LJLJL(aContinuationS2S0100200_26.j2 - aContinuationS2S0100200_26.j1);
                searchAiImageUploadMonitor3.LJLJLLL(jCurrentTimeMillis - aContinuationS2S0100200_26.j2);
                searchAiImageUploadMonitor3.LJLL(2);
                C1201480hGJ c1201480hGJ2 = ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LJIIIIZZ;
                String strLIZJ = null;
                if (c1201480hGJ2 != null) {
                    numLIZIZ = c1201480hGJ2.LIZIZ();
                } else {
                    numLIZIZ = null;
                }
                searchAiImageUploadMonitor3.LJJI("error_code", String.valueOf(numLIZIZ));
                Intrinsics.checkNotNull(searchAiImageUploadMonitor3, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.mob.SearchAiImageUploadMonitor");
                C1201480hGJ c1201480hGJ3 = ((SearchAIInputImageModule) aContinuationS2S0100200_26.l0).LJIIIIZZ;
                if (c1201480hGJ3 != null) {
                    strLIZJ = c1201480hGJ3.LIZJ();
                }
                searchAiImageUploadMonitor3.LJJI("error_msg", strLIZJ);
                Intrinsics.checkNotNull(searchAiImageUploadMonitor3, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.mob.SearchAiImageUploadMonitor");
                searchAiImageUploadMonitor3.post();
                return task;
            }
        }
        return task;
    }

    public static final Object then$1(AContinuationS2S0100200_26 aContinuationS2S0100200_26, Task task) {
        MutableLiveData<C1200360hEV> mutableLiveData;
        List<UrlModel> listLIZ;
        MutableLiveData<ImageUploadStatus> mutableLiveData2;
        Integer numLIZIZ;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<ImageUploadStatus> mutableLiveData4;
        Integer numLIZIZ2;
        MutableLiveData<Boolean> mutableLiveData5;
        MutableLiveData<ImageUploadStatus> mutableLiveData6;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (task.isFaulted()) {
            C1201500hGL c1201500hGLW = ((C1201490hGK) aContinuationS2S0100200_26.l0).W();
            if (c1201500hGLW != null && (mutableLiveData6 = c1201500hGLW.c) != null) {
                mutableLiveData6.setValue(ImageUploadStatus.FAILED);
            }
            C1201500hGL c1201500hGLW2 = ((C1201490hGK) aContinuationS2S0100200_26.l0).W();
            if (c1201500hGLW2 != null && (mutableLiveData5 = c1201500hGLW2.d) != null) {
                mutableLiveData5.setValue(Boolean.TRUE);
            }
            SearchAiImageUploadMonitor searchAiImageUploadMonitor = new SearchAiImageUploadMonitor();
            searchAiImageUploadMonitor.LJLJLJ(jCurrentTimeMillis - aContinuationS2S0100200_26.j1);
            searchAiImageUploadMonitor.LJLJL(aContinuationS2S0100200_26.j2 - aContinuationS2S0100200_26.j1);
            searchAiImageUploadMonitor.LJLJLLL(jCurrentTimeMillis - aContinuationS2S0100200_26.j2);
            searchAiImageUploadMonitor.LJLL(1);
            searchAiImageUploadMonitor.post();
        } else if (!task.isCancelled()) {
            ((C1201490hGK) aContinuationS2S0100200_26.l0).o = (C1201480hGJ) task.getResult();
            C1201480hGJ c1201480hGJ = ((C1201490hGK) aContinuationS2S0100200_26.l0).o;
            if (c1201480hGJ == null || (numLIZIZ2 = c1201480hGJ.LIZIZ()) == null || numLIZIZ2.intValue() != 0) {
                z = false;
            }
            UrlModel urlModel = null;
            String strLIZJ = null;
            urlModel = null;
            if (!z) {
                C1201500hGL c1201500hGLW3 = ((C1201490hGK) aContinuationS2S0100200_26.l0).W();
                if (c1201500hGLW3 != null && (mutableLiveData4 = c1201500hGLW3.c) != null) {
                    mutableLiveData4.setValue(ImageUploadStatus.FAILED);
                }
                C1201500hGL c1201500hGLW4 = ((C1201490hGK) aContinuationS2S0100200_26.l0).W();
                if (c1201500hGLW4 != null && (mutableLiveData3 = c1201500hGLW4.d) != null) {
                    mutableLiveData3.setValue(Boolean.TRUE);
                }
                SearchAiImageUploadMonitor searchAiImageUploadMonitor2 = new SearchAiImageUploadMonitor();
                searchAiImageUploadMonitor2.LJLJLJ(jCurrentTimeMillis - aContinuationS2S0100200_26.j1);
                searchAiImageUploadMonitor2.LJLJL(aContinuationS2S0100200_26.j2 - aContinuationS2S0100200_26.j1);
                searchAiImageUploadMonitor2.LJLJLLL(jCurrentTimeMillis - aContinuationS2S0100200_26.j2);
                searchAiImageUploadMonitor2.LJLL(2);
                C1201480hGJ c1201480hGJ2 = ((C1201490hGK) aContinuationS2S0100200_26.l0).o;
                if (c1201480hGJ2 != null) {
                    numLIZIZ = c1201480hGJ2.LIZIZ();
                } else {
                    numLIZIZ = null;
                }
                searchAiImageUploadMonitor2.LJJI("error_code", String.valueOf(numLIZIZ));
                Intrinsics.checkNotNull(searchAiImageUploadMonitor2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.mob.SearchAiImageUploadMonitor");
                C1201480hGJ c1201480hGJ3 = ((C1201490hGK) aContinuationS2S0100200_26.l0).o;
                if (c1201480hGJ3 != null) {
                    strLIZJ = c1201480hGJ3.LIZJ();
                }
                searchAiImageUploadMonitor2.LJJI("error_msg", strLIZJ);
                Intrinsics.checkNotNull(searchAiImageUploadMonitor2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.mob.SearchAiImageUploadMonitor");
                searchAiImageUploadMonitor2.post();
                return task;
            }
            if (task.isCompleted()) {
                C1201500hGL c1201500hGLW5 = ((C1201490hGK) aContinuationS2S0100200_26.l0).W();
                if (c1201500hGLW5 != null && (mutableLiveData2 = c1201500hGLW5.c) != null) {
                    mutableLiveData2.setValue(ImageUploadStatus.NORMAL);
                }
                ImageView imageView = ((C1201490hGK) aContinuationS2S0100200_26.l0).l;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ImageView imageView2 = ((C1201490hGK) aContinuationS2S0100200_26.l0).f3058m;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                C1201500hGL c1201500hGLW6 = ((C1201490hGK) aContinuationS2S0100200_26.l0).W();
                if (c1201500hGLW6 != null && (mutableLiveData = c1201500hGLW6.b) != null) {
                    SoftReference softReference = new SoftReference(((C1201490hGK) aContinuationS2S0100200_26.l0).p);
                    C1201480hGJ c1201480hGJ4 = ((C1201490hGK) aContinuationS2S0100200_26.l0).o;
                    if (c1201480hGJ4 != null && (listLIZ = c1201480hGJ4.LIZ()) != null) {
                        urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
                    }
                    mutableLiveData.setValue(new C1200360hEV(softReference, urlModel));
                }
                SearchAiImageUploadMonitor searchAiImageUploadMonitor3 = new SearchAiImageUploadMonitor();
                searchAiImageUploadMonitor3.LJLJLJ(jCurrentTimeMillis - aContinuationS2S0100200_26.j1);
                searchAiImageUploadMonitor3.LJLJL(aContinuationS2S0100200_26.j2 - aContinuationS2S0100200_26.j1);
                searchAiImageUploadMonitor3.LJLJLLL(jCurrentTimeMillis - aContinuationS2S0100200_26.j2);
                searchAiImageUploadMonitor3.LJLL(0);
                searchAiImageUploadMonitor3.post();
                return task;
            }
        }
        return task;
    }

    public AContinuationS2S0100200_26(Object obj, long j, long j2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
        this.j2 = j2;
    }
}
