package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0G4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413900G4r implements IFetchCategoryEffectListener {
    public final /* synthetic */ C0G1A LIZ;

    public C413900G4r(C0G1A c0g1a) {
        this.LIZ = c0g1a;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
    public final void onFail(ExceptionResult exceptionResult) {
        int errorCode;
        String msg;
        C0G1A c0g1a = this.LIZ;
        if (exceptionResult != null) {
            errorCode = exceptionResult.getErrorCode();
            msg = exceptionResult.getMsg();
            if (msg == null) {
            }
            c0g1a.onFail(errorCode, msg);
        }
        errorCode = 0;
        msg = "";
        c0g1a.onFail(errorCode, msg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0G1A] */
    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(CategoryPageModel categoryPageModel) {
        int cursor;
        boolean hasMore;
        ?? EmptyList;
        List<Effect> effects;
        CategoryPageModel categoryPageModel2 = categoryPageModel;
        if (categoryPageModel2 != null) {
            ?? r6 = this.LIZ;
            CategoryEffectModel categoryEffects = categoryPageModel2.getCategoryEffects();
            int sortingPosition = 0;
            if (categoryEffects != null) {
                cursor = categoryEffects.getCursor();
            } else {
                cursor = 0;
            }
            CategoryEffectModel categoryEffects2 = categoryPageModel2.getCategoryEffects();
            if (categoryEffects2 != null) {
                sortingPosition = categoryEffects2.getSortingPosition();
            }
            CategoryEffectModel categoryEffects3 = categoryPageModel2.getCategoryEffects();
            if (categoryEffects3 != null) {
                hasMore = categoryEffects3.getHasMore();
            } else {
                hasMore = true;
            }
            CategoryEffectModel categoryEffects4 = categoryPageModel2.getCategoryEffects();
            if (categoryEffects4 != null && (effects = categoryEffects4.getEffects()) != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects, 10));
                Iterator it = effects.iterator();
                while (it.hasNext()) {
                    EmptyList.add(C1379790ltu.LIZIZ((Effect) it.next()));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            r6.LIZ(EmptyList, cursor, hasMore, sortingPosition);
        }
    }
}
