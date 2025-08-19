package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1392060mDh implements InterfaceC1392160mDr {
    public final String LIZ;
    public final InterfaceC1392220mDx LIZIZ;

    @Override // X.InterfaceC1392160mDr
    public final String LJI() {
        return this.LIZIZ.getString("key_last_gender_flag");
    }

    @Override // X.InterfaceC1392160mDr
    public final String LJ(C1391680mD5 category) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC1392220mDx interfaceC1392220mDx = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_category_switch_");
        sb.append(category.LIZ.LIZIZ);
        String string = interfaceC1392220mDx.getString(StringBuilderCache.release(sb));
        if (string.length() == 0) {
            return null;
        }
        return string;
    }

    public C1392060mDh(String key, InterfaceC1392220mDx beautyKeva) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(beautyKeva, "beautyKeva");
        this.LIZ = key;
        this.LIZIZ = beautyKeva;
    }

    @Override // X.InterfaceC1392160mDr
    public String LIZ(BeautyCategoryGender gender, C1391640mD1 itemBeauty) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        String str = this.LIZ;
        String flag = gender.getFlag();
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(flag);
        sb.append("_selected_beauty_for_album_beauty_tag_");
        sb.append(resourceId);
        String string = this.LIZIZ.getString(StringBuilderCache.release(sb));
        if (string.length() == 0) {
            return null;
        }
        return string;
    }

    @Override // X.InterfaceC1392160mDr
    public String LIZIZ(BeautyCategoryGender gender, String modeId) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        String str = this.LIZ;
        String flag = gender.getFlag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(flag);
        sb.append("_selected_beauty_for_mode_tag_");
        sb.append(modeId);
        String string = this.LIZIZ.getString(StringBuilderCache.release(sb));
        if (string.length() == 0) {
            return null;
        }
        return string;
    }

    @Override // X.InterfaceC1392160mDr
    public String LIZJ(BeautyCategoryGender gender, C1391640mD1 itemBeauty) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        String str = this.LIZ;
        String flag = gender.getFlag();
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(flag);
        sb.append("_selected_item_for_collection_when_none_style_");
        sb.append(resourceId);
        String string = this.LIZIZ.getString(StringBuilderCache.release(sb));
        if (string.length() == 0) {
            return null;
        }
        return string;
    }

    @Override // X.InterfaceC1392160mDr
    public float LIZLLL(C1391640mD1 itemBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String str = this.LIZ;
        String flag = gender.getFlag();
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(flag);
        sb.append("_item_value_when_none_style_");
        sb.append(resourceId);
        return this.LIZIZ.getFloat(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1392160mDr
    public float LJFF(C1391640mD1 itemBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String str = this.LIZ;
        String flag = gender.getFlag();
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(flag);
        sb.append("_item_beauty_value_tag_");
        sb.append(resourceId);
        return this.LIZIZ.getFloat(StringBuilderCache.release(sb));
    }

    public void LJIIJJI(C1391680mD5 category, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String str = this.LIZ;
        String flag = gender.getFlag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(flag);
        sb.append("_selected_beauty_mode_tag");
        this.LIZIZ.setString(StringBuilderCache.release(sb), category.LIZ.LIZIZ);
    }

    public void LJII(C1391640mD1 itemBeauty, BeautyCategoryGender gender, float f) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String str = this.LIZ;
        String flag = gender.getFlag();
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(flag);
        sb.append("_item_beauty_value_tag_");
        sb.append(resourceId);
        this.LIZIZ.setFloat(StringBuilderCache.release(sb), f);
    }

    public void LJIIIIZZ(C1391640mD1 itemBeauty, BeautyCategoryGender gender, float f) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String str = this.LIZ;
        String flag = gender.getFlag();
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(flag);
        sb.append("_item_value_when_none_style_");
        sb.append(resourceId);
        this.LIZIZ.setFloat(StringBuilderCache.release(sb), f);
    }

    public void LJIIIZ(C1391640mD1 c1391640mD1, C1391680mD5 mode, BeautyCategoryGender gender) {
        String resourceId;
        Effect effect;
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String str = this.LIZ;
        String flag = gender.getFlag();
        String str2 = mode.LIZ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(flag);
        sb.append("_selected_beauty_for_mode_tag_");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC1392220mDx interfaceC1392220mDx = this.LIZIZ;
        if (c1391640mD1 == null || (effect = c1391640mD1.LIZ) == null || (resourceId = effect.getResourceId()) == null) {
            resourceId = "";
        }
        interfaceC1392220mDx.setString(strRelease, resourceId);
    }

    public void LJIIJ(C1391640mD1 collection, C1391640mD1 itemBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String resourceId = collection.LIZ.getResourceId();
        if (resourceId != null && !StringsKt__StringsKt.isBlank(resourceId)) {
            String str = this.LIZ;
            String flag = gender.getFlag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(flag);
            sb.append("_selected_beauty_for_album_beauty_tag_");
            sb.append(resourceId);
            this.LIZIZ.setString(StringBuilderCache.release(sb), itemBeauty.LIZ.getResourceId());
        }
    }

    public void LJIIL(C1391640mD1 collection, C1391640mD1 itemBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String resourceId = collection.LIZ.getResourceId();
        if (resourceId != null && !StringsKt__StringsKt.isBlank(resourceId)) {
            String str = this.LIZ;
            String flag = gender.getFlag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(flag);
            sb.append("_selected_item_for_collection_when_none_style_");
            sb.append(resourceId);
            this.LIZIZ.setString(StringBuilderCache.release(sb), itemBeauty.LIZ.getResourceId());
        }
    }
}
