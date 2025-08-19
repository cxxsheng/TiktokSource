package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0KXU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KXU extends XBaseParamModel {
    public static final /* synthetic */ int LJIIJ = 0;
    public List<String> LIZ;
    public String LIZIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public int LIZJ = 1;
    public String LJFF = "";

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mediaTypes", "sourceType", "maxCount", "compressImage", "saveToPhotoAlbum", "cameraType", "needBinaryData", "compressWidth", "compressHeight", "isNeedCut", "cropRatioWidth", "cropRatioHeight", "needBase64Data"});
    }
}
