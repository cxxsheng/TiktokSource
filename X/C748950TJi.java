package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748950TJi implements InterfaceC748960TJj {
    public static final C748950TJi LIZIZ = new C748950TJi();
    public final /* synthetic */ InterfaceC748960TJj LIZ = AnonymousClass1164.LIZIZ.LIZJ();

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LIZ(C1FTD trackInfo, EditPermissionModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LIZ(trackInfo, model, diffExcludeUserList);
    }

    @Override // X.InterfaceC748960TJj
    public final void LIZIZ(String creationId, boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ.LIZIZ(creationId, z);
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LIZJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return this.LIZ.LIZJ(creationId);
    }

    @Override // X.InterfaceC748960TJj
    public final void LIZLLL(C1FTD trackInfo, Integer num, Integer num2, String str) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        this.LIZ.LIZLLL(trackInfo, num, num2, str);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJ(int i, C1FTD trackInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJ(i, trackInfo, model);
    }

    @Override // X.InterfaceC748960TJj
    public final void LJFF(C1FTD trackInfo, Integer num, Integer num2, String str) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        this.LIZ.LJFF(trackInfo, num, num2, str);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final int LJI(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJI(consumerInfo, model);
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LJII(C745360T5n consumerInfo, EditPermissionModel editPermissionModel) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return this.LIZ.LJII(consumerInfo, editPermissionModel);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<User> LJIIIIZZ(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJIIIIZZ(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List LJIIIZ(C745360T5n consumerInfo, EditPermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJIIIZ(consumerInfo, model);
    }

    @Override // X.InterfaceC748960TJj
    public final void LJIIJ(QuickStoryModel quickStoryModel, EditPermissionModel editPermissionModel, String str, String creationId) {
        Intrinsics.checkNotNullParameter(quickStoryModel, "quickStoryModel");
        Intrinsics.checkNotNullParameter(editPermissionModel, "editPermissionModel");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ.LJIIJ(quickStoryModel, editPermissionModel, str, creationId);
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LJIIJJI(EditPermissionModel editPermissionModel, PermissionModel permissionModel, C1FTD trackInfo) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        return this.LIZ.LJIIJJI(editPermissionModel, permissionModel, trackInfo);
    }

    @Override // X.InterfaceC748960TJj
    public final int LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // X.InterfaceC748960TJj
    public final void LJIILIIL(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ.LJIILIIL(creationId);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJIILJJIL(int i, C1FTD trackInfo, PermissionModel originModel, List diffExcludeUserList, List diffPartSeeUserList, List diffDontShareUidList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(diffPartSeeUserList, "diffPartSeeUserList");
        Intrinsics.checkNotNullParameter(diffDontShareUidList, "diffDontShareUidList");
        Intrinsics.checkNotNullParameter(originModel, "originModel");
        this.LIZ.LJIILJJIL(i, trackInfo, originModel, diffExcludeUserList, diffPartSeeUserList, diffDontShareUidList);
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LJIILL(C745360T5n consumerInfo, List<User> list, List<User> list2) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return this.LIZ.LJIILL(consumerInfo, list, list2);
    }

    @Override // X.InterfaceC748960TJj
    public final void LJIILLIIL(C745360T5n consumerInfo, LinkedHashMap fieldMap, QuickStoryModel quickStoryModel, EditPermissionModel permissionModel, boolean z, String str) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        Intrinsics.checkNotNullParameter(quickStoryModel, "quickStoryModel");
        Intrinsics.checkNotNullParameter(permissionModel, "permissionModel");
        this.LIZ.LJIILLIIL(consumerInfo, fieldMap, quickStoryModel, permissionModel, z, str);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final Integer LJIIZILJ(C745360T5n consumerInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJIIZILJ(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJIJ(C1FTD trackInfo, PermissionModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJIJ(trackInfo, model, diffExcludeUserList);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<User> LJIJI(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJIJI(consumerInfo, model);
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LJIJJ(Integer num) {
        return this.LIZ.LJIJJ(num);
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LJIJJLI(QuickStoryModel quickStoryModel, QuickStoryModel quickStoryModel2, C1FTD trackInfo) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        return this.LIZ.LJIJJLI(quickStoryModel, quickStoryModel2, trackInfo);
    }

    @Override // X.InterfaceC748960TJj
    public final String LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // X.InterfaceC748960TJj
    public final void LJJ(C1FTD trackInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJJ(trackInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJI(int i, C1FTD trackInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJJI(i, trackInfo, model);
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LJJIFFI(C745360T5n consumerInfo, int i, int i2) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return this.LIZ.LJJIFFI(consumerInfo, i, i2);
    }

    @Override // X.InterfaceC748960TJj
    public final void LJJII(C1FTD trackInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJJII(trackInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIII(C1FTD trackInfo, QuickStoryModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJJIII(trackInfo, model, diffExcludeUserList);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<String> LJJIIJ(C745360T5n consumerInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJJIIJ(consumerInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIIJZLJL(C1FTD trackInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJJIIJZLJL(trackInfo, model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIIZ(C1FTD trackInfo, EditPermissionModel model, List diffPartSeeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffPartSeeUserList, "diffPartSeeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJJIIZ(trackInfo, model, diffPartSeeUserList);
    }

    @Override // X.InterfaceC748960TJj
    public final PublishCallback getPublishCallback() {
        return this.LIZ.getPublishCallback();
    }
}
