package X;

import Y.ACListenerS41S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.070d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18340070d implements C070T, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.070W] */
    @Override // X.C070T
    public final C070W LIZJ() {
        return new C070V() { // from class: X.070W
            public final C18343070g LIZ = new C18343070g();

            @Override // X.C070V
            public final C18343070g getAdapter() {
                return this.LIZ;
            }

            @Override // X.C070V
            public final void LIZ(ACListenerS41S0100000_3 aCListenerS41S0100000_3) {
                this.LIZ.b = aCListenerS41S0100000_3;
            }

            @Override // X.C070V
            public final void setData(List<? extends IImageModel> imageModels) {
                Intrinsics.checkNotNullParameter(imageModels, "imageModels");
                C18343070g c18343070g = this.LIZ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageModels, 10));
                Iterator<T> it = imageModels.iterator();
                while (it.hasNext()) {
                    arrayList.add(ModelUtilsKt.LIZ(ImageModel.class, it.next()));
                }
                c18343070g.setData(arrayList);
            }
        };
    }

    @Override // X.C070T
    public final void LIZIZ(IBaseUser iBaseUser, boolean z) {
        if (iBaseUser != null && iBaseUser.getAdversaryUserStatus() == 3 && !z) {
            ToastUtil.centerToast(C18349070m.LIZ.getValue().LJ);
        }
    }

    @Override // X.C070T
    public final boolean LIZLLL(Integer num, String str) {
        if (num == null || num.intValue() != R.id.jey || str == null || !Intrinsics.areEqual("anchor_recommend", str)) {
            return false;
        }
        return true;
    }

    @Override // X.C070T
    public final void showPoiInfoDialogForAudience(Context context, String str, String str2, String str3) {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            iHostBusiness.showPoiInfoDialogForAudience(context, str, str2, str3);
        }
    }

    @Override // X.C070T
    public final void showManagePoiDialog(Context context, boolean z, long j, DialogInterface.OnDismissListener onDismissListener) {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            iHostBusiness.showManagePoiDialog(context, true, j, null);
        }
    }

    @Override // X.C070T
    public final C18341070e LIZ(Activity activity, String str, String str2, IBaseUser iBaseUser, long j, boolean z) {
        return new C18341070e(str, str2, iBaseUser, j, z);
    }
}
