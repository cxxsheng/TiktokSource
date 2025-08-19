package Y;

import X.C1FDX;
import X.C1FDY;
import X.C1FE2;
import X.C21759719z6;
import X.C2307541FDx;
import X.C2307551FDy;
import X.C2307561FDz;
import X.C287380B8b;
import X.C442620HHd;
import android.graphics.Bitmap;
import com.bytedance.ies.effecteditor.swig.EEStdStringVector;
import com.bytedance.ies.effecteditor.swig.EffectEditorJni;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAsset;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetUIMore;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.ies.effecteditor.swig.UIAnnotationUpdateType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.UUID;

/* loaded from: classes47.dex */
public class ARunnableS43S0400000_50 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$5(ARunnableS43S0400000_50 aRunnableS43S0400000_50) {
        C1FDY c1fdy = (C1FDY) aRunnableS43S0400000_50.l0;
        Object obj = aRunnableS43S0400000_50.l1;
        UIAnnotationUpdateType uIAnnotationUpdateType = (UIAnnotationUpdateType) aRunnableS43S0400000_50.l2;
        C1FE2 c1fe2 = (C1FE2) aRunnableS43S0400000_50.l3;
        c1fdy.getClass();
        if (obj instanceof String) {
            C2307561FDz.LIZ();
            ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS22S1300000_50(c1fdy, uIAnnotationUpdateType, (String) obj, c1fe2, 1));
            C2307561FDz.LIZIZ();
        } else {
            C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_UpdateValueFault);
            C2307561FDz.LIZIZ();
        }
    }

    public static final void run$3(ARunnableS43S0400000_50 aRunnableS43S0400000_50) {
        String callbackType;
        C1FDX c1fdx = (C1FDX) aRunnableS43S0400000_50.l0;
        String[] strArr = (String[]) aRunnableS43S0400000_50.l1;
        UIAnnotationUpdateType uIAnnotationUpdateType = (UIAnnotationUpdateType) aRunnableS43S0400000_50.l2;
        C1FE2 c1fe2 = (C1FE2) aRunnableS43S0400000_50.l3;
        U u = c1fdx.LIZIZ;
        if (u != 0) {
            callbackType = ((UIAnnotationAsset) u).getCallbackType();
        } else {
            callbackType = "";
        }
        if (EffectEditorJni.kUIAnnotationCallbackTypeVlExtra().equals(callbackType)) {
            if (strArr.length > 0) {
                String str = strArr[0];
                C2307561FDz.LIZ();
                ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS47S1200000_50(c1fdx, str, c1fe2, 5));
                C2307561FDz.LIZIZ();
                return;
            }
            C2307541FDx.LIZIZ(c1fe2);
            C2307561FDz.LIZIZ();
            return;
        }
        C2307561FDz.LIZ();
        ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS43S0400000_50(c1fe2, c1fdx, uIAnnotationUpdateType, strArr, 4));
        C2307561FDz.LIZIZ();
    }

    public static final void run$0(ARunnableS43S0400000_50 aRunnableS43S0400000_50) {
        EEStdStringVector eEStdStringVector;
        C1FDX c1fdx = (C1FDX) aRunnableS43S0400000_50.l0;
        Object obj = aRunnableS43S0400000_50.l1;
        UIAnnotationUpdateType uIAnnotationUpdateType = (UIAnnotationUpdateType) aRunnableS43S0400000_50.l2;
        C1FE2 c1fe2 = (C1FE2) aRunnableS43S0400000_50.l3;
        c1fdx.getClass();
        if (obj instanceof Object[]) {
            if (((Object[]) obj).length > 0) {
                if (obj instanceof Bitmap[]) {
                    C2307561FDz.LIZ();
                    ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS43S0400000_50(c1fdx, (Bitmap[]) obj, c1fe2, uIAnnotationUpdateType, 1));
                } else if (obj instanceof C287380B8b[]) {
                    C2307561FDz.LIZ();
                    ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS43S0400000_50(c1fdx, (C287380B8b[]) obj, c1fe2, uIAnnotationUpdateType, 2));
                } else if (obj instanceof String[]) {
                    C2307561FDz.LIZ();
                    ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS43S0400000_50(c1fe2, c1fdx, uIAnnotationUpdateType, (String[]) obj, 3));
                } else {
                    C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_UpdateValueFault);
                }
            } else {
                U u = c1fdx.LIZIZ;
                if (u != 0) {
                    UIAnnotationAssetUIMore uIAnnotationAssetUIMoreDynamicCast = UIAnnotationAssetUIMore.dynamicCast(u.getUIMore());
                    U u2 = c1fdx.LIZIZ;
                    if (uIAnnotationAssetUIMoreDynamicCast != null) {
                        eEStdStringVector = uIAnnotationAssetUIMoreDynamicCast.getLastValue();
                    } else {
                        eEStdStringVector = new EEStdStringVector();
                    }
                    u2.updateValue(eEStdStringVector, uIAnnotationUpdateType, new C2307551FDy(c1fe2));
                } else {
                    C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_NullPtr);
                }
            }
        } else {
            C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_UpdateValueFault);
        }
        C2307561FDz.LIZIZ();
    }

    public static final void run$1(ARunnableS43S0400000_50 aRunnableS43S0400000_50) {
        C1FDX c1fdx = (C1FDX) aRunnableS43S0400000_50.l0;
        Bitmap[] bitmapArr = (Bitmap[]) aRunnableS43S0400000_50.l1;
        C1FE2 c1fe2 = (C1FE2) aRunnableS43S0400000_50.l2;
        UIAnnotationUpdateType uIAnnotationUpdateType = (UIAnnotationUpdateType) aRunnableS43S0400000_50.l3;
        c1fdx.getClass();
        ArrayList arrayList = new ArrayList(bitmapArr.length);
        for (Bitmap bitmap : bitmapArr) {
            String strLIZIZ = C442620HHd.LIZIZ(bitmap);
            if (strLIZIZ == null) {
                strLIZIZ = UUID.randomUUID().toString();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append(".png");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1fdx.LJ);
            String str = C21759719z6.LIZ;
            sb2.append(str);
            sb2.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c1fdx.LIZLLL);
            sb3.append(str);
            sb3.append(strRelease);
            if (C21759719z6.LJ(bitmap, Bitmap.CompressFormat.PNG, StringBuilderCache.release(sb3))) {
                arrayList.add(strRelease2);
            } else {
                C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_AssetsSaveFailed);
                C2307561FDz.LIZIZ();
                return;
            }
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        U u = c1fdx.LIZIZ;
        if (u != 0) {
            u.updateValue(new EEStdStringVector(strArr), uIAnnotationUpdateType, new C2307551FDy(c1fe2));
        } else {
            C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_NullPtr);
        }
        C2307561FDz.LIZIZ();
    }

    public static final void run$2(ARunnableS43S0400000_50 aRunnableS43S0400000_50) {
        C1FDX c1fdx = (C1FDX) aRunnableS43S0400000_50.l0;
        C287380B8b[] c287380B8bArr = (C287380B8b[]) aRunnableS43S0400000_50.l1;
        C1FE2 c1fe2 = (C1FE2) aRunnableS43S0400000_50.l2;
        UIAnnotationUpdateType uIAnnotationUpdateType = (UIAnnotationUpdateType) aRunnableS43S0400000_50.l3;
        c1fdx.getClass();
        ArrayList arrayList = new ArrayList(c287380B8bArr.length);
        for (C287380B8b c287380B8b : c287380B8bArr) {
            c287380B8b.getClass();
            String strLIZIZ = C442620HHd.LIZIZ(null);
            if (strLIZIZ == null) {
                strLIZIZ = UUID.randomUUID().toString();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append(".png");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1fdx.LJ);
            String str = C21759719z6.LIZ;
            sb2.append(str);
            sb2.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c1fdx.LIZLLL);
            sb3.append(str);
            sb3.append(strRelease);
            if (C21759719z6.LJ(null, Bitmap.CompressFormat.PNG, StringBuilderCache.release(sb3))) {
                arrayList.add(strRelease2);
            } else {
                C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_AssetsSaveFailed);
                C2307561FDz.LIZIZ();
                return;
            }
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        U u = c1fdx.LIZIZ;
        if (u != 0) {
            u.updateValue(new EEStdStringVector(strArr), uIAnnotationUpdateType, new C2307551FDy(c1fe2));
        } else {
            C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_NullPtr);
        }
        C2307561FDz.LIZIZ();
    }

    public static final void run$4(ARunnableS43S0400000_50 aRunnableS43S0400000_50) {
        C1FDX c1fdx = (C1FDX) aRunnableS43S0400000_50.l0;
        String[] strArr = (String[]) aRunnableS43S0400000_50.l1;
        C1FE2 c1fe2 = (C1FE2) aRunnableS43S0400000_50.l2;
        UIAnnotationUpdateType uIAnnotationUpdateType = (UIAnnotationUpdateType) aRunnableS43S0400000_50.l3;
        c1fdx.getClass();
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            String strSubstring = str.substring(str.lastIndexOf(".") + 1);
            String strLIZJ = C442620HHd.LIZJ(str);
            if (strLIZJ == null) {
                strLIZJ = UUID.randomUUID().toString();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZJ);
            sb.append(".");
            sb.append(strSubstring);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1fdx.LJ);
            String str2 = C21759719z6.LIZ;
            sb2.append(str2);
            sb2.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c1fdx.LIZLLL);
            sb3.append(str2);
            sb3.append(strRelease);
            if (C21759719z6.LIZ(str, StringBuilderCache.release(sb3))) {
                arrayList.add(strRelease2);
            } else {
                C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_AssetsSaveFailed);
                C2307561FDz.LIZIZ();
                return;
            }
        }
        String[] strArr2 = new String[arrayList.size()];
        arrayList.toArray(strArr2);
        U u = c1fdx.LIZIZ;
        if (u != 0) {
            u.updateValue(new EEStdStringVector(strArr2), uIAnnotationUpdateType, new C2307551FDy(c1fe2));
        } else {
            C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_NullPtr);
        }
        C2307561FDz.LIZIZ();
    }

    public ARunnableS43S0400000_50(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }

    public ARunnableS43S0400000_50(C1FE2 c1fe2, C1FDX c1fdx, UIAnnotationUpdateType uIAnnotationUpdateType, String[] strArr, int i) {
        this.$t = i;
        if (3 - i != 0) {
            this.l0 = c1fdx;
            this.l1 = strArr;
            this.l2 = c1fe2;
            this.l3 = uIAnnotationUpdateType;
            return;
        }
        this.l0 = c1fdx;
        this.l1 = strArr;
        this.l2 = uIAnnotationUpdateType;
        this.l3 = c1fe2;
    }
}
