package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;

/* renamed from: X.14FT, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14FT {
    public String LIZ = "";
    public final /* synthetic */ CommonFeedTagManager LIZIZ;

    public final TemplateTagView LIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        TagLayout tagLayoutLJJJJZ = ((C2253651D2q) this.LIZIZ.LIZ).LJJJJZ();
        if (tagLayoutLJJJJZ != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tagLayoutLJJJJZ, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TemplateTagView)) {
            return null;
        }
        return (TemplateTagView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    public final boolean LIZIZ() {
        TemplateTagView templateTagViewLIZ = LIZ();
        if (templateTagViewLIZ == null) {
            return false;
        }
        ViewGroup viewGroupLIZ = C2146908Mm.LIZ(templateTagViewLIZ);
        if (templateTagViewLIZ.getVisibility() != 0) {
            return false;
        }
        if (viewGroupLIZ != null && viewGroupLIZ.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public C14FT(CommonFeedTagManager commonFeedTagManager) {
        this.LIZIZ = commonFeedTagManager;
    }
}
