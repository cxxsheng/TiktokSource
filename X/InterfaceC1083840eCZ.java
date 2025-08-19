package X;

import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0eCZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1083840eCZ {
    void LIZ(List<IMContact> list);

    DmtEditText getEditArea();

    String getEditContent();

    void setShareCallback(Function1<? super Boolean, Unit> function1);
}
