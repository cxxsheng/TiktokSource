package X;

import android.view.View;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.model.ClickButtonParam;
import com.bytedance.android.ec.model.SingleClickParam;
import com.bytedance.android.ec.model.promotion.ECResultDialogContentVO;
import java.util.List;
import java.util.Map;

/* renamed from: X.0DPJ, reason: invalid class name */
/* loaded from: classes53.dex */
public interface C0DPJ {
    void LIZ(SingleClickParam singleClickParam, ClickButtonParam clickButtonParam, BtmModel btmModel);

    void LIZIZ(String str, Map<String, String> map, Map<String, String> map2);

    void LIZJ(C01YL c01yl);

    void LIZLLL(ECResultDialogContentVO eCResultDialogContentVO);

    void LJ(String str);

    void LJFF(int i, long j);

    boolean LJI(String str);

    void LJII(String str);

    void LJIIIIZZ(Integer num, String str);

    void setBuyButtonClickListener(List<? extends View.OnClickListener> list);

    void setProductAreaVisible(boolean z);

    void setProductTitleClickListener(View.OnClickListener onClickListener);
}
