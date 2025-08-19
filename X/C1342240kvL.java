package X;

import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1342240kvL extends AbstractC1342250kvM<C04EG, C1342200kvH> {
    public final C04EG a;
    public C1342200kvH b;

    @Override // X.AbstractC1342250kvM
    public final C04EG LIZLLL() {
        return this.a;
    }

    public C1342240kvL(C04EG widgetView) {
        Intrinsics.checkNotNullParameter(widgetView, "widgetView");
        this.a = widgetView;
    }

    @Override // X.InterfaceC1342270kvO
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public void render(C1342200kvH data) {
        String title;
        String name;
        String name2;
        String title2;
        Intrinsics.checkNotNullParameter(data, "data");
        this.b = data;
        int i = data.LIZ;
        String str = "";
        if (i == 12) {
            C04EG c04eg = this.a;
            TemplateResponseItem templateResponseItemLIZLLL = data.LIZIZ.LIZLLL();
            if (templateResponseItemLIZLLL != null && (title2 = templateResponseItemLIZLLL.getTitle()) != null) {
                str = title2;
            } else {
                MvModel mvModelLIZIZ = data.LIZIZ.LIZIZ();
                if (mvModelLIZIZ != null && (name2 = mvModelLIZIZ.getName()) != null) {
                    str = name2;
                }
            }
            c04eg.setText(str);
            return;
        }
        if (i != 1 && i != 2 && i != 3 && i != 14) {
            C04EG c04eg2 = this.a;
            MvModel mvModelLIZIZ2 = data.LIZIZ.LIZIZ();
            if (mvModelLIZIZ2 != null && (name = mvModelLIZIZ2.getName()) != null) {
                str = name;
            }
            c04eg2.setText(str);
            return;
        }
        C04EG c04eg3 = this.a;
        TemplateResponseItem templateResponseItemLIZLLL2 = data.LIZIZ.LIZLLL();
        if (templateResponseItemLIZLLL2 != null && (title = templateResponseItemLIZLLL2.getTitle()) != null) {
            str = title;
        }
        c04eg3.setText(str);
    }
}
