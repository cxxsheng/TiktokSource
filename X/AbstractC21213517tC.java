package X;

import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.resources.ResourceH265Model;
import com.bytedance.android.live.core.resources.ResourceH265SuperModel;
import com.bytedance.android.live.core.resources.ResourceModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17tC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21213517tC implements InterfaceC21213017t7 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(346));
    public final InterfaceC21214317tK LIZIZ = C21201217rD.LIZJ();

    public static boolean LJI(IAssetsModel iAssetsModel) {
        String md5;
        ResourceModel resourceModel;
        List<String> listLIZ;
        if (iAssetsModel == null || (md5 = iAssetsModel.getMD5()) == null || md5.length() == 0 || (resourceModel = iAssetsModel.getResourceModel()) == null || (listLIZ = C17P7.LIZ(resourceModel)) == null || listLIZ.isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean LJII(IAssetsModel iAssetsModel) {
        ResourceH265Model h265ResourceModel;
        String md5;
        ResourceModel resourceModel;
        List<String> listLIZ;
        if (iAssetsModel == null || (h265ResourceModel = iAssetsModel.getH265ResourceModel()) == null || (md5 = h265ResourceModel.getMd5()) == null || md5.length() == 0 || (resourceModel = h265ResourceModel.getResourceModel()) == null || (listLIZ = C17P7.LIZ(resourceModel)) == null || listLIZ.isEmpty()) {
            return false;
        }
        return true;
    }

    public final C21128817fX LIZLLL(IAssetsModel iAssetsModel, int i) {
        ResourceModel resourceModel;
        List<String> listLIZ;
        String[] strArr;
        if (!LJI(iAssetsModel) || iAssetsModel == null || (resourceModel = iAssetsModel.getResourceModel()) == null || (listLIZ = C17P7.LIZ(resourceModel)) == null || (strArr = (String[]) listLIZ.toArray(new String[0])) == null || iAssetsModel == null || iAssetsModel.getMD5() == null) {
            return null;
        }
        long id = iAssetsModel.getId();
        String md5 = iAssetsModel.getMD5();
        Intrinsics.checkNotNull(md5);
        return new C21128817fX(id, strArr, md5, i, (C21128117fQ) this.LIZ.getValue());
    }

    public final C21214117tI LJ(IAssetsModel iAssetsModel, int i) {
        ResourceH265Model h265ResourceModel;
        String md5;
        ResourceModel resourceModel;
        List<String> listLIZ;
        ResourceModel resourceModel2;
        List<String> listLIZ2;
        String[] strArr;
        if (iAssetsModel != null && (h265ResourceModel = iAssetsModel.getH265ResourceModel()) != null && (md5 = h265ResourceModel.getMd5()) != null && md5.length() != 0 && (resourceModel = h265ResourceModel.getResourceModel()) != null && (listLIZ = C17P7.LIZ(resourceModel)) != null && !listLIZ.isEmpty() && (resourceModel2 = h265ResourceModel.getResourceModel()) != null && (listLIZ2 = C17P7.LIZ(resourceModel2)) != null && (strArr = (String[]) listLIZ2.toArray(new String[0])) != null) {
            return new C21214117tI(iAssetsModel.getId(), strArr, h265ResourceModel.getMd5(), h265ResourceModel.getTtmd5(), i, (C21128117fQ) this.LIZ.getValue());
        }
        return null;
    }

    public final C21128817fX LJFF(IAssetsModel iAssetsModel, int i) {
        ResourceH265SuperModel h265SuperResourceModel;
        String md5;
        ResourceModel resourceModel;
        List<String> listLIZ;
        ResourceModel resourceModel2;
        List<String> listLIZ2;
        String[] strArr;
        if (iAssetsModel != null && (h265SuperResourceModel = iAssetsModel.getH265SuperResourceModel()) != null && (md5 = h265SuperResourceModel.getMd5()) != null && md5.length() != 0 && (resourceModel = h265SuperResourceModel.getResourceModel()) != null && (listLIZ = C17P7.LIZ(resourceModel)) != null && !listLIZ.isEmpty() && (resourceModel2 = h265SuperResourceModel.getResourceModel()) != null && (listLIZ2 = C17P7.LIZ(resourceModel2)) != null && (strArr = (String[]) listLIZ2.toArray(new String[0])) != null) {
            return new C21128817fX(iAssetsModel.getId(), strArr, h265SuperResourceModel.getMd5(), i, (C21128117fQ) this.LIZ.getValue());
        }
        return null;
    }
}
