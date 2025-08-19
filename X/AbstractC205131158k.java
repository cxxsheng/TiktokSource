package X;

import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.Map;

/* renamed from: X.158k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC205131158k extends AbstractC1859580yNl {

    @SerializedName("notice_content")
    public final BaseNotice r;

    @Override // X.AbstractC1859050yMu
    public final int LJJ() {
        return 27;
    }

    public abstract void LJJJLZIJ();

    public final BaseNotice LJJLI() {
        return this.r;
    }

    public AbstractC205131158k() {
        this(0, null);
    }

    @Override // X.AbstractC1859050yMu
    public IAction LIZ() {
        return new IAction() { // from class: X.158j
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map<String, String> map) {
                if (i != 1 && i != 2) {
                    return;
                }
                this.LIZ.LJJJLZIJ();
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://notification");
                smartRouteBuildRoute.withParam("from_where", this.LIZ.LJJJJZ());
                smartRouteBuildRoute.withParam("unRead_message_count", this.LIZ.LJJII());
                smartRouteBuildRoute.open();
            }
        };
    }

    @Override // X.AbstractC1859050yMu
    public void LJJIIZ() {
        LJJJ("");
    }

    public AbstractC205131158k(int i, BaseNotice baseNotice) {
        super(i);
        this.r = baseNotice;
    }
}
