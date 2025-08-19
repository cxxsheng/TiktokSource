package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RfB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705540RfB implements InterfaceC1392160mDr {
    public static final Keva LIZ;

    @Override // X.InterfaceC1392160mDr
    public final String LIZJ(BeautyCategoryGender gender, C1391640mD1 itemBeauty) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        return null;
    }

    @Override // X.InterfaceC1392160mDr
    public final float LIZLLL(C1391640mD1 itemBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        return 0.0f;
    }

    @Override // X.InterfaceC1392160mDr
    public final String LJI() {
        return "";
    }

    static {
        Keva repo = Keva.getRepo("ulike_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
    }

    @Override // X.InterfaceC1392160mDr
    public final String LJ(C1391680mD5 category) {
        Intrinsics.checkNotNullParameter(category, "category");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append("key_switch");
        sb.append(category.LIZ.LIZIZ);
        return String.valueOf(keva.getBoolean(StringBuilderCache.release(sb), true));
    }

    @Override // X.InterfaceC1392160mDr
    public final String LIZ(BeautyCategoryGender gender, C1391640mD1 itemBeauty) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Keva keva = LIZ;
        String gender2 = gender.getFlag();
        String resourceId = itemBeauty.LIZ.getResourceId();
        Intrinsics.checkNotNullParameter(gender2, "gender");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(gender2);
        sb.append("_key_selected_album_");
        sb.append(resourceId);
        return keva.getString(StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC1392160mDr
    public final String LIZIZ(BeautyCategoryGender gender, String modeId) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(gender.getFlag());
        sb.append("_key_selected_beauty_");
        sb.append(modeId);
        String strRelease = StringBuilderCache.release(sb);
        Keva keva = LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(gender.getFlag());
        sb2.append("_key_selected_beauty_");
        sb2.append(modeId);
        return keva.getString(StringBuilderCache.release(sb2), null);
    }

    @Override // X.InterfaceC1392160mDr
    public final float LJFF(C1391640mD1 itemBeauty, BeautyCategoryGender gender) {
        String strLJFF;
        C1392110mDm c1392110mDm;
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        List<C1392110mDm> listLIZ = itemBeauty.LIZLLL.LIZ();
        if (listLIZ != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
            strLJFF = c1392110mDm.LJFF();
        } else {
            strLJFF = null;
        }
        String gender2 = gender.getFlag();
        String resId = itemBeauty.LIZ.getResourceId();
        Intrinsics.checkNotNullParameter(gender2, "gender");
        Intrinsics.checkNotNullParameter(resId, "resId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(gender2);
        sb.append("_composer_beauty_manual_");
        sb.append(resId);
        sb.append('_');
        sb.append(strLJFF);
        return LIZ.getFloat(StringBuilderCache.release(sb), -1.0f);
    }
}
