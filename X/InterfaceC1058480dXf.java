package X;

import android.text.Editable;
import android.text.Layout;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.ArrayList;
import kotlin.Deprecated;

/* renamed from: X.0dXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1058480dXf extends InterfaceC829830WaA {
    public static final C1058500dXh g0 = C1058500dXh.LIZ;

    ArrayList<TextExtraStruct> Gj();

    int Hu0();

    Layout Ki0();

    int Wm();

    CharSequence eR();

    @Deprecated(message = "短期内兼容使用，不支持新增调用，待组件化全部完成后下线")
    CommentMentionEditText getEditText();

    void getLocationOnScreen(int[] iArr);

    int hU();

    int kn0();

    Editable mV0();

    ArrayList<TextExtraStruct> ue1();
}
