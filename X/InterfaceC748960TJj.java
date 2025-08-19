package X;

import com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.0TJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC748960TJj extends IPrivacyPermissionPublishBaseService {
    void LIZIZ(String str, boolean z);

    boolean LIZJ(String str);

    void LIZLLL(C1FTD c1ftd, Integer num, Integer num2, String str);

    void LJFF(C1FTD c1ftd, Integer num, Integer num2, String str);

    boolean LJII(C745360T5n c745360T5n, EditPermissionModel editPermissionModel);

    void LJIIJ(QuickStoryModel quickStoryModel, EditPermissionModel editPermissionModel, String str, String str2);

    boolean LJIIJJI(EditPermissionModel editPermissionModel, PermissionModel permissionModel, C1FTD c1ftd);

    int LJIIL();

    void LJIILIIL(String str);

    boolean LJIILL(C745360T5n c745360T5n, List<User> list, List<User> list2);

    void LJIILLIIL(C745360T5n c745360T5n, LinkedHashMap linkedHashMap, QuickStoryModel quickStoryModel, EditPermissionModel editPermissionModel, boolean z, String str);

    boolean LJIJJ(Integer num);

    boolean LJIJJLI(QuickStoryModel quickStoryModel, QuickStoryModel quickStoryModel2, C1FTD c1ftd);

    String LJIL();

    void LJJ(C1FTD c1ftd, PermissionModel permissionModel);

    boolean LJJIFFI(C745360T5n c745360T5n, int i, int i2);

    void LJJII(C1FTD c1ftd, PermissionModel permissionModel);

    PublishCallback getPublishCallback();
}
