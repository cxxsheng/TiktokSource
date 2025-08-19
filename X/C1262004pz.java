package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeConfigStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeOptionsStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1262004pz extends RecyclerView.ViewHolder {
    public NoticeConfigStruct a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1262004pz(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void h2(int i) {
        List<NoticeOptionsStruct> listLIZ;
        Object next;
        String strLIZIZ;
        NoticeConfigStruct noticeConfigStruct = this.a;
        if (noticeConfigStruct != null && (listLIZ = noticeConfigStruct.LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((NoticeOptionsStruct) next).LIZJ() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NoticeOptionsStruct noticeOptionsStruct = (NoticeOptionsStruct) next;
            if (noticeOptionsStruct != null && (strLIZIZ = noticeOptionsStruct.LIZIZ()) != null) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3h4_res_0x7f0abf9d)).setText(strLIZIZ);
            }
        }
    }
}
