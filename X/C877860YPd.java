package X;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877860YPd implements InterfaceC877910YPi {
    public static int LIZIZ;
    public final Context LIZ;

    @Override // X.InterfaceC877910YPi
    public final int LJ() {
        return R.layout.__res_0x7f0d3157;
    }

    @Override // X.InterfaceC877910YPi
    public final int getItemHeight() {
        return -1;
    }

    @Override // X.InterfaceC877910YPi
    public final int getItemWidth() {
        return LIZIZ;
    }

    @Override // X.InterfaceC877910YPi
    public final int LIZLLL() {
        return (int) UIUtils.dip2Px(this.LIZ, 56.0f);
    }

    @Override // X.InterfaceC877910YPi
    public final RecyclerView.LayoutManager getLayoutManager() {
        return new LinearLayoutManager(this.LIZ, 0, false);
    }

    static {
        LIZIZ = (int) ((UIUtils.getScreenWidth(r1.getApplicationContext()) - (UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 15.0f) * 2)) / 3);
    }

    public C877860YPd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
