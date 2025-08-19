package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0GCY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GCY extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final C0GU1 a;
    public final MutableLiveData<List<Effect>> b = new MutableLiveData<>();
    public final C0GCX c;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0GCX] */
    public C0GCY(C0GU1 c0gu1) {
        this.a = c0gu1;
        new MutableLiveData();
        new MutableLiveData();
        this.c = new IFetchEffectChannelListener() { // from class: X.0GCX
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchEffectListListener failed ");
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                sb.append(msg);
                StringBuilderCache.release(sb);
                this.LIZ.b.postValue(new ArrayList());
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                Integer numValueOf;
                List<Effect> allCategoryEffects;
                List<Effect> allCategoryEffects2;
                List<Effect> all_category_effects;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchEffectListListener success ");
                if (effectChannelResponse2 != null && (all_category_effects = effectChannelResponse2.getAll_category_effects()) != null) {
                    numValueOf = Integer.valueOf(all_category_effects.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                if (C156600c5.LIZ) {
                    if (effectChannelResponse2 != null && (allCategoryEffects2 = effectChannelResponse2.getAllCategoryEffects()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : allCategoryEffects2) {
                            List<String> tags = ((Effect) obj).getTags();
                            if (tags != null && tags.contains("18+")) {
                                arrayList.add(obj);
                            }
                        }
                        this.LIZ.b.postValue(arrayList);
                        return;
                    }
                    return;
                }
                if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : allCategoryEffects) {
                        List<String> tags2 = ((Effect) obj2).getTags();
                        if (tags2 != null && tags2.contains("18-")) {
                            arrayList2.add(obj2);
                        }
                    }
                    this.LIZ.b.postValue(arrayList2);
                }
            }
        };
    }
}
