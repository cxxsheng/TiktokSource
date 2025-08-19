package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.add.dialog.AddMatePanelType;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05hQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1463705hQ extends AbstractC841160WsR {
    public final AddMatePanelType LJII;
    public final View LJIIIIZZ;
    public final TextView LJIIIZ;
    public final View LJIIJ;
    public final String LJIIJJI;

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() {
        String string;
        String str = this.LJIIJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getView called, type: ");
        sb.append(this.LJII);
        RelationLog.i(str, StringBuilderCache.release(sb));
        TextView textView = this.LJIIIZ;
        int i = C1463805hR.LIZ[this.LJII.ordinal()];
        if (i != 1) {
            if (i == 2) {
                RelationLog.i(this.LJIIJJI, "getView type is REMARK");
                string = "";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            RelationLog.i(this.LJIIJJI, "getView type is ADD");
            string = this.LIZ.getString(R.string.__res_0x7f115698);
        }
        textView.setText(string);
        return this.LJIIIIZZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1463705hQ(Context context, AddMatePanelType type) {
        super(context, false, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJII = type;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d12d6, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJIIIIZZ = viewInflate;
        this.LJIIIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
        this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.close);
        this.LJIIJJI = "Social_Friends_AddMatePanelHeader";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init called, type: ");
        sb.append(type);
        RelationLog.i("Social_Friends_AddMatePanelHeader", StringBuilderCache.release(sb));
    }
}
