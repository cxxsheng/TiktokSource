package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ckresource_combined_impl.model.CKCategoryData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.data.GenericTemplateRepo;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875770yns implements IEffectPlatformBaseListener<CKCategoryData> {
    public final long LIZ = System.currentTimeMillis();
    public final /* synthetic */ GenericTemplateRepo LIZIZ;
    public final /* synthetic */ String LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.ss.android.ugc.aweme.tools.infini.generictemplate.data.GenericTemplateRepo] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onSuccess(CKCategoryData cKCategoryData) {
        ?? EmptyList;
        CommonUiState commonUiState;
        CKCategoryData response = cKCategoryData;
        Intrinsics.checkNotNullParameter(response, "response");
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchGeneralPostPanel onFinish: ");
        sb.append(response);
        C0LCI.LIZIZ(StringBuilderCache.release(sb));
        List<CKGenericTemplateModel> templates = response.getTemplates();
        if (templates != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(templates, 10));
            Iterator it = templates.iterator();
            while (it.hasNext()) {
                EmptyList.add(new C0UCT((CKGenericTemplateModel) it.next()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        EditSlideGenericPerfMonitor.LJII(EmptyList.size(), jCurrentTimeMillis - this.LIZ, this.LIZJ, null, null, true);
        MutableLiveData<CommonUiState> mutableLiveData = this.LIZIZ.LJIIJ;
        if (!EmptyList.isEmpty()) {
            this.LIZIZ.LJIIJ(EmptyList);
            commonUiState = CommonUiState.NONE;
        } else {
            commonUiState = CommonUiState.EMPTY;
        }
        mutableLiveData.setValue(commonUiState);
        if (EmptyList.isEmpty()) {
            this.LIZIZ.LJIIIIZZ(null);
        }
    }

    public C1875770yns(GenericTemplateRepo genericTemplateRepo, String str) {
        this.LIZIZ = genericTemplateRepo;
        this.LIZJ = str;
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onFail(CKCategoryData cKCategoryData, ExceptionResult exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZIZ.LJIIJ.setValue(CommonUiState.ERROR);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchGeneralPostPanel onError: errorCode=");
        sb.append(exception.LIZ);
        sb.append(", errorMsg=");
        sb.append(exception.LIZIZ);
        C0LCI.LIZ(StringBuilderCache.release(sb));
        EditSlideGenericPerfMonitor.LJII(0, jCurrentTimeMillis - this.LIZ, this.LIZJ, Integer.valueOf(exception.LIZ), exception.LIZIZ, false);
    }
}
