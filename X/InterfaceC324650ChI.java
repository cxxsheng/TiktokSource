package X;

import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import java.util.Map;

/* renamed from: X.0ChI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC324650ChI {
    void notifyGallerySkuPreviewChange(String str);

    void rebindGallerySlice(String str);

    void refreshGallery(GalleryVO galleryVO);

    void refreshGalleryFindSameSchema(Map<Integer, String> map);

    void trySelectGalleryItem(int i, String str);
}
