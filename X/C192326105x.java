package X;

import Y.ACListenerS50S0200000_38;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorIcon;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192326105x extends C106T<AnchorCell, C192327105y> {
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C192326105x(C106W c106w, String fragmentType) {
        super(c106w);
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        this.d = fragmentType;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1dad, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C192327105y(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
        String str;
        ArrayList<String> arrayListLIZIZ;
        C192327105y holder = (C192327105y) viewHolder;
        AnchorCell cell = (AnchorCell) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(cell, "cell");
        holder.getClass();
        AnchorIcon anchorIconLIZ = cell.LIZ();
        if (anchorIconLIZ == null || (arrayListLIZIZ = anchorIconLIZ.LIZIZ()) == null || (str = arrayListLIZIZ.get(0)) == null) {
            str = "";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.into(holder.e);
        lightenImageRequestBuilderLoad.display();
        holder.f.setText(cell.LIZJ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.g, new ACListenerS50S0200000_38(cell, holder.h, 29));
    }
}
