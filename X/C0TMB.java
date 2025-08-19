package X;

import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0TMB, reason: invalid class name */
/* loaded from: classes11.dex */
public interface C0TMB extends InterfaceC383470Ety {
    void AM0();

    C759580Tk9 C21();

    boolean DM();

    int EO();

    void GX0(AbstractC759000TjD abstractC759000TjD);

    void Gl();

    HashTagMentionEditText Gw0();

    boolean HF();

    C692300Qyv IG();

    InputFilter[] KN0();

    void Lf0(AVChallenge aVChallenge, boolean z, boolean z2);

    C759580Tk9 N40();

    void NC();

    void P51(int i);

    void PA();

    List<TextExtraStruct> St0();

    void TF(C759010TjE c759010TjE);

    Set<String> WM0();

    String ZC();

    String aO0();

    int[] cB0();

    void fz0();

    C0TL3 getConfigs();

    String getContentText();

    String getTitleText();

    LiveState i01();

    boolean jJ0();

    void k41();

    Pair<Integer, Integer> k91();

    void l31(int i);

    void mj1(C0U2X c0u2x);

    void mr0(C0U2Q c0u2q);

    List<TextExtraStruct> nd1();

    void pk0(User user);

    void qC0(int i, Drawable drawable);

    void r40();

    IMentionHintHelper st0();

    void tM();

    String wQ0();

    void ws();

    Pair<Integer, Integer> xT();

    void xx(PublishModel publishModel, Function2<? super DmtEditText, ? super HashTagMentionEditText, Unit> function2);
}
