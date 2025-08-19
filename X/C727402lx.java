package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.contact.awemepaas_adapt.douyin.ContactUploadFlavorServiceImpl;
import com.ss.android.ugc.aweme.contact.awemepaas_adapt.service.IContactUploadFlavorService;

/* renamed from: X.02lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C727402lx implements IContactUploadFlavorService {
    public static final C727402lx LIZIZ = new C727402lx();
    public final /* synthetic */ IContactUploadFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.contact.awemepaas_adapt.service.IContactUploadFlavorService
    public final boolean forbidShowContactUpLoadBindDialog() {
        return this.LIZ.forbidShowContactUpLoadBindDialog();
    }

    public C727402lx() {
        IContactUploadFlavorService iContactUploadFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IContactUploadFlavorService.class, false);
        if (serviceFromMap != null) {
            iContactUploadFlavorServiceLIZ = (IContactUploadFlavorService) serviceFromMap;
        } else {
            iContactUploadFlavorServiceLIZ = ContactUploadFlavorServiceImpl.LIZ();
        }
        this.LIZ = iContactUploadFlavorServiceLIZ;
    }
}
