package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.CommentPermissionMemoryExperiment;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TD8, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TD8 implements C0TD9 {
    public static final C0TD8 LIZ = new C0TD8();

    @Override // X.C0TD9
    public final List<C0TFA> LIZIZ(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList = new ArrayList(3);
        String string = C2317371Fga.LIZ.getString(R.string.open_duet_permission);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new C0TFA(0, string, z, false));
        String string2 = C2317371Fga.LIZ.getString(R.string.__res_0x7f1164b2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (i == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList.add(new C0TFA(3, string2, z2, false));
        String string3 = C2317371Fga.LIZ.getString(R.string.__res_0x7f11b5d8);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        arrayList.add(new C0TFA(1, string3, z3, false));
        return arrayList;
    }

    @JvmStatic
    public static final void LIZJ(BaseShortVideoContext model) {
        List arrayList;
        List listFilterNotNull;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!model.fromDraft()) {
            C0GES c0ges = C0GES.LIZ;
            boolean zLJII = C0GES.LJII();
            List listLJI = C0GES.LJI();
            EditPermissionModel editPermissionModel = model.getEditPermissionModel();
            Keva keva = C0GES.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0GES.LJIIIIZZ());
            sb.append("single_allow_recommend_setting");
            boolean z = true;
            editPermissionModel.setAllowRecommend(!keva.getBoolean(StringBuilderCache.release(sb), true) ? 1 : 0);
            C1FTD c1ftd = new C1FTD(AwemePermissionModifierTag.OLD_SAVE_PRIVACY_SETTINGS, C0TDB.LJIILIIL(model).LIZ, null);
            if (!zLJII && !PrivacyPermissionService.LIZIZ.LJIILIIL(Integer.valueOf(model.getPrivateType()))) {
                z = false;
            }
            if (CollectionUtils.isEmpty(listLJI) && z) {
                C747830TFa.LIZ(0);
                EditPermissionModel editPermissionModel2 = model.getEditPermissionModel();
                if (editPermissionModel2 != null) {
                    C0TDB.LJIIL(c1ftd, editPermissionModel2);
                }
                c0ges.LIZJ(false);
                return;
            }
            if (zLJII) {
                EditPermissionModel editPermissionModel3 = model.getEditPermissionModel();
                Intrinsics.checkNotNullExpressionValue(editPermissionModel3, "getEditPermissionModel(...)");
                C748930TJg.LJIIJ(3, c1ftd, editPermissionModel3);
            }
            EditPermissionModel editPermissionModel4 = model.getEditPermissionModel();
            Intrinsics.checkNotNullExpressionValue(editPermissionModel4, "getEditPermissionModel(...)");
            C747830TFa.LIZIZ(editPermissionModel4, C0TDB.LJIILIIL(model).LIZ);
            EditPermissionModel editPermissionModel5 = model.getEditPermissionModel();
            Intrinsics.checkNotNullExpressionValue(editPermissionModel5, "getEditPermissionModel(...)");
            if (listLJI == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLJI)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull)) == null) {
                arrayList = new ArrayList();
            }
            C748930TJg.LJII(c1ftd, editPermissionModel5, arrayList);
            if (CommentPermissionMemoryExperiment.LIZ()) {
                EditPermissionModel editPermissionModel6 = model.getEditPermissionModel();
                C748050TFw c748050TFw = C748050TFw.LIZ;
                String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
                Keva keva2 = C748050TFw.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("COMMENT_PERMISSION-");
                sb2.append(currentUserID);
                editPermissionModel6.setCommentPermissionStatus(keva2.getInt(StringBuilderCache.release(sb2), 0));
                return;
            }
            model.getEditPermissionModel().setCommentPermissionStatus(0);
        }
    }

    @Override // X.C0TD9
    public final List<C0TFA> LIZ(int i, boolean z) {
        boolean z2;
        boolean z3;
        ArrayList arrayList = new ArrayList(3);
        String string = C2317371Fga.LIZ.getString(R.string.__res_0x7f11b8e6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        boolean z4 = true;
        if (i == 102) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList.add(new C0TFA(102, string, z2, z));
        String string2 = C2317371Fga.LIZ.getString(R.string.__res_0x7f11b8e4);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (i == 145) {
            z3 = true;
        } else {
            z3 = false;
        }
        arrayList.add(new C0TFA(145, string2, z3, z));
        String string3 = C2317371Fga.LIZ.getString(R.string.__res_0x7f11b8e7);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (i != 140) {
            z4 = false;
        }
        arrayList.add(new C0TFA(140, string3, z4, z));
        return arrayList;
    }
}
