package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.beauty.utils.BeautyGsonUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1393020mFF implements InterfaceC1393400mFr {
    public static final Keva LIZIZ;
    public final String LIZ;

    static {
        Keva repo = Keva.getRepo("ulike_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
    }

    @Override // X.InterfaceC1393400mFr
    public final boolean LIZLLL() {
        return LIZIZ.getBoolean("key_disable_all_beauty", false);
    }

    @Override // X.InterfaceC1393400mFr
    public final boolean LIZ() {
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("key_none_beauty_mode");
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    @Override // X.InterfaceC1393400mFr
    public final int getDetectFemaleCount() {
        if (BeautyContext.INSTANCE.isClearBeautyGenderRecognize()) {
            BeautyLog.LIZ.getClass();
            BeautyLog.LIZJ("getDetectFemaleCount no work by BeautyClearFemaleRecognize is true. return 0");
            return 0;
        }
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("key_detect_female_count");
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    @Override // X.InterfaceC1393400mFr
    public final List<BeautyCategory> getPanelDataFromLocal() {
        Keva keva = LIZIZ;
        new StringBuilder();
        try {
            return (List) BeautyGsonUtils.LIZ().fromJson(keva.getString(O.C(this.LIZ, "key_beauty_panel_data"), null), new TypeToken<List<BeautyCategory>>() { // from class: X.0mFG
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.man.def38", "gpandfloc", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC1393400mFr
    public final void LJFF(boolean z) {
        LIZIZ.storeBoolean("key_disable_all_beauty", z);
    }

    public C1393020mFF(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
    }

    @Override // X.InterfaceC1393400mFr
    public final void LIZIZ(boolean z) {
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("key_none_beauty_mode");
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    @Override // X.InterfaceC1393400mFr
    public String LJIIIZ(BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(gender.getFlag());
        sb.append("_key_selected_category");
        return keva.getString(StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC1393400mFr
    public final void LJIIJJI(boolean z) {
        if (z) {
            Keva keva = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append("key_need_face_detect");
            if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZ);
                sb2.append("key_need_face_detect");
                keva.storeBoolean(StringBuilderCache.release(sb2), true);
            }
        }
    }

    @Override // X.InterfaceC1393400mFr
    public final void saveDetectFemaleCount(int i) {
        if (BeautyContext.INSTANCE.isClearBeautyGenderRecognize()) {
            BeautyLog.LIZ.getClass();
            BeautyLog.LIZJ("saveDetectFemaleCount no work by BeautyClearFemaleRecognize is true.");
            return;
        }
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("key_detect_female_count");
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    @Override // X.InterfaceC1393400mFr
    public final void savePanelData2Local(List<BeautyCategory> list) {
        if (list == null) {
            Keva keva = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append("key_beauty_panel_data");
            keva.erase(StringBuilderCache.release(sb));
            return;
        }
        Keva keva2 = LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ);
        sb2.append("key_beauty_panel_data");
        keva2.storeString(StringBuilderCache.release(sb2), GsonProtectorUtils.toJson(BeautyGsonUtils.LIZ(), list));
    }

    @Override // X.InterfaceC1393400mFr
    public final void LIZJ(String categoryId, boolean z) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("key_switch");
        sb.append(categoryId);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    @Override // X.InterfaceC1393400mFr
    public final boolean LJ(String categoryId, boolean z) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("key_switch");
        sb.append(categoryId);
        return keva.getBoolean(StringBuilderCache.release(sb), z);
    }

    @Override // X.InterfaceC1393400mFr
    public final String LJII(BeautyCategoryGender gender, String str) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(gender.getFlag());
        sb.append("_key_selected_beauty_for_beauty_mode_");
        sb.append(str);
        return keva.getString(StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC1393400mFr
    public final String LJIIJ(BeautyCategoryGender gender, String str) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(gender.getFlag());
        sb.append("_key_selected_beauty_mode_");
        sb.append(str);
        return keva.getString(StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC1393400mFr
    public String LJIIL(ComposerBeauty parentBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(parentBeauty, "parentBeauty");
        return LIZIZ.getString(C705550RfC.LIZJ(this.LIZ, gender.getFlag(), parentBeauty.getEffect().getResourceId()), null);
    }

    @Override // X.InterfaceC1393400mFr
    public String LJIILIIL(BeautyCategoryGender gender, String str) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(gender.getFlag());
        sb.append("_key_selected_beauty_");
        sb.append(str);
        return keva.getString(StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC1393400mFr
    public final void LJIILJJIL(ComposerBeauty composerBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        LIZIZ.storeString(C705550RfC.LIZIZ(this.LIZ, gender.getFlag(), composerBeauty.getParentResId()), composerBeauty.getEffect().getResourceId());
    }

    @Override // X.InterfaceC1393400mFr
    public void LJIIZILJ(BeautyCategoryGender gender, String str) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(gender.getFlag());
        sb.append("_key_selected_category");
        keva.storeString(StringBuilderCache.release(sb), str);
    }

    @Override // X.InterfaceC1393400mFr
    public final String LJIJ(ComposerBeauty parentBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(parentBeauty, "parentBeauty");
        return LIZIZ.getString(C705550RfC.LIZIZ(this.LIZ, gender.getFlag(), parentBeauty.getEffect().getResourceId()), null);
    }

    @Override // X.InterfaceC1393400mFr
    public final void LJIJI(ComposerBeauty composerBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(gender.getFlag());
        sb.append("_key_selected_beauty_mode_");
        sb.append(composerBeauty.getCategoryId());
        keva.storeString(StringBuilderCache.release(sb), composerBeauty.getCategoryExtra().getCategoryId());
    }

    @Override // X.InterfaceC1393400mFr
    public final void LJIJJ(ComposerBeauty composerBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(gender.getFlag());
        sb.append("_key_selected_beauty_for_beauty_mode_");
        sb.append(composerBeauty.getCategoryExtra().getCategoryId());
        keva.storeString(StringBuilderCache.release(sb), composerBeauty.getEffect().getEffectId());
    }

    @Override // X.InterfaceC1393400mFr
    public void LJI(ComposerBeauty composerBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        if (composerBeauty.getExtra().getDisableCache()) {
            Keva keva = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(gender.getFlag());
            sb.append("_key_selected_beauty_");
            sb.append(composerBeauty.getCategoryId());
            keva.storeString(StringBuilderCache.release(sb), GeckoXAdapter.INVALID_BUCKET_ID);
            return;
        }
        Keva keva2 = LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ);
        sb2.append(gender.getFlag());
        sb2.append("_key_selected_beauty_");
        sb2.append(composerBeauty.getCategoryId());
        keva2.storeString(StringBuilderCache.release(sb2), composerBeauty.getEffect().getEffectId());
    }

    @Override // X.InterfaceC1393400mFr
    public void LJIIIIZZ(ComposerBeauty composerBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        if (composerBeauty.getExtra().getDisableCache()) {
            LIZIZ.storeString(C705550RfC.LIZJ(this.LIZ, gender.getFlag(), composerBeauty.getParentResId()), GeckoXAdapter.INVALID_BUCKET_ID);
        } else {
            LIZIZ.storeString(C705550RfC.LIZJ(this.LIZ, gender.getFlag(), composerBeauty.getParentResId()), composerBeauty.getEffect().getResourceId());
        }
    }

    @Override // X.InterfaceC1393400mFr
    public float LJIILL(ComposerBeauty composerBeauty, BeautyCategoryGender gender, String str, float f) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        return LIZIZ.getFloat(C705550RfC.LIZ(this.LIZ, gender.getFlag(), composerBeauty.getEffect().getResourceId(), str), f);
    }

    @Override // X.InterfaceC1393400mFr
    public void LJIILLIIL(ComposerBeauty composerBeauty, BeautyCategoryGender gender, String str, float f) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String strLIZ = C705550RfC.LIZ(this.LIZ, gender.getFlag(), composerBeauty.getEffect().getResourceId(), str);
        LIZIZ.storeFloat(strLIZ, f);
        BeautyLog beautyLog = BeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveBeautyTagValue key: ");
        sb.append(strLIZ);
        sb.append(" val: ");
        sb.append(f);
        String strRelease = StringBuilderCache.release(sb);
        beautyLog.getClass();
        BeautyLog.LIZIZ(strRelease);
    }
}
