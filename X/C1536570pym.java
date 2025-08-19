package X;

import android.content.Context;
import android.view.Menu;
import android.view.View;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1536570pym extends BaseBulletService {
    public void LJJLIIIJLLLLLLLZ(Context context, C1534570pvY copyData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(copyData, "copyData");
        C1536570pym c1536570pym = (C1536570pym) ServiceCenter.Companion.instance().get(C1536570pym.class);
        if (c1536570pym != null) {
            c1536570pym.LJJLIIIJLLLLLLLZ(context, copyData);
        }
    }

    public void LJJLIIJ(Context context, C1430490nDg moreData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moreData, "moreData");
        C1536570pym c1536570pym = (C1536570pym) ServiceCenter.Companion.instance().get(C1536570pym.class);
        if (c1536570pym != null) {
            c1536570pym.LJJLIIJ(context, moreData);
        }
    }

    public void LJJLJLI(Context context, C1527100pjV reportData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reportData, "reportData");
        C1536570pym c1536570pym = (C1536570pym) ServiceCenter.Companion.instance().get(C1536570pym.class);
        if (c1536570pym != null) {
            c1536570pym.LJJLJLI(context, reportData);
        }
    }

    public void LJJLL(Context context, C1430450nDc searchData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        C1536570pym c1536570pym = (C1536570pym) ServiceCenter.Companion.instance().get(C1536570pym.class);
        if (c1536570pym != null) {
            c1536570pym.LJJLL(context, searchData);
        }
    }

    public View.OnLongClickListener LJJLIL(Context context, C0WR6 config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        C1536570pym c1536570pym = (C1536570pym) ServiceCenter.Companion.instance().get(C1536570pym.class);
        if (c1536570pym != null) {
            return c1536570pym.LJJLIL(context, config);
        }
        return null;
    }

    public List<C964960b6p> LJJLJ(Context context, Menu menu, C1430480nDf config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(config, "config");
        C1536570pym c1536570pym = (C1536570pym) ServiceCenter.Companion.instance().get(C1536570pym.class);
        if (c1536570pym != null) {
            return c1536570pym.LJJLJ(context, menu, config);
        }
        return null;
    }
}
