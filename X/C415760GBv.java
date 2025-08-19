package X;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415760GBv implements IGenericEffectDataManager, ByteXGenericLifecycleObserver {
    public final C0G77 a;
    public final IGenericEffectRepository b;
    public final IGenericEffectState c;
    public final IGenericEffectSource d;
    public boolean e;
    public final Map<String, String> f;
    public long g;
    public long h;
    public int i;
    public GenericEffectCategoryModel j;
    public final Map<String, List<Integer>> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f1565m;
    public final Map<String, Boolean> n;

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final boolean LJII() {
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final IGenericEffectSource LIZIZ() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final long LJIILL() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final int LJIJI() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final IGenericEffectRepository LJIJJ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final boolean T1() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final C0G77 getConfigure() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final GenericEffectCategoryModel getCurrentCategoryModel() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager, com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final long getEffectIconClickTime() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final Map<String, Boolean> getNeedUpdatePanelList() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final long getShowStartTime() {
        return this.f1565m;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final Map<String, List<Integer>> getSubTitleIndexList() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final IGenericEffectState stickerChanges() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final List<GenericEffectCategoryModel> getCategoryList() {
        return this.d.getCategoryList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final GenericEffectPanelModel getCurrentEffect() {
        return (GenericEffectPanelModel) this.c.LJIIIZ().getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (this.e) {
            return;
        }
        this.e = true;
        ((LinkedHashMap) this.f).clear();
        this.b.dispose();
        this.d.dispose();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final void LJ(GenericEffectCategoryModel genericEffectCategoryModel) {
        this.j = genericEffectCategoryModel;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final void LJIILLIIL(int i) {
        this.i = i;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final void LJJIIZ(boolean z) {
        this.l = false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager, com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final void setEffectIconClickTime(long j) {
        this.g = j;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager, com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final void setEffectTabClickTime(long j) {
        this.h = j;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager, com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad
    public final void setShowStartTime(long j) {
        this.f1565m = j;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final List<GenericEffectPanelModel> getPanelListInfo(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.d.LIZLLL(key);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final String getCategoryName(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.f.containsKey(key)) {
            return (String) ((LinkedHashMap) this.f).get(key);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager
    public final void setCategoryName(List<? extends GenericEffectCategoryModel> list) {
        if (list != null) {
            for (GenericEffectCategoryModel genericEffectCategoryModel : list) {
                String strValueOf = String.valueOf(genericEffectCategoryModel.getId());
                String name = genericEffectCategoryModel.getName();
                if (name != null && strValueOf.length() > 0 && name.length() > 0) {
                    this.f.put(strValueOf, name);
                }
            }
        }
    }

    public C415760GBv(AppCompatActivity activity, LifecycleOwner lifecycleOwner, C0G77 configure, IGenericEffectRepository genericEffectRepository, C0RW3 genericEffectState, IGenericEffectSource genericEffectSource) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(genericEffectRepository, "genericEffectRepository");
        Intrinsics.checkNotNullParameter(genericEffectState, "genericEffectState");
        Intrinsics.checkNotNullParameter(genericEffectSource, "genericEffectSource");
        this.a = configure;
        this.b = genericEffectRepository;
        this.c = genericEffectState;
        this.d = genericEffectSource;
        this.f = new LinkedHashMap();
        lifecycleOwner.getLifecycle().addObserver(this);
        this.g = -1L;
        this.h = -1L;
        this.k = new LinkedHashMap();
        this.l = true;
        this.f1565m = -1L;
        this.n = new LinkedHashMap();
    }
}
