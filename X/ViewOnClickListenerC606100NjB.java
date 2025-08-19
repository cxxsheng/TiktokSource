package X;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC606100NjB extends AbstractC609120No3<WindowV2ProductItemVO> implements View.OnClickListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC606100NjB(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC609120No3
    public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
        int i;
        int iLIZIZ;
        if (windowV2ProductItemVO != null) {
            TextView textView = (TextView) getQuery().find(R.id.x8t).view();
            int i2 = windowV2ProductItemVO.y;
            if (i2 <= 5 && i2 != 0) {
                textView.setVisibility(0);
                textView.setText(String.valueOf(windowV2ProductItemVO.y));
                int i3 = windowV2ProductItemVO.y;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            i = R.drawable.__res_0x7f081ab9;
                            if (i3 > 3) {
                                iLIZIZ = C357840Dtj.LIZIZ(7);
                            }
                            textView.setPadding(textView.getPaddingLeft(), iLIZIZ, textView.getPaddingRight(), textView.getPaddingBottom());
                            textView.setBackgroundResource(i);
                            return;
                        }
                        i = R.drawable.__res_0x7f081ab8;
                    } else {
                        i = R.drawable.__res_0x7f081ab7;
                    }
                } else {
                    i = R.drawable.__res_0x7f081ab6;
                }
                iLIZIZ = C357840Dtj.LIZIZ(13);
                textView.setPadding(textView.getPaddingLeft(), iLIZIZ, textView.getPaddingRight(), textView.getPaddingBottom());
                textView.setBackgroundResource(i);
                return;
            }
            textView.setVisibility(8);
        }
    }
}
