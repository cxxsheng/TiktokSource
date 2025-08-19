package X;

import android.content.Context;
import androidx.appcompat.app.AppCompatDialog;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.share.command.Schema;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0xzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1844700xzl {
    Observable LIZ(Integer num, String str, String str2, Long l, String str3, String str4, String str5);

    void LIZIZ(Context context, Schema schema, Function2<? super Boolean, ? super AppCompatDialog, Unit> function2);

    void LIZJ(PitayaTaskInfo pitayaTaskInfo);

    String LIZLLL();

    void LJ(PitayaTaskInfo pitayaTaskInfo, String str);

    void LJFF(IMContact iMContact, String str, String str2, Function2 function2);

    void LJI(String str, String str2, PitayaTaskInfo pitayaTaskInfo);

    boolean LJII(IMContact iMContact);

    String LJIIIIZZ();

    void LJIIIZ();
}
