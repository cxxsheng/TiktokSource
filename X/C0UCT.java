package X;

import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateAuthor;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateAuthorURL;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCT, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UCT implements InterfaceC1373650lk0 {
    public final CKGenericTemplateModel LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public List<? extends NPDynamicSlotInfo> LJFF;
    public boolean LJI;

    @Override // X.InterfaceC1373650lk0
    public final void LJ() {
        this.LIZJ = true;
    }

    @Override // X.InterfaceC1373650lk0
    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1373650lk0
    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1373650lk0
    public final boolean LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC1373650lk0
    public final boolean LJIIIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1373650lk0
    public final String LJI() {
        return C0U83.LJIIIIZZ(this.LIZ);
    }

    @Override // X.InterfaceC1373650lk0
    public final long getSubType() {
        return this.LIZ.getSub_type();
    }

    @Override // X.InterfaceC1373650lk0
    public final long getType() {
        return this.LIZ.getType();
    }

    @Override // X.InterfaceC1373650lk0
    public final String getId() {
        String template_id = this.LIZ.getTemplate_id();
        if (template_id == null) {
            return "";
        }
        return template_id;
    }

    @Override // X.InterfaceC1373650lk0
    public final String getName() {
        String title = this.LIZ.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    @Override // X.InterfaceC1373650lk0
    public final String getRequestId() {
        String req_id = this.LIZ.getReq_id();
        if (req_id == null) {
            return "";
        }
        return req_id;
    }

    @Override // X.InterfaceC1373650lk0
    public final String LJIIIIZZ() {
        CKGenericTemplateAuthorURL url_struct;
        List<String> url_list;
        String str;
        CKGenericTemplateAuthor author_info = this.LIZ.getAuthor_info();
        if (author_info == null || (url_struct = author_info.getUrl_struct()) == null || (url_list = url_struct.getUrl_list()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list)) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1373650lk0
    public final String getAuthorName() {
        String name;
        CKGenericTemplateAuthor author_info = this.LIZ.getAuthor_info();
        if (author_info == null || (name = author_info.getName()) == null) {
            return "";
        }
        return name;
    }

    @Override // X.InterfaceC1373650lk0
    public final String getCoverUrl() {
        CKGenericTemplateCover cKGenericTemplateCover;
        String url;
        HashMap<String, CKGenericTemplateCover> cover_map = this.LIZ.getCover_map();
        if (cover_map == null || (cKGenericTemplateCover = cover_map.get("cover")) == null || (url = cKGenericTemplateCover.getUrl()) == null) {
            return "";
        }
        return url;
    }

    @Override // X.InterfaceC1373650lk0
    public final void LIZ(boolean z) {
        this.LIZIZ = z;
    }

    @Override // X.InterfaceC1373650lk0
    public final void LJFF(boolean z) {
        this.LJ = z;
    }

    @Override // X.InterfaceC1373650lk0
    public final void LJII(boolean z) {
        this.LIZLLL = z;
    }

    public C0UCT(CKGenericTemplateModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
