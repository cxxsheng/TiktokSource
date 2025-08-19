package X;

import android.util.Pair;
import com.bytedance.ies.effecteditor.swig.EEStdStringVector;
import com.bytedance.ies.effecteditor.swig.EffectEditorJni;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAsset;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetType;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetUIMore;
import com.bytedance.ies.effecteditor.swig.UIAnnotationChangedType;
import com.bytedance.ies.effecteditor.swig.UIAnnotationChangedTypeUtils;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.1FDX, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FDX extends C1FDZ<C1FDN, UIAnnotationAsset> {
    public String LIZJ;
    public String LIZLLL;
    public String LJ;

    @Override // X.C1FDZ
    public final UIAnnotationErrorCode LIZLLL() {
        U u = this.LIZIZ;
        if (u == 0) {
            return UIAnnotationErrorCode.UIAnnotationErrorCode_NullPtr;
        }
        return u.refreshAnnotationPreview();
    }

    @Override // X.C1FDZ
    public final Pair<UIAnnotationChangedType, Object> LIZ() {
        T t2 = this.LIZ;
        if (t2 != 0 && !Arrays.equals(((C1FDN) t2).LIZ(), ((C1FDN) this.LIZ).LIZIZ())) {
            return LJ();
        }
        return null;
    }

    @Override // X.C1FDZ
    public final Pair<UIAnnotationChangedType, Object> LIZIZ() {
        String[] strArr;
        T t2 = this.LIZ;
        if (t2 != 0) {
            String[] strArrLIZ = ((C1FDN) t2).LIZ();
            T t3 = this.LIZ.LIZ;
            if (t3 != 0) {
                EEStdStringVector originalValue = ((UIAnnotationAssetUIMore) t3).getOriginalValue();
                strArr = new String[originalValue.size()];
                originalValue.toArray(strArr);
            } else {
                strArr = new String[0];
            }
            if (!Arrays.equals(strArrLIZ, strArr)) {
                return LJ();
            }
            return null;
        }
        return null;
    }

    public final Pair<UIAnnotationChangedType, Object> LJ() {
        UIAnnotationAssetType assetType;
        if (this.LIZ == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(((C1FDN) this.LIZ).LIZ().length);
        for (String str : ((C1FDN) this.LIZ).LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZJ);
            String str2 = C21759719z6.LIZ;
            sb.append(str2);
            sb.append(EffectEditorJni.kUIAnnotationAssetFirstPathInSticker());
            sb.append(str2);
            sb.append(str);
            arrayList.add(StringBuilderCache.release(sb));
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        T t2 = this.LIZ.LIZ;
        if (t2 != 0) {
            assetType = ((UIAnnotationAssetUIMore) t2).getAssetType();
        } else {
            assetType = UIAnnotationAssetType.UIAnnotationAssetType_Unknown;
        }
        return Pair.create(UIAnnotationChangedTypeUtils.fromAssetType(assetType), strArr);
    }

    @Override // X.C1FDZ
    public final Pair<UIAnnotationChangedType, Object> LIZJ() {
        String[] strArr;
        UIAnnotationAssetType assetType;
        T t2 = this.LIZ;
        if (t2 != 0) {
            String[] strArrLIZIZ = ((C1FDN) t2).LIZIZ();
            T t3 = this.LIZ.LIZ;
            if (t3 != 0) {
                EEStdStringVector originalValue = ((UIAnnotationAssetUIMore) t3).getOriginalValue();
                strArr = new String[originalValue.size()];
                originalValue.toArray(strArr);
            } else {
                strArr = new String[0];
            }
            if (!Arrays.equals(strArrLIZIZ, strArr)) {
                ArrayList arrayList = new ArrayList(((C1FDN) this.LIZ).LIZIZ().length);
                for (String str : ((C1FDN) this.LIZ).LIZIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZJ);
                    String str2 = C21759719z6.LIZ;
                    sb.append(str2);
                    sb.append(EffectEditorJni.kUIAnnotationAssetFirstPathInSticker());
                    sb.append(str2);
                    sb.append(str);
                    arrayList.add(StringBuilderCache.release(sb));
                }
                String[] strArr2 = new String[arrayList.size()];
                arrayList.toArray(strArr2);
                T t4 = this.LIZ.LIZ;
                if (t4 != 0) {
                    assetType = ((UIAnnotationAssetUIMore) t4).getAssetType();
                } else {
                    assetType = UIAnnotationAssetType.UIAnnotationAssetType_Unknown;
                }
                return Pair.create(UIAnnotationChangedTypeUtils.fromAssetType(assetType), strArr2);
            }
            return null;
        }
        return null;
    }

    public C1FDX(UIAnnotationAsset uIAnnotationAsset, C2307341FDd c2307341FDd) {
        super(uIAnnotationAsset, c2307341FDd);
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
        if (uIAnnotationAsset == null) {
            return;
        }
        final UIAnnotationAssetUIMore uIAnnotationAssetUIMoreDynamicCast = UIAnnotationAssetUIMore.dynamicCast(uIAnnotationAsset.getUIMore());
        this.LIZ = new C1FDN(uIAnnotationAssetUIMoreDynamicCast) { // from class: X.1FDQ
        };
    }
}
