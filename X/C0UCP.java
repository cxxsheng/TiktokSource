package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCP, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UCP implements InterfaceC771000U6d {
    public final /* synthetic */ CKGenericTemplateModel LIZ;
    public final /* synthetic */ OneClickFilmSlideComponent LIZIZ;

    @Override // X.InterfaceC771000U6d
    public final void LIZIZ(GenericTemplate genericTemplate, TaskStatus taskStatus) {
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
    }

    @Override // X.InterfaceC771000U6d
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC771000U6d
    public final void LIZ(GenericTemplate model) {
        String template_id;
        Intrinsics.checkNotNullParameter(model, "model");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchMusicBeatTemplate music beat template fetch success, template id: ");
        CKGenericTemplateModel cKGenericTemplateModel = this.LIZ;
        if (cKGenericTemplateModel != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb.append(template_id);
        sb.append(" isMusicTemplateListFetched:");
        sb.append(this.LIZIZ.p2);
        ToolsLogUtil.e(c1098190eZi, StringBuilderCache.release(sb));
        OneClickFilmSlideComponent oneClickFilmSlideComponent = this.LIZIZ;
        oneClickFilmSlideComponent.b2 = true;
        oneClickFilmSlideComponent.g2 = false;
        if (!oneClickFilmSlideComponent.u2 && oneClickFilmSlideComponent.p2 && model.getGenericTemplateModel() != null) {
            OneClickFilmSlideComponent oneClickFilmSlideComponent2 = this.LIZIZ;
            CKGenericTemplateModel genericTemplateModel = model.getGenericTemplateModel();
            Intrinsics.checkNotNull(genericTemplateModel);
            C0UCT c0uct = new C0UCT(genericTemplateModel);
            oneClickFilmSlideComponent2.getClass();
            ToolsLogUtil.d(c1098190eZi, "prefetchMusicBeatTemplate autoApplyFirstOne");
            oneClickFilmSlideComponent2.bi1(C0UCR.LIZIZ(c0uct, "one_click_film"), 0, null);
        }
    }

    public C0UCP(CKGenericTemplateModel cKGenericTemplateModel, OneClickFilmSlideComponent oneClickFilmSlideComponent) {
        this.LIZ = cKGenericTemplateModel;
        this.LIZIZ = oneClickFilmSlideComponent;
    }

    @Override // X.InterfaceC771000U6d
    public final void LIZJ(float f, GenericTemplate model) {
        String template_id;
        Intrinsics.checkNotNullParameter(model, "model");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchMusicBeatTemplate music beat tempate fetch progress, template id: ");
        CKGenericTemplateModel cKGenericTemplateModel = this.LIZ;
        if (cKGenericTemplateModel != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb.append(template_id);
        sb.append(" progress:");
        sb.append(f);
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC771000U6d
    public final void LJ(String msg, GenericTemplate model) {
        String template_id;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchMusicBeatTemplate music beat tempate fetch Fail, template id: ");
        CKGenericTemplateModel cKGenericTemplateModel = this.LIZ;
        if (cKGenericTemplateModel != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb.append(template_id);
        sb.append(" msg:");
        sb.append(msg);
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        this.LIZIZ.g2 = false;
    }
}
