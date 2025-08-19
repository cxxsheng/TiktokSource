package X;

import Y.AObjectS149S0100000_9;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS16S1500000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7B, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G7B implements C0G8D {
    public final LifecycleOwner LIZ;
    public final C0G7D LIZIZ;
    public final InterfaceC700130RRo LIZJ;
    public final int LIZLLL;
    public final AObjectS149S0100000_9 LJ;
    public String LJFF;
    public LiveData<LiveDataWrapper<CategoryEffectModel>> LJI;
    public final MutableLiveData<LiveDataWrapper<CategoryEffectModel>> LJII;
    public final AObjectS149S0100000_9 LJIIIIZZ;

    public final void LIZ() {
        LiveDataWrapper<EffectListResponse> value;
        String category_key;
        boolean has_more;
        int cursor;
        int sorting_position;
        List<Effect> listEmptyList;
        List<Effect> listEmptyList2;
        List<Effect> listEmptyList3;
        CategoryEffectModel categoryEffectModel;
        List<Effect> effects;
        CategoryEffectModel categoryEffectModel2;
        List<Effect> effects2;
        EffectListResponse effectListResponse;
        List<Effect> data;
        EffectListResponse effectListResponse2;
        List<Effect> data2;
        String version;
        LiveData<LiveDataWrapper<EffectListResponse>> liveDataWM;
        LiveData<LiveDataWrapper<CategoryEffectModel>> liveData = this.LJI;
        if (liveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originCategoryEffectsLiveData");
            liveData = null;
        }
        LiveDataWrapper<CategoryEffectModel> value2 = liveData.getValue();
        C0G7D c0g7d = this.LIZIZ;
        if (c0g7d != null && (liveDataWM = c0g7d.WM()) != null) {
            value = liveDataWM.getValue();
        } else {
            value = null;
        }
        if (value2 != null && value != null && this.LJFF != null) {
            LiveDataWrapper.STATUS status = value.LIZIZ;
            LiveDataWrapper.STATUS status2 = LiveDataWrapper.STATUS.LOADING;
            if (status == status2) {
                this.LJII.setValue(LiveDataWrapper.LIZJ());
            }
            LiveDataWrapper.STATUS status3 = value2.LIZIZ;
            LiveDataWrapper.STATUS status4 = LiveDataWrapper.STATUS.ERROR;
            if ((status3 != status4 || value.LIZIZ != status4) && ((value2.LIZ != null || value.LIZ != null) && status3 != status2)) {
                CategoryEffectModel categoryEffectModel3 = new CategoryEffectModel("", "", false, 0, 0, new ArrayList(), new ArrayList(), new ArrayList());
                CategoryEffectModel categoryEffectModel4 = value2.LIZ;
                String str = "";
                if (categoryEffectModel4 == null || (category_key = categoryEffectModel4.getCategory_key()) == null) {
                    category_key = "";
                }
                categoryEffectModel3.setCategory_key(category_key);
                CategoryEffectModel categoryEffectModel5 = value2.LIZ;
                if (categoryEffectModel5 != null && (version = categoryEffectModel5.getVersion()) != null) {
                    str = version;
                }
                categoryEffectModel3.setVersion(str);
                CategoryEffectModel categoryEffectModel6 = value2.LIZ;
                if (categoryEffectModel6 != null) {
                    has_more = categoryEffectModel6.getHas_more();
                } else {
                    has_more = false;
                }
                categoryEffectModel3.setHas_more(has_more);
                CategoryEffectModel categoryEffectModel7 = value2.LIZ;
                if (categoryEffectModel7 != null) {
                    cursor = categoryEffectModel7.getCursor();
                } else {
                    cursor = 0;
                }
                categoryEffectModel3.setCursor(cursor);
                CategoryEffectModel categoryEffectModel8 = value2.LIZ;
                if (categoryEffectModel8 != null) {
                    sorting_position = categoryEffectModel8.getSorting_position();
                } else {
                    sorting_position = 0;
                }
                categoryEffectModel3.setSorting_position(sorting_position);
                CategoryEffectModel categoryEffectModel9 = value2.LIZ;
                if (categoryEffectModel9 == null || (listEmptyList = categoryEffectModel9.getCollection()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                categoryEffectModel3.setCollection(listEmptyList);
                CategoryEffectModel categoryEffectModel10 = value2.LIZ;
                if (categoryEffectModel10 == null || (listEmptyList2 = categoryEffectModel10.getEffects()) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                categoryEffectModel3.setCategory_effects(listEmptyList2);
                CategoryEffectModel categoryEffectModel11 = value2.LIZ;
                if (categoryEffectModel11 == null || (listEmptyList3 = categoryEffectModel11.getBind_effects()) == null) {
                    listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                }
                categoryEffectModel3.setBind_effects(listEmptyList3);
                String str2 = this.LJFF;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCategoryKey");
                    str2 = null;
                }
                categoryEffectModel3.setCategoryKey(str2);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                EffectListResponse effectListResponse3 = value.LIZ;
                if (effectListResponse3 != null) {
                    ALambdaS16S1500000_9 aLambdaS16S1500000_9 = new ALambdaS16S1500000_9(effectListResponse3, (EffectListResponse) "CategoryExtStickerRefactor", (String) this, (C0G7B) arrayList, (List<Effect>) arrayList2, (List<Effect>) arrayList3, (List<Effect>) 2);
                    EffectListResponse effectListResponse4 = value.LIZ;
                    if (effectListResponse4 != null && (effectListResponse = effectListResponse4) != null && (data = effectListResponse.getData()) != null && !data.isEmpty() && value.LIZIZ == LiveDataWrapper.STATUS.SUCCESS && (effectListResponse2 = value.LIZ) != null && (data2 = effectListResponse2.getData()) != null && !data2.isEmpty()) {
                        aLambdaS16S1500000_9.invoke();
                    }
                }
                CategoryEffectModel categoryEffectModel12 = value2.LIZ;
                if (categoryEffectModel12 != null) {
                    ALambdaS16S1500000_9 aLambdaS16S1500000_92 = new ALambdaS16S1500000_9(categoryEffectModel12, (CategoryEffectModel) "CategoryExtStickerRefactor", (String) this, (C0G7B) arrayList, (List<Effect>) arrayList2, (List<Effect>) arrayList3, (List<Effect>) 3);
                    CategoryEffectModel categoryEffectModel13 = value2.LIZ;
                    if (categoryEffectModel13 != null && (categoryEffectModel = categoryEffectModel13) != null && (effects = categoryEffectModel.getEffects()) != null && !effects.isEmpty() && value2.LIZIZ == LiveDataWrapper.STATUS.SUCCESS && (categoryEffectModel2 = value2.LIZ) != null && (effects2 = categoryEffectModel2.getEffects()) != null && !effects2.isEmpty()) {
                        aLambdaS16S1500000_92.invoke();
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Effect effect = (Effect) it.next();
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CategoryExtStickerRefactor");
                    sb.append(": effectId:");
                    sb.append(effect.getId());
                    sb.append(" effectName:");
                    sb.append(effect.getName());
                    sb.append(" type:");
                    sb.append(C425010Gem.LIZJ(effect));
                    ToolsLogUtil.d(c1339120kqJ, StringBuilderCache.release(sb));
                }
                if (!arrayList.isEmpty()) {
                    categoryEffectModel3.setEffects(arrayList);
                    categoryEffectModel3.setCollectEffects(arrayList2);
                    categoryEffectModel3.setBindEffects(arrayList3);
                }
                this.LJII.setValue(LiveDataWrapper.LJ(categoryEffectModel3));
                return;
            }
            this.LJII.setValue(value2);
        }
    }

    @Override // X.C0G8D
    public final MutableLiveData loadData(String categoryKey) {
        LiveData<LiveDataWrapper<EffectListResponse>> liveDataWM;
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        this.LJFF = categoryKey;
        MutableLiveData mutableLiveData = null;
        MutableLiveData mutableLiveDataLJIJJ = this.LIZJ.LJJIJIIJIL().LJIIIZ().LJIJJ(null, categoryKey, true, false);
        this.LJI = mutableLiveDataLJIJJ;
        if (mutableLiveDataLJIJJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originCategoryEffectsLiveData");
        } else {
            mutableLiveData = mutableLiveDataLJIJJ;
        }
        mutableLiveData.observe(this.LIZ, this.LJIIIIZZ);
        C0G7D c0g7d = this.LIZIZ;
        if (c0g7d != null && (liveDataWM = c0g7d.WM()) != null) {
            liveDataWM.observe(this.LIZ, this.LJ);
        }
        return this.LJII;
    }

    public static void LIZIZ(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) it.next();
            ArrayList arrayList = new ArrayList(effect.getTypes());
            CollectionsKt__MutableCollectionsKt.removeAll(arrayList, new String[]{"recent_used", "recent_looked", "recent_liked", "my_collection"});
            arrayList.add(str);
            effect.setTypes(arrayList);
        }
    }

    public C0G7B(StickerCategoryFragment lifecycleOwner, C0G7D c0g7d, InterfaceC700130RRo stickerDataManager) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = c0g7d;
        this.LIZJ = stickerDataManager;
        this.LIZLLL = 2;
        this.LJ = new AObjectS149S0100000_9(this, 39);
        this.LJII = new MutableLiveData<>();
        this.LJIIIIZZ = new AObjectS149S0100000_9(this, 40);
    }
}
